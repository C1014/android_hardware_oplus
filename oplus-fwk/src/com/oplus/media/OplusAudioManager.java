package com.oplus.media;
/* loaded from: classes.dex */
public class OplusAudioManager {
    private static final String TAG = "OplusAudioManager";

    private OplusAudioManager() {
    }

    /* loaded from: classes.dex */
    private static final class InstanceHolder {
        private static final OplusAudioManager INSTANCE = new OplusAudioManager();

        private InstanceHolder() {
        }
    }

    public static OplusAudioManager getInstance() {
        return new OplusAudioManager();
    }

    public void setRingerModeInternal(int i) {
    }
}
