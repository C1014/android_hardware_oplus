package android.hardware.display;

import android.os.Bundle;
import android.os.RemoteException;

public class OplusosDisplayManager {
    public static final String KEY_GAME_LOCK_SWITCH = "game_lock_switch";
    public static final int MSG_GAME_SPACE = 0;

    public boolean setStateChanged(int i, Bundle bundle) throws RemoteException {
        return false;
    }

    public boolean setAutoBrightnessAdj(float f) {
        return false;
    }

    public void connectWifiDisplay(String str) {
    }

    public void startWifiDisplayScan() {
    }

    public void stopWifiDisplayScan() {
    }

    public void setTemporaryAutoBrightnessAdjustment(float f) {
    }

    public void setTemporaryBrightness(int i, float f) {
    }

    public void setDisplayPowerMode(int i) {
    }

    public void setGameColorSpaceData(String str, int i, int i2, String str2) {
    }

    public boolean isGameColorSpaceBlackList(String str) {
        return false;
    }

    public boolean isGameSceneBeautifyWhiteList(String str) {
        return false;
    }

    public boolean isSupportLiveBrightness() {
        return false;
    }

    public boolean isSupportCameraBrightnessCurve() {
        return false;
    }

    public boolean setCameraBrightnessCurveEnabled(boolean z) {
        return false;
    }
}
