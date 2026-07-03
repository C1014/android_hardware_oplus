package com.oplus.ims.stub;

import android.content.Context;
import com.oplus.ims.IImsExt;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class ImsServiceControllerExt {
    private final ImsExtStub mImsExtStub = new ImsExtStub();

    /* loaded from: classes.dex */
    public static class ImsExtStub extends IImsExt.Stub {
    }

    public ImsServiceControllerExt(Context context, Executor executor) {
    }

    public IImsExt getIImsExt() {
        return this.mImsExtStub;
    }
}
