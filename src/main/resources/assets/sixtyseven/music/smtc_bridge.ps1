# 67client media bridge: reads the media session of Spotify (or any player) from Windows' System
# Media Transport Controls (SMTC) and prints one JSON line per change on stdout.
#
#   {"t":"s", ...}   state: title, artist, album, duration, position, playing, volume...
#   {"t":"a", ...}   album art (base64), sent when the picture changes
#
# Commands on stdin: PLAYPAUSE | NEXT | PREV | SEEK <ms> | VOLUME <0-100> | SOURCE <spotify|any>.
#
# Timing: Spotify publishes its position only now and then (on play, pause, seek and every few
# seconds). LastUpdatedTime says when that position was true, so every state line carries both
# (pos, upd) and the game extrapolates from them with its own clock; how late a line arrives
# doesn't matter. Exits when stdin closes (the game quit). Windows PowerShell 5.1.
param([string]$Source = 'spotify')
$ErrorActionPreference = 'Stop'
[Console]::InputEncoding = New-Object System.Text.UTF8Encoding($false)
[Console]::OutputEncoding = New-Object System.Text.UTF8Encoding($false)
try { (Get-Process -Id $PID).PriorityClass = 'BelowNormal' } catch { }
Add-Type -AssemblyName System.Runtime.WindowsRuntime
Add-Type -AssemblyName System.Web
$null = [Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager, Windows.Media.Control, ContentType = WindowsRuntime]
# load the stream projection before resolving the extension method, or its type is still null
$null = [Windows.Storage.Streams.RandomAccessStreamReference, Windows.Storage.Streams, ContentType = WindowsRuntime]
$asStream = [System.IO.WindowsRuntimeStreamExtensions].GetMethod('AsStreamForRead', [type[]]@([Windows.Storage.Streams.IRandomAccessStream]))
$asTaskGeneric = ([System.WindowsRuntimeSystemExtensions].GetMethods() | Where-Object {
    $_.Name -eq 'AsTask' -and $_.GetParameters().Count -eq 1 -and $_.GetParameters()[0].ParameterType.Name -eq 'IAsyncOperation`1'
})[0]

function Await($op, [type]$type) {
    $task = $asTaskGeneric.MakeGenericMethod($type).Invoke($null, @($op))
    if (-not $task.Wait(4000)) { throw 'media session timed out' }
    $task.Result
}

function Q([string]$s) { [System.Web.HttpUtility]::JavaScriptStringEncode($s, $true) }

$mgr = Await ([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager]::RequestAsync()) ([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager])
if ($null -eq $mgr) { [Console]::Out.WriteLine('{"t":"e","fatal":"no session manager"}'); exit 1 }

