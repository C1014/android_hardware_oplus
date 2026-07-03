package com.oplus.wrapper.hardware.devicestate;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

public class DeviceStateManager {
    private final Map<DeviceStateCallback, DeviceStateCallbackProxy> mCallbackProxyCache = new ConcurrentHashMap<>(0);
    private final android.hardware.devicestate.DeviceStateManager mDeviceStateManager;

    public DeviceStateManager(Context context) {
        this.mDeviceStateManager = (android.hardware.devicestate.DeviceStateManager) context.getSystemService(android.hardware.devicestate.DeviceStateManager.class);
    }

    public void registerCallback(Executor executor, DeviceStateCallback deviceStateCallback) {
        if (deviceStateCallback == null) {
            return;
        }
        DeviceStateCallbackProxy deviceStateCallbackProxy = this.mCallbackProxyCache.get(deviceStateCallback);
        if (deviceStateCallbackProxy == null) {
            deviceStateCallbackProxy = new DeviceStateCallbackProxy(deviceStateCallback);
            this.mCallbackProxyCache.put(deviceStateCallback, deviceStateCallbackProxy);
        }
        this.mDeviceStateManager.registerCallback(executor, deviceStateCallbackProxy.getDeviceStateCallback());
    }

    public void unregisterCallback(DeviceStateCallback deviceStateCallback) {
        DeviceStateCallbackProxy deviceStateCallbackProxy;
        if (deviceStateCallback == null || (deviceStateCallbackProxy = this.mCallbackProxyCache.get(deviceStateCallback)) == null) {
            return;
        }
        this.mDeviceStateManager.unregisterCallback(deviceStateCallbackProxy.getDeviceStateCallback());
        this.mCallbackProxyCache.remove(deviceStateCallback);
    }

    public interface DeviceStateCallback {
        void onDeviceStateChanged(DeviceState deviceState);

        @Deprecated
        default void onStateChanged(int i) {}

        @Deprecated
        default void onSupportedStatesChanged(int[] iArr) {}

        @Deprecated
        default void onBaseStateChanged(int i) {}

        default void onSupportedStatesChanged(List<DeviceState> list) {}
    }

    public static class FoldStateListener implements DeviceStateCallback {
        private final android.hardware.devicestate.DeviceStateManager.FoldStateListener mFoldStateListener;

        public FoldStateListener(Context context, Consumer<Boolean> consumer) {
            this.mFoldStateListener = new android.hardware.devicestate.DeviceStateManager.FoldStateListener(context, consumer);
        }

        @Override
        public void onSupportedStatesChanged(int[] iArr) {}

        @Override
        public void onBaseStateChanged(int i) {}

        @Override
        public void onStateChanged(int i) {}

        @Override
        public void onDeviceStateChanged(DeviceState deviceState) {
            if (deviceState != null) {
                this.mFoldStateListener.onDeviceStateChanged(deviceState.getDeviceState());
            }
        }

        @Override
        public void onSupportedStatesChanged(List<DeviceState> list) {
            if (list == null) return;
            ArrayList<android.hardware.devicestate.DeviceState> arrayList = new ArrayList<>();
            for (DeviceState deviceState : list) {
                if (deviceState != null) {
                    arrayList.add(deviceState.getDeviceState());
                }
            }
            this.mFoldStateListener.onSupportedStatesChanged(arrayList);
        }

        public Boolean getFolded() {
            return this.mFoldStateListener.getFolded();
        }
    }

    private static class DeviceStateCallbackProxy {
        private final android.hardware.devicestate.DeviceStateManager.DeviceStateCallback mDeviceStateCallback;

        private DeviceStateCallbackProxy(final DeviceStateCallback deviceStateCallback) {
            this.mDeviceStateCallback = new android.hardware.devicestate.DeviceStateManager.DeviceStateCallback() {
                public void onDeviceStateChanged(android.hardware.devicestate.DeviceState deviceState) {
                    deviceStateCallback.onDeviceStateChanged(new DeviceState(deviceState));
                }
                public void onStateChanged(int state) {
                    deviceStateCallback.onStateChanged(state);
                }
                public void onSupportedStatesChanged(List<android.hardware.devicestate.DeviceState> list) {
                    ArrayList<DeviceState> arrayList = new ArrayList<>();
                    for (android.hardware.devicestate.DeviceState state : list) {
                        arrayList.add(new DeviceState(state));
                    }
                    deviceStateCallback.onSupportedStatesChanged(arrayList);
                }
            };
        }

        public android.hardware.devicestate.DeviceStateManager.DeviceStateCallback getDeviceStateCallback() {
            return this.mDeviceStateCallback;
        }
    }
}
