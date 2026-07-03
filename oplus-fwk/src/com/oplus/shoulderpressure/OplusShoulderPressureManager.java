package com.oplus.shoulderpressure;

import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.shoulderpressure.IOplusShoulderPressureManager;
import com.oplus.wrapper.os.ServiceManager;
import com.oplus.wrapper.os.SystemProperties;
/* loaded from: classes.dex */
public class OplusShoulderPressureManager {
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    public static final int HALL_LEFT_PRESS_GEAR = 124;
    public static final int HALL_RIGHT_PRESS_GEAR = 125;
    public static final int MECHAICAL_KEY_PARAMS = 127;
    public static final int PRESS_CHARGE_STATE = 128;
    public static final int PRESS_GAME_SWITCH_ENABLE = 126;
    private static final String TAG = "OplusShoulderPressureManager";
    private IOplusShoulderPressureManager mOplusShoulderPressureManager;

    public OplusShoulderPressureManager() {
        IBinder service = ServiceManager.getService("OplusShoulderPressureManagerService");
        if (service == null) {
            Log.d(TAG, "OplusShoulderPressureManagerService is null");
        } else if (this.mOplusShoulderPressureManager != IOplusShoulderPressureManager.Stub.asInterface(service)) {
            this.mOplusShoulderPressureManager = IOplusShoulderPressureManager.Stub.asInterface(service);
        }
    }

    public String readShoulderPressureNodeFile(int i) {
        if (DEBUG) {
            Log.d(TAG, "readShoulderPressureNodeFile, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid() + ", nodeFlag: " + i);
        }
        try {
            return this.mOplusShoulderPressureManager.readShoulderPressureNodeFile(i);
        } catch (RemoteException e) {
            Log.e(TAG, "readShoulderPressureNodeFile failed, err: " + e);
            return null;
        }
    }

    public String readShoulderPressureNodeFileByDevice(int i, int i2) {
        if (DEBUG) {
            Log.d(TAG, "readShoulderPressureNodeFileByDevice, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid() + ", nodeFlag: " + i2 + ", deviceId :" + i);
        }
        try {
            return this.mOplusShoulderPressureManager.readShoulderPressureNodeFileByDevice(i, i2);
        } catch (RemoteException e) {
            Log.e(TAG, "readShoulderPressureNodeFileByDevice failed, err: " + e + ", deviceId :" + i);
            return null;
        }
    }

    public boolean writeShoulderPressureNodeFile(int i, String str) {
        boolean writeShoulderPressureNodeFile;
        if (DEBUG) {
            Log.d(TAG, "writeShoulderPressureNodeFile, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid() + ", nodeFlag: " + i + ", info: " + str);
        }
        try {
            synchronized (OplusShoulderPressureManager.class) {
                writeShoulderPressureNodeFile = this.mOplusShoulderPressureManager.writeShoulderPressureNodeFile(i, str);
            }
            return writeShoulderPressureNodeFile;
        } catch (RemoteException e) {
            Log.e(TAG, "writeShoulderPressureNodeFile failed, err: " + e);
            return false;
        }
    }

    public boolean writeShoulderPressureNodeFileByDevice(int i, int i2, String str) {
        boolean writeShoulderPressureNodeFileByDevice;
        if (DEBUG) {
            Log.d(TAG, "writeShoulderPressureNodeFileByDevice, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid() + ", nodeFlag: " + i2 + ", info: " + str);
        }
        try {
            synchronized (OplusShoulderPressureManager.class) {
                writeShoulderPressureNodeFileByDevice = this.mOplusShoulderPressureManager.writeShoulderPressureNodeFileByDevice(i, i2, str);
            }
            return writeShoulderPressureNodeFileByDevice;
        } catch (RemoteException e) {
            Log.e(TAG, "writeShoulderPressureNodeFileByDevice failed, err: " + e);
            return false;
        }
    }

    public boolean isShoulderPressureNodeSupport(int i, int i2) {
        if (this.mOplusShoulderPressureManager == null) {
            return false;
        }
        if (DEBUG) {
            Log.d(TAG, "isShoulderPressureNodeSupport, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid() + ", nodeFlag: " + i2 + ", deviceId :" + i);
        }
        try {
            return this.mOplusShoulderPressureManager.isShoulderPressureNodeSupport(i, i2);
        } catch (RemoteException e) {
            Log.e(TAG, "isShoulderPressureNodeSupport failed, err: " + e + ", deviceId :" + i);
            return false;
        }
    }
}