# Spotify's own level in the Windows volume mixer (SMTC has no volume). Minimal Core Audio
# interfaces; unused vtable slots are placeholders so the order stays right.
$hasVol = $false
try {
    Add-Type -Language CSharp @'
using System;
using System.Runtime.InteropServices;
using System.Diagnostics;
namespace SixtySeven {
  [ComImport, Guid("BCDE0395-E52F-467C-8E3D-C4579291692E")] public class MMDeviceEnumerator { }
  [Guid("A95664D2-9614-4F35-A746-DE8DB63617E6"), InterfaceType(ComInterfaceType.InterfaceIsIUnknown), ComImport]
  public interface IMMDeviceEnumerator {
    [PreserveSig] int EnumAudioEndpoints(int dataFlow, uint stateMask, out IMMDeviceCollection devices);
  }
  [Guid("0BD7A1BE-7A1A-44DB-8397-CC5392387B5E"), InterfaceType(ComInterfaceType.InterfaceIsIUnknown), ComImport]
  public interface IMMDeviceCollection {
    [PreserveSig] int GetCount(out uint count);
    [PreserveSig] int Item(uint index, out IMMDevice device);
  }
  [Guid("D666063F-1587-4E43-81F1-B948E807363F"), InterfaceType(ComInterfaceType.InterfaceIsIUnknown), ComImport]
  public interface IMMDevice {
    [PreserveSig] int Activate(ref Guid iid, int clsCtx, IntPtr activationParams, [MarshalAs(UnmanagedType.IUnknown)] out object iface);
  }
  [Guid("77AA99A0-1BD6-484F-8BC7-2C654C9A9B6F"), InterfaceType(ComInterfaceType.InterfaceIsIUnknown), ComImport]
  public interface IAudioSessionManager2 {
    int f0(); int f1();
    [PreserveSig] int GetSessionEnumerator(out IAudioSessionEnumerator sessions);
  }
  [Guid("E2F5BB11-0570-40CA-ACDD-3AA01277DEE8"), InterfaceType(ComInterfaceType.InterfaceIsIUnknown), ComImport]
  public interface IAudioSessionEnumerator {
    [PreserveSig] int GetCount(out int count);
    [PreserveSig] int GetSession(int index, out IAudioSessionControl2 session);
  }
  [Guid("bfb7ff88-7239-4fc9-8fa2-07c950be9c6d"), InterfaceType(ComInterfaceType.InterfaceIsIUnknown), ComImport]
  public interface IAudioSessionControl2 {
    int f0(); int f1(); int f2(); int f3(); int f4(); int f5(); int f6(); int f7(); int f8(); int f9(); int f10();
    [PreserveSig] int GetProcessId(out uint pid);
  }
  [Guid("87CE5498-68D6-44E5-9215-6DA47EF883D8"), InterfaceType(ComInterfaceType.InterfaceIsIUnknown), ComImport]
  public interface ISimpleAudioVolume {
    [PreserveSig] int SetMasterVolume(float level, ref Guid context);
    [PreserveSig] int GetMasterVolume(out float level);
    [PreserveSig] int SetMute(int mute, ref Guid context);
    [PreserveSig] int GetMute(out int mute);
  }
  public static class SpotifyVolume {
    // looking a process up is the slow part: remember the answer per process id
    static readonly System.Collections.Generic.Dictionary<uint, bool> Known = new System.Collections.Generic.Dictionary<uint, bool>();
    static bool IsSpotify(uint pid) {
      if (pid == 0) return false;
      bool known;
      if (Known.TryGetValue(pid, out known)) return known;
      if (Known.Count > 256) Known.Clear();
      bool spotify = false;
      try { using (var p = Process.GetProcessById((int)pid)) { spotify = string.Equals(p.ProcessName, "Spotify", StringComparison.OrdinalIgnoreCase); } }
      catch { }
      Known[pid] = spotify;
      return spotify;
    }
    static void Release(object o) { if (o != null && Marshal.IsComObject(o)) Marshal.ReleaseComObject(o); }
    // Spotify can be routed to any output in the mixer: visit every active render endpoint
    static int Visit(int? pct) {
      IMMDeviceEnumerator de = null; IMMDeviceCollection devices = null; int result = -1;
      try {
        de = (IMMDeviceEnumerator)(new MMDeviceEnumerator());
        if (de.EnumAudioEndpoints(0, 1, out devices) < 0 || devices == null) return -1;
        uint count; if (devices.GetCount(out count) < 0) return -1;
        for (uint d = 0; d < count; d++) {
          IMMDevice dev = null; object manager = null; IAudioSessionEnumerator sessions = null;
          try {
            if (devices.Item(d, out dev) < 0 || dev == null) continue;
            Guid iid = typeof(IAudioSessionManager2).GUID;
            if (dev.Activate(ref iid, 1, IntPtr.Zero, out manager) < 0 || manager == null) continue;
            if (((IAudioSessionManager2)manager).GetSessionEnumerator(out sessions) < 0 || sessions == null) continue;
            int n; if (sessions.GetCount(out n) < 0) continue;
            for (int i = 0; i < n; i++) {
              IAudioSessionControl2 session = null;
              try {
                if (sessions.GetSession(i, out session) < 0 || session == null) continue;
                uint pid; if (session.GetProcessId(out pid) < 0 || !IsSpotify(pid)) continue;
                var volume = (ISimpleAudioVolume)session;
                if (pct.HasValue) {
                  Guid ctx = Guid.Empty;
                  float level = Math.Max(0, Math.Min(100, pct.Value)) / 100f;
                  if (volume.SetMasterVolume(level, ref ctx) >= 0) {
                    if (level > 0) volume.SetMute(0, ref ctx);
                    result = (int)Math.Round(level * 100);
                  }
                } else {
                  float level; int muted;
                  if (volume.GetMasterVolume(out level) >= 0 && volume.GetMute(out muted) >= 0)
                    result = Math.Max(result, muted != 0 ? 0 : (int)Math.Round(level * 100));
                }
              } catch { } finally { Release(session); }
            }
          } catch { } finally { Release(sessions); Release(manager); Release(dev); }
        }
      } catch { } finally { Release(devices); Release(de); }
      return result;
    }
    public static int Get() { return Visit(null); }
    public static bool Set(int pct) { return Visit(pct) >= 0; }
  }
}
'@
    $hasVol = $true
} catch { [Console]::Error.WriteLine('Spotify volume unavailable: ' + $_.Exception.Message) }

