package com.oplus.app;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
/* loaded from: classes.dex */
public interface IOplusProtectConnection extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.app.IOplusProtectConnection";

    void onError(int i) throws RemoteException;

    void onSuccess() throws RemoteException;

    void onTimeout() throws RemoteException;

    /* loaded from: classes.dex */
    public static class Default implements IOplusProtectConnection {
        @Override // com.oplus.app.IOplusProtectConnection
        public void onSuccess() throws RemoteException {
        }

        @Override // com.oplus.app.IOplusProtectConnection
        public void onError(int i) throws RemoteException {
        }

        @Override // com.oplus.app.IOplusProtectConnection
        public void onTimeout() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements IOplusProtectConnection {
        static final int TRANSACTION_onError = 2;
        static final int TRANSACTION_onSuccess = 1;
        static final int TRANSACTION_onTimeout = 3;

        public Stub() {
            attachInterface(this, IOplusProtectConnection.DESCRIPTOR);
        }

        public static IOplusProtectConnection asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IOplusProtectConnection.DESCRIPTOR);
            if (queryLocalInterface != null && (queryLocalInterface instanceof IOplusProtectConnection)) {
                return (IOplusProtectConnection) queryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int i) {
            switch (i) {
                case 1:
                    return "onSuccess";
                case 2:
                    return "onError";
                case 3:
                    return "onTimeout";
                default:
                    return null;
            }
        }

        public String getTransactionName(int i) {
            return getDefaultTransactionName(i);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IOplusProtectConnection.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IOplusProtectConnection.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    onSuccess();
                    return true;
                case 2:
                    int readInt = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    onError(readInt);
                    return true;
                case 3:
                    onTimeout();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* loaded from: classes.dex */
        private static class Proxy implements IOplusProtectConnection {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusProtectConnection.DESCRIPTOR;
            }

            @Override // com.oplus.app.IOplusProtectConnection
            public void onSuccess() throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                try {
                    obtain.writeInterfaceToken(IOplusProtectConnection.DESCRIPTOR);
                    this.mRemote.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.app.IOplusProtectConnection
            public void onError(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                try {
                    obtain.writeInterfaceToken(IOplusProtectConnection.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.app.IOplusProtectConnection
            public void onTimeout() throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                try {
                    obtain.writeInterfaceToken(IOplusProtectConnection.DESCRIPTOR);
                    this.mRemote.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 2;
        }
    }
}
