package com.oplus.app;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
/* loaded from: classes.dex */
public interface IOplusTaskInfoChangeListener extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements IOplusTaskInfoChangeListener {
        public Stub() {
            attachInterface(this, "com.oplus.app.IOplusTaskInfoChangeListener");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
