package com.oplus.os;

import android.content.Context;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.util.Slog;
/* loaded from: classes.dex */
public class LinearmotorVibrator {
    private static final String TAG = "LinearmotorVibrator";
    private final Context mContext;
    private final Vibrator mVibrator;
    private final VibratorManager mVibratorManager;

    public LinearmotorVibrator(Context context, ILinearmotorVibratorService iLinearmotorVibratorService) {
        this.mContext = context;
        this.mVibrator = (Vibrator) context.getSystemService("vibrator");
        this.mVibratorManager = (VibratorManager) context.getSystemService("vibrator_manager");
    }

    public void vibrate(WaveformEffect waveformEffect) {
        if (this.mVibrator == null) {
            return;
        }
        this.mVibrator.vibrate(VibrationEffect.createPredefined(1));
        Slog.d(TAG, "vibrate (stub) with WaveformEffect -> EFFECT_DOUBLE_CLICK");
    }

    public void cancelVibrate(WaveformEffect waveformEffect) {
        if (this.mVibrator != null) {
            this.mVibrator.cancel();
        }
    }

    public int getVibratorStatus() {
        return 0;
    }

    public void setVibratorStrength(int i) {
    }

    public int getSettingsTouchEffectStrength() {
        return WaveformEffect.SETTINGS_VALUE_EFFECT_STRONG;
    }

    public int getSettingsRingtoneEffectStrength() {
        return WaveformEffect.SETTINGS_VALUE_EFFECT_STRONG;
    }

    public int getSettingsNotificationEffectStrength() {
        return WaveformEffect.SETTINGS_VALUE_EFFECT_STRONG;
    }

    public int getVibratorTouchStyle() {
        return 0;
    }

    public void setVibratorTouchStyle(int i) {
    }

    public void updateVibrationAmplitude(float f) {
    }

    public VibrationEffect createWaveformEffect(int i, int i2, int i3) {
        return VibrationEffect.createPredefined(1);
    }

    public VibrationEffect createWaveformEffect(String str, int i, int i2) {
        return VibrationEffect.createPredefined(1);
    }

    public void vibrate(VibrationEffect vibrationEffect, VibrationAttributes vibrationAttributes) {
        if (this.mVibrator == null) {
            return;
        }
        this.mVibrator.vibrate(VibrationEffect.createPredefined(1));
        Slog.d(TAG, "vibrate with EFFECT_DOUBLE_CLICK");
    }

    public void vibrate(VibrationEffect vibrationEffect, String str, VibrationAttributes vibrationAttributes) {
        if (this.mVibrator == null) {
            return;
        }
        this.mVibrator.vibrate(VibrationEffect.createPredefined(1));
        Slog.d(TAG, "vibrate with EFFECT_DOUBLE_CLICK");
    }

    public void vibrate(int i, String str, VibrationEffect vibrationEffect, String str2, VibrationAttributes vibrationAttributes) {
        if (this.mVibrator == null) {
            return;
        }
        this.mVibrator.vibrate(VibrationEffect.createPredefined(1));
        Slog.d(TAG, "vibrate with EFFECT_DOUBLE_CLICK");
    }
}
