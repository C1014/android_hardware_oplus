package com.oplus.graphics;

import android.graphics.Outline;
import android.graphics.Rect;
import com.oplus.view.OplusSmoothRoundedManager;
/* loaded from: classes.dex */
public class OplusOutlineSmooth implements IOplusOutline {
    private final Outline mOutline;

    public OplusOutlineSmooth(Outline outline) {
        this.mOutline = outline;
    }

    @Override // com.oplus.graphics.IOplusOutline
    public void setSmoothRoundRect(int i, int i2, int i3, int i4, float f, float f2) {
        this.mOutline.setRoundRect(i, i2, i3, i4, f);
    }

    @Override // com.oplus.graphics.IOplusOutline
    public void setSmoothRoundRect(int i, int i2, int i3, int i4, float f) {
        if (OplusSmoothRoundedManager.isFullyRoundedToCircle(i, i2, i3, i4, f)) {
            setSmoothRoundRect(i, i2, i3, i4, f, 1.0f);
        } else {
            setSmoothRoundRect(i, i2, i3, i4, f, OplusSmoothRoundedManager.getDefaultG2Weight());
        }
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
