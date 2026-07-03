package com.oplus.content;

import android.os.SystemProperties;
import android.text.TextUtils;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes.dex */
public class OplusFeatureConfigManager {
    public static OplusFeatureConfigManager sOplusFeatureConfigManager = null;
    public final List<OnFeatureActionObserver> observers = new CopyOnWriteArrayList();

    public static OplusFeatureConfigManager getInstance() {
        if (sOplusFeatureConfigManager == null) {
            sOplusFeatureConfigManager = new OplusFeatureConfigManager();
        }
        return sOplusFeatureConfigManager;
    }

    public boolean hasFeature(String str) {
        return "oplus.software.vibrator_lmvibrator".equals(str) && !useOnePlusBaseCamera();
    }

    private static boolean useOnePlusBaseCamera() {
        return !TextUtils.isEmpty(SystemProperties.get("ro.oplus.version.base"));
    }

    public boolean registerFeatureActionObserver(OnFeatureActionObserver onFeatureActionObserver) {
        if (onFeatureActionObserver != null) {
            this.observers.add(onFeatureActionObserver);
            return true;
        }
        return false;
    }

    public boolean unregisterFeatureActionObserver(OnFeatureActionObserver onFeatureActionObserver) {
        return this.observers.remove(onFeatureActionObserver);
    }

    /* loaded from: classes.dex */
    public interface OnFeatureObserver {
        default void onFeatureUpdate(List<String> list) {
        }
    }

    /* loaded from: classes.dex */
    public interface OnFeatureActionObserver {
        default void onFeaturesActionUpdate(String str, String str2, int i) {
        }
    }

    /* loaded from: classes.dex */
    public interface OnFeatureMapObserver {
        default void onFeatureUpdate(List<String> list, int i) {
        }
    }
}
