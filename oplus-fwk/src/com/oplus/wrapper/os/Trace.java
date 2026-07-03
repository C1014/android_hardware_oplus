package com.oplus.wrapper.os;
/* loaded from: classes.dex */
public class Trace {
    public static final long TRACE_TAG_GRAPHICS = getTraceTagGraphics();
    public static final long TRACE_TAG_HAL = getTraceTagHal();
    public static final long TRACE_TAG_ACTIVITY_MANAGER = getTraceTagActivityManager();
    public static final long TRACE_TAG_VIEW = getTraceTagView();

    private static long getTraceTagGraphics() {
        return 2L;
    }

    private static final long getTraceTagHal() {
        return 4L;
    }

    private static final long getTraceTagActivityManager() {
        return 64L;
    }

    private static final long getTraceTagView() {
        return 8L;
    }

    public static void traceBegin(long j, String str) {
        android.os.Trace.traceBegin(j, str);
    }

    public static void traceEnd(long j) {
        android.os.Trace.traceEnd(j);
    }

    public static void asyncTraceBegin(long j, String str, int i) {
        android.os.Trace.asyncTraceBegin(j, str, i);
    }

    public static void asyncTraceEnd(long j, String str, int i) {
        android.os.Trace.asyncTraceEnd(j, str, i);
    }

    public static void traceCounter(long j, String str, int i) {
        android.os.Trace.traceCounter(j, str, i);
    }
}
