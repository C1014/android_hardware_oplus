package com.oplus.util;
/* loaded from: classes.dex */
public final class OplusTypeCastingHelper {
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T typeCasting(Class<T> cls, Object obj) {
        if (obj != null && cls != null && cls.isInstance(obj)) {
            return (T) obj;
        }
        if (cls != null && "android.content.res.OplusBaseConfiguration".equals(cls.getName())) {
            try {
                return cls.newInstance();
            } catch (Exception e) {
                return null;
            }
        }
        return null;
    }
}
