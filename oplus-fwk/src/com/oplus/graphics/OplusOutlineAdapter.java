package com.oplus.graphics;

import android.graphics.Outline;
import android.graphics.Rect;
/* loaded from: classes.dex */
public class OplusOutlineAdapter {
    public static final int NEW_OUTLINE_SMOOTH = 1;
    public static final int OLD_OUTLINE_SMOOTH = 0;
    private static final String TAG = "OplusOutlineAdapter";
    private IOplusOutline mOutline;

    public OplusOutlineAdapter(Outline outline, int i) {
        if (i == 0) {
            this.mOutline = new OplusOutline(outline);
        } else if (i == 1) {
            this.mOutline = new OplusOutlineSmooth(outline);
        } else {
            throw new IllegalArgumentException("Invalid flag: " + i);
        }
    }

    public void setSmoothRoundRect(int i, int i2, int i3, int i4, float f, float f2) {
        this.mOutline.setSmoothRoundRect(i, i2, i3, i4, f, f2);
    }

    public void setSmoothRoundRect(int i, int i2, int i3, int i4, float f) {
        this.mOutline.setSmoothRoundRect(i, i2, i3, i4, f);
    }

    public void setSmoothRoundRect(Rect rect, float f, float f2) {
        this.mOutline.setSmoothRoundRect(rect, f, f2);
    }

    public void setSmoothRoundRect(Rect rect, float f) {
        this.mOutline.setSmoothRoundRect(rect, f);
    }
}
