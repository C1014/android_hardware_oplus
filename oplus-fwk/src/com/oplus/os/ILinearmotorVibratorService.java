package com.oplus.os;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
/* loaded from: classes.dex */
public interface ILinearmotorVibratorService extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.os.ILinearmotorVibratorService";

    void cancelVibrate(WaveformEffect waveformEffect, IBinder iBinder) throws RemoteException;

    boolean checkRichtapBlackList(String str) throws RemoteException;

    int getSettingsNotificationEffectStrength() throws RemoteException;

    int getSettingsRingtoneEffectStrength() throws RemoteException;

    int getSettingsTouchEffectStrength() throws RemoteException;

    int getVibratorStatus() throws RemoteException;

    int getVibratorTouchStyle() throws RemoteException;

    void setVibratorStrength(int i) throws RemoteException;

    void setVibratorTouchStyle(int i) throws RemoteException;

    void updateVibrationAmplitude(int i, String str, float f) throws RemoteException;

    void vibrate(int i, String str, WaveformEffect waveformEffect, IBinder iBinder) throws RemoteException;

    /* loaded from: classes.dex */
    public static class Default implements ILinearmotorVibratorService {
        @Override // com.oplus.os.ILinearmotorVibratorService
        public void vibrate(int i, String str, WaveformEffect waveformEffect, IBinder iBinder) throws RemoteException {
        }

        @Override // com.oplus.os.ILinearmotorVibratorService
        public void cancelVibrate(WaveformEffect waveformEffect, IBinder iBinder) throws RemoteException {
        }

        @Override // com.oplus.os.ILinearmotorVibratorService
        public int getVibratorStatus() throws RemoteException {
            return 0;
        }

        @Override // com.oplus.os.ILinearmotorVibratorService
        public void setVibratorStrength(int i) throws RemoteException {
        }

        @Override // com.oplus.os.ILinearmotorVibratorService
        public int getSettingsTouchEffectStrength() throws RemoteException {
            return 0;
        }

        @Override // com.oplus.os.ILinearmotorVibratorService
        public int getSettingsRingtoneEffectStrength() throws RemoteException {
            return 0;
        }

        @Override // com.oplus.os.ILinearmotorVibratorService
        public int getSettingsNotificationEffectStrength() throws RemoteException {
            return 0;
        }

        @Override // com.oplus.os.ILinearmotorVibratorService
        public int getVibratorTouchStyle() throws RemoteException {
            return 0;
        }

        @Override // com.oplus.os.ILinearmotorVibratorService
        public void setVibratorTouchStyle(int i) throws RemoteException {
        }

        @Override // com.oplus.os.ILinearmotorVibratorService
        public void updateVibrationAmplitude(int i, String str, float f) throws RemoteException {
        }

        @Override // com.oplus.os.ILinearmotorVibratorService
        public boolean checkRichtapBlackList(String str) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements ILinearmotorVibratorService {
        static final int TRANSACTION_cancelVibrate = 2;
        static final int TRANSACTION_checkRichtapBlackList = 11;
        static final int TRANSACTION_getSettingsNotificationEffectStrength = 7;
        static final int TRANSACTION_getSettingsRingtoneEffectStrength = 6;
        static final int TRANSACTION_getSettingsTouchEffectStrength = 5;
        static final int TRANSACTION_getVibratorStatus = 3;
        static final int TRANSACTION_getVibratorTouchStyle = 8;
        static final int TRANSACTION_setVibratorStrength = 4;
        static final int TRANSACTION_setVibratorTouchStyle = 9;
        static final int TRANSACTION_updateVibrationAmplitude = 10;
        static final int TRANSACTION_vibrate = 1;

        public Stub() {
            attachInterface(this, ILinearmotorVibratorService.DESCRIPTOR);
        }

        public static ILinearmotorVibratorService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ILinearmotorVibratorService.DESCRIPTOR);
            if (queryLocalInterface != null && (queryLocalInterface instanceof ILinearmotorVibratorService)) {
                return (ILinearmotorVibratorService) queryLocalInterface;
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
                    return "vibrate";
                case 2:
                    return "cancelVibrate";
                case 3:
                    return "getVibratorStatus";
                case 4:
                    return "setVibratorStrength";
                case 5:
                    return "getSettingsTouchEffectStrength";
                case 6:
                    return "getSettingsRingtoneEffectStrength";
                case 7:
                    return "getSettingsNotificationEffectStrength";
                case 8:
                    return "getVibratorTouchStyle";
                case 9:
                    return "setVibratorTouchStyle";
                case 10:
                    return "updateVibrationAmplitude";
                case 11:
                    return "checkRichtapBlackList";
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
                parcel.enforceInterface(ILinearmotorVibratorService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(ILinearmotorVibratorService.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    parcel.enforceNoDataAvail();
                    vibrate(parcel.readInt(), parcel.readString(), (WaveformEffect) parcel.readTypedObject(WaveformEffect.CREATOR), readStrongBinder);
                    parcel2.writeNoException();
                    return true;
                case 2:
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    parcel.enforceNoDataAvail();
                    cancelVibrate((WaveformEffect) parcel.readTypedObject(WaveformEffect.CREATOR), readStrongBinder2);
                    parcel2.writeNoException();
                    return true;
                case 3:
                    int vibratorStatus = getVibratorStatus();
                    parcel2.writeNoException();
                    parcel2.writeInt(vibratorStatus);
                    return true;
                case 4:
                    int readInt = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    setVibratorStrength(readInt);
                    parcel2.writeNoException();
                    return true;
                case 5:
                    int settingsTouchEffectStrength = getSettingsTouchEffectStrength();
                    parcel2.writeNoException();
                    parcel2.writeInt(settingsTouchEffectStrength);
                    return true;
                case 6:
                    int settingsRingtoneEffectStrength = getSettingsRingtoneEffectStrength();
                    parcel2.writeNoException();
                    parcel2.writeInt(settingsRingtoneEffectStrength);
                    return true;
                case 7:
                    int settingsNotificationEffectStrength = getSettingsNotificationEffectStrength();
                    parcel2.writeNoException();
                    parcel2.writeInt(settingsNotificationEffectStrength);
                    return true;
                case 8:
                    int vibratorTouchStyle = getVibratorTouchStyle();
                    parcel2.writeNoException();
                    parcel2.writeInt(vibratorTouchStyle);
                    return true;
                case 9:
                    int readInt2 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    setVibratorTouchStyle(readInt2);
                    parcel2.writeNoException();
                    return true;
                case 10:
                    int readInt3 = parcel.readInt();
                    String readString = parcel.readString();
                    float readFloat = parcel.readFloat();
                    parcel.enforceNoDataAvail();
                    updateVibrationAmplitude(readInt3, readString, readFloat);
                    parcel2.writeNoException();
                    return true;
                case 11:
                    String readString2 = parcel.readString();
                    parcel.enforceNoDataAvail();
                    boolean checkRichtapBlackList = checkRichtapBlackList(readString2);
                    parcel2.writeNoException();
                    parcel2.writeBoolean(checkRichtapBlackList);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* loaded from: classes.dex */
        private static class Proxy implements ILinearmotorVibratorService {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ILinearmotorVibratorService.DESCRIPTOR;
            }

            @Override // com.oplus.os.ILinearmotorVibratorService
            public void vibrate(int i, String str, WaveformEffect waveformEffect, IBinder iBinder) throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ILinearmotorVibratorService.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    obtain.writeTypedObject(waveformEffect, 0);
                    obtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.os.ILinearmotorVibratorService
            public void cancelVibrate(WaveformEffect waveformEffect, IBinder iBinder) throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ILinearmotorVibratorService.DESCRIPTOR);
                    obtain.writeTypedObject(waveformEffect, 0);
                    obtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.os.ILinearmotorVibratorService
            public int getVibratorStatus() throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ILinearmotorVibratorService.DESCRIPTOR);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.os.ILinearmotorVibratorService
            public void setVibratorStrength(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ILinearmotorVibratorService.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.os.ILinearmotorVibratorService
            public int getSettingsTouchEffectStrength() throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ILinearmotorVibratorService.DESCRIPTOR);
                    this.mRemote.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.os.ILinearmotorVibratorService
            public int getSettingsRingtoneEffectStrength() throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ILinearmotorVibratorService.DESCRIPTOR);
                    this.mRemote.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.os.ILinearmotorVibratorService
            public int getSettingsNotificationEffectStrength() throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ILinearmotorVibratorService.DESCRIPTOR);
                    this.mRemote.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.os.ILinearmotorVibratorService
            public int getVibratorTouchStyle() throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ILinearmotorVibratorService.DESCRIPTOR);
                    this.mRemote.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.os.ILinearmotorVibratorService
            public void setVibratorTouchStyle(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ILinearmotorVibratorService.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.os.ILinearmotorVibratorService
            public void updateVibrationAmplitude(int i, String str, float f) throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ILinearmotorVibratorService.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    obtain.writeFloat(f);
                    this.mRemote.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.os.ILinearmotorVibratorService
            public boolean checkRichtapBlackList(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain(asBinder());
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ILinearmotorVibratorService.DESCRIPTOR);
                    obtain.writeString(str);
                    this.mRemote.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readBoolean();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 10;
        }
    }
}
