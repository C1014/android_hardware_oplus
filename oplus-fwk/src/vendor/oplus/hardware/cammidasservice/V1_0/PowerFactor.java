package vendor.oplus.hardware.cammidasservice.V1_0;

import android.os.HidlSupport;
import android.os.HwBlob;
import android.os.HwParcel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
/* loaded from: classes.dex */
public final class PowerFactor {
    public String packageName = new String();
    public int numOfCameras = 0;
    public ArrayList<CameraInfo> cameraInfoSet = new ArrayList<>();
    public double frameRate = 0.0d;
    public double startTime = 0.0d;
    public double duration = 0.0d;
    public boolean isLaserOpen = false;
    public double[] flashTime = new double[2];
    public boolean isOISEnable = false;
    public double[] motorTime = new double[3];

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != PowerFactor.class) {
            return false;
        }
        PowerFactor powerFactor = (PowerFactor) obj;
        if (HidlSupport.deepEquals(this.packageName, powerFactor.packageName) && this.numOfCameras == powerFactor.numOfCameras && HidlSupport.deepEquals(this.cameraInfoSet, powerFactor.cameraInfoSet) && this.frameRate == powerFactor.frameRate && this.startTime == powerFactor.startTime && this.duration == powerFactor.duration && this.isLaserOpen == powerFactor.isLaserOpen && HidlSupport.deepEquals(this.flashTime, powerFactor.flashTime) && this.isOISEnable == powerFactor.isOISEnable && HidlSupport.deepEquals(this.motorTime, powerFactor.motorTime)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(HidlSupport.deepHashCode(this.packageName)), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.numOfCameras))), Integer.valueOf(HidlSupport.deepHashCode(this.cameraInfoSet)), Integer.valueOf(HidlSupport.deepHashCode(Double.valueOf(this.frameRate))), Integer.valueOf(HidlSupport.deepHashCode(Double.valueOf(this.startTime))), Integer.valueOf(HidlSupport.deepHashCode(Double.valueOf(this.duration))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.isLaserOpen))), Integer.valueOf(HidlSupport.deepHashCode(this.flashTime)), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.isOISEnable))), Integer.valueOf(HidlSupport.deepHashCode(this.motorTime)));
    }

    public final String toString() {
        return "{.packageName = " + this.packageName + ", .numOfCameras = " + this.numOfCameras + ", .cameraInfoSet = " + this.cameraInfoSet + ", .frameRate = " + this.frameRate + ", .startTime = " + this.startTime + ", .duration = " + this.duration + ", .isLaserOpen = " + this.isLaserOpen + ", .flashTime = " + Arrays.toString(this.flashTime) + ", .isOISEnable = " + this.isOISEnable + ", .motorTime = " + Arrays.toString(this.motorTime) + "}";
    }

    public final void readFromParcel(HwParcel hwParcel) {
        readEmbeddedFromParcel(hwParcel, hwParcel.readBuffer(120L), 0L);
    }

    public static final ArrayList<PowerFactor> readVectorFromParcel(HwParcel hwParcel) {
        ArrayList<PowerFactor> arrayList = new ArrayList<>();
        HwBlob readBuffer = hwParcel.readBuffer(16L);
        int int32 = readBuffer.getInt32(8L);
        HwBlob readEmbeddedBuffer = hwParcel.readEmbeddedBuffer(int32 * 120, readBuffer.handle(), 0L, true);
        arrayList.clear();
        for (int i = 0; i < int32; i++) {
            PowerFactor powerFactor = new PowerFactor();
            powerFactor.readEmbeddedFromParcel(hwParcel, readEmbeddedBuffer, i * 120);
            arrayList.add(powerFactor);
        }
        return arrayList;
    }

    public final void readEmbeddedFromParcel(HwParcel hwParcel, HwBlob hwBlob, long j) {
        long j2 = j + 0;
        String string = hwBlob.getString(j2);
        this.packageName = string;
        hwParcel.readEmbeddedBuffer(string.getBytes().length + 1, hwBlob.handle(), j2 + 0, false);
        this.numOfCameras = hwBlob.getInt32(j + 16);
        long j3 = j + 24;
        int int32 = hwBlob.getInt32(8 + j3);
        HwBlob readEmbeddedBuffer = hwParcel.readEmbeddedBuffer(int32 * 16, hwBlob.handle(), j3 + 0, true);
        this.cameraInfoSet.clear();
        for (int i = 0; i < int32; i++) {
            CameraInfo cameraInfo = new CameraInfo();
            cameraInfo.readEmbeddedFromParcel(hwParcel, readEmbeddedBuffer, i * 16);
            this.cameraInfoSet.add(cameraInfo);
        }
        this.frameRate = hwBlob.getDouble(j + 40);
        this.startTime = hwBlob.getDouble(j + 48);
        this.duration = hwBlob.getDouble(j + 56);
        this.isLaserOpen = hwBlob.getBool(j + 64);
        hwBlob.copyToDoubleArray(j + 72, this.flashTime, 2);
        this.isOISEnable = hwBlob.getBool(j + 88);
        hwBlob.copyToDoubleArray(j + 96, this.motorTime, 3);
    }

    public final void writeToParcel(HwParcel hwParcel) {
        HwBlob hwBlob = new HwBlob(120);
        writeEmbeddedToBlob(hwBlob, 0L);
        hwParcel.writeBuffer(hwBlob);
    }

    public static final void writeVectorToParcel(HwParcel hwParcel, ArrayList<PowerFactor> arrayList) {
        HwBlob hwBlob = new HwBlob(16);
        int size = arrayList.size();
        hwBlob.putInt32(8L, size);
        hwBlob.putBool(12L, false);
        HwBlob hwBlob2 = new HwBlob(size * 120);
        for (int i = 0; i < size; i++) {
            arrayList.get(i).writeEmbeddedToBlob(hwBlob2, i * 120);
        }
        hwBlob.putBlob(0L, hwBlob2);
        hwParcel.writeBuffer(hwBlob);
    }

    public final void writeEmbeddedToBlob(HwBlob hwBlob, long j) {
        hwBlob.putString(j + 0, this.packageName);
        hwBlob.putInt32(16 + j, this.numOfCameras);
        int size = this.cameraInfoSet.size();
        long j2 = 24 + j;
        hwBlob.putInt32(8 + j2, size);
        hwBlob.putBool(12 + j2, false);
        HwBlob hwBlob2 = new HwBlob(size * 16);
        for (int i = 0; i < size; i++) {
            this.cameraInfoSet.get(i).writeEmbeddedToBlob(hwBlob2, i * 16);
        }
        hwBlob.putBlob(j2 + 0, hwBlob2);
        hwBlob.putDouble(40 + j, this.frameRate);
        hwBlob.putDouble(48 + j, this.startTime);
        hwBlob.putDouble(56 + j, this.duration);
        hwBlob.putBool(64 + j, this.isLaserOpen);
        long j3 = 72 + j;
        double[] dArr = this.flashTime;
        if (dArr == null || dArr.length != 2) {
            throw new IllegalArgumentException("Array element is not of the expected length");
        }
        hwBlob.putDoubleArray(j3, dArr);
        hwBlob.putBool(88 + j, this.isOISEnable);
        long j4 = j + 96;
        double[] dArr2 = this.motorTime;
        if (dArr2 == null || dArr2.length != 3) {
            throw new IllegalArgumentException("Array element is not of the expected length");
        }
        hwBlob.putDoubleArray(j4, dArr2);
    }
}
