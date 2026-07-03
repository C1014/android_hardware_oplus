package android.app;

import android.content.Context;
import com.oplus.app.IOplusProtectConnection;
import java.util.ArrayList;
import java.util.List;

public class OplusWhiteListManager {
    public static final int TYPE_DEEPSLEEP = 6;
    public static final int TYPE_FILTER_ALL_SELF_PROTECT_PKG = 11;
    public static final int TYPE_FILTER_CLEAR = 1;
    public static final int TYPE_FILTER_PERMISSION = 2;
    public static final int TYPE_FILTER_SELF_PROTECT_PKG = 12;
    public static final int TYPE_FILTER_SELF_PROTECT_PROC = 13;
    public static final int TYPE_FLOATWINDOW = 5;
    public static final int TYPE_FLOATWINDOW_DEFAULT_GRANT_BUILDIN = 4;
    public static final int TYPE_MIRAGE_DISPLAY = 101;
    public static final int TYPE_NO_CLEAR_NOTIFICATION = 10;
    public static final int TYPE_SCREENOFF_AUDIO_IN = 9;
    public static final int TYPE_SCREENOFF_AUDIO_OUT = 7;
    public static final int TYPE_SCREENOFF_POSSIBLE_AUDIO_OUT = 8;
    public static final int TYPE_SPECIFIG_PKG_PROTECT = 3;

    private Context mContext;

    public OplusWhiteListManager(Context context) {
        this.mContext = context;
    }

    public ArrayList<String> getGlobalWhiteList() {
        return new ArrayList<>();
    }

    public ArrayList<String> getGlobalWhiteList(int i) {
        return new ArrayList<>();
    }

    public ArrayList<String> getStageProtectListFromPkg(String str, int i) {
        return new ArrayList<>();
    }

    public List<String> getStageProtectListFromPkgAsUser(String str, int i, int i2) {
        return new ArrayList<>();
    }

    public List<String> getStageProtectList(int i) {
        return new ArrayList<>();
    }

    public List<String> getStageProtectListAsUser(int i, int i2) {
        return new ArrayList<>();
    }

    public List<String> getGlobalProcessWhiteList() {
        return new ArrayList<>();
    }

    @Deprecated
    public void addStageProtectInfo(String str, long j) {
    }

    public void addStageProtectInfo(String str, String str2, long j, IOplusProtectConnection iOplusProtectConnection) {
    }

    public void addStageProtectInfo(String str, List<String> list, String str2, long j, IOplusProtectConnection iOplusProtectConnection) {
    }

    public void removeStageProtectInfo(String str) {
    }
}
