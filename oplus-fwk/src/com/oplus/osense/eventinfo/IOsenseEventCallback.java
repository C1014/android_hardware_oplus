package com.oplus.osense.eventinfo;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
/* loaded from: classes.dex */
public interface IOsenseEventCallback extends IInterface {

    /* loaded from: classes.dex */
    public static class Default implements IOsenseEventCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements IOsenseEventCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
