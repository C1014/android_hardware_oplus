package com.oplus.graphics;

import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemProperties;
import com.oplus.view.OplusSmoothRoundedManager;
/* loaded from: classes.dex */
public class OplusPath implements IOplusPath {
    private static final int CORNER_TYPE = SystemProperties.getInt("persist.ux.debug.corner_type", 0);
    private static final String TAG = "OplusPath";
    private final boolean mIsSmoothOn = OplusSmoothRoundedManager.isSmoothRadiusOn();
    private final Path mPath;

    public OplusPath(Path path) {
        this.mPath = path;
    }

    @Override // com.oplus.graphics.IOplusPath
    public void addSmoothRoundRect(float f, float f2, float f3, float f4, float f5, float f6, float f7, Path.Direction direction) {
        this.mPath.addRoundRect(f, f2, f3, f4, OplusSmoothRoundedManager.reverseNoWeightRadius(f5, f7), OplusSmoothRoundedManager.reverseNoWeightRadius(f6, f7), direction);
    }

    @Override // com.oplus.graphics.IOplusPath
    public void addSmoothRoundRect(float f, float f2, float f3, float f4, float f5, float f6, Path.Direction direction) {
        this.mPath.addRoundRect(f, f2, f3, f4, f5, f6, direction);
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
        this.mPath.addRoundRect(rectF, OplusSmoothRoundedManager.reverseNoWeightRadius(fArr, f), direction);
    }
}
