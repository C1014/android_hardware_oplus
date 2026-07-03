package com.oplus.dynamicframerate;

import android.view.SurfaceControl;
import android.view.View;
import com.oplus.wrapper.os.Bundle;
/* loaded from: classes.dex */
public class DynamicFrameRateManager {
    public static final int END_VELOCITY = -2;
    public static final int FRAME_RATE_END = 0;
    public static final int LEVEL_DEFAULT = 0;
    public static final int LEVEL_HIGH_PRECISION = 2;
    public static final int LEVEL_LOW_PRECISION = 1;
    public static final int LOW_PRECISION_FRAME_RATE = 120;
    public static final int START_VELOCITY = -1;

    private DynamicFrameRateManager() {
    }

    public static boolean setFrameRate(View view, int i, Bundle bundle) {
        return true;
    }

    public static boolean setFrameRate(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, int i, Bundle bundle) {
        return true;
    }

    public static int getSuggestFrameRate(float f, int i) {
        return 120;
    }

    public static int getDynamicFrameRateType() {
        return 0;
    }

    public static boolean setFrameRate(Object obj, int i, int i2, android.os.Bundle bundle) {
        return true;
    }

    public static boolean setFrameRate(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, int i, int i2, android.os.Bundle bundle) {
        return true;
    }

    public static boolean setFrameRateNoContext(Object obj, SurfaceControl.Transaction transaction, int i, int i2, android.os.Bundle bundle) {
        return true;
    }

    public static boolean isTypeEnable(int i) {
        return false;
    }
}
