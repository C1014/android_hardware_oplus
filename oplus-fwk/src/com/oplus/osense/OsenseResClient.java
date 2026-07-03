package com.oplus.osense;

import android.os.Bundle;
import android.view.MotionEvent;
/* loaded from: classes.dex */
public class OsenseResClient {
    public static OsenseResClient get(Class cls) {
        return new OsenseResClient();
    }

    public void requestSysResource(int i, Bundle bundle) {
    }

    public void releaseSysResource(int i) {
    }

    public long osenseSetSceneAction(Object obj) {
        return 0L;
    }

    public void osenseClrSceneAction(long j) {
    }

    public void osenseSetNotification(Object obj) {
    }

    public void osenseSetCtrlData(Object obj) {
    }

    public void osenseClrCtrlData() {
    }

    public void reportKeyThread(String str, int i, int i2, Bundle bundle) {
    }

    public void removeKeyThread(int i, Bundle bundle) {
    }

    public void removeKeyThread(String str, Bundle bundle) {
    }

    public void setHookKeyThread(String str, String str2, int i, int i2, int[] iArr) {
    }

    public void reportEvent(int i, Bundle bundle) {
    }

    public void registerScene(int i, Object obj) {
    }

    public void unregisterScene(int i, Object obj) {
    }

    public int osenseGetModeStatus(int i) {
        return 0;
    }

    public long[][][] osenseGetPerfLimit() {
        return null;
    }

    public void osenseSendFling(MotionEvent motionEvent, int i) {
    }
}
