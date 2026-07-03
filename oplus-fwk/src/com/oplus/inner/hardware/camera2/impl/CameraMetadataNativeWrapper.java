package com.oplus.inner.hardware.camera2.impl;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.util.Log;
import java.lang.reflect.Field;
/* loaded from: classes.dex */
public class CameraMetadataNativeWrapper {
    private static final String TAG = "CameraMetadataNativeWrapper";

    public static long getMetadataPtr(Object obj) {
        Object obj2;
        if (obj == null) {
            return 0L;
        }
        try {
            if (obj instanceof CameraCharacteristics) {
                Field declaredField = CameraCharacteristics.class.getDeclaredField("mProperties");
                declaredField.setAccessible(true);
                obj2 = declaredField.get(obj);
            } else if (obj instanceof CaptureRequest) {
                Field declaredField2 = CaptureRequest.class.getDeclaredField("mLogicalCameraSettings");
                declaredField2.setAccessible(true);
                obj2 = declaredField2.get(obj);
            } else if (obj instanceof CaptureResult) {
                Field declaredField3 = CaptureResult.class.getDeclaredField("mResults");
                declaredField3.setAccessible(true);
                obj2 = declaredField3.get(obj);
            } else {
                obj2 = obj;
            }
            if (obj2 == null) {
                Log.e(TAG, "Unwrapped metadata is null!");
                return 0L;
            }
            Field declaredField4 = obj2.getClass().getDeclaredField("mMetadataPtr");
            declaredField4.setAccessible(true);
            return declaredField4.getLong(obj2);
        } catch (Exception e) {
            Log.e(TAG, "Failed to get ptr from " + obj.getClass().getName(), e);
            return 0L;
        }
    }
}
