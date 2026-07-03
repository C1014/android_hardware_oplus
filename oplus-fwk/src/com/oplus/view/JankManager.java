package com.oplus.view;

import android.content.Context;
import com.oplus.view.IJankManager;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class JankManager implements IJankManager {
    private static JankManager sInstance;

    public static JankManager getInstance() {
        if (sInstance == null) {
            sInstance = new JankManager();
        }
        return sInstance;
    }

    @Override // com.oplus.view.IJankManager
    public void updateAppSceneAndAction(String str, int i, int i2) {
    }

    @Override // com.oplus.view.IJankManager
    public int getAppScene(String str) {
        return -1;
    }

    @Override // com.oplus.view.IJankManager
    public int getAppAction(String str) {
        return -1;
    }

    @Override // com.oplus.view.IJankManager
    public void latencySceneBegin(Context context, int i, String str, long j) {
    }

    @Override // com.oplus.view.IJankManager
    public void latencySceneBegin(Context context, IJankManager.SceneInfo sceneInfo) {
    }

    @Override // com.oplus.view.IJankManager
    public void latencySceneEnd(Context context, int i, ArrayList<String> arrayList) {
    }

    @Override // com.oplus.view.IJankManager
    public void asyncLatencySceneBegin(IJankManager.SceneInfo sceneInfo) {
    }

    @Override // com.oplus.view.IJankManager
    public void asyncLatencySceneEnd(String str, int i, int i2, String str2) {
    }

    @Override // com.oplus.view.IJankManager
    public void updateFaultThresholdMs(String str, int i, int i2) {
    }

    @Override // com.oplus.view.IJankManager
    public void ssAnimSceneBegin(int i, String str, int i2, long j) {
    }

    @Override // com.oplus.view.IJankManager
    public void ssAnimSceneEnd(int i, boolean z) {
    }

    @Override // com.oplus.view.IJankManager
    public void gfxSceneBegin(Context context, int i, String str, long j) {
    }

    @Override // com.oplus.view.IJankManager
    public void gfxSceneBegin(Context context, IJankManager.SceneInfo sceneInfo) {
    }

    @Override // com.oplus.view.IJankManager
    public void gfxSceneEnd(Context context, int i) {
    }

    @Override // com.oplus.view.IJankManager
    public int getSceneType() {
        return -1;
    }

    @Override // com.oplus.view.IJankManager
    public int getScene() {
        return -1;
    }

    @Override // com.oplus.view.IJankManager
    public long getSceneBeginTime() {
        return -1L;
    }

    @Override // com.oplus.view.IJankManager
    public String getSceneDescription() {
        return null;
    }

    @Override // com.oplus.view.IJankManager
    public long getLatencyThresholdNs() {
        return -1L;
    }

    @Override // com.oplus.view.IJankManager
    public long getAnimCostThreshold() {
        return -1L;
    }

    @Override // com.oplus.view.IJankManager
    public int getSkippedAnimFrame() {
        return -1;
    }

    @Override // com.oplus.view.IJankManager
    public long getSkippedFrameThreshold() {
        return -1L;
    }

    @Override // com.oplus.view.IJankManager
    public int getSkippedFrame() {
        return -1;
    }

    @Override // com.oplus.view.IJankManager
    public long getScenePolicy() {
        return -1L;
    }

    @Override // com.oplus.view.IJankManager
    public boolean isSceneEnabled(int i, int i2) {
        return false;
    }

    @Override // com.oplus.view.IJankManager
    public void onAnimationUpdate() {
    }

    @Override // com.oplus.view.IJankManager
    public void notifyActivityStarted(String str, String str2, long j) {
    }

    @Override // com.oplus.view.IJankManager
    public void notifyAddStartingWindow(String str, String str2, String str3, int i) {
    }

    @Override // com.oplus.view.IJankManager
    public void startActivity(String str, String str2) {
    }

    @Override // com.oplus.view.IJankManager
    public void finishDrawing(String str, String str2) {
    }

    @Override // com.oplus.view.IJankManager
    public void startRemoteAnimation(String str, String str2) {
    }

    @Override // com.oplus.view.IJankManager
    public void requestStartTransition(int i, int i2, String str, long j, int i3, boolean z) {
    }

    @Override // com.oplus.view.IJankManager
    public void requestEndTransition(int i) {
    }

    @Override // com.oplus.view.IJankManager
    public void slideSceneBegin(Context context, IJankManager.SceneInfo sceneInfo) {
    }

    @Override // com.oplus.view.IJankManager
    public void slideSceneEnd(Context context, int i) {
    }

    @Override // com.oplus.view.IJankManager
    public int getSlideSceneType() {
        return -1;
    }

    @Override // com.oplus.view.IJankManager
    public int getSlideScene() {
        return -1;
    }

    @Override // com.oplus.view.IJankManager
    public long getSlideScenePolicy() {
        return -1L;
    }

    @Override // com.oplus.view.IJankManager
    public long getSlideSceneBeginTime() {
        return -1L;
    }

    @Override // com.oplus.view.IJankManager
    public int getSlideSceneSkippedFrame() {
        return -1;
    }

    @Override // com.oplus.view.IJankManager
    public long getSlideSceneThreshold() {
        return -1L;
    }
}
