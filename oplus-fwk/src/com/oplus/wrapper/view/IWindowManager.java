package com.oplus.wrapper.view;

import android.graphics.Point;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.view.IRotationWatcher;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public interface IWindowManager {
    int getBaseDisplayDensity(int i) throws RemoteException;
    void getBaseDisplaySize(int i, Point point) throws RemoteException;
    int getDockedStackSide() throws RemoteException;
    int getInitialDisplayDensity(int i) throws RemoteException;
    boolean hasNavigationBar(int i) throws RemoteException;
    void removeRotationWatcher(android.view.IRotationWatcher iRotationWatcher) throws RemoteException;
    void setForcedDisplayDensityForUser(int i, int i2, int i3) throws RemoteException;
    int watchRotation(android.view.IRotationWatcher iRotationWatcher, int i) throws RemoteException;

    public static abstract class Stub implements IInterface, android.view.IWindowManager {
        private final android.view.IWindowManager mIWindowManager;

        public Stub(android.view.IWindowManager iWindowManager) {
            this.mIWindowManager = iWindowManager;
        }

        public static IWindowManager asInterface(IBinder iBinder) {
            return new Proxy(android.view.IWindowManager.Stub.asInterface(iBinder));
        }

        @Override
        public IBinder asBinder() {
            return this.mIWindowManager.asBinder();
        }

        public static class Proxy implements IWindowManager {
            private static Map<android.view.IRotationWatcher, android.view.IRotationWatcher> sRotationWatcherMap = new ConcurrentHashMap<>();
            private final android.view.IWindowManager mIWindowManager;

            Proxy(android.view.IWindowManager iWindowManager) {
                this.mIWindowManager = iWindowManager;
            }

            @Override
            public int getDockedStackSide() throws RemoteException {
                return 0; // mIWindowManager.getDockedStackSide() is removed in Android 14+
            }

            @Override
            public int getInitialDisplayDensity(int i) throws RemoteException {
                return this.mIWindowManager.getInitialDisplayDensity(i);
            }

            @Override
            public boolean hasNavigationBar(int i) throws RemoteException {
                return this.mIWindowManager.hasNavigationBar(i);
            }

            @Override
            public int watchRotation(android.view.IRotationWatcher iRotationWatcher, int i) throws RemoteException {
                // watchRotation is completely different in Android 14+ (requires IRotationWatcher, int) but aosp 14 watchRotation is watchRotation(IRotationWatcher watcher, int displayId)
                return this.mIWindowManager.watchRotation(sRotationWatcherMap.computeIfAbsent(iRotationWatcher, new Function<android.view.IRotationWatcher, android.view.IRotationWatcher>() {
                    @Override
                    public android.view.IRotationWatcher apply(android.view.IRotationWatcher obj) {
                        return Proxy.this.lambda$watchRotation$0(obj);
                    }
                }), i);
            }

            public android.view.IRotationWatcher lambda$watchRotation$0(final android.view.IRotationWatcher iRotationWatcher) {
                return new IRotationWatcher.Stub() {
                    public void onRotationChanged(int i) throws RemoteException {
                        iRotationWatcher.onRotationChanged(i);
                    }
                };
            }

            @Override
            public void removeRotationWatcher(android.view.IRotationWatcher iRotationWatcher) throws RemoteException {
                android.view.IRotationWatcher iRotationWatcher2 = sRotationWatcherMap.get(iRotationWatcher);
                if (iRotationWatcher2 == null) {
                    return;
                }
                sRotationWatcherMap.remove(iRotationWatcher);
                this.mIWindowManager.removeRotationWatcher(iRotationWatcher2);
            }

            @Override
            public void setForcedDisplayDensityForUser(int i, int i2, int i3) throws RemoteException {
                this.mIWindowManager.setForcedDisplayDensityForUser(i, i2, i3);
            }

            @Override
            public int getBaseDisplayDensity(int i) throws RemoteException {
                return this.mIWindowManager.getBaseDisplayDensity(i);
            }

            @Override
            public void getBaseDisplaySize(int i, Point point) throws RemoteException {
                this.mIWindowManager.getBaseDisplaySize(i, point);
            }
        }
    }
}
