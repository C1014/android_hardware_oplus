package com.oplus.view;

import android.common.IOplusCommonFeature;
import android.common.OplusFeatureList;
import android.content.Context;
import java.util.ArrayList;
/* loaded from: classes.dex */
public interface IJankManager extends IOplusCommonFeature {
    public static final IJankManager DEFAULT = new IJankManager() { // from class: com.oplus.view.IJankManager.1
    };
    public static final int MS_TO_NS = 1000000;
    public static final String NAME = "IJankManager";
    public static final int TASK_OPERATION_LATENCY_THRESHOLD = 435;
    public static final int TRANSIT_CLOSE = 2;
    public static final int TRANSIT_OPEN = 1;
    public static final int TRANSIT_TO_BACK = 4;
    public static final int TRANSIT_TO_FRONT = 3;

    /* loaded from: classes.dex */
    public static class Action {
        public static final int ACTION_END = 0;
        public static final int ACTION_START = 1;
    }

    /* loaded from: classes.dex */
    public static final class JPolicy {
        public static final long FLING_TYPE = 128;
        public static final long IGNORE_NEXT_SCENE_FLAG = 256;
        public static final long IGNORE_TIMEOUT = 32;
        public static final long MOVE_TYPE = 64;
        public static final long OVERRIDE_BY_NEXT_SCENE_FLAG = 16;
        public static final long USD_SELF_TIME_FLAG = 2;
        public static final long USE_DOWN_EVENT_FLAG = 4;
        public static final long USE_UP_EVENT_FLAG = 8;
    }

    /* loaded from: classes.dex */
    public static class LauncherScene {
        public static final int APP_START_ANIM = 1;
        public static final int BACK_TO_LAUNCHER_ANIM = 2;
        public static final int ENTER_RECENT_TASK_ANIM_FROM_APP = 4;
        public static final int ENTER_RECENT_TASK_ANIM_FROM_LAUNCHER = 3;
        public static final int LAUNCH_ANIM_FROM_RECENT = 6;
        public static final int OUT_RECENT_TASK_ANIM = 5;
    }

    /* loaded from: classes.dex */
    public static final class SsOperationScene {
        public static final int TASK_OPERATION_LATENCY = 1;
        public static final String TASK_OPERATION_LATENCY_DESC = "app_transition_latency";
    }

    /* loaded from: classes.dex */
    public static final class FaultType {
        public static final int ACTIVITY_LAUNCH_FROM_LAUNCHER = 1;
        public static final int ACTIVITY_LAUNCH_WITHIN_APP = 2;
        public static final int ACTIVITY_RESPOND_WITHIN_APP = 3;

        FaultType() {
        }
    }

    /* loaded from: classes.dex */
    public static final class SideGestureSceneId {
        public static final int BACK_TO_LAST_ACTIVITY = 1;
        public static final int BACK_TO_LAUNCHER = 2;

        SideGestureSceneId() {
        }
    }

    /* loaded from: classes.dex */
    public static final class CameraSceneId {
        public static final int ENTER_PHOTO = 200;
        public static final int EXIT_PHOTO = 201;

        CameraSceneId() {
        }
    }

    /* loaded from: classes.dex */
    public static final class AppSceneType {
        public static final int SCENE_TYPE_GFX_FRAME = 2;
        public static final int SCENE_TYPE_LATENCY = 0;
        public static final int SCENE_TYPE_SLIDE = 3;
        public static final int SCENE_TYPE_SS_ANIM = 1;

        public static boolean isInvalidType(int i) {
            return i < 0 || i > 2;
        }
    }

    /* loaded from: classes.dex */
    public enum SceneIndex {
        LIST_VIEW_SLIDE(1000),
        VIDEO_SLIDE(1001),
        WEBVIEW_SLIDE(1002),
        FLUTTER_VIEW_SLIDE(1003);
        
        int mValue;

        SceneIndex(int i) {
            this.mValue = i;
        }

