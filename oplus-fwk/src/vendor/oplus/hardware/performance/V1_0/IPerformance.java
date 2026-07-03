package vendor.oplus.hardware.performance.V1_0;

import android.content.pm.OplusPackageManager;
import android.internal.hidl.base.V1_0.DebugInfo;
import android.internal.hidl.base.V1_0.IBase;
import android.os.HidlSupport;
import android.os.HwBinder;
import android.os.HwBlob;
import android.os.HwParcel;
import android.os.IHwBinder;
import android.os.IHwInterface;
import android.os.NativeHandle;
import android.os.RemoteException;
import com.oplus.os.OplusBuild;
import com.oplus.os.WaveformEffect;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
/* loaded from: classes.dex */
public interface IPerformance extends IBase {
    public static final String kInterfaceName = "vendor.oplus.hardware.performance@1.0::IPerformance";

    int addAcmDirName(String str, long j) throws RemoteException;

    int addAcmNomediaDirName(String str) throws RemoteException;

    int addAcmPkgName(String str, long j) throws RemoteException;

    IHwBinder asBinder();

    void debug(NativeHandle nativeHandle, ArrayList<String> arrayList) throws RemoteException;

    int delAcmDirName(String str) throws RemoteException;

    int delAcmNomediaDirName(String str) throws RemoteException;

    int delAcmPkgName(String str) throws RemoteException;

    int disableKmallocDebug() throws RemoteException;

    int disableMultiThreadOptimize() throws RemoteException;

    int disableProcessReclaim() throws RemoteException;

    int disableTaskCpustats() throws RemoteException;

    int disableTaskPlacementDecision() throws RemoteException;

    int disableVmallocDebug() throws RemoteException;

    int enableKmallocDebug() throws RemoteException;

    int enableMultiThreadOptimize() throws RemoteException;

    int enableProcessReclaim() throws RemoteException;

    int enableTaskCpustats() throws RemoteException;

    int enableTaskPlacementDecision() throws RemoteException;

    int enableVmallocDebug() throws RemoteException;

    int existMemMonitor() throws RemoteException;

    long getAcmDirFlag(String str) throws RemoteException;

    int getAcmOpstat() throws RemoteException;

    long getAcmPkgFlag(String str) throws RemoteException;

    DebugInfo getDebugInfo() throws RemoteException;

    String getExt4FragScore(String str) throws RemoteException;

    String getExt4FreefragInfo(String str) throws RemoteException;

    String getF2fsMovedBlks() throws RemoteException;

    ProcReqHal getHIAllocWait() throws RemoteException;

    String getHICpuInfo() throws RemoteException;

    String getHICpuLoading() throws RemoteException;

    ProcReqHal getHIDState() throws RemoteException;

    ProcReqHal getHIEmcdrvIowait() throws RemoteException;

    ProcReqHal getHIFsyncWait() throws RemoteException;

    ProcReqHal getHIIonWait() throws RemoteException;

    ProcReqHal getHIIowait() throws RemoteException;

    ProcReqHal getHIIowaitHung() throws RemoteException;

    ProcReqHal getHIKswapdLoading() throws RemoteException;

    ProcReqHal getHISchedLatency() throws RemoteException;

    ProcReqHal getHIScmCall() throws RemoteException;

    ProcReqHal getHIUfsFeature() throws RemoteException;

    ArrayList<byte[]> getHashChain() throws RemoteException;

    int getKernelVersion() throws RemoteException;

    String getKmallocDebug() throws RemoteException;

    String getKmallocOrigin() throws RemoteException;

    String getKmallocUsed() throws RemoteException;

    String getMemMonitor() throws RemoteException;

    int getOswapVersion() throws RemoteException;

    String getVmallocDebug() throws RemoteException;

    String getVmallocHashCal() throws RemoteException;

    String getVmallocUsed() throws RemoteException;

    String getallocwait() throws RemoteException;

    String getdstate() throws RemoteException;

    String getfsyncwait() throws RemoteException;

    String getionwait() throws RemoteException;

    String getiowait() throws RemoteException;

    String getschedlatency() throws RemoteException;

    String hybridswap_memcg_para_read(int i, String str) throws RemoteException;

    int hybridswap_memcg_para_write(int i, String str, String str2) throws RemoteException;

    String hybridswap_zram_para_read(int i) throws RemoteException;

    int hybridswap_zram_para_write(int i, String str) throws RemoteException;

    ArrayList<String> interfaceChain() throws RemoteException;

    String interfaceDescriptor() throws RemoteException;

    boolean linkToDeath(IHwBinder.DeathRecipient deathRecipient, long j) throws RemoteException;

    void notifySyspropsChanged() throws RemoteException;

    int perProcessMemReadahead(int i, int i2, int i3) throws RemoteException;

    int perProcessMemReclaim(int i, int i2, int i3) throws RemoteException;

    void ping() throws RemoteException;

    String readCpuTaskstats() throws RemoteException;

