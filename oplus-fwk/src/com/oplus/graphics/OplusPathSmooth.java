package com.oplus.graphics;

import android.graphics.Path;
import android.graphics.RectF;
import com.oplus.view.OplusSmoothRoundedManager;
/* loaded from: classes.dex */
public class OplusPathSmooth implements IOplusPath {
    private final Path mPath;

    public OplusPathSmooth(Path path) {
        this.mPath = path;
    }

    @Override // com.oplus.graphics.IOplusPath
    public void addSmoothRoundRect(float f, float f2, float f3, float f4, float f5, float f6, float f7, Path.Direction direction) {
        this.mPath.addRoundRect(f, f2, f3, f4, f5, f6, direction);
    }

    @Override // com.oplus.graphics.IOplusPath
    public void addSmoothRoundRect(float f, float f2, float f3, float f4, float f5, float f6, Path.Direction direction) {
        if (OplusSmoothRoundedManager.isFullyRoundedToCircle(f, f2, f3, f4, f5)) {
            addSmoothRoundRect(f, f2, f3, f4, f5, f6, 1.0f, direction);
        } else {
            addSmoothRoundRect(f, f2, f3, f4, f5, f6, OplusSmoothRoundedManager.getDefaultG2Weight(), direction);
        }
    }

    @Override // com.oplus.graphics.IOplusPath
    public void addSmoothRoundRect(RectF rectF, float f, float f2, Path.Direction direction) {
        addSmoothRoundRect(rectF.left, rectF.top, rectF.right, rectF.bottom, f, f2, direction);
    }

    @Override // com.oplus.graphics.IOplusPath
    public void addSmoothRoundRect(RectF rectF, float f, float f2, float f3, Path.Direction direction) {
        addSmoothRoundRect(rectF.left, rectF.top, rectF.right, rectF.bottom, f, f2, f3, direction);
    }

    @Override // com.oplus.graphics.IOplusPath
    public void addSmoothRoundRect(RectF rectF, float[] fArr, Path.Direction direction, float f) {
        this.mPath.addRoundRect(rectF, fArr, direction);
    }

    @Override // com.oplus.graphics.IOplusPath
    public void addSmoothRoundRect(RectF rectF, float[] fArr, Path.Direction direction) {
        if (OplusSmoothRoundedManager.isFullyRoundedToCircle(rectF.left, rectF.top, rectF.right, rectF.bottom, fArr)) {
            addSmoothRoundRect(rectF, fArr, direction, 1.0f);
        } else {
            addSmoothRoundRect(rectF, fArr, direction, OplusSmoothRoundedManager.getDefaultG2Weight());
        }
    }
}
