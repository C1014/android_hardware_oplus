package com.oplus.graphics;

import android.view.SurfaceControl;
import android.view.View;
/* loaded from: classes.dex */
public class OplusBlurManager {
    private static final String TAG = "OplusBlurManager";

    private OplusBlurManager() {
    }

    public static void setBackgroundBlurRadius(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, int i) {
    }

    public static void setBackgroundBlurRadius(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, int i, OplusBlurParam oplusBlurParam) {
        transaction.setBackgroundBlurRadius(surfaceControl, i);
    }

    public static void setBackgroundBlurRadius(View view, int i, OplusBlurParam oplusBlurParam) {
    }
}
