package com.oplus.graphics;

import android.graphics.Path;
import android.graphics.RectF;
import com.oplus.view.OplusSmoothRoundedManager;
/* loaded from: classes.dex */
public class OplusPathAdapter {
    public static final int NEW_PATH_SMOOTH = 1;
    public static final int OLD_PATH_SMOOTH = 0;
    private static final String TAG = "OplusPathAdapter";
    private IOplusPath mPath;

    public OplusPathAdapter(Path path, int i) {
        if (i == 0) {
            this.mPath = new OplusPath(path);
        } else if (i == 1) {
            this.mPath = new OplusPathSmooth(path);
        } else {
            throw new IllegalArgumentException("Invalid flag: " + i);
        }
    }

    public void addSmoothRoundRect(float f, float f2, float f3, float f4, float f5, float f6, float f7, Path.Direction direction) {
        this.mPath.addSmoothRoundRect(f, f2, f3, f4, f5, f6, f7, direction);
    }

    public void addSmoothRoundRect(float f, float f2, float f3, float f4, float f5, float f6, Path.Direction direction) {
        if (OplusSmoothRoundedManager.isFullyRoundedToCircle(f, f2, f3, f4, f5)) {
            addSmoothRoundRect(f, f2, f3, f4, f5, f6, 1.0f, direction);
        } else {
            addSmoothRoundRect(f, f2, f3, f4, f5, f6, OplusSmoothRoundedManager.getDefaultG2Weight(), direction);
        }
    }

    public void addSmoothRoundRect(RectF rectF, float f, float f2, Path.Direction direction) {
        addSmoothRoundRect(rectF.left, rectF.top, rectF.right, rectF.bottom, f, f2, direction);
    }

    public void addSmoothRoundRect(RectF rectF, float f, float f2, float f3, Path.Direction direction) {
        addSmoothRoundRect(rectF.left, rectF.top, rectF.right, rectF.bottom, f, f2, f3, direction);
    }

    public void addSmoothRoundRect(RectF rectF, float[] fArr, Path.Direction direction, float f) {
        this.mPath.addSmoothRoundRect(rectF, fArr, direction, f);
    }

    public void addSmoothRoundRect(RectF rectF, float[] fArr, Path.Direction direction) {
        this.mPath.addSmoothRoundRect(rectF, fArr, direction);
    }
}
