package com.oplus.evolution;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.android.internal.telephony.IIntegerConsumer;
import com.oplus.internal.evolution.INetworklessCallback;
import com.oplus.internal.evolution.INetworklessConsumer;
import java.util.List;
/* loaded from: classes.dex */
public class NetworklessManager {
    private static NetworklessManager sInstance = null;

    public NetworklessManager(Context context) {
    }

    public static NetworklessManager getInstance(Context context) {
        if (sInstance == null) {
            sInstance = new NetworklessManager(context);
        }
        return sInstance;
    }

    public int getCallState(String str) {
        return 0;
    }

    public boolean getCommunictionForSub(String str, int i) {
        return false;
    }

    public List<NetworklessDevice> getCurrentScanDevice(String str) {
        return null;
    }

    public String getMsisdnHash(String str, int i, int i2, int i3) {
        return null;
    }

    public String getNickName(String str) {
        return null;
    }

    public int getOperatingMode(String str) {
        return 0;
    }

    public boolean isNetworklessEnable(String str) {
        return false;
    }

    public void placeNetworklessCall(String str, String str2, String str3, String str4, String str5, IIntegerConsumer iIntegerConsumer) {
    }

    public boolean registerNetworklessCallback(String str, int[] iArr, INetworklessCallback iNetworklessCallback) {
        return false;
    }

    public void sendRawMessage(String str, long j, String str2, int i, Bundle bundle, byte[] bArr, INetworklessConsumer iNetworklessConsumer) {
    }

    public void sendRawMessageUri(String str, long j, String str2, int i, Bundle bundle, Uri uri, INetworklessConsumer iNetworklessConsumer) {
    }

    public void sendTextMessage(String str, long j, String str2, int i, String str3, INetworklessConsumer iNetworklessConsumer) {
    }

    public void setAudioParameters(String str) {
    }

    public boolean setCommunictionForSub(String str, int i, boolean z) {
        return false;
    }

    public boolean setNetworklessEnable(String str, boolean z) {
        return false;
    }

    public boolean setNickName(String str, String str2) {
        return false;
    }

    public boolean setOperatingMode(String str, int i) {
        return false;
    }

    public boolean startScanDevices(String str) {
        return false;
    }

    public void stimulateBlr(String str) {
    }

    public boolean stopScanDevices(String str) {
        return false;
    }

    public boolean unregisterNetworklessCallback(String str, INetworklessCallback iNetworklessCallback) {
        return false;
    }
}
