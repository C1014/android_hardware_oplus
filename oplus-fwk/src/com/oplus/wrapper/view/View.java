package com.oplus.wrapper.view;

import android.content.res.Configuration;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
/* loaded from: classes.dex */
public class View {
    public static final int DRAG_FLAG_REQUEST_SURFACE_FOR_RETURN_ANIMATION = getDragFlagRequestSurfaceForReturnAnimation();
    private final android.view.View mView;

    public static boolean isVisibleToUser(android.view.View view) {
        return view.isVisibleToUser();
    }

    public static boolean requestAccessibilityFocus(android.view.View view) {
        return view.requestAccessibilityFocus();
    }

    public static boolean isLayoutRtl(android.view.View view) {
        return view.isLayoutRtl();
    }

    public static ViewRootImpl getViewRootImpl(android.view.View view) {
        android.view.ViewRootImpl viewRootImpl = view.getViewRootImpl();
        if (viewRootImpl == null) {
            return null;
        }
        return new ViewRootImpl(viewRootImpl);
    }

    public static void notifyViewAccessibilityStateChangedIfNeeded(android.view.View view, int i) {
        view.notifyViewAccessibilityStateChangedIfNeeded(i);
    }

    public static void onMovedToDisplay(android.view.View view, int i, Configuration configuration) {
        view.onMovedToDisplay(i, configuration);
    }

    public static void clearAccessibilityFocus(android.view.View view) {
        view.clearAccessibilityFocus();
    }

    public static final boolean hasIdentityMatrix(android.view.View view) {
        return view.hasIdentityMatrix();
    }

    public static final Matrix getInverseMatrix(android.view.View view) {
        return view.getInverseMatrix();
    }

    public static int[] getLocationOnScreen(android.view.View view) {
        return view.getLocationOnScreen();
    }

    public static int getPrivateFlags(android.view.View view) {
        return view.mPrivateFlags;
    }

    public static void setPrivateFlags(android.view.View view, int i) {
        view.mPrivateFlags = i;
    }

    public static boolean isForegroundInsidePadding(android.view.View view) {
        return view.isForegroundInsidePadding();
    }

    public static void getBoundsOnScreen(android.view.View view, Rect rect) {
        view.getBoundsOnScreen(rect);
    }

    public static AccessibilityNodeInfo createAccessibilityNodeInfo(android.view.View view) {
        return view.createAccessibilityNodeInfo();
    }

    public View(android.view.View view) {
        this.mView = view;
    }

    public boolean isVisibleToUser() {
        return this.mView.isVisibleToUser();
    }

    public boolean requestAccessibilityFocus() {
        return this.mView.requestAccessibilityFocus();
    }

    public boolean isLayoutRtl() {
        return this.mView.isLayoutRtl();
    }

    public ViewRootImpl getViewRootImpl() {
        android.view.ViewRootImpl viewRootImpl = this.mView.getViewRootImpl();
        if (viewRootImpl == null) {
            return null;
        }
        return new ViewRootImpl(viewRootImpl);
    }

    public void notifyViewAccessibilityStateChangedIfNeeded(int i) {
        this.mView.notifyViewAccessibilityStateChangedIfNeeded(i);
    }

    public void onMovedToDisplay(int i, Configuration configuration) {
        this.mView.onMovedToDisplay(i, configuration);
    }

    public void clearAccessibilityFocus() {
        this.mView.clearAccessibilityFocus();
    }

    public final boolean hasIdentityMatrix() {
        return this.mView.hasIdentityMatrix();
    }

    public final Matrix getInverseMatrix() {
        return this.mView.getInverseMatrix();
    }

    public int[] getLocationOnScreen() {
        return this.mView.getLocationOnScreen();
    }

    public int getPrivateFlags() {
        return this.mView.mPrivateFlags;
    }

    public void setPrivateFlags(int i) {
        this.mView.mPrivateFlags = i;
    }

    public boolean isForegroundInsidePadding() {
        return this.mView.isForegroundInsidePadding();
    }

    private static int getDragFlagRequestSurfaceForReturnAnimation() {
        return 2048;
    }

    public void getBoundsOnScreen(Rect rect) {
        this.mView.getBoundsOnScreen(rect);
    }

    public AccessibilityNodeInfo createAccessibilityNodeInfo() {
        return this.mView.createAccessibilityNodeInfo();
    }

    /* loaded from: classes.dex */
    public static class AccessibilityDelegate {
        private final AccessibilityDelegate mAccessibilityDelegate;

        public static AccessibilityNodeInfo createAccessibilityNodeInfo(AccessibilityDelegate accessibilityDelegate, android.view.View view) {
            return accessibilityDelegate.createAccessibilityNodeInfo(view);
        }

        public AccessibilityDelegate(AccessibilityDelegate accessibilityDelegate) {
            this.mAccessibilityDelegate = accessibilityDelegate;
        }

        public AccessibilityNodeInfo createAccessibilityNodeInfo(android.view.View view) {
            return this.mAccessibilityDelegate.createAccessibilityNodeInfo(view);
        }
    }
}