        public int getValue() {
            return this.mValue;
        }
    }

    /* loaded from: classes.dex */
    public enum SceneDescription {
        LIST_VIEW_SLIDE("listview_slide"),
        VIDEO_SLIDE("video_slide"),
        WEBVIEW_SLIDE("webView_slide"),
        FLUTTER_VIEW_SLIDE("flutterView_slide");
        
        String mDescription;

        SceneDescription(String str) {
            this.mDescription = str;
        }

        public String getDescription() {
            return this.mDescription;
        }
    }

    /* loaded from: classes.dex */
    public static final class AppLatencyPolicy {
        public static final int SCENE_APPEND = 4;
        public static final int SCENE_BEGIN = 2;
        public static final int SCENE_END = 8;
        public static final int SCENE_EXIT = 16;

        AppLatencyPolicy() {
        }
    }

    /* loaded from: classes.dex */
    public static final class SceneInfo {
        private long mAnimCostThreshold;
        private long mLatencyThresholdNs;
        private String mPackageName;
        private long mPolicy;
        private int mPreCount;
        private int mScene;
        private long mSceneBeginTime;
        private String mSceneDescription;
        private int mSceneType;
        private int mSkippedAnimFrame;
        private int mSkippedFrame;
        private long mSkippedFrameThreshold;
        private int mTransitionSyncId;

        public SceneInfo() {
            this.mSceneType = -1;
            this.mScene = -1;
            this.mAnimCostThreshold = 0L;
            this.mPreCount = 0;
            this.mTransitionSyncId = 0;
        }

        protected SceneInfo(int i, int i2, String str, long j, int i3) {
            this.mSceneType = -1;
            this.mScene = -1;
            this.mAnimCostThreshold = 0L;
            this.mPreCount = 0;
            this.mTransitionSyncId = 0;
            this.mSceneType = i;
            this.mScene = i2;
            this.mSceneDescription = str;
            this.mAnimCostThreshold = j;
            this.mSkippedAnimFrame = i3;
            this.mSceneBeginTime = System.nanoTime();
        }

        public void initBasicInfo(Context context, int i, int i2, String str) {
            if (context != null) {
                this.mPackageName = context.getPackageName();
            }
            this.mSceneType = i;
            this.mScene = i2;
            this.mSceneDescription = str;
        }

        public void updateThreshold(long j, long j2, int i, long j3, int i2, long j4) {
            this.mLatencyThresholdNs = j;
            this.mAnimCostThreshold = j2;
            this.mSkippedAnimFrame = i;
            this.mSkippedFrameThreshold = j3;
            this.mSkippedFrame = i2;
            this.mPolicy = j4;
        }

        public void reset() {
            this.mScene = -1;
            this.mSceneBeginTime = 0L;
            this.mSceneDescription = null;
            this.mLatencyThresholdNs = 0L;
            this.mAnimCostThreshold = 0L;
            this.mSkippedAnimFrame = 0;
            this.mSkippedFrameThreshold = 0L;
            this.mSkippedFrame = 0;
            this.mPreCount = 0;
            this.mTransitionSyncId = 0;
            this.mPolicy = 0L;
        }

        public void resetSceneType() {
            this.mSceneType = -1;
        }

        public String getPackageName() {
            return this.mPackageName;
        }

        public void setPackageName(String str) {
            this.mPackageName = str;
        }

        public void updateSceneBeginTime() {
            this.mSceneBeginTime = System.nanoTime();
        }

        public void setLatencyThresholdMs(long j) {
            this.mLatencyThresholdNs = j * 1000000;
        }

        public void setPolicy(long j) {
            this.mPolicy = j;
        }

        public void setAnimCostThreshold(long j) {
            this.mAnimCostThreshold = j;
        }

        public synchronized int getSceneType() {
            return this.mSceneType;
        }

        public synchronized int getScene() {
            return this.mScene;
        }

        public synchronized long getSceneBeginTime() {
            return this.mSceneBeginTime;
        }

