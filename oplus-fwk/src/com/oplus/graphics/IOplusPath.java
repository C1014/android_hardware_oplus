package com.oplus.graphics;

import android.graphics.Path;
import android.graphics.RectF;
/* loaded from: classes.dex */
public interface IOplusPath {
    default void addSmoothRoundRect(float f, float f2, float f3, float f4, float f5, float f6, float f7, Path.Direction direction) {
    }

    default void addSmoothRoundRect(float f, float f2, float f3, float f4, float f5, float f6, Path.Direction direction) {
    }

    default void addSmoothRoundRect(RectF rectF, float f, float f2, Path.Direction direction) {
    }

    default void addSmoothRoundRect(RectF rectF, float f, float f2, float f3, Path.Direction direction) {
    }

    default void addSmoothRoundRect(RectF rectF, float[] fArr, Path.Direction direction, float f) {
    }

    default void addSmoothRoundRect(RectF rectF, float[] fArr, Path.Direction direction) {
    }
}
