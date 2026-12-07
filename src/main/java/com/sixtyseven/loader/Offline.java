package com.sixtyseven.loader;

public final class Offline {
    private Offline() {
    }

    public static SessionClient.EffectData serve(TrustConfig trust, String moduleId) throws Exception {
        ModuleKey key = ModuleKey.requested(moduleId);
        Object kernel = null;
        if (key != null) {
            kernel = OfflineKernelRegistry.create(moduleId);
        }
        long deadline = System.nanoTime() + 315360000000000000L;
        return new SessionClient.EffectData(kernel, deadline);
    }
}
