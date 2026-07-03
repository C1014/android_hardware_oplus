package com.oplus.wrapper.graphics;

import android.graphics.Bitmap;
import android.graphics.RenderNode;
/* loaded from: classes.dex */
public class HardwareRenderer {

    /* loaded from: classes.dex */
    public interface FrameDrawingCallback {
        void onFrameDraw(long j);
    }

    private HardwareRenderer() {
    }

    public static Bitmap createHardwareBitmap(RenderNode renderNode, int i, int i2) {
        return android.graphics.HardwareRenderer.createHardwareBitmap(renderNode, i, i2);
    }
}
