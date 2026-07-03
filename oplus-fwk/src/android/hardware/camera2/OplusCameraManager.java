package android.hardware.camera2;

public class OplusCameraManager {
    private static OplusCameraManager sInstance = new OplusCameraManager();
    public static OplusCameraManager getInstance() {
        return sInstance;
    }
    public void setDeathRecipient(android.os.IBinder binder) {}
    public void setCallInfo() {}
}
