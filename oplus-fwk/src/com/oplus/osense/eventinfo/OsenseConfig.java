package com.oplus.osense.eventinfo;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
/* loaded from: classes.dex */
public class OsenseConfig implements Parcelable {
    public static final Parcelable.Creator<OsenseConfig> CREATOR = new Parcelable.Creator<OsenseConfig>() { // from class: com.oplus.osense.eventinfo.OsenseConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OsenseConfig createFromParcel(Parcel parcel) {
            return new OsenseConfig(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OsenseConfig[] newArray(int i) {
            return new OsenseConfig[i];
        }
    };
    private int mEventType;
    private Bundle mExtra;

    public OsenseConfig(int i, Bundle bundle) {
        this.mEventType = i;
        this.mExtra = bundle;
    }

    protected OsenseConfig(Parcel parcel) {
        this.mEventType = parcel.readInt();
        this.mExtra = parcel.readBundle(getClass().getClassLoader());
    }

    public int getEventType() {
        return this.mEventType;
    }

    public Bundle getExtra() {
        return this.mExtra;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && this.mEventType == ((OsenseConfig) obj).mEventType) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.mEventType)});
    }

    public String toString() {
        return "OsenseConfig{mEventType=" + this.mEventType + ", mExtra=" + (this.mExtra == null ? "null" : this.mExtra) + '}';
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mEventType);
        parcel.writeBundle(this.mExtra);
    }
}
