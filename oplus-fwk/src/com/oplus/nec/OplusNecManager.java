package com.oplus.nec;

import android.content.Context;
import android.os.Bundle;
/* loaded from: classes.dex */
public class OplusNecManager implements IOplusNecManager {
    private static OplusNecManager sInstance = null;

    public OplusNecManager(Context context) {
    }

    public static OplusNecManager getInstance(Context context) {
        if (sInstance == null) {
            sInstance = new OplusNecManager(context);
        }
        return sInstance;
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void notifyNwDiagnoseInitComplete() {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastNecEvent(int i, int i2, Bundle bundle) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastServiceStateChanged(boolean z, int i) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastDataConnect(int i, String str) {
    }

    public void broadcastOlkKeylog(int i, Bundle bundle) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastDataConnectResult(int i, String str, boolean z) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastVolteVopsOrSettingChanged(int i, int i2, boolean z) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastDataDisconnect(int i, String str) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastDataDisconnectComplete(int i, String str) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastDataCallInternetProtocolType(int i, int i2) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastNoDataIconError(int i, int i2, int i3, String str) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastNoDataFlowError(int i, int i2, String str) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastNoDataFlowRecoveryError(int i, int i2, String str) {
    }

    public void broadcastFastRecoveryEvent(int i, int i2, String str) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastSlowDataFlowError(int i, int i2, String str) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastSlowDataFlowRecovery(int i, int i2, String str) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastGameLargeDelayError(int i, int i2, String str) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastLimitState(int i, boolean z) {
    }

    public void broadcastScanQrCodeStats(int i, int i2, String str) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastPreferredNetworkMode(int i, int i2) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastDataEnabledChanged(int i, boolean z) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastLostConnectionReason(int i, int i2, int i3) {
    }

    public void broadcastAnrEventStat(int i, int i2, String str) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastHangUpDelayTimer(int i, long j, int i2) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastCdmaResetActiveTimer(int i, int i2) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastPreciseCallStateChanged(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastSrvccStateChanged(int i, int i2) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastCallError(int i, int i2, int i3, int i4, String str, boolean z, boolean z2) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastVolteCallKeylog(int i, int i2, String str) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastImsRegisterState(int i, boolean z) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastRegInfoChanged(int i, int i2, int i3, int i4, int i5) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastImsNetworkStateChanged(int i, int i2, String str, int i3, int i4) {
    }

    public void broadcastScreenShare(int i) {
    }

    public void broadcastScreenTouch(int i, int i2, int i3) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastOnlineMeeting(int i, int i2, String str) {
    }

    public void broadcastNetworkDiagnosis(int i, Bundle bundle) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastDispatchedSmsId(int i, int i2, long j, boolean z, boolean z2, String str) {
    }

    @Override // com.oplus.nec.IOplusNecManager
    public void broadcastDispatchedMoSmsId(int i, int i2, String str, int i3, int i4, int i5, String str2) {
    }
}
