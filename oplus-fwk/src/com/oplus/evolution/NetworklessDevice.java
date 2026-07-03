package com.oplus.evolution;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class NetworklessDevice {
    public static final int CAPABILITYR_ID_WB = 8;
    public static final int CAPABILITY_ID_BLR = 16;
    public static final int CAPABILITY_ID_BR = 1;
    public static final int CAPABILITY_ID_BT = 2;
    public static final int CAPABILITY_ID_NB = 4;
    public static final NetworklessDevice DEFAULT = new NetworklessDevice();
    protected int mAbility = 0;
    protected Map<Integer, String> mAddress = new HashMap();
    protected int mCapabilitMask = 0;
    protected String mChangeMacHash = null;
    protected String mDeviceId = null;
    protected String[] mMsisdnHash = new String[0];
    protected String mNickName = null;
    protected int mOperatingMode = 0;
    protected byte mSalt = 0;
    protected String mShortMacHash = null;

    public int getAbility() {
        return this.mAbility;
    }

    public Map<Integer, String> getAddressMap() {
        return this.mAddress;
    }

    public int getCapabilityMask() {
        return this.mCapabilitMask;
    }

    public String getChangeMacHash() {
        return this.mChangeMacHash;
    }

    public String getDeviceId() {
        return this.mDeviceId;
    }

    public String[] getMsisdnHash() {
        return this.mMsisdnHash;
    }

    public String getNickName() {
        return this.mNickName;
    }

    public int getOperatingMode() {
        return this.mOperatingMode;
    }

    public byte getSalt() {
        return this.mSalt;
    }

    public String getShortMacHash() {
        return this.mShortMacHash;
    }

    public void setAbility(int i) {
        this.mAbility = i;
    }

    public void setAddressMap(Map<Integer, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        this.mAddress = map;
    }

    public void setCapabilityMask(int i) {
        this.mCapabilitMask = i;
    }

    public void setChangeMacHash(String str) {
        this.mChangeMacHash = str;
    }

    public void setDeviceId(String str) {
        this.mDeviceId = str;
    }

    public void setMsisdnHash(String[] strArr) {
        if (strArr == null) {
            strArr = new String[0];
        }
        this.mMsisdnHash = strArr;
    }

    public void setNickName(String str) {
        this.mNickName = str;
    }

    public void setOperatingMode(int i) {
        this.mOperatingMode = i;
    }

    public void setSalt(byte b) {
        this.mSalt = b;
    }

    public void setShortMacHash(String str) {
        this.mShortMacHash = str;
    }
}
