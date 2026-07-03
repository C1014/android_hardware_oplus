package com.oplus.graphics;

import android.graphics.Outline;
import android.graphics.Rect;
import android.os.SystemProperties;
import com.oplus.view.OplusSmoothRoundedManager;
/* loaded from: classes.dex */
public class OplusOutline implements IOplusOutline {
    private static final int CORNER_TYPE = SystemProperties.getInt("persist.ux.debug.corner_type", 0);
    private static final String TAG = "OplusOutline";
    private final boolean mIsSmoothOn = OplusSmoothRoundedManager.isSmoothRadiusOn();
    private final Outline mOutline;

    public OplusOutline(Outline outline) {
        this.mOutline = outline;
    }

    @Override // com.oplus.graphics.IOplusOutline
    public void setSmoothRoundRect(int i, int i2, int i3, int i4, float f, float f2) {
        this.mOutline.setRoundRect(i, i2, i3, i4, OplusSmoothRoundedManager.reverseNoWeightRadius(f, f2));
    }

    @Override // com.oplus.graphics.IOplusOutline
    public void setSmoothRoundRect(int i, int i2, int i3, int i4, float f) {
        this.mOutline.setRoundRect(i, i2, i3, i4, f);
    }

    @Override // com.oplus.graphics.IOplusOutline
    public void setSmoothRoundRect(Rect rect, float f, float f2) {
        setSmoothRoundRect(rect.left, rect.top, rect.right, rect.bottom, f, f2);
    }

    @Override // com.oplus.graphics.IOplusOutline
    public void setSmoothRoundRect(Rect rect, float f) {
        setSmoothRoundRect(rect.left, rect.top, rect.right, rect.bottom, f);
    }
}
