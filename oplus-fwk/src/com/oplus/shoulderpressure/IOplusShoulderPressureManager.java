package com.oplus.shoulderpressure;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
/* loaded from: classes.dex */
public interface IOplusShoulderPressureManager extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.shoulderpressure.IOplusShoulderPressureManager";

    boolean isShoulderPressureNodeSupport(int i, int i2) throws RemoteException;

    String readShoulderPressureNodeFile(int i) throws RemoteException;

    String readShoulderPressureNodeFileByDevice(int i, int i2) throws RemoteException;

    boolean writeShoulderPressureNodeFile(int i, String str) throws RemoteException;

    boolean writeShoulderPressureNodeFileByDevice(int i, int i2, String str) throws RemoteException;

    /* loaded from: classes.dex */
    public static class Default implements IOplusShoulderPressureManager {
        @Override // com.oplus.shoulderpressure.IOplusShoulderPressureManager
        public String readShoulderPressureNodeFile(int i) throws RemoteException {
            return null;
        }

        @Override // com.oplus.shoulderpressure.IOplusShoulderPressureManager
        public String readShoulderPressureNodeFileByDevice(int i, int i2) throws RemoteException {
            return null;
        }

        @Override // com.oplus.shoulderpressure.IOplusShoulderPressureManager
        public boolean writeShoulderPressureNodeFile(int i, String str) throws RemoteException {
            return false;
        }

        @Override // com.oplus.shoulderpressure.IOplusShoulderPressureManager
        public boolean writeShoulderPressureNodeFileByDevice(int i, int i2, String str) throws RemoteException {
            return false;
        }

        @Override // com.oplus.shoulderpressure.IOplusShoulderPressureManager
        public boolean isShoulderPressureNodeSupport(int i, int i2) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements IOplusShoulderPressureManager {
        static final int TRANSACTION_isShoulderPressureNodeSupport = 5;
        static final int TRANSACTION_readShoulderPressureNodeFile = 1;
        static final int TRANSACTION_readShoulderPressureNodeFileByDevice = 2;
        static final int TRANSACTION_writeShoulderPressureNodeFile = 3;
        static final int TRANSACTION_writeShoulderPressureNodeFileByDevice = 4;

        public Stub() {
            attachInterface(this, IOplusShoulderPressureManager.DESCRIPTOR);
        }

        public static IOplusShoulderPressureManager asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IOplusShoulderPressureManager.DESCRIPTOR);
            if (queryLocalInterface != null && (queryLocalInterface instanceof IOplusShoulderPressureManager)) {
                return (IOplusShoulderPressureManager) queryLocalInterface;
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
                    return "readShoulderPressureNodeFile";
                case 2:
                    return "readShoulderPressureNodeFileByDevice";
                case 3:
                    return "writeShoulderPressureNodeFile";
                case 4:
                    return "writeShoulderPressureNodeFileByDevice";
                case 5:
                    return "isShoulderPressureNodeSupport";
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
                parcel.enforceInterface(IOplusShoulderPressureManager.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IOplusShoulderPressureManager.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    int readInt = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    String readShoulderPressureNodeFile = readShoulderPressureNodeFile(readInt);
                    parcel2.writeNoException();
                    parcel2.writeString(readShoulderPressureNodeFile);
                    return true;
                case 2:
                    int readInt2 = parcel.readInt();
                    int readInt3 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    String readShoulderPressureNodeFileByDevice = readShoulderPressureNodeFileByDevice(readInt2, readInt3);
                    parcel2.writeNoException();
                    parcel2.writeString(readShoulderPressureNodeFileByDevice);
                    return true;
                case 3:
                    int readInt4 = parcel.readInt();
                    String readString = parcel.readString();
                    parcel.enforceNoDataAvail();
                    boolean writeShoulderPressureNodeFile = writeShoulderPressureNodeFile(readInt4, readString);
                    parcel2.writeNoException();
                    parcel2.writeBoolean(writeShoulderPressureNodeFile);
                    return true;
                case 4:
                    int readInt5 = parcel.readInt();
                    int readInt6 = parcel.readInt();
                    String readString2 = parcel.readString();
                    parcel.enforceNoDataAvail();
                    boolean writeShoulderPressureNodeFileByDevice = writeShoulderPressureNodeFileByDevice(readInt5, readInt6, readString2);
                    parcel2.writeNoException();
                    parcel2.writeBoolean(writeShoulderPressureNodeFileByDevice);
                    return true;
                case 5:
                    int readInt7 = parcel.readInt();
                    int readInt8 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    boolean isShoulderPressureNodeSupport = isShoulderPressureNodeSupport(readInt7, readInt8);
                    parcel2.writeNoException();
                    parcel2.writeBoolean(isShoulderPressureNodeSupport);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* loaded from: classes.dex */
        private static class Proxy implements IOplusShoulderPressureManager {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusShoulderPressureManager.DESCRIPTOR;
            }

            @Override // com.oplus.shoulderpressure.IOplusShoulderPressureManager
            public String readShoulderPressureNodeFile(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOplusShoulderPressureManager.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.shoulderpressure.IOplusShoulderPressureManager
            public String readShoulderPressureNodeFileByDevice(int i, int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOplusShoulderPressureManager.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.shoulderpressure.IOplusShoulderPressureManager
            public boolean writeShoulderPressureNodeFile(int i, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOplusShoulderPressureManager.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readBoolean();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.shoulderpressure.IOplusShoulderPressureManager
            public boolean writeShoulderPressureNodeFileByDevice(int i, int i2, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOplusShoulderPressureManager.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeString(str);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readBoolean();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.shoulderpressure.IOplusShoulderPressureManager
            public boolean isShoulderPressureNodeSupport(int i, int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOplusShoulderPressureManager.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    this.mRemote.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readBoolean();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 4;
        }
    }
}
