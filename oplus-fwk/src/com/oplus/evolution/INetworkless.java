package com.oplus.evolution;

import android.net.Uri;
import android.os.Bundle;
import android.os.IInterface;
import com.android.internal.telephony.IIntegerConsumer;
import com.oplus.internal.evolution.INetworklessCallback;
import com.oplus.internal.evolution.INetworklessConsumer;
import java.util.List;
/* loaded from: classes.dex */
public interface INetworkless extends IInterface {
    default int getCallState(String str) {
        return 0;
    }

    default boolean getCommunictionForSub(String str, int i) {
        return false;
    }

    default List<NetworklessDevice> getCurrentScanDevice(String str) {
        return null;
    }

    default String getMsisdnHash(String str, int i, int i2, int i3) {
        return null;
    }

    default String getNickName(String str) {
        return null;
    }

    default int getOperatingMode(String str) {
        return 0;
    }

    default boolean isNetworklessEnable(String str) {
        return false;
    }

    default void placeNetworklessCall(String str, String str2, String str3, String str4, String str5, IIntegerConsumer iIntegerConsumer) {
    }

    default boolean registerNetworklessCallback(String str, int[] iArr, INetworklessCallback iNetworklessCallback) {
        return false;
    }

    default void sendRawMessage(String str, long j, String str2, int i, Bundle bundle, byte[] bArr, INetworklessConsumer iNetworklessConsumer) {
    }

    default void sendRawMessageUri(String str, long j, String str2, int i, Bundle bundle, Uri uri, INetworklessConsumer iNetworklessConsumer) {
    }

    default void sendTextMessage(String str, long j, String str2, int i, String str3, INetworklessConsumer iNetworklessConsumer) {
    }

    default void setAudioParameters(String str, String str2) {
    }

    default boolean setCommunictionForSub(String str, int i, boolean z) {
        return false;
    }

    default boolean setNetworklessEnable(String str, boolean z) {
        return false;
    }

    default boolean setNickName(String str, String str2) {
        return false;
    }

    default boolean setOperatingMode(String str, int i) {
        return false;
    }

    default boolean startScanDevices(String str) {
        return false;
    }

    default void stimulateBlr(String str) {
    }

    default boolean stopScanDevices(String str) {
        return false;
    }

    default boolean unregisterNetworklessCallback(String str, INetworklessCallback iNetworklessCallback) {
        return false;
    }
}
