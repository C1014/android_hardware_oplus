package com.oplus.wrapper.view;

import android.graphics.HardwareRenderer;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.SurfaceControl;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ViewRootImpl {
    private static final String TAG = "ViewRootImpl";
    private final Map<SurfaceChangedCallback, android.view.ViewRootImpl.SurfaceChangedCallback> mCallBackMap = new ConcurrentHashMap<>();
    private final android.view.ViewRootImpl mViewRootImpl;

    public interface SurfaceChangedCallback {
        void surfaceCreated(SurfaceControl.Transaction transaction);
        void surfaceDestroyed();
        void surfaceReplaced(SurfaceControl.Transaction transaction);
    }

    public ViewRootImpl() {
        this.mViewRootImpl = null;
    }

    public ViewRootImpl(android.view.ViewRootImpl viewRootImpl) {
        this.mViewRootImpl = viewRootImpl;
    }

    public void addSurfaceChangedCallback(SurfaceChangedCallback surfaceChangedCallback) {
        if (surfaceChangedCallback == null || this.mViewRootImpl == null) {
            return;
        }
        SurfaceChangedCallbackProxy surfaceChangedCallbackProxy = new SurfaceChangedCallbackProxy(surfaceChangedCallback);
        this.mCallBackMap.put(surfaceChangedCallback, surfaceChangedCallbackProxy);
        this.mViewRootImpl.addSurfaceChangedCallback(surfaceChangedCallbackProxy);
    }

    public void removeSurfaceChangedCallback(SurfaceChangedCallback surfaceChangedCallback) {
        if (surfaceChangedCallback == null) {
            Log.w(TAG, "removeSurfaceChangedCallback SurfaceChangedCallback is null");
            return;
        }
        android.view.ViewRootImpl.SurfaceChangedCallback surfaceChangedCallback2 = this.mCallBackMap.get(surfaceChangedCallback);
        if (surfaceChangedCallback2 == null || this.mViewRootImpl == null) {
            return;
        }
        this.mViewRootImpl.removeSurfaceChangedCallback(surfaceChangedCallback2);
        this.mCallBackMap.remove(surfaceChangedCallback);
    }

    public Drawable createBackgroundBlurDrawable() {
        if (this.mViewRootImpl == null) return null;
        try {
            return this.mViewRootImpl.createBackgroundBlurDrawable();
        } catch (Throwable t) {
            return null;
        }
    }

    public void mergeWithNextTransaction(SurfaceControl.Transaction transaction, long j) {
        if (this.mViewRootImpl != null) {
            this.mViewRootImpl.mergeWithNextTransaction(transaction, j);
        }
    }

    public SurfaceControl getSurfaceControl() {
        if (this.mViewRootImpl != null) {
            return this.mViewRootImpl.getSurfaceControl();
        }
        return null;
    }

    public android.view.View getView() {
        if (this.mViewRootImpl == null) {
            return null;
        }
        return this.mViewRootImpl.getView();
    }

    public void registerRtFrameCallback(HardwareRenderer.FrameDrawingCallback frameDrawingCallback) {
        if (this.mViewRootImpl != null) {
            this.mViewRootImpl.registerRtFrameCallback(new FrameDrawingCallbackImpl(frameDrawingCallback));
        }
    }

    public static void setCustomVriFlags(android.view.ViewRootImpl viewRootImpl, Bundle bundle) {
    }

    public void setCustomVriFlags(Bundle bundle) {
    }

    private static class SurfaceChangedCallbackProxy implements android.view.ViewRootImpl.SurfaceChangedCallback {
        private final SurfaceChangedCallback mCallback;

        SurfaceChangedCallbackProxy(SurfaceChangedCallback surfaceChangedCallback) {
            this.mCallback = surfaceChangedCallback;
        }

        public void surfaceCreated(SurfaceControl.Transaction transaction) {
            this.mCallback.surfaceCreated(transaction);
        }

        public void surfaceReplaced(SurfaceControl.Transaction transaction) {
            this.mCallback.surfaceReplaced(transaction);
        }

        public void surfaceDestroyed() {
            this.mCallback.surfaceDestroyed();
        }
    }

    private static class FrameDrawingCallbackImpl implements HardwareRenderer.FrameDrawingCallback {
        private final HardwareRenderer.FrameDrawingCallback mFrameDrawingCallback;

        FrameDrawingCallbackImpl(HardwareRenderer.FrameDrawingCallback frameDrawingCallback) {
            this.mFrameDrawingCallback = frameDrawingCallback;
        }

        public void onFrameDraw(long j) {
            this.mFrameDrawingCallback.onFrameDraw(j);
        }
    }
}