    String readDConvert() throws RemoteException;

    String readIomonitorInfo(String str) throws RemoteException;

    String readKmallocDebugCreate() throws RemoteException;

    String readMemleakDetectThread() throws RemoteException;

    String readNandswapProc(String str) throws RemoteException;

    String readNormalizeRealTime() throws RemoteException;

    String readNormalizeRunningTime() throws RemoteException;

    String readPidsSet() throws RemoteException;

    String readRealTime() throws RemoteException;

    String readRunningTime() throws RemoteException;

    String readSchedInfoThreshold() throws RemoteException;

    String readSgeFreqInfo() throws RemoteException;

    String readSgeInfo() throws RemoteException;

    String readTargetProcess(String str) throws RemoteException;

    String readTaskCpustatsEnable() throws RemoteException;

    String readTaskSchedInfo() throws RemoteException;

    String readVaFeature() throws RemoteException;

    int searchAcmNomediaDirName(String str) throws RemoteException;

    int setAcmOpstat(int i) throws RemoteException;

    void setFgUids(String str) throws RemoteException;

    void setFrameRate(String str) throws RemoteException;

    void setHALInstrumentation() throws RemoteException;

    void setImFlag(String str, String str2) throws RemoteException;

    int setProcessReclaim(String str) throws RemoteException;

    void setSchedAssistImptTask(String str) throws RemoteException;

    void setSchedAssistScene(String str) throws RemoteException;

    void setSlideboost(String str) throws RemoteException;

    int setTpdID(String str) throws RemoteException;

    int setTpdSerialParams(String str) throws RemoteException;

    boolean unlinkToDeath(IHwBinder.DeathRecipient deathRecipient) throws RemoteException;

    int writeKmallocDebugCreate(int i) throws RemoteException;

    int writeKmallocDebugCreateWithType(String str) throws RemoteException;

    int writeMemMonitor(String str) throws RemoteException;

    int writeMemleakDetectThread(int i) throws RemoteException;

    int writeMonitorStatus(String str) throws RemoteException;

    int writeNandswapProc(String str, String str2) throws RemoteException;

    void writePidsSet(String str) throws RemoteException;

    void writeSchedInfoThreshold(String str) throws RemoteException;

    void writeTaskSchedInfo(String str) throws RemoteException;

    int writeUxState(String str, String str2, String str3) throws RemoteException;

    int writeVaFeature(int i) throws RemoteException;

    static IPerformance asInterface(IHwBinder iHwBinder) {
        if (iHwBinder == null) {
            return null;
        }
        IPerformance queryLocalInterface = (IPerformance) iHwBinder.queryLocalInterface(kInterfaceName);
        if (queryLocalInterface != null && (queryLocalInterface instanceof IPerformance)) {
            return queryLocalInterface;
        }
        Proxy proxy = new Proxy(iHwBinder);
        try {
            Iterator<String> it = proxy.interfaceChain().iterator();
            while (it.hasNext()) {
                if (it.next().equals(kInterfaceName)) {
                    return proxy;
                }
            }
        } catch (RemoteException e) {
        }
        return null;
    }

    static IPerformance castFrom(IHwInterface iHwInterface) {
        if (iHwInterface == null) {
            return null;
        }
        return asInterface(iHwInterface.asBinder());
    }

    static IPerformance getService(String str, boolean z) throws RemoteException {
        return asInterface(HwBinder.getService(kInterfaceName, str, z));
    }

    static IPerformance getService(boolean z) throws RemoteException {
        return getService("default", z);
    }

    @Deprecated
    static IPerformance getService(String str) throws RemoteException {
        return asInterface(HwBinder.getService(kInterfaceName, str));
    }

    @Deprecated
    static IPerformance getService() throws RemoteException {
        return getService("default");
    }

    /* loaded from: classes.dex */
    public static final class Proxy implements IPerformance {
        private IHwBinder mRemote;

