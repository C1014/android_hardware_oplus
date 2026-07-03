package com.oplus.uah;

import android.view.MotionEvent;
import com.oplus.uah.info.UAHEventRequest;
import com.oplus.uah.info.UAHResRequest;
import com.oplus.uah.info.UAHRuleCtrlRequest;
/* loaded from: classes.dex */
public class UAHResClient {
    private UAHResClient(Class cls) {
    }

    public static UAHResClient get(Class cls) {
        return new UAHResClient(cls);
    }

    public void release(int i) {
    }

    public int acquireEvent(UAHEventRequest uAHEventRequest) {
        return 0;
    }

    public int acquireResource(UAHResRequest uAHResRequest) {
        return 0;
    }

    public void ctrlRule(UAHRuleCtrlRequest uAHRuleCtrlRequest) {
    }

    public int getModeStatus(int i) {
        return 0;
    }

    public String getResState(int i) {
        return null;
    }

    public long[][][] getHistory() {
        return null;
    }

    public void sendFling(MotionEvent motionEvent, int i) {
    }
}