# Console.In.ReadLine blocks, so stdin is read on its own runspace into a queue
$commands = New-Object 'System.Collections.Concurrent.ConcurrentQueue[string]'
$readerSpace = [runspacefactory]::CreateRunspace()
$readerSpace.Open()
$readerSpace.SessionStateProxy.SetVariable('q', $commands)
$reader = [powershell]::Create()
$reader.Runspace = $readerSpace
$null = $reader.AddScript('while ($true) { $l = [Console]::In.ReadLine(); if ($null -eq $l) { $q.Enqueue("__EOF__"); break }; $q.Enqueue($l) }')
$null = $reader.BeginInvoke()

function Find-Session {
    if ($Source -eq 'any') {
        $current = $mgr.GetCurrentSession()
        if ($current) { return $current }
    }
    foreach ($s in $mgr.GetSessions()) {
        if ($Source -eq 'any' -or $s.SourceAppUserModelId -like '*spotify*') { return $s }
    }
    return $null
}

function Read-Art($props) {
    if ($null -eq $props.Thumbnail) { return $null }
    $raw = Await ($props.Thumbnail.OpenReadAsync()) ([Windows.Storage.Streams.IRandomAccessStreamWithContentType])
    # PowerShell can't cast the RCW itself; invoking through reflection lets the CLR do the QI
    $stream = $asStream.Invoke($null, @($raw))
    $buffer = New-Object System.IO.MemoryStream
    try { $stream.CopyTo($buffer) } finally { $stream.Dispose() }
    return $buffer.ToArray()
}

$session = $null
$sessionCheck = [DateTime]::MinValue
$props = $null
$propsAt = [DateTime]::MinValue
$timelineKey = ''
$track = ''
$trackSeen = 0
$transition = $false
$artVersion = 0
$artHash = ''
$artChecks = @()
$volume = -1
$volumeAt = [DateTime]::MinValue
$last = ''
$lastOut = [DateTime]::MinValue
$md5 = [System.Security.Cryptography.MD5]::Create()

