package com.sixtyseven.radio;

import java.util.List;

public record RadioRecord(String id, String country, String name, String url) {
   public static final List<RadioRecord> ALL = List.of(
      new RadioRecord(
         "nl",
         "Netherlands",
         "Radio 538",
         "https://playerservices.streamtheworld.com/api/livestream-redirect/RADIO538.mp3"
      ),
      new RadioRecord("af", "Afghanistan", "Radio Kabul", "http://23.81.35.187:8054/stream"),
      new RadioRecord("al", "Albania", "Top Albania Radio", "https://live.top-media.al/tar"),
      new RadioRecord("dz", "Algeria", "Jil FM", "https://webradio1.tda.dz:8001/Jeunesse_64K.mp3"),
      new RadioRecord("ad", "Andorra", "Flaix FM", "https://streaming.giraweb.com/8020/stream"),
      new RadioRecord("ao", "Angola", "Rádio Vibrar", "https://stream.zeno.fm/ousf94tzyhkuv"),
      new RadioRecord("ag", "Antigua and Barbuda", "Vibz FM", "https://testvibz-silcomwireless.radioca.st/stream.mp3"),
      new RadioRecord(
         "ar", "Argentina", "La 100", "https://playerservices.streamtheworld.com/api/livestream-redirect/FM999_56.mp3"
      ),
      new RadioRecord("am", "Armenia", "Kiss FM Armenia", "https://am.radioaurora.am/kiss"),
      new RadioRecord(
         "au",
         "Australia",
         "Hot Tomato",
         "http://playerservices.streamtheworld.com/api/livestream-redirect/GOL_HOTTOMATO.mp3"
      ),
      new RadioRecord("at", "Austria", "Hitradio Ö3", "https://orf-live.ors-shoutcast.at/oe3-q2a"),
      new RadioRecord("az", "Azerbaijan", "Araz FM", "http://s39.myradiostream.com/5458/listen.mp3"),
      new RadioRecord("bs", "Bahamas", "Guardian Radio", "https://radiostreams.streamcomedia.com:8000/969guardianradio"),
      new RadioRecord(
         "bh", "Bahrain", "Monte Carlo Doualiya", "https://montecarlodoualiya128k.ice.infomaniak.ch/mc-doualiya.mp3"
      ),
      new RadioRecord("bd", "Bangladesh", "Radio Foorti", "https://radiofoorti.fm/api/stream"),
      new RadioRecord("bb", "Barbados", "Q 100.7 FM", "http://108.178.16.190:8000/1007fm.mp3"),
      new RadioRecord("by", "Belarus", "Russkoe Radio Minsk", "https://stream.rusradio.by:8443/live128"),
      new RadioRecord("be", "Belgium", "Studio Brussel", "https://icecast.vrtcdn.be/stubru-high.mp3"),
      new RadioRecord("bz", "Belize", "Krem Radio", "http://159.65.32.199:8016/;"),
      new RadioRecord("bj", "Benin", "Radio Cotonou", "https://stream.zeno.fm/o9bspgm4y78vv"),
      new RadioRecord("bo", "Bolivia", "Atlántida FM", "https://radio.atlantidafm903.com:8020/atlantida_radio.mp3"),
      new RadioRecord("ba", "Bosnia and Herzegovina", "Radio Sarajevo", "https://443-1.autopo.st/45?type=http"),
      new RadioRecord("bw", "Botswana", "Yarona FM", "http://capeant.antfarm.co.za:8000/yarona"),
      new RadioRecord("br", "Brazil", "Sertaneja 106.7", "https://sc4s.cdn.upx.com:8067/stream"),
      new RadioRecord("bg", "Bulgaria", "Energy NRJ", "http://play.global.audio/nrj128"),
      new RadioRecord("bf", "Burkina Faso", "Horizon FM", "https://stream.zeno.fm/0945crn4bf9uv"),
      new RadioRecord("bi", "Burundi", "Heaven FM", "https://stream.zeno.fm/eequgfw72hhvv"),
      new RadioRecord("kh", "Cambodia", "Hang Meas FM", "http://malisresidences.com:89/broadwave.mp3"),
      new RadioRecord("cm", "Cameroon", "Radio Balafon", "https://broadcasting-channels.com:9043/listen.mp3"),
      new RadioRecord("ca", "Canada", "102.1 The Edge", "http://live.leanstream.co/CFNYFM-MP3"),
      new RadioRecord("cv", "Cape Verde", "Praia FM", "https://mpc1.mediacp.eu:8030/stream"),
      new RadioRecord(
         "cf", "Central African Republic", "Radio Ndeke Luka", "https://stream.radiondekeluka.org/ndekeluka"
      ),
      new RadioRecord(
         "td",
         "Chad",
         "Radio Tchad",
         "https://strhls.streamakaci.tv/str_tchad_radio/str_tchad_radio/icecast.audio?fbclid=IwAR32Ir_eHaV-HSrh46OVT_VeTZt5KoNggoq8qzeSiAeZTJNBKKUtsSNUtcY"
      ),
      new RadioRecord(
         "cl",
         "Chile",
         "Radio Futuro",
         "https://playerservices.streamtheworld.com/api/livestream-redirect/FUTURO_SC.mp3"
      ),
      new RadioRecord("cn", "China", "Tingyun Music", "https://m.tyradio.uk/radio.mp3"),
      new RadioRecord(
         "co", "Colombia", "La Kalle", "https://playerservices.streamtheworld.com/api/livestream-redirect/LA_KALLE_SC"
      ),
      new RadioRecord("km", "Comoros", "Radio Domoni Inter", "http://www.domoni-inter.org:8000/live"),
      new RadioRecord(
         "cr", "Costa Rica", "Radio Musical", "https://live.turadio.stream:7005/stream?type=http&nocache=596"
      ),
      new RadioRecord("hr", "Croatia", "Extra FM", "https://relay2.social3.hr/radio/8190/radio.mp3?&_ic2=1?8707"),
      new RadioRecord(
         "cu", "Cuba", "Radio Progreso", "https://securestreams7.autopo.st/?uri=https://icecast.teveo.cu/XjfW7qWN"
      ),
      new RadioRecord("cy", "Cyprus", "Mix FM", "https://link.radiojar.com/c27wx6pdh8vtv"),
      new RadioRecord("cz", "Czechia", "Evropa 2", "https://ice.actve.net/fm-evropa2-128"),
      new RadioRecord("dk", "Denmark", "DR P3", "https://live-icy.gss.dr.dk/A/A05H.mp3"),
      new RadioRecord("dm", "Dominica", "DBS Radio", "https://stream.dbcradio.net:8005/live"),
      new RadioRecord("do", "Dominican Republic", "Los 40", "https://stream.zeno.fm/sse58hcighnvv"),
      new RadioRecord("cd", "DR Congo", "Top Congo FM", "https://topcongofm2.ice.infomaniak.ch/topcongofm2-64.mp3"),
      new RadioRecord("ec", "Ecuador", "Radio Canela", "https://canelaradio.makrodigital.com:9280/stream"),
      new RadioRecord("eg", "Egypt", "Nogoum FM", "https://stream.zeno.fm/qb1zvsykm98uv"),
      new RadioRecord("sv", "El Salvador", "ABC 100.1", "https://streaming.rcs.com.sv/proxy/abc/stream"),
      new RadioRecord("ee", "Estonia", "Retro FM", "https://stream.skymedia.ee/live/RETRO"),
      new RadioRecord("et", "Ethiopia", "Sheger FM", "https://stream.zenolive.com/y91n1vtbaw5tv"),
      new RadioRecord("fj", "Fiji", "FM 96", "https://stream.rcs.revma.com/q8txpfyyay3vv"),
      new RadioRecord("fi", "Finland", "Radio SUN", "https://st.downtime.fi/sun.mp3"),
      new RadioRecord("fr", "France", "NRJ", "https://scdn.nrjaudio.fm/adwz2/fr/30001/mp3_128.mp3"),
      new RadioRecord("ge", "Georgia", "Radio Positive", "https://stream.radiojar.com/sr4vzamzfnruv"),
      new RadioRecord(
         "de", "Germany", "1LIVE", "https://wdr-1live-live.icecastssl.wdr.de/wdr/1live/live/mp3/128/stream.mp3"
      ),
      new RadioRecord("gh", "Ghana", "Hitz FM", "https://mmg.streamguys1.com/HitzFM-mp3?"),
      new RadioRecord("gr", "Greece", "Pepper 96.6", "https://stream.radiojar.com/pepper"),
      new RadioRecord("gd", "Grenada", "Boss FM", "https://usa8.fastcast4u.com/proxy/bossfm2?mp=/1"),
      new RadioRecord("gt", "Guatemala", "Exa FM", "https://stream.zeno.fm/czdkk32qduhvv"),
      new RadioRecord("gn", "Guinea", "Bonheur FM", "https://stream.zeno.fm/gzxp5eqkafeuv"),
      new RadioRecord("gw", "Guinea-Bissau", "Rádio Voz da Guiné", "https://stream.zeno.fm/iwioelqe6qwtv"),
      new RadioRecord("gy", "Guyana", "Boom FM", "http://192.99.8.192:3630/stream"),
      new RadioRecord("ht", "Haiti", "Caraïbes FM", "https://stream.zeno.fm/54k0v7x14neuv"),
      new RadioRecord("hn", "Honduras", "Radioactiva", "https://stream.zeno.fm/6n7fp9t2pceuv"),
      new RadioRecord("hk", "Hong Kong", "RTHK Radio 2", "http://stm2.rthk.hk/radio2"),
      new RadioRecord("hu", "Hungary", "Retro Rádió", "https://icast.connectmedia.hu/5001/live.mp3"),
      new RadioRecord("is", "Iceland", "K100", "https://ice-11.spilarinn.is/kaninnmobile"),
      new RadioRecord("in", "India", "Radio Mirchi", "https://eu8.fastcast4u.com/proxy/clyedupq/stream"),
      new RadioRecord("id", "Indonesia", "I-Radio Jakarta", "http://stream.radiojar.com/4ywdgup3bnzuv"),
      new RadioRecord("ir", "Iran", "Radio Navahang", "https://navairan.com/;stream.nsv"),
      new RadioRecord("iq", "Iraq", "Sumer FM", "https://l3.itworkscdn.net/itwaudio/9012/stream"),
      new RadioRecord("ie", "Ireland", "Today FM", "https://stream.audioxi.com/TD"),
      new RadioRecord("il", "Israel", "Galgalatz", "https://api.bynetcdn.com/Redirector/glz/glglz/ICE-LIVE"),
      new RadioRecord("it", "Italy", "Radio 105", "https://icy.unitedradio.it/Radio105.mp3"),
      new RadioRecord(
         "ci", "Ivory Coast", "Radio Côte d'Ivoire", "https://listen.radioking.com/radio/732974/stream/799223"
      ),
      new RadioRecord("jm", "Jamaica", "Radio Jamaica", "https://stream.zeno.fm/ebqnzkvyv9duv"),
      new RadioRecord("jp", "Japan", "Japan Hits", "http://quincy.torontocast.com:2020/stream.mp3"),
      new RadioRecord("jo", "Jordan", "Mazaj FM", "https://mazajfm.ice.infomaniak.ch/mazajfm-192.mp3"),
      new RadioRecord("kz", "Kazakhstan", "Vashe Radio", "https://live.zhanafm.kz:8443/vasheradio"),
      new RadioRecord("ke", "Kenya", "Radio47", "https://streaming.shoutcast.com/radio-47?ver=690109"),
      new RadioRecord("ki", "Kiribati", "Radio Kiribati", "https://streamer5.rightclickitservices.com:19790/stream"),
      new RadioRecord("xk", "Kosovo", "Radio Dukagjini", "http://s6.voscast.com:8824/;stream.mp3"),
      new RadioRecord("kg", "Kyrgyzstan", "Radio Tumar", "https://radio.tumar.fm:8005/stream"),
      new RadioRecord("lv", "Latvia", "Radio SWH", "https://live.radioswh.lv:8443/swh_lv"),
      new RadioRecord("lb", "Lebanon", "Virgin Radio Lebanon", "https://stream.zeno.fm/dwxw3p9vea0uv"),
      new RadioRecord("ly", "Libya", "Radio Funun", "https://stream.zeno.fm/z9wfrdpmgg0uv"),
      new RadioRecord(
         "li",
         "Liechtenstein",
         "Radio Vaterland",
         "https://radiostream.radiobutler.com/7e9d5eb6-9249-4c7a-9f1c-6d4b9c7a48a8"
      ),
      new RadioRecord("lt", "Lithuania", "ZIP FM", "https://stream2.zipfm.lt/zipfm128.mp3"),
      new RadioRecord("lu", "Luxembourg", "Eldoradio", "http://81.92.238.33/"),
      new RadioRecord("mg", "Madagascar", "Radio des Jeunes", "http://rdj966.net:8000/rdj966.mp3"),
      new RadioRecord("mw", "Malawi", "MBC Radio 2", "http://radiostream.mbc.mw:86/broadwavehigh.mp3?src=1"),
      new RadioRecord(
         "my",
         "Malaysia",
         "Klasik FM",
         "http://playerservices.streamtheworld.com/api/livestream-redirect/RADIO_KLASIK.mp3"
      ),
      new RadioRecord("mv", "Maldives", "Dhivehi FM", "https://radio.psm.mv/fmair"),
      new RadioRecord("ml", "Mali", "Radio Kledu", "https://stream.zeno.fm/yerp85sughwtv"),
      new RadioRecord("mt", "Malta", "Bay Radio", "https://stream.v3.network/proxy/897bay/stream.mp3"),
      new RadioRecord(
         "mu", "Mauritius", "Radio One", "https://centova57.instainternet.com/proxy/vivavoceltd?mp=/stream"
      ),
      new RadioRecord(
         "mx", "Mexico", "Los 40", "https://playerservices.streamtheworld.com/api/livestream-redirect/LOS40_MEXICO_SC"
      ),
      new RadioRecord("md", "Moldova", "Retro FM", "https://efir.retrofm.md:8000/retro"),
      new RadioRecord("mc", "Monaco", "Radio Monaco", "http://radiomonaco.ice.infomaniak.ch/radiomonaco-128.mp3"),
      new RadioRecord("mn", "Mongolia", "Xadun 107.5", "https://stream.zeno.fm/z3sbdspshrhvv"),
      new RadioRecord("me", "Montenegro", "Radio Elmag", "https://radio.elmag.me/poprock.mp3"),
      new RadioRecord("ma", "Morocco", "Radio Aswat", "http://broadcast.ice.infomaniak.ch/aswat-high.mp3?.mp3"),
      new RadioRecord("mz", "Mozambique", "LM Radio", "https://edge.iono.fm/xice/392_medium.mp3"),
      new RadioRecord("mm", "Myanmar", "Padamyar FM", "https://stream.zeno.fm/og9btsnj00tuv"),
      new RadioRecord("na", "Namibia", "Hitradio Namibia", "https://s37.derstream.net/hitradio-namibia.mp3"),
      new RadioRecord("np", "Nepal", "Kantipur FM", "https://radio-broadcast.ekantipur.com/stream"),
      new RadioRecord("nz", "New Zealand", "RDU 98.5", "http://rdu985fm-gecko.radioca.st:8247/stream"),
      new RadioRecord("ni", "Nicaragua", "Radio Futura", "https://stream.zeno.fm/iwmolyow6tivv"),
      new RadioRecord("ne", "Niger", "Wadata Radio", "https://stream.zeno.fm/1y2c3qbgbchvv"),
      new RadioRecord("ng", "Nigeria", "Cool FM", "https://coolfmlagos969-atunwadigital.streamguys1.com/coolfmlagos969"),
      new RadioRecord("mk", "North Macedonia", "Sky Radio", "https://s1.skyradio.com.mk/;*.mp3"),
      new RadioRecord("no", "Norway", "NRK P3", "https://lyd.nrk.no/nrk_radio_p3_mp3_h"),
      new RadioRecord("om", "Oman", "Hi FM", "http://listen-hifmtemp.sharp-stream.com/hifmmid.mp3"),
      new RadioRecord("pk", "Pakistan", "Hum FM", "https://server.mediacast4u.stream/8002/stream"),
      new RadioRecord("ps", "Palestine", "Ajyal", "https://streamer.mada.ps:8208/ajyal"),
      new RadioRecord("pa", "Panama", "Super Q", "https://sqserver.superqpanama.net:8005/superqpanama"),
      new RadioRecord("pg", "Papua New Guinea", "Yumi FM", "https://stream.rcs.revma.com/n5vb288kmbpwv"),
      new RadioRecord("py", "Paraguay", "Radio Nacional", "http://audio.radionacional.gov.py:8085/920"),
      new RadioRecord("pe", "Peru", "La Noventera", "https://host.gometri.com/proxy/lanoventera/stream/"),
      new RadioRecord(
         "ph", "Philippines", "Easy Rock", "https://azura.easyrock.com.ph/listen/easy_rock_manila/radio.mp3"
      ),
      new RadioRecord("pl", "Poland", "Radio ESKA", "https://ic1.smcdn.pl/2380-1.mp3"),
      new RadioRecord("pt", "Portugal", "Rádio Comercial", "https://stream-icy.bauermedia.pt/comercial.mp3"),
      new RadioRecord(
         "qa",
         "Qatar",
         "Radio Olive",
         "https://playerservices.streamtheworld.com/api/livestream-redirect/OLIVE1063.mp3"
      ),
      new RadioRecord("ro", "Romania", "Dance FM", "http://edge126.rdsnet.ro:84/profm/dancefm.mp3"),
      new RadioRecord("ru", "Russia", "Europa Plus", "http://ep256.hostingradio.ru:8052/europaplus256.mp3"),
      new RadioRecord("rw", "Rwanda", "Radio Rwanda", "https://listen.rba.co.rw:8008/rwanda/"),
      new RadioRecord("kn", "Saint Kitts and Nevis", "Sugar City FM", "http://104.131.13.48:8000/radio.mp3"),
      new RadioRecord("lc", "Saint Lucia", "Hype FM", "https://fwd.autopo.st/rmediaslu"),
      new RadioRecord(
         "vc", "Saint Vincent and the Grenadines", "Hot 97 FM", "https://usa7.fastcast4u.com/proxy/hot97svg?mp=/1"
      ),
      new RadioRecord("sm", "San Marino", "USMA Radio", "http://usmaradio.out.airtime.pro:8000/usmaradio_a"),
      new RadioRecord("sa", "Saudi Arabia", "Rotana FM", "http://philae.shoutca.st:8250/stream"),
      new RadioRecord("sn", "Senegal", "Dakar Musique", "http://listen.senemultimedia.net:8090/stream"),
      new RadioRecord("rs", "Serbia", "Radio LOLA", "http://streaming.tdiradio.com/radiolola.mp3"),
      new RadioRecord("sl", "Sierra Leone", "Choice FM", "https://stream.zeno.fm/ct0gvk9149puv"),
      new RadioRecord(
         "sg", "Singapore", "Kiss92", "https://playerservices.streamtheworld.com/api/livestream-redirect/KISS_92_SC"
      ),
      new RadioRecord("sk", "Slovakia", "Fun Radio", "http://stream.funradio.sk:8000/fun128.mp3"),
      new RadioRecord("si", "Slovenia", "Radio Aktual", "http://195.95.158.131:9080/"),
      new RadioRecord("so", "Somalia", "Radio Baidoa", "https://stream.zeno.fm/yxsfn746kg8uv"),
      new RadioRecord(
         "za", "South Africa", "KFM 94.5", "https://playerservices.streamtheworld.com/api/livestream-redirect/KFM.mp3"
      ),
      new RadioRecord("kr", "South Korea", "Big B Radio K-Pop", "https://antares.dribbcast.com/proxy/kpop?mp=/s"),
      new RadioRecord(
         "es", "Spain", "LOS40", "https://playerservices.streamtheworld.com/api/livestream-redirect/Los40.mp3"
      ),
      new RadioRecord("lk", "Sri Lanka", "Shaa FM", "https://radio.lotustechnologieslk.net:2020/stream/shaafmgarden"),
      new RadioRecord("sd", "Sudan", "Hawa al Sudan", "https://stream.zeno.fm/mqctx1bfd8zuv"),
      new RadioRecord("sr", "Suriname", "Radio Sangeetmala", "https://rs.suricloud.com/radio/8030/radio.mp3"),
      new RadioRecord("se", "Sweden", "Sveriges Radio P3", "https://sverigesradio.se/topsy/direkt/164-hi-mp3"),
      new RadioRecord("ch", "Switzerland", "SRF 3", "http://stream.srg-ssr.ch/m/drs3/mp3_128"),
      new RadioRecord("sy", "Syria", "Sham FM", "http://66.248.205.220:8400/stream"),
      new RadioRecord("tw", "Taiwan", "Classical FM 97.7", "http://59.120.88.155:8000/live.mp3"),
      new RadioRecord("tz", "Tanzania", "Clouds FM", "http://eu6.fastcast4u.com:5306/;"),
      new RadioRecord("th", "Thailand", "Cool Fahrenheit", "https://coolism-web.cdn.byteark.com/;stream/1"),
      new RadioRecord("tg", "Togo", "Nana FM", "https://srv1269271.hstgr.cloud/;?type=http&nocache=16"),
      new RadioRecord("to", "Tonga", "Letio Tonga", "https://stream.zeno.fm/wnd22q3485quv"),
      new RadioRecord("tt", "Trinidad and Tobago", "Boom 94 FM", "https://s8.yesstreaming.net:17103/stream"),
      new RadioRecord("tn", "Tunisia", "Mosaique FM", "https://radio.mosaiquefm.net/mosalive"),
      new RadioRecord("tr", "Turkey", "Power FM", "https://listen.powerapp.com.tr/powerfm/mpeg/icecast.audio"),
      new RadioRecord("ug", "Uganda", "Galaxy FM", "https://stream.zeno.fm/ahtmyttw5mftv"),
      new RadioRecord("ua", "Ukraine", "Hit FM", "http://195.95.206.17/HitFM"),
      new RadioRecord("ae", "United Arab Emirates", "City 1016", "https://stream.radiojar.com/gmwyu8xdrxquv"),
      new RadioRecord("gb", "United Kingdom", "Capital FM", "https://media-ssl.musicradio.com/CapitalMP3"),
      new RadioRecord("us", "United States", "KEXP", "https://kexp-mp3-128.streamguys1.com/kexp128.mp3"),
      new RadioRecord("uy", "Uruguay", "Del Sol FM", "https://delsol-1.nty.uy/?type=http&nocache=2780&dbl=0"),
      new RadioRecord("uz", "Uzbekistan", "Oriat FM", "http://194.5.152.248:8000/fm"),
      new RadioRecord("vu", "Vanuatu", "Buzz FM", "https://streamer.dailypost.vu/live"),
      new RadioRecord("va", "Vatican City", "Radio Vaticana", "https://radio.vaticannews.va/stream-it"),
      new RadioRecord("ve", "Venezuela", "Rumbera 98.7", "https://stream.zeno.fm/85y72q4wzdfuv"),
      new RadioRecord("vn", "Vietnam", "Cherry Radio", "https://stream.zeno.fm/umt5gqmg3reuv"),
      new RadioRecord("ye", "Yemen", "Sam FM", "http://edge.mixlr.com/channel/kijwr"),
      new RadioRecord("zm", "Zambia", "Hot FM", "http://s2.yesstreaming.net:7091/stream?type=.mp3%2F%3Bstream.mp3&_=1"),
      new RadioRecord("zw", "Zimbabwe", "Power FM", "https://backupradiostreaming.zbc.co.zw:8000/radio.mp3")
   );

   public static RadioRecord byId(String var0) {
      for (RadioRecord var3 : ALL) {
         if (var3.id.equals(var0)) {
            return var3;
         }
      }

      return ALL.get(0);
   }
}
