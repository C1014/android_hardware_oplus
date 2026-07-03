package com.oplus.view;

import android.os.Bundle;
import android.view.View;
/* loaded from: classes.dex */
public class OplusView {
    private final View mView;

    public OplusView(View view) {
        this.mView = view;
    }

    public boolean canReceivePointerEvents() {
        return false;
    }

    public boolean setFrame(int i, int i2, int i3, int i4) {
        return false;
    }

    public void damageInParent() {
    }

    public void setOverrideLightSourceGeometry(float f, float f2, float f3, float f4, float f5) {
    }

    public boolean updateDragShadowBadge(View.DragShadowBuilder dragShadowBuilder, float f, float f2, String str, int i, Bundle bundle) {
        return false;
    }

    public boolean updateDragShadowBadge(View.DragShadowBuilder dragShadowBuilder, float f, float f2, String str, int i, Runnable runnable, Bundle bundle) {
        return false;
    }
}
