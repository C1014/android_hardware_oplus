package com.oplus.internal.evolution;

import android.os.Bundle;
import android.os.IInterface;
import com.oplus.evolution.NetworklessDevice;
import java.util.List;
/* loaded from: classes.dex */
public interface INetworklessCallback extends IInterface {
    default void onCallStateChanged(int i) {
    }

    default void onDeviceDiscoveryFinished(List<NetworklessDevice> list) {
    }

    default void onDeviceSupportChanged(boolean z) {
    }

    default void onNLSmsSupportChanged(boolean z) {
    }

    default void onNearDevicesChanges(int i, List<NetworklessDevice> list) {
    }

    default void onNetworklessInfo(Bundle bundle) {
    }

    default void onOperatingStateChanged(int i) {
    }

    default void onSwitchStateChanged(boolean z) {
    }
}
