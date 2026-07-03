package com.oplus.wrapper.os;
/* loaded from: classes.dex */
public class Bundle {
    private final android.os.Bundle mBundle;

    public Bundle(android.os.Bundle bundle) {
        this.mBundle = bundle;
    }

    public static void putObject(android.os.Bundle bundle, String str, Object obj) {
        bundle.putObject(str, obj);
    }

    public static int getSize(android.os.Bundle bundle) {
        return bundle.getSize();
    }

    public void putObject(String str, Object obj) {
        this.mBundle.putObject(str, obj);
    }

    public int getSize() {
        return this.mBundle.getSize();
    }
}
