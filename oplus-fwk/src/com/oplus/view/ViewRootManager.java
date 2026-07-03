package com.oplus.view;

import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewRootImpl;
import com.android.internal.graphics.drawable.BackgroundBlurDrawable;
import com.oplus.graphics.OplusBlurParam;
/* loaded from: classes.dex */
public class ViewRootManager {
    private static final String TAG = "ViewRootManager";
    private BackgroundBlurDrawable mBackgroundBlurDrawable;

    public ViewRootManager(View view) {
        this.mBackgroundBlurDrawable = null;
        ViewRootImpl viewRootImpl = view.getViewRootImpl();
        if (viewRootImpl != null) {
            this.mBackgroundBlurDrawable = viewRootImpl.createBackgroundBlurDrawable();
        } else {
            Log.d(TAG, "viewRootImpl is null return null");
        }
    }

    public Drawable getBackgroundBlurDrawable() {
        return this.mBackgroundBlurDrawable;
    }

    public void setBlurRadius(int i) {
        if (this.mBackgroundBlurDrawable == null) {
            Log.d(TAG, "BackgroundBlurDrawable is null return null");
        } else {
            this.mBackgroundBlurDrawable.setBlurRadius(i);
        }
    }

    public void setCornerRadius(float f) {
        if (this.mBackgroundBlurDrawable == null) {
            Log.d(TAG, "BackgroundBlurDrawable is null return null");
        } else {
            this.mBackgroundBlurDrawable.setCornerRadius(f);
        }
    }

    public void setCornerRadius(float f, float f2, float f3, float f4) {
        if (this.mBackgroundBlurDrawable == null) {
            Log.d(TAG, "BackgroundBlurDrawable is null return null by four");
        } else {
            this.mBackgroundBlurDrawable.setCornerRadius(f, f2, f3, f4);
        }
    }

    public void setColor(int i) {
        if (this.mBackgroundBlurDrawable == null) {
            Log.d(TAG, "BackgroundBlurDrawable is null return null");
        } else {
            this.mBackgroundBlurDrawable.setColor(i);
        }
    }

    public void setBlurParams(Object obj) {
    }

    public void setBlurParams(OplusBlurParam oplusBlurParam) {
    }
}
