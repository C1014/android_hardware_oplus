package com.oplus.uifirst;
/* loaded from: classes.dex */
public class OplusUIFirstManager implements IOplusUIFirstManager {
    private static OplusUIFirstManager sInstance = null;

    public static OplusUIFirstManager getInstance() {
        if (sInstance == null) {
            sInstance = new OplusUIFirstManager();
        }
        return sInstance;
    }

    public void setUxThreadValue(int i, int i2, String str) {
    }
}