while ($true) {
    $now = [DateTime]::UtcNow
    $poke = $false
    try {
        # ---- commands --------------------------------------------------------------------
        $line = $null
        while ($commands.TryDequeue([ref]$line)) {
            if ($line -eq '__EOF__') { exit 0 }
            $parts = $line.Trim() -split ' '
            try {
                $ok = $true
                switch ($parts[0].ToUpperInvariant()) {
                    'PLAYPAUSE' { if ($session) { $ok = Await ($session.TryTogglePlayPauseAsync()) ([bool]) } }
                    'NEXT' { if ($session) { $ok = Await ($session.TrySkipNextAsync()) ([bool]) } }
                    'PREV' { if ($session) { $ok = Await ($session.TrySkipPreviousAsync()) ([bool]) } }
                    'SEEK' { if ($session -and $parts.Count -ge 2) { $ok = Await ($session.TryChangePlaybackPositionAsync([long]$parts[1] * 10000)) ([bool]) } }
                    'VOLUME' { if ($hasVol -and $parts.Count -ge 2) { $ok = [SixtySeven.SpotifyVolume]::Set([int]$parts[1]); $volumeAt = [DateTime]::MinValue } }
                    'SOURCE' { if ($parts.Count -ge 2) { $Source = $parts[1].ToLowerInvariant(); $session = $null; $sessionCheck = [DateTime]::MinValue } }
                }
                if (-not $ok) { [Console]::Error.WriteLine('Player refused ' + $parts[0]) }
            } catch { [Console]::Error.WriteLine('Command failed: ' + $_.Exception.Message) }
            $poke = $true
        }

        # ---- which session (looked up once a second) ----------------------------------------
        if (($now - $sessionCheck).TotalMilliseconds -ge 1000) {
            $found = Find-Session
            if ($null -eq $found -or $null -eq $session -or $found.SourceAppUserModelId -ne $session.SourceAppUserModelId) {
                $session = $found
                $props = $null
                $timelineKey = ''
            }
            $sessionCheck = $now
        }

        if ($null -eq $session) {
            $out = '{"t":"s","active":false}'
            $track = ''
        } else {
            $tl = $session.GetTimelineProperties()
            $pb = $session.GetPlaybackInfo()
            $playing = $pb.PlaybackStatus -eq [Windows.Media.Control.GlobalSystemMediaTransportControlsSessionPlaybackStatus]::Playing
            $key = '' + $tl.Position.Ticks + '|' + $tl.LastUpdatedTime.UtcTicks + '|' + $tl.EndTime.Ticks + '|' + $playing
            # a new timeline usually means a new song or a seek: read the titles right away
            if ($null -eq $props -or $key -ne $timelineKey -or ($now - $propsAt).TotalMilliseconds -ge 1000) {
                $props = Await ($session.TryGetMediaPropertiesAsync()) ([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionMediaProperties])
                $propsAt = $now
            }
            $timelineKey = $key
            $nowMs = [DateTimeOffset]::UtcNow.ToUnixTimeMilliseconds()
            $id = "$($props.Title)|$($props.Artist)|$($props.AlbumTitle)"
            if ($id -ne $track) {
                $transition = $track -ne ''
                $track = $id
                $trackSeen = $nowMs
                # Spotify sometimes swaps the picture in a moment after the title
                $artChecks = @(0, 1200, 3500)
            }
            if ($artChecks.Count -gt 0 -and $nowMs - $trackSeen -ge $artChecks[0]) {
                $artChecks = @($artChecks | Select-Object -Skip 1)
                try {
                    $bytes = Read-Art $props
                    $hash = if ($bytes) { [BitConverter]::ToString($md5.ComputeHash($bytes)) } else { 'none' }
                    if ($hash -ne $artHash) {
                        $artHash = $hash
                        $artVersion++
                        $data = if ($bytes) { [Convert]::ToBase64String($bytes) } else { '' }
                        [Console]::Out.WriteLine('{"t":"a","v":' + $artVersion + ',"data":"' + $data + '"}')
                    }
                } catch { [Console]::Error.WriteLine('Album art failed: ' + $_.Exception.Message) }
            }
            $upd = 0
            if ($tl.LastUpdatedTime.Year -gt 2000) { $upd = $tl.LastUpdatedTime.ToUnixTimeMilliseconds() }
            $pos = [long]$tl.Position.TotalMilliseconds
            $guess = 0
            # right after a song change the timeline can still be the previous song's: until a
            # fresh one arrives, the new song simply started when its title appeared
            if ($transition -and $playing -and $upd -lt $trackSeen - 750) {
                $pos = 0
                $upd = $trackSeen
                $guess = 1
            } elseif ($upd -ge $trackSeen - 750) {
                $transition = $false
            }
            if ($hasVol -and ($now - $volumeAt).TotalMilliseconds -ge 2000) {
                $volume = [SixtySeven.SpotifyVolume]::Get()
                $volumeAt = $now
            }
            $rate = 1.0
            if ($null -ne $pb.PlaybackRate -and $pb.PlaybackRate -gt 0) { $rate = [double]$pb.PlaybackRate }
            $dur = [long]($tl.EndTime - $tl.StartTime).TotalMilliseconds
            $seekable = [bool]$pb.Controls.IsPlaybackPositionEnabled
            $out = '{"t":"s","active":true,"app":' + (Q $session.SourceAppUserModelId) + ',"title":' + (Q "$($props.Title)") + ',"artist":' + (Q "$($props.Artist)") +
                ',"album":' + (Q "$($props.AlbumTitle)") + ',"dur":' + $dur + ',"pos":' + $pos + ',"upd":' + $upd + ',"playing":' + $playing.ToString().ToLowerInvariant() +
                ',"rate":' + $rate.ToString([Globalization.CultureInfo]::InvariantCulture) + ',"seek":' + $seekable.ToString().ToLowerInvariant() + ',"vol":' + $volume +
                ',"art":' + $artVersion + ',"guess":' + $guess + '}'
        }
        if ($out -ne $last -or ($now - $lastOut).TotalMilliseconds -ge 5000) {
            [Console]::Out.WriteLine($out)
            [Console]::Out.Flush()
            $last = $out
            $lastOut = $now
        }
    } catch {
        [Console]::Error.WriteLine('Media poll failed: ' + $_.Exception.Message)
        $session = $null
        $props = $null
    }
    if (-not $poke) {
        # often enough while playing that a pause or seek shows up within a fifth of a second (the timing
        # itself comes from the player's own timestamps, not from how often this looks), calmer otherwise
        $period = if ($null -eq $session) { 1000 } elseif ($playing) { 200 } else { 400 }
        $spent = ([DateTime]::UtcNow - $now).TotalMilliseconds
        Start-Sleep -Milliseconds ([Math]::Max(20, $period - [int]$spent))
    }
}
