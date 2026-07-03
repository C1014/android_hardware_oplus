package com.oplus.settings;

import android.app.ActivityThread;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.SystemProperties;
import android.util.Log;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
/* loaded from: classes.dex */
public class OplusBaseSettings {
    private static final String BASE_URI = "content://OplusSettings";
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final String TAG = "OplusBaseSettings";

    public static InputStream readConfigAsUser(Context context, String str, int i, int i2) throws IOException {
        if (isSystemProcess()) {
            String filePath = OplusSettingsConfig.getFilePath(i2, i, str);
            if (DEBUG) {
                Log.d(TAG, "readConfigAsUser systemUser path=" + filePath + " type=" + i2 + " userId=" + i + " customPath=" + str);
            }
            return new FileInputStream(filePath);
        }
        return context.getContentResolver().openInputStream(OplusSettingsConfig.getUri(BASE_URI, str, i, i2));
    }

    public static OutputStream writeConfigAsUser(Context context, String str, int i, int i2) throws IOException {
        Uri uri = OplusSettingsConfig.getUri(BASE_URI, str, i, i2);
        if (DEBUG) {
            Log.d(TAG, "writeConfigAsUser customPath=" + str + " userId=" + i + " type=" + i2 + " uri=" + uri.toString());
        }
        if (isSystemProcess()) {
            String filePath = OplusSettingsConfig.getFilePath(i2, i, str);
            File file = new File(filePath);
            if (file.getParentFile() != null) {
                file.getParentFile().mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            return new OplusFileOutputStream(filePath, context.getContentResolver(), uri);
        }
        AssetFileDescriptor openAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "w", null);
        if (openAssetFileDescriptor == null) {
            return null;
        }
        try {
            if (openAssetFileDescriptor.getDeclaredLength() < 0) {
                return new ParcelFileAutoCloseOutputStream(openAssetFileDescriptor.getParcelFileDescriptor(), context.getContentResolver(), uri);
            }
            return new AssertFileAutoCloseOutputStream(openAssetFileDescriptor, context.getContentResolver(), uri);
        } catch (IOException e) {
            throw new FileNotFoundException("Unable to create stream");
        }
    }

    public static String readConfigStringAsUser(Context context, String str, int i, int i2) throws IOException { return null; }

    public static int writeConfigStringAsUser(Context context, String str, int i, int i2, String str2) throws IOException { return 0; }

    public static void registerChangeListenerAsUser(Context context, String str, int i, int i2, OplusSettingsChangeListener oplusSettingsChangeListener) {
        context.getContentResolver().registerContentObserver(OplusSettingsConfig.getUri(BASE_URI, str, i, i2), true, oplusSettingsChangeListener);
    }

    public static void registerChangeListenerForAll(Context context, String str, int i, OplusSettingsChangeListener oplusSettingsChangeListener) {
        context.getContentResolver().registerContentObserver(OplusSettingsConfig.getUri(BASE_URI, str, -2, i), true, oplusSettingsChangeListener, -1);
    }

    public static boolean isSystemProcess() {
        return ActivityThread.isSystem();
    }

    /* loaded from: classes.dex */
    public static class OplusFileOutputStream extends FileOutputStream {
        private int callCount;
        private final ContentResolver contentResolver;
        private final Uri uri;

        public OplusFileOutputStream(String str, ContentResolver contentResolver, Uri uri) throws FileNotFoundException {
            super(str);
            this.callCount = 1;
            this.contentResolver = contentResolver;
            this.uri = uri;
        }

        @Override // java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            int i;
            super.close();
            ContentResolver contentResolver = this.contentResolver;
            if (contentResolver != null && (i = this.callCount) >= 1) {
                this.callCount = i - 1;
                contentResolver.update(this.uri, new ContentValues(), null, null);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class ParcelFileAutoCloseOutputStream extends ParcelFileDescriptor.AutoCloseOutputStream {
        private int callCount;
        private final ContentResolver contentResolver;
        private final Uri uri;

        ParcelFileAutoCloseOutputStream(ParcelFileDescriptor parcelFileDescriptor, ContentResolver contentResolver, Uri uri) {
            super(parcelFileDescriptor);
            this.callCount = 1;
            this.contentResolver = contentResolver;
            this.uri = uri;
        }

        @Override // android.os.ParcelFileDescriptor.AutoCloseOutputStream, java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            int i;
            super.close();
            ContentResolver contentResolver = this.contentResolver;
            if (contentResolver != null && (i = this.callCount) >= 1) {
                this.callCount = i - 1;
                contentResolver.update(this.uri, new ContentValues(), null, null);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class AssertFileAutoCloseOutputStream extends AssetFileDescriptor.AutoCloseOutputStream {
        private int callCount;
        private final ContentResolver contentResolver;
        private final Uri uri;

        AssertFileAutoCloseOutputStream(AssetFileDescriptor assetFileDescriptor, ContentResolver contentResolver, Uri uri) throws IOException {
            super(assetFileDescriptor);
            this.callCount = 1;
            this.contentResolver = contentResolver;
            this.uri = uri;
        }

        @Override // android.os.ParcelFileDescriptor.AutoCloseOutputStream, java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            int i;
            super.close();
            ContentResolver contentResolver = this.contentResolver;
            if (contentResolver != null && (i = this.callCount) >= 1) {
                this.callCount = i - 1;
                contentResolver.update(this.uri, new ContentValues(), null, null);
            }
        }
    }
}
