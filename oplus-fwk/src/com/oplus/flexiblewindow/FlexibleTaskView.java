package com.oplus.flexiblewindow;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.SurfaceView;
/* loaded from: classes.dex */
public class FlexibleTaskView extends SurfaceView {
    public FlexibleTaskView(Context context) {
        this(context, null);
    }

    public FlexibleTaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlexibleTaskView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public FlexibleTaskView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2, true);
    }

    /* loaded from: classes.dex */
    public interface Listener {
        default void onInitialized(boolean z) {
        }

        default void onReleased() {
        }

        default void onTaskCreated(int i, ComponentName componentName) {
        }

        default void onTaskChanged(int i, ComponentName componentName, Rect rect) {
        }

        default void onTaskVisbilityChanged(int i, boolean z) {
        }

        default void onTaskRemovalStarted(int i) {
        }

        default void onBackPressedOnTaskRoot(int i) {
        }

        default void updateTouchRegion(Region region) {
        }
    }
}
