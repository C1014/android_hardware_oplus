package com.oplus.view;

import android.os.SystemProperties;
import android.util.MathUtils;
import com.oplus.os.WaveformEffect;
/* loaded from: classes.dex */
public class OplusSmoothRoundedManager {
    private static final int ANIM_LEVEL = 3;
    private static final float DEFAULT_G1_WEIGHT = 1.7f;
    private static final int DEFAULT_SMOOTH_TYPE = 0;
    private static final float EPSILON = 0.01f;
    public static final float FULL_RRECT_G2_WEIGHT = 1.0f;
    private static final int G2_TYPE = 1;
    private static final float LERP_AMOUNT_MIX = 0.0f;
    private static final float LERP_START = 1.33f;
    private static final float LERP_STOP = 1.0f;
    private static final int LIGHT_ANIM = 3;
    private static final float NON_WEIGHT = 2.0f;
    private static final boolean SMOOTH_ON;
    private static final float START_WEIGHT = 0.99f;
    private static final float DEFAULT_G2_WEIGHT = SystemProperties.getInt("persist.sys.oplus.default_g2_weight", (int) WaveformEffect.EFFECT_ALARM_INTERESTING) / 100.0f;
    private static final int UPGRADE_ANIM_LEVEL = SystemProperties.getInt("persist.sys.oplus.upgrade_anim_level", 3);

    static {
        SMOOTH_ON = UPGRADE_ANIM_LEVEL < 3;
    }

    private OplusSmoothRoundedManager() {
    }

    public static float getDefaultWeight() {
        return DEFAULT_G1_WEIGHT;
    }

    public static float getDefaultG2Weight() {
        return DEFAULT_G2_WEIGHT;
    }

    public static int getDefaultSmoothType() {
        return 0;
    }

    public static int getG2CornerType() {
        return 1;
    }

    public static float getNonWight() {
        return 2.0f;
    }

    public static boolean isSmoothRadiusOn() {
        return SMOOTH_ON;
    }

    public static boolean isFullSmoothOn() {
        return SMOOTH_ON;
    }

    public static float reverseNoWeightRadius(float f, float f2) {
        if (f2 >= START_WEIGHT && f2 <= 2.0f) {
            return MathUtils.lerp((float) LERP_START, 1.0f, Math.max(0.0f, Math.min((f2 - START_WEIGHT) / 1.01f, 1.0f))) * f;
        }
        return f;
    }

    public static float[] reverseNoWeightRadius(float[] fArr, float f) {
        if (fArr != null && f >= START_WEIGHT && f <= 2.0f) {
            float[] fArr2 = (float[]) fArr.clone();
            float f2 = (f - START_WEIGHT) / 1.01f;
            for (int i = 0; i < fArr.length; i++) {
                fArr2[i] = fArr[i] * MathUtils.lerp((float) LERP_START, 1.0f, Math.max(0.0f, Math.min(f2, 1.0f)));
            }
            return fArr2;
        }
        return fArr;
    }

    public static boolean isFullyRoundedToCircle(float f, float f2, float f3, float f4, float f5) {
        return f5 >= Math.min(Math.abs(f - f3), Math.abs(f2 - f4)) / 2.0f;
    }

    public static boolean isFullyRoundedToCircle(float f, float f2, float f3, float f4, float[] fArr) {
        if (fArr == null || fArr.length < 8) {
            return false;
        }
        for (int i = 0; i < 8; i += 2) {
            if (Math.abs(fArr[i] - fArr[0]) > EPSILON || Math.abs(fArr[i + 1] - fArr[1]) > EPSILON) {
                return false;
            }
        }
        return isFullyRoundedToCircle(f, f2, f3, f4, fArr[0]);
    }
}
