package com.oplus.util;


import android.os.Bundle;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
/* loaded from: classes.dex */
public final class OplusCommonConfig {
    private static final String TAG = "OplusCommonConfig";
    private static OplusCommonConfig sInstance = null;


    private OplusCommonConfig() {
    }

    public static OplusCommonConfig getInstance() {
        if (sInstance == null) {
            sInstance = new OplusCommonConfig();
        }
        return sInstance;
    }

    public boolean putConfigInfo(String str, android.os.Bundle bundle, int i) { return false; }

    public boolean putConfigInfoAsUser(String str, android.os.Bundle bundle, int i, int i2) { return false; }

    public Bundle getConfigInfo(String str, int i) {
        return null;
    }

    public Bundle getConfigInfoAsUser(String str, int i, int i2) {
        return null;
    }
}
