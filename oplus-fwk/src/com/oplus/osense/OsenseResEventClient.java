package com.oplus.osense;

import android.content.Context;
import android.os.Bundle;
import com.oplus.osense.eventinfo.EventConfig;
import com.oplus.osense.eventinfo.OsenseEventCallback;
import com.oplus.osense.task.BgRunningCallback;
/* loaded from: classes.dex */
public class OsenseResEventClient {
    private static OsenseResEventClient sInstance;

    public static OsenseResEventClient getInstance() {
        if (sInstance == null) {
            sInstance = new OsenseResEventClient();
        }
        return sInstance;
    }

    public int registerEventCallback(OsenseEventCallback osenseEventCallback, EventConfig eventConfig) {
        return 0;
    }

    public int unregisterEventCallback(OsenseEventCallback osenseEventCallback, EventConfig eventConfig) {
        return 0;
    }

    public void requestSceneAction(Bundle bundle) {
    }

    public int requestInstantCpuLoad() {
        return 0;
    }

    public void startBackgroundRunning(Context context, int i, BgRunningCallback bgRunningCallback) {
    }

    public boolean stopBackgroundRunning(Context context, int i) {
        return false;
    }
}
