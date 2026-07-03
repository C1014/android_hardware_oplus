package android.app;

import android.content.ComponentName;
import android.content.pm.ApplicationInfo;
import com.oplus.app.OplusAppInfo;
import com.oplus.app.OplusTaskInfoChangeListener;
import java.util.ArrayList;
import java.util.List;

public class OplusActivityTaskManager {
    private static OplusActivityTaskManager sInstance;

    public static OplusActivityTaskManager getInstance() {
        if (sInstance == null) {
            sInstance = new OplusActivityTaskManager();
        }
        return sInstance;
    }

    public ComponentName getTopActivityComponentName() {
        return new ComponentName("com.oplus.camera", "com.oplus.camera.Camera");
    }

    public ApplicationInfo getTopApplicationInfo() {
        return new ApplicationInfo();
    }

    public List<OplusAppInfo> getAllTopAppInfos() {
        return new ArrayList<>();
    }

    public List<OplusAppInfo> getAllTopApps() {
        return new ArrayList<>();
    }

    public boolean registerTaskInfoChangeListener(OplusTaskInfoChangeListener listener, int i, int i2) {
        return true;
    }

    public List<OplusAppInfo> getVisibleTasks(int i) {
        return new ArrayList<>();
    }

    public boolean unregisterTaskInfoChangeListener(OplusTaskInfoChangeListener listener) {
        return false;
    }
}
