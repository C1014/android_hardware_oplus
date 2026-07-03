package com.oplus.wrapper.os;
/* loaded from: classes.dex */
public class UserHandle {
    private final android.os.UserHandle mUserHandle;
    public static final android.os.UserHandle CURRENT = getCurrent();
    public static final android.os.UserHandle OWNER = getOwner();
    public static final int USER_CURRENT = getUserCurrent();
    public static final int USER_SYSTEM = getUserSystem();
    public static final android.os.UserHandle SYSTEM = getSystem();
    public static final int USER_ALL = getUserAll();
    public static final int USER_NULL = getUserNull();

    public UserHandle(android.os.UserHandle userHandle) {
        this.mUserHandle = userHandle;
    }

    public UserHandle(int i) {
        this.mUserHandle = new android.os.UserHandle(i);
    }

    public static android.os.UserHandle create(int i) {
        return new android.os.UserHandle(i);
    }

    private static android.os.UserHandle getCurrent() {
        return android.os.UserHandle.CURRENT;
    }

    private static android.os.UserHandle getOwner() {
        return android.os.UserHandle.OWNER;
    }

    private static int getUserCurrent() {
        return -2;
    }

    private static int getUserSystem() {
        return 0;
    }

    private static android.os.UserHandle getSystem() {
        return android.os.UserHandle.SYSTEM;
    }

    private static int getUserAll() {
        return -1;
    }

    private static int getUserNull() {
        return -10000;
    }

    public static int getIdentifier(android.os.UserHandle userHandle) {
        return userHandle.getIdentifier();
    }

    public static boolean isSystem(android.os.UserHandle userHandle) {
        return userHandle.isSystem();
    }

    public int getIdentifier() {
        return this.mUserHandle.getIdentifier();
    }

    public android.os.UserHandle getUserHandle() {
        return this.mUserHandle;
    }

    public boolean isSystem() {
        return this.mUserHandle.isSystem();
    }

    public static int getUserId(int i) {
        return android.os.UserHandle.getUserId(i);
    }

    public static int myUserId() {
        return android.os.UserHandle.myUserId();
    }

    public static int getAppId(int i) {
        return android.os.UserHandle.getAppId(i);
    }

    public static int getUid(int i, int i2) {
        return android.os.UserHandle.getUid(i, i2);
    }

    public static android.os.UserHandle of(int i) {
        return android.os.UserHandle.of(i);
    }

    public static boolean isApp(int i) {
        return android.os.UserHandle.isApp(i);
    }

    public static int getCallingUserId() {
        return android.os.UserHandle.getCallingUserId();
    }
}