        public synchronized String getSceneDescription() {
            return this.mSceneDescription;
        }

        public synchronized long getLatencyThresholdNs() {
            return this.mLatencyThresholdNs;
        }

        public synchronized long getAnimCostThreshold() {
            return this.mAnimCostThreshold;
        }

        public synchronized int getSkippedAnimFrame() {
            return this.mSkippedAnimFrame;
        }

        public synchronized long getSkippedFrameThreshold() {
            return this.mSkippedFrameThreshold;
        }

        public synchronized int getSkippedFrame() {
            return this.mSkippedFrame;
        }

        public void addPreCount() {
            this.mPreCount++;
        }

        public int getPreCount() {
            return this.mPreCount;
        }

        public void resetPreCount() {
            this.mPreCount = 0;
        }

        public void setTransitionSyncId(int i) {
            this.mTransitionSyncId = i;
        }

        public int getTransitionSyncId() {
            return this.mTransitionSyncId;
        }

        public synchronized long getScenePolicy() {
            return this.mPolicy;
        }
    }

    @Override // android.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IJankManager;
    }

    @Override // android.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }

    default void updateAppSceneAndAction(String str, int i, int i2) {
    }

    default int getAppScene(String str) {
        return -1;
    }

    default int getAppAction(String str) {
        return -1;
    }

    default void latencySceneBegin(Context context, int i, String str, long j) {
    }

    default void latencySceneBegin(Context context, SceneInfo sceneInfo) {
    }

    default void latencySceneEnd(Context context, int i, ArrayList<String> arrayList) {
    }

    default void asyncLatencySceneBegin(SceneInfo sceneInfo) {
    }

    default void asyncLatencySceneEnd(String str, int i, int i2, String str2) {
    }

    default void updateFaultThresholdMs(String str, int i, int i2) {
    }

    default void ssAnimSceneBegin(int i, String str, int i2, long j) {
    }

    default void ssAnimSceneEnd(int i, boolean z) {
    }

    default void gfxSceneBegin(Context context, int i, String str, long j) {
    }

    default void gfxSceneBegin(Context context, SceneInfo sceneInfo) {
    }

    default void gfxSceneEnd(Context context, int i) {
    }

    default int getSceneType() {
        return -1;
    }

    default int getScene() {
        return -1;
    }

    default long getSceneBeginTime() {
        return -1L;
    }

    default String getSceneDescription() {
        return null;
    }

    default long getLatencyThresholdNs() {
        return -1L;
    }

    default long getAnimCostThreshold() {
        return -1L;
    }

    default int getSkippedAnimFrame() {
        return -1;
    }

    default long getSkippedFrameThreshold() {
        return -1L;
    }

    default int getSkippedFrame() {
        return -1;
    }

    default long getScenePolicy() {
        return -1L;
    }

    default boolean isSceneEnabled(int i, int i2) {
        return false;
    }

    default void onAnimationUpdate() {
    }

    default void notifyActivityStarted(String str, String str2, long j) {
    }

    default void notifyAddStartingWindow(String str, String str2, String str3, int i) {
    }

    default void startActivity(String str, String str2) {
    }

    default void finishDrawing(String str, String str2) {
    }

    default void startRemoteAnimation(String str, String str2) {
    }

    default void requestStartTransition(int i, int i2, String str, long j, int i3, boolean z) {
    }

    default void requestEndTransition(int i) {
    }

    default void slideSceneBegin(Context context, SceneInfo sceneInfo) {
    }

    default void slideSceneEnd(Context context, int i) {
    }

    default int getSlideSceneType() {
        return -1;
    }

    default int getSlideScene() {
        return -1;
    }

    default long getSlideScenePolicy() {
        return -1L;
    }

    default long getSlideSceneBeginTime() {
        return -1L;
    }

    default int getSlideSceneSkippedFrame() {
        return -1;
    }

    default long getSlideSceneThreshold() {
        return -1L;
    }
}