        public Proxy(IHwBinder iHwBinder) {
            Objects.requireNonNull(iHwBinder);
            this.mRemote = iHwBinder;
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public IHwBinder asBinder() {
            return this.mRemote;
        }

        public String toString() {
            try {
                return interfaceDescriptor() + "@Proxy";
            } catch (RemoteException e) {
                return "[class or subclass of vendor.oplus.hardware.performance@1.0::IPerformance]@Proxy";
            }
        }

        public final boolean equals(Object obj) {
            return HidlSupport.interfacesEqual(this, obj);
        }

        public final int hashCode() {
            return asBinder().hashCode();
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int enableMultiThreadOptimize() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(1, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int disableMultiThreadOptimize() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(2, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int enableTaskCpustats() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(3, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int disableTaskCpustats() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(4, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int enableKmallocDebug() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(5, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int disableKmallocDebug() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(6, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int enableVmallocDebug() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(7, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int disableVmallocDebug() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(8, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int enableProcessReclaim() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(9, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int disableProcessReclaim() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(10, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String getKmallocDebug() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(11, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String getKmallocOrigin() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(12, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String getKmallocUsed() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(13, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int existMemMonitor() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(14, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int writeMemleakDetectThread(int i) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeInt32(i);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(15, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String readMemleakDetectThread() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(16, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String getschedlatency() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(17, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String getiowait() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(18, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String getfsyncwait() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(19, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String getionwait() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(20, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String getallocwait() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(21, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String getdstate() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(22, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int writeVaFeature(int i) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeInt32(i);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(23, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String readVaFeature() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(24, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int writeKmallocDebugCreate(int i) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeInt32(i);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(25, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int writeKmallocDebugCreateWithType(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(26, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String readKmallocDebugCreate() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(27, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String getVmallocDebug() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(28, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String getVmallocUsed() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(29, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String getVmallocHashCal() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(30, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String readCpuTaskstats() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(31, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String readSgeInfo() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(32, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String readIomonitorInfo(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(33, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String getHICpuLoading() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(34, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public ProcReqHal getHIEmcdrvIowait() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(35, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                ProcReqHal procReqHal = new ProcReqHal();
                procReqHal.readFromParcel(hwParcel2);
                return procReqHal;
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public ProcReqHal getHIIowaitHung() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(36, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                ProcReqHal procReqHal = new ProcReqHal();
                procReqHal.readFromParcel(hwParcel2);
                return procReqHal;
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public ProcReqHal getHISchedLatency() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(37, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                ProcReqHal procReqHal = new ProcReqHal();
                procReqHal.readFromParcel(hwParcel2);
                return procReqHal;
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public ProcReqHal getHIFsyncWait() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(38, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                ProcReqHal procReqHal = new ProcReqHal();
                procReqHal.readFromParcel(hwParcel2);
                return procReqHal;
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public ProcReqHal getHIIowait() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(39, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                ProcReqHal procReqHal = new ProcReqHal();
                procReqHal.readFromParcel(hwParcel2);
                return procReqHal;
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public ProcReqHal getHIUfsFeature() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(40, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                ProcReqHal procReqHal = new ProcReqHal();
                procReqHal.readFromParcel(hwParcel2);
                return procReqHal;
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public ProcReqHal getHIIonWait() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(41, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                ProcReqHal procReqHal = new ProcReqHal();
                procReqHal.readFromParcel(hwParcel2);
                return procReqHal;
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public ProcReqHal getHIAllocWait() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(42, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                ProcReqHal procReqHal = new ProcReqHal();
                procReqHal.readFromParcel(hwParcel2);
                return procReqHal;
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public ProcReqHal getHIDState() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(43, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                ProcReqHal procReqHal = new ProcReqHal();
                procReqHal.readFromParcel(hwParcel2);
                return procReqHal;
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public ProcReqHal getHIKswapdLoading() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(44, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                ProcReqHal procReqHal = new ProcReqHal();
                procReqHal.readFromParcel(hwParcel2);
                return procReqHal;
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public ProcReqHal getHIScmCall() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(45, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                ProcReqHal procReqHal = new ProcReqHal();
                procReqHal.readFromParcel(hwParcel2);
                return procReqHal;
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String getHICpuInfo() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(46, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String getExt4FreefragInfo(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(47, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String getExt4FragScore(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(48, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String getF2fsMovedBlks() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(49, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public void setSchedAssistScene(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(50, hwParcel, hwParcel2, 1);
                hwParcel.releaseTemporaryStorage();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public void setFrameRate(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(51, hwParcel, hwParcel2, 1);
                hwParcel.releaseTemporaryStorage();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public void setFgUids(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(52, hwParcel, hwParcel2, 1);
                hwParcel.releaseTemporaryStorage();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int setProcessReclaim(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(53, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int perProcessMemReclaim(int i, int i2, int i3) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeInt32(i);
            hwParcel.writeInt32(i2);
            hwParcel.writeInt32(i3);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(54, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int perProcessMemReadahead(int i, int i2, int i3) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeInt32(i);
            hwParcel.writeInt32(i2);
            hwParcel.writeInt32(i3);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(55, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int setTpdSerialParams(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(56, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int setTpdID(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(57, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int enableTaskPlacementDecision() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(58, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int disableTaskPlacementDecision() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(59, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int getKernelVersion() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(60, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String getMemMonitor() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(61, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int writeMemMonitor(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(62, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int writeUxState(String str, String str2, String str3) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            hwParcel.writeString(str2);
            hwParcel.writeString(str3);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(63, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int setAcmOpstat(int i) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeInt32(i);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(64, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int getAcmOpstat() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(65, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int addAcmPkgName(String str, long j) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            hwParcel.writeInt64(j);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(66, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int delAcmPkgName(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(67, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public long getAcmPkgFlag(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(68, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt64();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int addAcmDirName(String str, long j) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            hwParcel.writeInt64(j);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(69, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int delAcmDirName(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(70, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public long getAcmDirFlag(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(71, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt64();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int addAcmNomediaDirName(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(72, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int delAcmNomediaDirName(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(73, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int searchAcmNomediaDirName(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(74, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String readNandswapProc(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(75, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int writeNandswapProc(String str, String str2) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            hwParcel.writeString(str2);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(76, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public void setImFlag(String str, String str2) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            hwParcel.writeString(str2);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(77, hwParcel, hwParcel2, 1);
                hwParcel.releaseTemporaryStorage();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String readTaskCpustatsEnable() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(78, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String readSgeFreqInfo() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(79, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public void setSlideboost(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(80, hwParcel, hwParcel2, 1);
                hwParcel.releaseTemporaryStorage();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public void setSchedAssistImptTask(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(81, hwParcel, hwParcel2, 1);
                hwParcel.releaseTemporaryStorage();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public void writeTaskSchedInfo(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(82, hwParcel, hwParcel2, 1);
                hwParcel.releaseTemporaryStorage();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String readTaskSchedInfo() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(83, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String readPidsSet() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(84, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String readSchedInfoThreshold() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(85, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public void writePidsSet(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(86, hwParcel, hwParcel2, 1);
                hwParcel.releaseTemporaryStorage();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public void writeSchedInfoThreshold(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(87, hwParcel, hwParcel2, 1);
                hwParcel.releaseTemporaryStorage();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int writeMonitorStatus(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(88, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String readRealTime() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(89, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String readNormalizeRealTime() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(90, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String readRunningTime() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(91, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String readNormalizeRunningTime() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(92, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String readTargetProcess(String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(93, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int getOswapVersion() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(94, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int hybridswap_zram_para_write(int i, String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeInt32(i);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(95, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String hybridswap_zram_para_read(int i) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeInt32(i);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(96, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public int hybridswap_memcg_para_write(int i, String str, String str2) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeInt32(i);
            hwParcel.writeString(str);
            hwParcel.writeString(str2);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(97, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readInt32();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String hybridswap_memcg_para_read(int i, String str) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            hwParcel.writeInt32(i);
            hwParcel.writeString(str);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(98, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String readDConvert() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken(IPerformance.kInterfaceName);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(99, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public ArrayList<String> interfaceChain() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken("android.hidl.base@1.0::IBase");
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(256067662, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readStringVector();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public void debug(NativeHandle nativeHandle, ArrayList<String> arrayList) throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken("android.hidl.base@1.0::IBase");
            hwParcel.writeNativeHandle(nativeHandle);
            hwParcel.writeStringVector(arrayList);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(256131655, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public String interfaceDescriptor() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken("android.hidl.base@1.0::IBase");
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(256136003, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                return hwParcel2.readString();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public ArrayList<byte[]> getHashChain() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken("android.hidl.base@1.0::IBase");
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(256398152, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                ArrayList<byte[]> arrayList = new ArrayList<>();
                HwBlob readBuffer = hwParcel2.readBuffer(16L);
                int int32 = readBuffer.getInt32(8L);
                HwBlob readEmbeddedBuffer = hwParcel2.readEmbeddedBuffer(int32 * 32, readBuffer.handle(), 0L, true);
                arrayList.clear();
                for (int i = 0; i < int32; i++) {
                    byte[] bArr = new byte[32];
                    readEmbeddedBuffer.copyToInt8Array(i * 32, bArr, 32);
                    arrayList.add(bArr);
                }
                return arrayList;
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public void setHALInstrumentation() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken("android.hidl.base@1.0::IBase");
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(256462420, hwParcel, hwParcel2, 1);
                hwParcel.releaseTemporaryStorage();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public boolean linkToDeath(IHwBinder.DeathRecipient deathRecipient, long j) throws RemoteException {
            return this.mRemote.linkToDeath(deathRecipient, j);
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public void ping() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken("android.hidl.base@1.0::IBase");
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(256921159, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public DebugInfo getDebugInfo() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken("android.hidl.base@1.0::IBase");
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(257049926, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                DebugInfo debugInfo = new DebugInfo();
                debugInfo.readFromParcel(hwParcel2);
                return debugInfo;
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public void notifySyspropsChanged() throws RemoteException {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken("android.hidl.base@1.0::IBase");
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(257120595, hwParcel, hwParcel2, 1);
                hwParcel.releaseTemporaryStorage();
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public boolean unlinkToDeath(IHwBinder.DeathRecipient deathRecipient) throws RemoteException {
            return this.mRemote.unlinkToDeath(deathRecipient);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Stub extends HwBinder implements IPerformance {
        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public IHwBinder asBinder() {
            return this;
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public final ArrayList<String> interfaceChain() {
            return new ArrayList<>(Arrays.asList(IPerformance.kInterfaceName, "android.hidl.base@1.0::IBase"));
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public void debug(NativeHandle nativeHandle, ArrayList<String> arrayList) {
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public final String interfaceDescriptor() {
            return IPerformance.kInterfaceName;
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public final ArrayList<byte[]> getHashChain() {
            return new ArrayList<>(Arrays.asList(new byte[]{-30, 11, -47, 113, -71, 109, 30, 68, -84, -93, -4, Byte.MIN_VALUE, -15, -44, 109, 77, -42, 57, 1, -74, -14, 71, -122, -112, -79, 96, 57, -30, 56, 18, -86, -94}, new byte[]{-20, Byte.MAX_VALUE, -41, -98, -48, 45, -6, -123, -68, 73, -108, 38, -83, -82, 62, -66, 35, -17, 5, 36, -13, -51, 105, 87, 19, -109, 36, -72, 59, 24, -54, 76}));
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public final void setHALInstrumentation() {
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public final boolean linkToDeath(IHwBinder.DeathRecipient deathRecipient, long j) {
            return true;
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public final void ping() {
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public final DebugInfo getDebugInfo() {
            DebugInfo debugInfo = new DebugInfo();
            debugInfo.pid = HidlSupport.getPidIfSharable();
            debugInfo.ptr = 0L;
            debugInfo.arch = 0;
            return debugInfo;
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public final void notifySyspropsChanged() {
            HwBinder.enableInstrumentation();
        }

        @Override // vendor.oplus.hardware.performance.V1_0.IPerformance
        public final boolean unlinkToDeath(IHwBinder.DeathRecipient deathRecipient) {
            return true;
        }

        public IHwInterface queryLocalInterface(String str) {
            if (IPerformance.kInterfaceName.equals(str)) {
                return this;
            }
            return null;
        }

        public void registerAsService(String str) throws RemoteException {
            registerService(str);
        }

        public String toString() {
            return interfaceDescriptor() + "@Stub";
        }

        public void onTransact(int i, HwParcel hwParcel, HwParcel hwParcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int enableMultiThreadOptimize = enableMultiThreadOptimize();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(enableMultiThreadOptimize);
                    hwParcel2.send();
                    return;
                case 2:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int disableMultiThreadOptimize = disableMultiThreadOptimize();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(disableMultiThreadOptimize);
                    hwParcel2.send();
                    return;
                case 3:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int enableTaskCpustats = enableTaskCpustats();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(enableTaskCpustats);
                    hwParcel2.send();
                    return;
                case 4:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int disableTaskCpustats = disableTaskCpustats();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(disableTaskCpustats);
                    hwParcel2.send();
                    return;
                case 5:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int enableKmallocDebug = enableKmallocDebug();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(enableKmallocDebug);
                    hwParcel2.send();
                    return;
                case 6:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int disableKmallocDebug = disableKmallocDebug();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(disableKmallocDebug);
                    hwParcel2.send();
                    return;
                case 7:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int enableVmallocDebug = enableVmallocDebug();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(enableVmallocDebug);
                    hwParcel2.send();
                    return;
                case 8:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int disableVmallocDebug = disableVmallocDebug();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(disableVmallocDebug);
                    hwParcel2.send();
                    return;
                case 9:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int enableProcessReclaim = enableProcessReclaim();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(enableProcessReclaim);
                    hwParcel2.send();
                    return;
                case 10:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int disableProcessReclaim = disableProcessReclaim();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(disableProcessReclaim);
                    hwParcel2.send();
                    return;
                case 11:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String kmallocDebug = getKmallocDebug();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(kmallocDebug);
                    hwParcel2.send();
                    return;
                case 12:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String kmallocOrigin = getKmallocOrigin();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(kmallocOrigin);
                    hwParcel2.send();
                    return;
                case 13:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String kmallocUsed = getKmallocUsed();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(kmallocUsed);
                    hwParcel2.send();
                    return;
                case OplusBuild.OplusOS_6_2 /* 14 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int existMemMonitor = existMemMonitor();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(existMemMonitor);
                    hwParcel2.send();
                    return;
                case OplusBuild.OplusOS_6_7 /* 15 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int writeMemleakDetectThread = writeMemleakDetectThread(hwParcel.readInt32());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(writeMemleakDetectThread);
                    hwParcel2.send();
                    return;
                case 16:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String readMemleakDetectThread = readMemleakDetectThread();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(readMemleakDetectThread);
                    hwParcel2.send();
                    return;
                case OplusBuild.OplusOS_7_1 /* 17 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String str = getschedlatency();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(str);
                    hwParcel2.send();
                    return;
                case OplusBuild.OplusOS_7_2 /* 18 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String str2 = getiowait();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(str2);
                    hwParcel2.send();
                    return;
                case 19:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String str3 = getfsyncwait();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(str3);
                    hwParcel2.send();
                    return;
                case OplusBuild.OplusOS_11_1 /* 20 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String str4 = getionwait();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(str4);
                    hwParcel2.send();
                    return;
                case OplusBuild.OplusOS_11_2 /* 21 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String str5 = getallocwait();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(str5);
                    hwParcel2.send();
                    return;
                case OplusBuild.OplusOS_11_3 /* 22 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String str6 = getdstate();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(str6);
                    hwParcel2.send();
                    return;
                case OplusBuild.OplusOS_12_0 /* 23 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int writeVaFeature = writeVaFeature(hwParcel.readInt32());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(writeVaFeature);
                    hwParcel2.send();
                    return;
                case OplusBuild.OplusOS_12_1 /* 24 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String readVaFeature = readVaFeature();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(readVaFeature);
                    hwParcel2.send();
                    return;
                case OplusBuild.OplusOS_12_2 /* 25 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int writeKmallocDebugCreate = writeKmallocDebugCreate(hwParcel.readInt32());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(writeKmallocDebugCreate);
                    hwParcel2.send();
                    return;
                case 26:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int writeKmallocDebugCreateWithType = writeKmallocDebugCreateWithType(hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(writeKmallocDebugCreateWithType);
                    hwParcel2.send();
                    return;
                case 27:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String readKmallocDebugCreate = readKmallocDebugCreate();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(readKmallocDebugCreate);
                    hwParcel2.send();
                    return;
                case 28:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String vmallocDebug = getVmallocDebug();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(vmallocDebug);
                    hwParcel2.send();
                    return;
                case 29:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String vmallocUsed = getVmallocUsed();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(vmallocUsed);
                    hwParcel2.send();
                    return;
                case 30:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String vmallocHashCal = getVmallocHashCal();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(vmallocHashCal);
                    hwParcel2.send();
                    return;
                case 31:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String readCpuTaskstats = readCpuTaskstats();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(readCpuTaskstats);
                    hwParcel2.send();
                    return;
                case 32:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String readSgeInfo = readSgeInfo();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(readSgeInfo);
                    hwParcel2.send();
                    return;
                case 33:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String readIomonitorInfo = readIomonitorInfo(hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(readIomonitorInfo);
                    hwParcel2.send();
                    return;
                case 34:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String hICpuLoading = getHICpuLoading();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(hICpuLoading);
                    hwParcel2.send();
                    return;
                case 35:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    ProcReqHal hIEmcdrvIowait = getHIEmcdrvIowait();
                    hwParcel2.writeStatus(0);
                    hIEmcdrvIowait.writeToParcel(hwParcel2);
                    hwParcel2.send();
                    return;
                case 36:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    ProcReqHal hIIowaitHung = getHIIowaitHung();
                    hwParcel2.writeStatus(0);
                    hIIowaitHung.writeToParcel(hwParcel2);
                    hwParcel2.send();
                    return;
                case 37:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    ProcReqHal hISchedLatency = getHISchedLatency();
                    hwParcel2.writeStatus(0);
                    hISchedLatency.writeToParcel(hwParcel2);
                    hwParcel2.send();
                    return;
                case 38:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    ProcReqHal hIFsyncWait = getHIFsyncWait();
                    hwParcel2.writeStatus(0);
                    hIFsyncWait.writeToParcel(hwParcel2);
                    hwParcel2.send();
                    return;
                case 39:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    ProcReqHal hIIowait = getHIIowait();
                    hwParcel2.writeStatus(0);
                    hIIowait.writeToParcel(hwParcel2);
                    hwParcel2.send();
                    return;
                case 40:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    ProcReqHal hIUfsFeature = getHIUfsFeature();
                    hwParcel2.writeStatus(0);
                    hIUfsFeature.writeToParcel(hwParcel2);
                    hwParcel2.send();
                    return;
                case 41:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    ProcReqHal hIIonWait = getHIIonWait();
                    hwParcel2.writeStatus(0);
                    hIIonWait.writeToParcel(hwParcel2);
                    hwParcel2.send();
                    return;
                case 42:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    ProcReqHal hIAllocWait = getHIAllocWait();
                    hwParcel2.writeStatus(0);
                    hIAllocWait.writeToParcel(hwParcel2);
                    hwParcel2.send();
                    return;
                case 43:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    ProcReqHal hIDState = getHIDState();
                    hwParcel2.writeStatus(0);
                    hIDState.writeToParcel(hwParcel2);
                    hwParcel2.send();
                    return;
                case 44:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    ProcReqHal hIKswapdLoading = getHIKswapdLoading();
                    hwParcel2.writeStatus(0);
                    hIKswapdLoading.writeToParcel(hwParcel2);
                    hwParcel2.send();
                    return;
                case 45:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    ProcReqHal hIScmCall = getHIScmCall();
                    hwParcel2.writeStatus(0);
                    hIScmCall.writeToParcel(hwParcel2);
                    hwParcel2.send();
                    return;
                case 46:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String hICpuInfo = getHICpuInfo();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(hICpuInfo);
                    hwParcel2.send();
                    return;
                case 47:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String ext4FreefragInfo = getExt4FreefragInfo(hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(ext4FreefragInfo);
                    hwParcel2.send();
                    return;
                case 48:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String ext4FragScore = getExt4FragScore(hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(ext4FragScore);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_CUSTOMIZED_THREE_DIMENSION_TOUCH /* 49 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String f2fsMovedBlks = getF2fsMovedBlks();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(f2fsMovedBlks);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_CUSTOMIZED_SPREAD_OUT /* 50 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    setSchedAssistScene(hwParcel.readString());
                    return;
                case WaveformEffect.EFFECT_CUSTOMIZED_CONVERGE /* 51 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    setFrameRate(hwParcel.readString());
                    return;
                case WaveformEffect.EFFECT_CUSTOMIZED_CONFLICT /* 52 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    setFgUids(hwParcel.readString());
                    return;
                case WaveformEffect.EFFECT_CUSTOMIZED_RUSH_LEFT_TO_RIGHT /* 53 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int processReclaim = setProcessReclaim(hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(processReclaim);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_SGAME_FIRST_BLOOD /* 54 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int perProcessMemReclaim = perProcessMemReclaim(hwParcel.readInt32(), hwParcel.readInt32(), hwParcel.readInt32());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(perProcessMemReclaim);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_SGAME_DOUBLE_KILL /* 55 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int perProcessMemReadahead = perProcessMemReadahead(hwParcel.readInt32(), hwParcel.readInt32(), hwParcel.readInt32());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(perProcessMemReadahead);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_SGAME_TRIBLE_KILL /* 56 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int tpdSerialParams = setTpdSerialParams(hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(tpdSerialParams);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_SGAME_ULTRA_KILL /* 57 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int tpdID = setTpdID(hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(tpdID);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_SGAME_PANTA_KILL /* 58 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int enableTaskPlacementDecision = enableTaskPlacementDecision();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(enableTaskPlacementDecision);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_SGAME_KILLING_SPREE /* 59 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int disableTaskPlacementDecision = disableTaskPlacementDecision();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(disableTaskPlacementDecision);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_SGAME_RAMPAGE /* 60 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int kernelVersion = getKernelVersion();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(kernelVersion);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_SGAME_UNSTOPPABLE /* 61 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String memMonitor = getMemMonitor();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(memMonitor);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_SGAME_GODLIKE /* 62 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int writeMemMonitor = writeMemMonitor(hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(writeMemMonitor);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_SGAME_LEGENDARY /* 63 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int writeUxState = writeUxState(hwParcel.readString(), hwParcel.readString(), hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(writeUxState);
                    hwParcel2.send();
                    return;
                case 64:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int acmOpstat = setAcmOpstat(hwParcel.readInt32());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(acmOpstat);
                    hwParcel2.send();
                    return;
                case 65:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int acmOpstat2 = getAcmOpstat();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(acmOpstat2);
                    hwParcel2.send();
                    return;
                case 66:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int addAcmPkgName = addAcmPkgName(hwParcel.readString(), hwParcel.readInt64());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(addAcmPkgName);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_RINGTONE_NOVIBRATE /* 67 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int delAcmPkgName = delAcmPkgName(hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(delAcmPkgName);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_CUSTOMIZED_WEAK_GRANULAR /* 68 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    long acmPkgFlag = getAcmPkgFlag(hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt64(acmPkgFlag);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_CUSTOMIZED_STRONG_GRANULAR /* 69 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int addAcmDirName = addAcmDirName(hwParcel.readString(), hwParcel.readInt64());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(addAcmDirName);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_CUSTOMIZED_LONG_VIBRATE /* 70 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int delAcmDirName = delAcmDirName(hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(delAcmDirName);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_CUSTOMIZED_STRONG_POINTFOUR_SENCOND /* 71 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    long acmDirFlag = getAcmDirFlag(hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt64(acmDirFlag);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_CUSTOMIZED_STRONG_ONE_SENCOND /* 72 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int addAcmNomediaDirName = addAcmNomediaDirName(hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(addAcmNomediaDirName);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_CUSTOMIZED_ATTACH_TO_MIDDLE /* 73 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int delAcmNomediaDirName = delAcmNomediaDirName(hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(delAcmNomediaDirName);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_CUSTOMIZED_BREATHE_SPREAD_OUT /* 74 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int searchAcmNomediaDirName = searchAcmNomediaDirName(hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(searchAcmNomediaDirName);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_AFGAME_NORMAL_KILL /* 75 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String readNandswapProc = readNandswapProc(hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(readNandswapProc);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_AFGAME_DOUBLE_KILL /* 76 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int writeNandswapProc = writeNandswapProc(hwParcel.readString(), hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(writeNandswapProc);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_AFGAME_TRIPLE_KILL /* 77 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    setImFlag(hwParcel.readString(), hwParcel.readString());
                    return;
                case WaveformEffect.EFFECT_AFGAME_ULTRA_KILL /* 78 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String readTaskCpustatsEnable = readTaskCpustatsEnable();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(readTaskCpustatsEnable);
                    hwParcel2.send();
                    return;
                case WaveformEffect.EFFECT_AFGAME_PANTA_KILL /* 79 */:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String readSgeFreqInfo = readSgeFreqInfo();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(readSgeFreqInfo);
                    hwParcel2.send();
                    return;
                case 80:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    setSlideboost(hwParcel.readString());
                    return;
                case 81:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    setSchedAssistImptTask(hwParcel.readString());
                    return;
                case 82:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    writeTaskSchedInfo(hwParcel.readString());
                    return;
                case 83:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String readTaskSchedInfo = readTaskSchedInfo();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(readTaskSchedInfo);
                    hwParcel2.send();
                    return;
                case 84:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String readPidsSet = readPidsSet();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(readPidsSet);
                    hwParcel2.send();
                    return;
                case 85:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String readSchedInfoThreshold = readSchedInfoThreshold();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(readSchedInfoThreshold);
                    hwParcel2.send();
                    return;
                case 86:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    writePidsSet(hwParcel.readString());
                    return;
                case 87:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    writeSchedInfoThreshold(hwParcel.readString());
                    return;
                case 88:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int writeMonitorStatus = writeMonitorStatus(hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(writeMonitorStatus);
                    hwParcel2.send();
                    return;
                case 89:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String readRealTime = readRealTime();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(readRealTime);
                    hwParcel2.send();
                    return;
                case 90:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String readNormalizeRealTime = readNormalizeRealTime();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(readNormalizeRealTime);
                    hwParcel2.send();
                    return;
                case 91:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String readRunningTime = readRunningTime();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(readRunningTime);
                    hwParcel2.send();
                    return;
                case 92:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String readNormalizeRunningTime = readNormalizeRunningTime();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(readNormalizeRunningTime);
                    hwParcel2.send();
                    return;
                case 93:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String readTargetProcess = readTargetProcess(hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(readTargetProcess);
                    hwParcel2.send();
                    return;
                case 94:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int oswapVersion = getOswapVersion();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(oswapVersion);
                    hwParcel2.send();
                    return;
                case 95:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int hybridswap_zram_para_write = hybridswap_zram_para_write(hwParcel.readInt32(), hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(hybridswap_zram_para_write);
                    hwParcel2.send();
                    return;
                case 96:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String hybridswap_zram_para_read = hybridswap_zram_para_read(hwParcel.readInt32());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(hybridswap_zram_para_read);
                    hwParcel2.send();
                    return;
                case 97:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    int hybridswap_memcg_para_write = hybridswap_memcg_para_write(hwParcel.readInt32(), hwParcel.readString(), hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeInt32(hybridswap_memcg_para_write);
                    hwParcel2.send();
                    return;
                case 98:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String hybridswap_memcg_para_read = hybridswap_memcg_para_read(hwParcel.readInt32(), hwParcel.readString());
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(hybridswap_memcg_para_read);
                    hwParcel2.send();
                    return;
                case 99:
                    hwParcel.enforceInterface(IPerformance.kInterfaceName);
                    String readDConvert = readDConvert();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(readDConvert);
                    hwParcel2.send();
                    return;
                case 256067662:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    ArrayList<String> interfaceChain = interfaceChain();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeStringVector(interfaceChain);
                    hwParcel2.send();
                    return;
                case 256131655:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    debug(hwParcel.readNativeHandle(), hwParcel.readStringVector());
                    hwParcel2.writeStatus(0);
                    hwParcel2.send();
                    return;
                case 256136003:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    String interfaceDescriptor = interfaceDescriptor();
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString(interfaceDescriptor);
                    hwParcel2.send();
                    return;
                case 256398152:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    ArrayList<byte[]> hashChain = getHashChain();
                    hwParcel2.writeStatus(0);
                    HwBlob hwBlob = new HwBlob(16);
                    int size = hashChain.size();
                    hwBlob.putInt32(8L, size);
                    hwBlob.putBool(12L, false);
                    HwBlob hwBlob2 = new HwBlob(size * 32);
                    for (int i3 = 0; i3 < size; i3++) {
                        long j = i3 * 32;
                        byte[] bArr = hashChain.get(i3);
                        if (bArr == null || bArr.length != 32) {
                            throw new IllegalArgumentException("Array element is not of the expected length");
                        }
                        hwBlob2.putInt8Array(j, bArr);
                    }
                    hwBlob.putBlob(0L, hwBlob2);
                    hwParcel2.writeBuffer(hwBlob);
                    hwParcel2.send();
                    return;
                case 256462420:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    setHALInstrumentation();
                    return;
                case 256921159:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    ping();
                    hwParcel2.writeStatus(0);
                    hwParcel2.send();
                    return;
                case 257049926:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    DebugInfo debugInfo = getDebugInfo();
                    hwParcel2.writeStatus(0);
                    debugInfo.writeToParcel(hwParcel2);
                    hwParcel2.send();
                    return;
                case 257120595:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    notifySyspropsChanged();
                    return;
                default:
                    return;
            }
        }
    }
}
