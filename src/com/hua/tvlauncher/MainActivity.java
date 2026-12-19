// 
// Decompiled by Procyon v0.6.0
// 

package com.hua.tvlauncher;

import android.content.IntentFilter;
import android.os.Bundle;
import java.util.Calendar;
import java.text.SimpleDateFormat;
import java.util.Date;
import android.media.MediaPlayer.OnErrorListener;
import android.media.MediaPlayer;
import android.media.MediaPlayer.OnPreparedListener;
import java.util.Arrays;
import java.io.OutputStream;
import android.graphics.Bitmap.CompressFormat;
import java.io.FileOutputStream;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.LinkedHashSet;
import java.io.FileInputStream;
import android.view.KeyEvent;
import java.security.MessageDigest;
import android.graphics.Path;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Style;
import android.graphics.drawable.GradientDrawable.Orientation;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.RectF;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.BitmapShader;
import android.graphics.ColorFilter;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Canvas;
import android.graphics.Bitmap.Config;
import java.util.Locale;
import android.media.MediaMetadataRetriever;
import android.media.MediaExtractor;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.media.Image;
import android.media.ImageReader;
import android.graphics.ImageFormat;
import java.nio.ByteBuffer;
import java.io.InputStream;
import android.graphics.Rect;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory.Options;
import android.widget.Toast;
import android.view.View.OnScrollChangeListener;
import android.widget.ImageView.ScaleType;
import java.util.Iterator;
import android.content.SharedPreferences;
import java.util.Collections;
import java.util.Collection;
import android.view.View.OnClickListener;
import android.text.TextUtils;
import android.text.TextUtils.TruncateAt;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.content.res.ColorStateList;
import android.content.ComponentName;
import android.net.Uri;
import android.content.Intent;
import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.animation.TimeInterpolator;
import android.view.animation.AccelerateDecelerateInterpolator;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import android.widget.VideoView;
import android.content.BroadcastReceiver;
import android.widget.ImageView;
import android.graphics.Bitmap;
import java.util.Map;
import java.util.Set;
import android.os.Handler;
import android.view.View.OnFocusChangeListener;
import android.widget.HorizontalScrollView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.LinearLayout;
import java.util.List;
import java.io.File;
import java.util.Comparator;
import android.app.Activity;

public class MainActivity extends Activity
{
    private static final String ACT_ATV = "com.xiaomi.mitv.tvplayer.PLAY";
    private static final String ACT_DTMB = "com.xiaomi.mitv.tvplayer.DTMB_PLAY";
    private static final String ACT_EXTSRC = "com.xiaomi.mitv.tvplayer.EXTSRC_PLAY";
    private static final String APP_HINT_NORMAL = "\u4e0a\u4e0b\u952e\u9009\u62e9\uff0cOK \u663e\u793a/\u9690\u85cf\uff0c\u957f\u6309 OK \u6392\u5e8f\uff0c\u5de6\u53f3\u952e\u56de\u6807\u7b7e\u680f";
    private static final String APP_HINT_SORT = "\u6392\u5e8f\u6a21\u5f0f\uff1a\u4e0a\u4e0b\u952e\u79fb\u52a8\uff0cOK \u4fdd\u5b58\uff0c\u8fd4\u56de\u53d6\u6d88";
    private static final String CLS_ATV = "com.xiaomi.mitv.tvplayer.AtvActivity";
    private static final String CLS_DTMB = "com.xiaomi.mitv.tvplayer.dtmb.DTMBActivity";
    private static final String CLS_EXTSRC = "com.xiaomi.mitv.tvplayer.ExternalSourceActivity";
    private static final int DOCK_ICON_DEFAULT = 64;
    private static final int DOCK_ICON_MAX = 1024;
    private static final int DOCK_ICON_MIN = 32;
    private static final Comparator<File> FILE_NAME_ORDER;
    private static final String PKG_TVPLAYER = "com.xiaomi.mitv.tvplayer";
    private static final int SRC_ITEM_H = 26;
    private static final int SRC_W = 84;
    private static final String WP_DIR = "/sdcard/wallpager";
    private static final String WP_MOVIE_DIR = "/sdcard/wallpager/movie";
    private static final String WP_STATIC_DIR = "/sdcard/wallpager/static";
    private final SourceItem[] SOURCES;
    private final List<AppEntry> allApps;
    private LinearLayout allAppsGrid;
    private TextView allAppsHint;
    private FrameLayout allAppsOverlay;
    private ScrollView allAppsScroll;
    private final List<Runnable> appActions;
    private final List<View> appCards;
    private int appCfgIndex;
    private int appCfgKeepScrollY = -1;
    private ViewTreeObserver.OnGlobalLayoutListener appCfgScrollListener;
    private LinearLayout appCfgList;
    private ScrollView appCfgScroll;
    private TextView appHint;
    private final List<AppEntry> appOrderBackup;
    private LinearLayout appPage;
    private LinearLayout appRow;
    private HorizontalScrollView appScroll;
    private boolean appSortMode;
    private int appSortStartIndex;
    private final Runnable clockTick;
    private TextView clockView;
    private TextView dateView;
    private LinearLayout dockLabelRow;
    private View dockLabelSwitch;
    private DockLayer dockLayer;
    private LinearLayout dockSizeRow;
    private TextView dockSizeText;
    private float dp;
    private View drawerCell;
    private final View.OnFocusChangeListener drawerCellFocus;
    private final List<DrawerItem> drawerItems;
    private final Runnable drawerLongPress;
    private boolean drawerLongPressFired;
    private DrawerItem drawerUninstallItem;
    // 「所有应用」网格的列数，用于方向键在网格内做精确的行列跳转
    private int drawerColumns;
    private final Handler handler;
    private final Set<String> hiddenApps;
    private LinearLayout iconPage;
    private int iconSettingRow;
    private boolean ignoreNextOkUp;
    // 密码锁屏
    private FrameLayout lockOverlay;
    private TextView lockTitleView;
    private TextView lockDotsView;
    private TextView lockHintView;
    private final List<View> lockKeyViews;
    private final List<TextView> lockKeyLabels;
    private int lockKeyIndex;
    private final StringBuilder lockInput;
    private int lockMode;               // 0=解锁 1=设置主密码 2=设置应急码 3=确认主密码 4=确认应急码
    private String lockFirstInput;
    private boolean lockFirstShown;     // 本次进程是否已经弹过开机锁屏
    private int lockSettingRow;         // 锁屏设置标签内的焦点行
    private LinearLayout lockPage;
    private final List<View> lockSettingRows;
    private final View.OnFocusChangeListener itemFocus;
    private final List<WpItem> movieItems;
    private final Map<String, Bitmap> movieThumbCache;
    private int movieThumbGen;
    private final List<ImageView> movieThumbViews;
    private final Runnable okLongPress;
    private boolean okLongPressFired;
    private boolean okUpConsumed;
    private final BroadcastReceiver packageReceiver;
    private int settingsTab;
    private int settingsZone;
    private LinearLayout sourceColumn;
    private final List<View> sourceViews;
    private final List<WpItem> staticItems;
    private String staticSource;
    private final List<TextView> tabViews;
    private String videoPreparedSource;
    private String videoPreparingSource;
    private String videoSource;
    private VideoView videoWallpaper;
    private ImageView wallpaperView;
    private ImageView videoCoverView;
    private FrameLayout wpCacheBtn;
    private boolean wpCacheFocus;
    private boolean wpFolderMode;
    private TextView wpHint;
    private int wpItemH;
    private int wpItemW;
    private FrameLayout wpOverlay;
    private LinearLayout wpPage;
    private LinearLayout wpRow;
    private HorizontalScrollView wpScroll;
    private int wpSel;
    private int wpThumbGen;
    
    static {
        FILE_NAME_ORDER = new Comparator<File>() {
            @Override
            public int compare(final File file, final File file2) {
                return file.getName().compareToIgnoreCase(file2.getName());
            }
        };
    }
    
    public MainActivity() {
        this.SOURCES = new SourceItem[] { new SourceItem("HDMI1", "com.xiaomi.mitv.tvplayer.EXTSRC_PLAY", "com.xiaomi.mitv.tvplayer.ExternalSourceActivity", 23, "hdmi"), new SourceItem("HDMI2", "com.xiaomi.mitv.tvplayer.EXTSRC_PLAY", "com.xiaomi.mitv.tvplayer.ExternalSourceActivity", 24, "hdmi"), new SourceItem("HDMI3", "com.xiaomi.mitv.tvplayer.EXTSRC_PLAY", "com.xiaomi.mitv.tvplayer.ExternalSourceActivity", 25, "hdmi"), new SourceItem("TV", "com.xiaomi.mitv.tvplayer.PLAY", "com.xiaomi.mitv.tvplayer.AtvActivity", -1, "tv"), new SourceItem("DTMB", "com.xiaomi.mitv.tvplayer.DTMB_PLAY", "com.xiaomi.mitv.tvplayer.dtmb.DTMBActivity", -1, "dtmb") };
        this.videoPreparedSource = null;
        this.videoPreparingSource = null;
        this.wpFolderMode = false;
        this.movieThumbGen = 0;
        this.movieThumbCache = new HashMap<String, Bitmap>();
        this.movieThumbViews = new ArrayList<ImageView>();
        this.wpCacheFocus = false;
        this.drawerItems = new ArrayList<DrawerItem>();
        this.drawerLongPressFired = false;
        this.appCfgIndex = 0;
        this.settingsTab = 0;
        this.settingsZone = 0;
        this.tabViews = new ArrayList<TextView>();
        this.appSortMode = false;
        this.appSortStartIndex = 0;
        this.okLongPressFired = false;
        this.okUpConsumed = false;
        this.appOrderBackup = new ArrayList<AppEntry>();
        this.lockKeyViews = new ArrayList<View>();
        this.lockKeyLabels = new ArrayList<TextView>();
        this.lockInput = new StringBuilder();
        this.lockSettingRows = new ArrayList<View>();
        this.lockKeyIndex = 0;
        this.lockMode = 0;
        this.lockFirstInput = null;
        this.lockFirstShown = false;
        this.lockSettingRow = 0;
        this.iconSettingRow = 0;
        this.allApps = new ArrayList<AppEntry>();
        this.hiddenApps = new HashSet<String>();
        this.handler = new Handler();
        this.sourceViews = new ArrayList<View>();
        this.appCards = new ArrayList<View>();
        this.appActions = new ArrayList<Runnable>();
        this.staticItems = new ArrayList<WpItem>();
        this.movieItems = new ArrayList<WpItem>();
        this.staticSource = "";
        this.videoSource = "";
        this.wpSel = 0;
        this.wpThumbGen = 0;
        this.ignoreNextOkUp = false;
        this.clockTick = new Runnable() {
            
            @Override
            public void run() {
                updateClock();
                handler.postDelayed((Runnable)this, 1000L);
            }
        };
        this.okLongPress = new Runnable() {
            
            @Override
            public void run() {
                okLongPressFired = true;
                enterAppSortMode();
            }
        };
        this.drawerCellFocus = (View.OnFocusChangeListener)new View.OnFocusChangeListener() {
            
            public void onFocusChange(final View view, final boolean b) {
                if (b) {
                    drawerCell = view;
                }
                else if (drawerCell == view) {
                    drawerCell = null;
                }
                // 选中态卡片为蓝底，标题文字切换为白色；失焦恢复深色
                final Object tag = view.getTag();
                if (tag instanceof TextView) {
                    ((TextView)tag).setTextColor(b ? 0xFFFFFFFF : 0xFF2B3138);
                }
                view.animate().cancel();
                final ViewPropertyAnimator animate = view.animate();
                final float n = 1.05f;
                float n2;
                if (b) {
                    n2 = 1.05f;
                }
                else {
                    n2 = 1.0f;
                }
                final ViewPropertyAnimator scaleX = animate.scaleX(n2);
                float n3;
                if (b) {
                    n3 = n;
                }
                else {
                    n3 = 1.0f;
                }
                scaleX.scaleY(n3).setDuration(150L).setInterpolator((TimeInterpolator)new AccelerateDecelerateInterpolator()).start();
            }
        };
        this.drawerLongPress = new Runnable() {
            
            @Override
            public void run() {
                drawerLongPressFired = true;
                showDrawerUninstall();
            }
        };
        this.packageReceiver = new BroadcastReceiver() {
            
            public void onReceive(final Context context, final Intent intent) {
                final String action = intent.getAction();
                // 覆盖安装会先发一个 REPLACING 的 REMOVED，跳过它，等随后的 ADDED 统一重扫
                if ("android.intent.action.PACKAGE_REMOVED".equals(action)
                        && intent.getBooleanExtra("android.intent.extra.REPLACING", false)) {
                    return;
                }
                if (!"android.intent.action.PACKAGE_ADDED".equals(action)
                        && !"android.intent.action.PACKAGE_REMOVED".equals(action)
                        && !"android.intent.action.PACKAGE_CHANGED".equals(action)) {
                    return;
                }
                // 安装 / 卸载 / 应用变更后全量重扫：同步刷新桌面应用行与设置页应用列表
                android.util.Log.d("QingLauncher", "pkg broadcast " + action + " -> reload apps");
                loadAppsAsync();
            }
        };
        this.itemFocus = (View.OnFocusChangeListener)new View.OnFocusChangeListener() {
            
            public void onFocusChange(final View shadowTarget, final boolean b) {
                if (!appCards.contains(shadowTarget)) {
                    return;
                }
                if (b) {
                    if (dockLayer != null) {
                        dockLayer.setShadowTarget(shadowTarget);
                    }
                    scrollCardIntoView(shadowTarget);
                }
                else if (dockLayer != null && dockLayer.getShadowTarget() == shadowTarget) {
                    dockLayer.setShadowTarget(null);
                }
            }
        };
    }
    
    private void addCard(final String text, final Drawable imageDrawable, final Runnable runnable, int p4) {
        final int dockIconDp = this.dockIconDp();
        final LinearLayout linearLayout = new LinearLayout((Context)this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setPadding(this.p(4), this.p(4), this.p(4), this.p(4));
        linearLayout.setFocusable(true);
        linearLayout.setId(p4);
        linearLayout.setBackground(this.makeDockCardBg());
        final ImageView imageView = new ImageView((Context)this);
        imageView.setImageDrawable(imageDrawable);
        linearLayout.addView((View)imageView, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(this.p(dockIconDp), this.p(dockIconDp)));
        final boolean dockLabelsEnabled = this.dockLabelsEnabled();
        final TextView tv = this.tv(Math.max(9.0f, dockIconDp * 15.0f / 72.0f), -419430401, false);
        tv.setText((CharSequence)text);
        tv.setGravity(17);
        tv.setSingleLine(true);
        tv.setEllipsize(TextUtils.TruncateAt.END);
        final LinearLayout.LayoutParams linearLayout_LayoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout_LayoutParams.topMargin = this.p(4);
        if (!dockLabelsEnabled) {
            tv.setVisibility(8);
        }
        linearLayout.addView((View)tv, (ViewGroup.LayoutParams)linearLayout_LayoutParams);
        if (dockLabelsEnabled) {
            p4 = dockIconDp + 44;
        }
        else {
            p4 = dockIconDp + 12;
        }
        p4 = this.p(p4);
        final LinearLayout.LayoutParams linearLayout_LayoutParams2 = new LinearLayout.LayoutParams(this.p(dockIconDp + 28), p4);
        linearLayout_LayoutParams2.rightMargin = this.p(6);
        this.appRow.addView((View)linearLayout, (ViewGroup.LayoutParams)linearLayout_LayoutParams2);
        linearLayout.setOnFocusChangeListener(this.itemFocus);
        linearLayout.setOnClickListener((View.OnClickListener)new View.OnClickListener() {
            
            public void onClick(final View view) {
                final int index = appCards.indexOf(view);
                if (index >= 0) {
                    ((Runnable)appActions.get(index)).run();
                }
            }
        });
        this.appCards.add((View)linearLayout);
        this.appActions.add(runnable);
    }
    
    private void adjustDockIcon(int max) {
        max = Math.max(32, Math.min(1024, this.dockIconDp() + max));
        this.setDockIconDp(max);
        this.dockSizeText.setText((CharSequence)("\u2039 " + max + " \u203a"));
        if (!this.allApps.isEmpty()) {
            this.buildAppRow(this.visibleApps());
        }
    }
    
    private String appKey(final AppEntry appEntry) {
        return appEntry.component.flattenToString();
    }
    
    private void applyAppConfig(final List<AppEntry> list) {
        final int n = 0;
        final SharedPreferences sharedPreferences = this.getSharedPreferences("launcher", 0);
        final String string = sharedPreferences.getString("app_order", "");
        final String string2 = sharedPreferences.getString("app_hidden", "");
        final HashMap hashMap = new HashMap();
        for (final AppEntry appEntry : list) {
            hashMap.put(this.appKey(appEntry), appEntry);
        }
        this.allApps.clear();
        if (string.length() > 0) {
            final String[] split = string.split("\n");
            for (int length = split.length, i = 0; i < length; ++i) {
                final AppEntry appEntry2 = (AppEntry)hashMap.remove(split[i]);
                if (appEntry2 != null) {
                    this.allApps.add(appEntry2);
                }
            }
        }
        final ArrayList list2 = new ArrayList<AppEntry>(hashMap.values());
        Collections.sort(list2, new Comparator<AppEntry>() {
            
            @Override
            public int compare(final AppEntry appEntry, final AppEntry appEntry2) {
                return appEntry.label.compareToIgnoreCase(appEntry2.label);
            }
        });
        this.allApps.addAll((Collection<? extends AppEntry>)list2);
        this.hiddenApps.clear();
        if (string2.length() > 0) {
            final String[] split2 = string2.split("\n");
            for (int length2 = split2.length, j = n; j < length2; ++j) {
                final String s = split2[j];
                if (s.length() > 0) {
                    this.hiddenApps.add(s);
                }
            }
        }
    }
    
    private void applySavedWallpaper() {
        final SharedPreferences sharedPreferences = this.getSharedPreferences("launcher", 0);
        WpItem static1;
        final WpItem wpItem = static1 = this.findStatic(sharedPreferences.getString("wallpaper_source", ""));
        if (wpItem == null) {
            static1 = wpItem;
            if (!this.staticItems.isEmpty()) {
                final int int1 = sharedPreferences.getInt("wallpaper", 0);
                int n;
                if (int1 < 0 || (n = int1) >= this.staticItems.size()) {
                    n = 0;
                }
                static1 = this.staticItems.get(n);
            }
        }
        if (static1 != null) {
            this.applyStaticWallpaper(static1);
        }
        final String s2 = sharedPreferences.getString("video_source", "");
        // 直接按保存的绝对路径恢复，不依赖 movieItems 是否已扫描完成（开机时 /sdcard 可能晚于应用就绪）
        if (s2 != null && s2.length() > 0) {
            final File movieFile = new File(s2);
            if (movieFile.exists()) {
                this.videoSource = s2;
                this.startVideoWallpaper(movieFile);
            }
        }
    }
    
    private void applyStaticWallpaper(final WpItem wpItem) {
        final Bitmap decodeStatic = this.decodeStatic(wpItem, 1920, 1080);
        if (decodeStatic == null) {
            return;
        }
        this.staticSource = wpItem.source;
        this.wallpaperView.setImageBitmap(decodeStatic);
        this.getSharedPreferences("launcher", 0).edit().putString("wallpaper_source", wpItem.source).commit();
    }
    
    private void backToTabBar() {
        this.settingsZone = 0;
        this.refreshTabs();
        this.refreshAppCfgSel();
        this.refreshDockRow();
    }
    
    private void buildAllAppsGrid() {
        this.allAppsGrid.removeAllViews();
        this.drawerItems.clear();
        this.drawerCell = null;
        this.drawerUninstallItem = null;
        final int widthPixels = this.getResources().getDisplayMetrics().widthPixels;
        // 直角竖条卡片：列宽收窄、行高加大，卡片比例更接近竖向长条
        // 列间距留宽，给卡片右下方的投影留出绘制空间
        final int gap = this.p(26);
        final int cellTarget = this.p(104);
        // 右侧额外留白，给卡片投影留出绘制空间
        final int shadowRoom = this.p(18);
        final int contentWidth = widthPixels - this.p(96) - shadowRoom;
        final int columns = Math.max(4, contentWidth / (cellTarget + gap));
        this.drawerColumns = columns;
        final int n = columns - 1;
        final int cellWidth = (contentWidth - gap * n) / columns;
        final int iconSize = Math.min(this.p(62), cellWidth - this.p(20));
        // 行高比卡片略高，给焦点卡片的放大效果留出上下余量
        final int rowHeight = this.p(166);
        Object o = null;
        for (int i = 0; i < this.allApps.size(); ++i) {
            final int n3 = i % columns;
            if (n3 == 0) {
                o = new LinearLayout((Context)this);
                ((LinearLayout)o).setOrientation(0);
                // 不裁剪子视图：焦点放大时边框与投影才不会被切掉
                ((LinearLayout)o).setClipChildren(false);
                final LinearLayout.LayoutParams linearLayout_LayoutParams = new LinearLayout.LayoutParams(-1, rowHeight);
                linearLayout_LayoutParams.bottomMargin = this.p(20);
                this.allAppsGrid.addView((View)o, (ViewGroup.LayoutParams)linearLayout_LayoutParams);
            }
            final AppEntry app = this.allApps.get(i);
            final FrameLayout cell = new FrameLayout((Context)this);
            cell.setFocusable(true);
            // 为每个卡片分配唯一 ID，用于显式指定焦点邻居（左右上下）
            cell.setId(View.generateViewId());
            cell.setBackground(this.makeGlassCardBg());
            cell.setPadding(this.p(8), this.p(20), this.p(8), this.p(14));
            final LinearLayout linearLayout = new LinearLayout((Context)this);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(17);
            linearLayout.setPadding(0, 0, 0, 0);
            final ImageView imageView = new ImageView((Context)this);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setImageDrawable(app.icon);
            linearLayout.addView((View)imageView, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(iconSize, iconSize));
            final TextView tv = this.tv(12.5f, 0xFF2B3138, false);
            tv.setText((CharSequence)app.label);
            tv.setSingleLine(true);
            tv.setGravity(17);
            tv.setEllipsize(TextUtils.TruncateAt.END);
            tv.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            final LinearLayout.LayoutParams linearLayout_LayoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            linearLayout_LayoutParams2.topMargin = this.p(12);
            linearLayout.addView((View)tv, (ViewGroup.LayoutParams)linearLayout_LayoutParams2);
            cell.addView((View)linearLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
            // 用 tag 把标题 TextView 绑到 cell，焦点变化时切换文字颜色
            cell.setTag((Object)tv);
            final TextView uninstall = new TextView((Context)this);
            uninstall.setText((CharSequence)"\u5378\u8f7d");
            uninstall.setTextSize(10.0f);
            uninstall.setTextColor(-1);
            uninstall.setGravity(17);
            uninstall.setBackground(this.makeUninstallBg());
            uninstall.setPadding(this.p(9), this.p(4), this.p(9), this.p(4));
            uninstall.setVisibility(8);
            uninstall.setFocusable(true);
            final FrameLayout.LayoutParams frameLayout_LayoutParams = new FrameLayout.LayoutParams(-2, -2);
            frameLayout_LayoutParams.gravity = 53;
            frameLayout_LayoutParams.topMargin = this.p(4);
            frameLayout_LayoutParams.rightMargin = this.p(4);
            cell.addView((View)uninstall, (ViewGroup.LayoutParams)frameLayout_LayoutParams);
            final LinearLayout.LayoutParams linearLayout_LayoutParams3 = new LinearLayout.LayoutParams(cellWidth, -1);
            int rightMargin;
            if (n3 == n) {
                rightMargin = 0;
            }
            else {
                rightMargin = gap;
            }
            linearLayout_LayoutParams3.rightMargin = rightMargin;
            ((LinearLayout)o).addView((View)cell, (ViewGroup.LayoutParams)linearLayout_LayoutParams3);
            final DrawerItem drawerItem = new DrawerItem();
            drawerItem.cell = (View)cell;
            drawerItem.uninstall = uninstall;
            drawerItem.app = app;
            this.drawerItems.add(drawerItem);
            cell.setOnFocusChangeListener(this.drawerCellFocus);
            uninstall.setOnFocusChangeListener((View.OnFocusChangeListener)new View.OnFocusChangeListener() {

                public void onFocusChange(final View view, final boolean b) {
                    if (!b) {
                        hideDrawerUninstall(false);
                    }
                }
            });
            uninstall.setOnClickListener((View.OnClickListener)new View.OnClickListener() {

                public void onClick(final View view) {
                    hideDrawerUninstall(true);
                    uninstallApp(drawerItem.app);
                }
            });
        }
        this.linkDrawerFocus(columns);
    }

    // 显式指定网格内每个卡片的焦点邻居：
    // 默认的几何焦点搜索在有缩放动画、自定义边距时容易找错目标（例如第二行第一列按右键跳不到第二行第二列），
    // 这里按行优先顺序直接连接：右=同行的下一个、左=同行的上一个、下=同列下一行、上=同列上一行
    // 注意左右不能跨行，否则第一行末尾按右键会跳到第二行第一列
    private void linkDrawerFocus(final int columns) {
        final int total = this.drawerItems.size();
        for (int i = 0; i < total; ++i) {
            final View cell = this.drawerItems.get(i).cell;
            final int column = i % columns;
            // 右：同行下一个
            if (column != columns - 1 && i + 1 < total) {
                cell.setNextFocusRightId(this.drawerItems.get(i + 1).cell.getId());
            }
            // 左：同行上一个
            if (column != 0 && i - 1 >= 0) {
                cell.setNextFocusLeftId(this.drawerItems.get(i - 1).cell.getId());
            }
            // 下：同列下一行
            if (i + columns < total) {
                cell.setNextFocusDownId(this.drawerItems.get(i + columns).cell.getId());
            }
            // 上：同列上一行
            if (i - columns >= 0) {
                cell.setNextFocusUpId(this.drawerItems.get(i - columns).cell.getId());
            }
        }
    }

    // 「所有应用」网格内自己处理方向键：焦点在卡片上时，按行列精确跳到相邻卡片，
    // 到边界就停在原地（不再交给框架几何搜索，避免焦点跳出页面或跳错行）
    private boolean handleGridFocusKey(final KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        final int keyCode = keyEvent.getKeyCode();
        final int direction;
        if (keyCode == 21) {
            direction = 0;
        }
        else if (keyCode == 22) {
            direction = 1;
        }
        else if (keyCode == 19) {
            direction = 2;
        }
        else if (keyCode == 20) {
            direction = 3;
        }
        else {
            return false;
        }
        final int columns = this.drawerColumns;
        if (columns <= 0) {
            return false;
        }
        final View focused = this.getCurrentFocus();
        if (focused == null) {
            return false;
        }
        // 找到当前焦点对应的卡片下标（焦点在卸载按钮等子控件上时不接管）
        int index = -1;
        for (int i = 0; i < this.drawerItems.size(); ++i) {
            if (this.drawerItems.get(i).cell == focused) {
                index = i;
                break;
            }
        }
        if (index < 0) {
            return false;
        }
        final int total = this.drawerItems.size();
        final int column = index % columns;
        int target = -1;
        if (direction == 0) {
            // 左：同行上一个
            if (column != 0) {
                target = index - 1;
            }
        }
        else if (direction == 1) {
            // 右：同行下一个
            if (column != columns - 1 && index + 1 < total) {
                target = index + 1;
            }
        }
        else if (direction == 2) {
            // 上：同列上一行
            if (index - columns >= 0) {
                target = index - columns;
            }
        }
        else {
            // 下：同列下一行
            if (index + columns < total) {
                target = index + columns;
            }
        }
        if (target < 0) {
            // 已到边界：吞掉事件，避免焦点跳出网格
            return true;
        }
        final View targetView = this.drawerItems.get(target).cell;
        if (targetView != null) {
            targetView.requestFocus();
        }
        return true;
    }
    
    private void buildAppCfgList() {
        // 重建会清空 ScrollView 内容导致滚动位置归零，先记住当前位置，布局完成后恢复。
        // 列表不可见时没有有效滚动位置，不要记陈旧值。
        if (this.appPage != null && this.appPage.getVisibility() == 0 && this.appCfgScroll != null) {
            this.appCfgKeepScrollY = this.appCfgScroll.getScrollY();
        }
        else {
            this.appCfgKeepScrollY = -1;
        }
        this.appCfgList.removeAllViews();
        // 应用列表行与其它设置项统一：玻璃卡片 + 60% 宽
        final int cardWidth = (int)(this.getResources().getDisplayMetrics().widthPixels * 0.6);
        for (int i = 0; i < this.allApps.size(); ++i) {
            final AppEntry appEntry = this.allApps.get(i);
            final LinearLayout linearLayout = new LinearLayout((Context)this);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            linearLayout.setPadding(this.p(14), this.p(9), this.p(14), this.p(9));
            linearLayout.setBackground(this.makeSettingCardBg());
            final ImageView imageView = new ImageView((Context)this);
            imageView.setImageDrawable(appEntry.icon);
            linearLayout.addView((View)imageView, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(this.p(24), this.p(24)));
            final TextView tv = this.tv(12.5f, 0xFFFFFFFF, false);
            tv.setText((CharSequence)appEntry.label);
            tv.setSingleLine(true);
            tv.setTextColor(this.makeSettingTextColor(0xFFFFFFFF, 0xFFFFFFFF));
            tv.setPadding(this.p(10), 0, 0, 0);
            linearLayout.addView((View)tv, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(0, -2, 1.0f));
            final TextView tv2 = this.tv(11.0f, 0x99FFFFFF, false);
            String text;
            if (this.hiddenApps.contains(this.appKey(appEntry))) {
                text = "\u5df2\u9690\u85cf";
            }
            else {
                text = "\u663e\u793a";
            }
            tv2.setText((CharSequence)text);
            tv2.setTextColor(this.makeSettingTextColor(0x99FFFFFF, 0xC9FFFFFF));
            linearLayout.addView((View)tv2, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-2, -2));
            final LinearLayout.LayoutParams linearLayout_LayoutParams = new LinearLayout.LayoutParams(cardWidth, -2);
            linearLayout_LayoutParams.bottomMargin = this.p(8);
            this.appCfgList.addView((View)linearLayout, (ViewGroup.LayoutParams)linearLayout_LayoutParams);
        }
        this.refreshAppCfgSel();
    }
    
    private void buildAppRow(final List<AppEntry> list) {
        final DockLayer dockLayer = this.dockLayer;
        if (dockLayer != null) {
            dockLayer.setShadowTarget(null);
        }
        this.appRow.removeAllViews();
        this.appCards.clear();
        this.appActions.clear();
        final Iterator<AppEntry> iterator = list.iterator();
        int n = 2000;
        while (iterator.hasNext()) {
            final AppEntry appEntry = iterator.next();
            this.addCard(appEntry.label, appEntry.icon, new Runnable() {
                
                @Override
                public void run() {
                    launchApp(appEntry.component);
                }
            }, n);
            ++n;
        }
        this.addCard("\u6240\u6709\u5e94\u7528", this.makeAllAppsIcon(), new Runnable() {
            
            @Override
            public void run() {
                openAllApps();
            }
        }, n);
        for (int i = 0; i < this.appCards.size(); ++i) {
            final View view = this.appCards.get(i);
            final List<View> appCards = this.appCards;
            int n2;
            if (i == 0) {
                n2 = i;
            }
            else {
                n2 = i - 1;
            }
            view.setNextFocusLeftId(appCards.get(n2).getId());
            final List<View> appCards2 = this.appCards;
            int n3;
            if (i == appCards2.size() - 1) {
                n3 = i;
            }
            else {
                n3 = i + 1;
            }
            view.setNextFocusRightId(((View)appCards2.get(n3)).getId());
        }
        if (!this.sourceViews.isEmpty() && !this.appCards.isEmpty()) {
            this.appCards.get(0).setNextFocusLeftId(this.sourceViews.get(0).getId());
        }
        this.wireSourceRight();
        if (!this.appCards.isEmpty()) {
            this.appCards.get(0).requestFocus();
        }
    }
    
    private void buildLayout() {
        final FrameLayout contentView = new FrameLayout((Context)this);
        (this.wallpaperView = new ImageView((Context)this)).setScaleType(ImageView.ScaleType.CENTER_CROP);
        contentView.addView((View)this.wallpaperView, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        (this.videoWallpaper = new VideoView((Context)this)).setVisibility(8);
        contentView.addView((View)this.videoWallpaper, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        // 封面图层盖在视频之上：视频就绪前显示海报帧，避免黑屏；视频出画后隐藏
        (this.videoCoverView = new ImageView((Context)this)).setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.videoCoverView.setVisibility(8);
        contentView.addView((View)this.videoCoverView, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        final LinearLayout linearLayout = new LinearLayout((Context)this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, this.p(32), this.p(48), 0);
        contentView.addView((View)linearLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        final LinearLayout linearLayout2 = new LinearLayout((Context)this);
        linearLayout2.setOrientation(0);
        linearLayout2.addView(new View((Context)this), (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(0, 1, 1.0f));
        final LinearLayout linearLayout3 = new LinearLayout((Context)this);
        linearLayout3.setOrientation(1);
        linearLayout3.setGravity(5);
        this.clockView = this.tv(44.0f, -1, true);
        this.dateView = this.tv(17.0f, -855638017, false);
        linearLayout3.addView((View)this.clockView);
        linearLayout3.addView((View)this.dateView);
        linearLayout2.addView((View)linearLayout3, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView((View)linearLayout2, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(new View((Context)this), (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, 0, 1.0f));
        (this.appScroll = new HorizontalScrollView((Context)this)).setHorizontalScrollBarEnabled(false);
        this.appScroll.setOverScrollMode(2);
        (this.appRow = new LinearLayout((Context)this)).setOrientation(0);
        this.appRow.setGravity(80);
        this.appRow.setPadding(this.p(6), this.p(6), this.p(6), this.p(6));
        this.appRow.setClipToPadding(false);
        this.appScroll.addView((View)this.appRow, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-2, -2));
        (this.dockLayer = new DockLayer((Context)this)).setBackground(this.makeGlassBg());
        // 限制 Dock 栏宽度不超过屏幕（左右各留 12dp 边距），图标过多时由 appScroll 横向滚动
        this.dockLayer.setWidthLimit(this.getResources().getDisplayMetrics().widthPixels - this.p(24));
        this.dockLayer.addView((View)this.appScroll, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-2, -2));
        final FrameLayout.LayoutParams frameLayout_LayoutParams = new FrameLayout.LayoutParams(-2, -2);
        frameLayout_LayoutParams.gravity = 81;
        frameLayout_LayoutParams.bottomMargin = this.p(12);
        contentView.addView((View)this.dockLayer, (ViewGroup.LayoutParams)frameLayout_LayoutParams);
        this.appScroll.setOnScrollChangeListener((View.OnScrollChangeListener)new View.OnScrollChangeListener() {
            
            public void onScrollChange(final View view, final int n, final int n2, final int n3, final int n4) {
                if (dockLayer != null) {
                    dockLayer.invalidate();
                }
            }
        });
        (this.sourceColumn = new LinearLayout((Context)this)).setOrientation(1);
        this.sourceColumn.setBackground(this.makeGlassBg());
        this.sourceColumn.setPadding(0, this.p(6), 0, this.p(6));
        final FrameLayout.LayoutParams frameLayout_LayoutParams2 = new FrameLayout.LayoutParams(this.p(84), -2);
        frameLayout_LayoutParams2.gravity = 51;
        frameLayout_LayoutParams2.leftMargin = this.p(12);
        frameLayout_LayoutParams2.topMargin = this.p(12);
        contentView.addView((View)this.sourceColumn, (ViewGroup.LayoutParams)frameLayout_LayoutParams2);
        (this.wpOverlay = new FrameLayout((Context)this)).setBackgroundColor(-436207616);
        this.wpOverlay.setVisibility(8);
        final LinearLayout linearLayout4 = new LinearLayout((Context)this);
        linearLayout4.setOrientation(1);
        linearLayout4.setPadding(this.p(48), this.p(20), this.p(48), this.p(20));
        final LinearLayout titleRow = new LinearLayout((Context)this);
        titleRow.setOrientation(0);
        titleRow.setGravity(16);
        final TextView tv = this.tv(22.0f, -1, true);
        tv.setText((CharSequence)"\u684c\u9762\u8bbe\u7f6e");
        titleRow.addView((View)tv, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-2, -2));
        final TextView tv2 = this.tv(10.5f, 0x99FFFFFF, false);
        tv2.setText((CharSequence)"\u4e0a/\u4e0b \u5207\u6362\u6807\u7b7e\u4e0e\u5185\u5bb9    \u5de6/\u53f3 \u9009\u62e9\u4e0e\u8c03\u6574    OK \u786e\u8ba4");
        tv2.setGravity(21);
        titleRow.addView((View)tv2, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout4.addView((View)titleRow, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -2));
        final LinearLayout linearLayout5 = new LinearLayout((Context)this);
        linearLayout5.setOrientation(0);
        final LinearLayout.LayoutParams linearLayout_LayoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        linearLayout_LayoutParams2.topMargin = this.p(10);
        linearLayout4.addView((View)linearLayout5, (ViewGroup.LayoutParams)linearLayout_LayoutParams2);
        this.tabViews.clear();
        for (int i = 0; i < 4; ++i) {
            final TextView tv3 = this.tv(13.0f, -1, false);
            tv3.setText((CharSequence)(new String[] { "\u58c1\u7eb8\u8bbe\u7f6e", "\u5e94\u7528\u8bbe\u7f6e", "\u56fe\u6807\u8bbe\u7f6e", "\u9501\u5c4f\u8bbe\u7f6e" })[i]);
            tv3.setGravity(17);
            tv3.setPadding(this.p(16), this.p(6), this.p(16), this.p(6));
            final LinearLayout.LayoutParams linearLayout_LayoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            linearLayout_LayoutParams3.rightMargin = this.p(8);
            linearLayout5.addView((View)tv3, (ViewGroup.LayoutParams)linearLayout_LayoutParams3);
            this.tabViews.add(tv3);
        }
        final FrameLayout frameLayout = new FrameLayout((Context)this);
        final LinearLayout.LayoutParams linearLayout_LayoutParams4 = new LinearLayout.LayoutParams(-1, 0, 1.0f);
        linearLayout_LayoutParams4.topMargin = this.p(10);
        linearLayout4.addView((View)frameLayout, (ViewGroup.LayoutParams)linearLayout_LayoutParams4);
        (this.wpPage = new LinearLayout((Context)this)).setOrientation(1);
        final TextView pageHint = this.pageHint("\u5de6\u53f3\u952e\u9009\u62e9\uff0cOK \u5e94\u7528 / \u8fdb\u5165\u52a8\u6001\u58c1\u7eb8\u6587\u4ef6\u5939");
        this.wpHint = pageHint;
        (this.wpScroll = new HorizontalScrollView((Context)this)).setHorizontalScrollBarEnabled(false);
        (this.wpRow = new LinearLayout((Context)this)).setOrientation(0);
        this.wpRow.setPadding(0, this.p(8), 0, 0);
        this.wpScroll.addView((View)this.wpRow);
        final LinearLayout.LayoutParams linearLayout_LayoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        linearLayout_LayoutParams5.topMargin = this.p(4);
        this.wpPage.addView((View)this.wpScroll, (ViewGroup.LayoutParams)linearLayout_LayoutParams5);
        (this.wpCacheBtn = new FrameLayout((Context)this)).setBackground(this.makeGhostBtnBg());
        final TextView tv4 = this.tv(12.5f, 0xFFFFFFFF, false);
        tv4.setText((CharSequence)"\u6e05\u9664\u52a8\u6001\u58c1\u7eb8\u7f13\u5b58");
        tv4.setGravity(17);
        this.wpCacheBtn.addView((View)tv4, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        final LinearLayout.LayoutParams linearLayout_LayoutParams6 = new LinearLayout.LayoutParams(this.p(230), this.p(46));
        linearLayout_LayoutParams6.topMargin = this.p(20);
        this.wpPage.addView((View)this.wpCacheBtn, (ViewGroup.LayoutParams)linearLayout_LayoutParams6);
        final LinearLayout.LayoutParams wpHintLp = new LinearLayout.LayoutParams(-1, -2);
        wpHintLp.topMargin = this.p(12);
        this.wpPage.addView((View)pageHint, (ViewGroup.LayoutParams)wpHintLp);
        frameLayout.addView((View)this.wpPage, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        (this.appPage = new LinearLayout((Context)this)).setOrientation(1);
        final TextView pageHint2 = this.pageHint("\u4e0a\u4e0b\u952e\u9009\u62e9\uff0cOK \u663e\u793a/\u9690\u85cf\uff0c\u957f\u6309 OK \u6392\u5e8f\uff0c\u5de6\u53f3\u952e\u56de\u6807\u7b7e\u680f");
        this.appHint = pageHint2;
        (this.appCfgScroll = new ScrollView((Context)this)).setVerticalScrollBarEnabled(false);
        (this.appCfgList = new LinearLayout((Context)this)).setOrientation(1);
        this.appCfgScroll.addView((View)this.appCfgList);
        final LinearLayout.LayoutParams linearLayout_LayoutParams7 = new LinearLayout.LayoutParams(-1, 0, 1.0f);
        linearLayout_LayoutParams7.topMargin = this.p(6);
        this.appPage.addView((View)this.appCfgScroll, (ViewGroup.LayoutParams)linearLayout_LayoutParams7);
        final LinearLayout.LayoutParams appHintLp = new LinearLayout.LayoutParams(-1, -2);
        appHintLp.topMargin = this.p(12);
        this.appPage.addView((View)pageHint2, (ViewGroup.LayoutParams)appHintLp);
        frameLayout.addView((View)this.appPage, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        (this.iconPage = new LinearLayout((Context)this)).setOrientation(1);
        // 设置项卡片统一宽度：屏幕的 60%
        final int settingCardWidth = (int)(this.getResources().getDisplayMetrics().widthPixels * 0.6);
        final LinearLayout iconCards = new LinearLayout((Context)this);
        iconCards.setOrientation(1);
        (this.dockSizeRow = new LinearLayout((Context)this)).setOrientation(0);
        this.dockSizeRow.setGravity(16);
        this.dockSizeRow.setPadding(this.p(18), this.p(13), this.p(18), this.p(13));
        this.dockSizeRow.setBackground(this.makeSettingCardBg());
        final LinearLayout sizeLeft = new LinearLayout((Context)this);
        sizeLeft.setOrientation(1);
        final TextView sizeTitle = this.tv(14.0f, 0xFFFFFFFF, true);
        sizeTitle.setText((CharSequence)"Dock \u56fe\u6807\u5927\u5c0f");
        sizeTitle.setTextColor(this.makeSettingTextColor(0xFFFFFFFF, 0xFFFFFFFF));
        sizeLeft.addView((View)sizeTitle, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -2));
        final TextView sizeDesc = this.tv(10.5f, 0x99FFFFFF, false);
        sizeDesc.setText((CharSequence)"\u5e95\u90e8 Dock \u680f\u56fe\u6807\u7684\u5c3a\u5bf8");
        sizeDesc.setTextColor(this.makeSettingTextColor(0x99FFFFFF, 0xC9FFFFFF));
        final LinearLayout.LayoutParams sizeDescLp = new LinearLayout.LayoutParams(-1, -2);
        sizeDescLp.topMargin = this.p(3);
        sizeLeft.addView((View)sizeDesc, (ViewGroup.LayoutParams)sizeDescLp);
        this.dockSizeRow.addView((View)sizeLeft, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(0, -2, 1.0f));
        final TextView tv6 = this.tv(13.0f, 0xFFFFFFFF, true);
        this.dockSizeText = tv6;
        tv6.setGravity(17);
        tv6.setBackground(this.makeValueChipBg());
        tv6.setPadding(this.p(14), this.p(5), this.p(14), this.p(5));
        this.dockSizeRow.addView((View)tv6, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-2, -2));
        final LinearLayout.LayoutParams iconCardLp = new LinearLayout.LayoutParams(settingCardWidth, -2);
        iconCardLp.topMargin = this.p(12);
        iconCards.addView((View)this.dockSizeRow, (ViewGroup.LayoutParams)iconCardLp);
        (this.dockLabelRow = new LinearLayout((Context)this)).setOrientation(0);
        this.dockLabelRow.setGravity(16);
        this.dockLabelRow.setPadding(this.p(18), this.p(13), this.p(18), this.p(13));
        this.dockLabelRow.setBackground(this.makeSettingCardBg());
        final LinearLayout labelLeft = new LinearLayout((Context)this);
        labelLeft.setOrientation(1);
        final TextView labelTitle = this.tv(14.0f, 0xFFFFFFFF, true);
        labelTitle.setText((CharSequence)"\u663e\u793a\u5e94\u7528\u540d\u79f0");
        labelTitle.setTextColor(this.makeSettingTextColor(0xFFFFFFFF, 0xFFFFFFFF));
        labelLeft.addView((View)labelTitle, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -2));
        final TextView labelDesc = this.tv(10.5f, 0x99FFFFFF, false);
        labelDesc.setText((CharSequence)"\u5728 Dock \u56fe\u6807\u4e0b\u65b9\u663e\u793a\u6587\u5b57");
        labelDesc.setTextColor(this.makeSettingTextColor(0x99FFFFFF, 0xC9FFFFFF));
        final LinearLayout.LayoutParams labelDescLp = new LinearLayout.LayoutParams(-1, -2);
        labelDescLp.topMargin = this.p(3);
        labelLeft.addView((View)labelDesc, (ViewGroup.LayoutParams)labelDescLp);
        this.dockLabelRow.addView((View)labelLeft, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(0, -2, 1.0f));
        final View dockSwitch = this.buildSwitchView(this.dockLabelsEnabled());
        this.dockLabelSwitch = dockSwitch;
        this.dockLabelRow.addView((View)dockSwitch, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(this.p(42), this.p(22)));
        final LinearLayout.LayoutParams iconCardLp2 = new LinearLayout.LayoutParams(settingCardWidth, -2);
        iconCardLp2.topMargin = this.p(12);
        iconCards.addView((View)this.dockLabelRow, (ViewGroup.LayoutParams)iconCardLp2);
        this.iconPage.addView((View)iconCards, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -2));
        final LinearLayout.LayoutParams iconHintLp = new LinearLayout.LayoutParams(-1, -2);
        iconHintLp.topMargin = this.p(14);
        this.iconPage.addView((View)this.pageHint("\u4e0a\u4e0b\u952e\u9009\u62e9\u9879\u76ee\uff0c\u5de6\u53f3\u952e\u8c03\u6574 / \u5207\u6362\uff0cOK \u786e\u8ba4"), (ViewGroup.LayoutParams)iconHintLp);
        frameLayout.addView((View)this.iconPage, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        // 锁屏设置页
        (this.lockPage = new LinearLayout((Context)this)).setOrientation(1);
        this.lockSettingRows.clear();
        final String[] lockRowTexts = { "\u542f\u7528\u5bc6\u7801\u9501\u5c4f", "\u4fee\u6539 6 \u4f4d\u5bc6\u7801", "\u4fee\u6539\u5e94\u6025\u89e3\u9501\u7801" };
        final String[] lockRowDesc = { "\u5f00\u673a\u540e\u9700\u8981\u8f93\u5165\u5bc6\u7801\u624d\u80fd\u8fdb\u5165\u684c\u9762", "\u8bbe\u7f6e\u7528\u4e8e\u89e3\u9501\u684c\u9762\u7684 6 \u4f4d\u6570\u5b57\u5bc6\u7801", "\u5fd8\u8bb0\u5bc6\u7801\u65f6\u53ef\u7528\u6b64\u7801\u89e3\u9501" };
        final LinearLayout lockCards = new LinearLayout((Context)this);
        lockCards.setOrientation(1);
        for (int li = 0; li < lockRowTexts.length; ++li) {
            final LinearLayout row = new LinearLayout((Context)this);
            row.setOrientation(0);
            row.setGravity(16);
            row.setPadding(this.p(18), this.p(13), this.p(18), this.p(13));
            row.setBackground(this.makeSettingCardBg());
            final LinearLayout rowLeft = new LinearLayout((Context)this);
            rowLeft.setOrientation(1);
            final TextView label = this.tv(14.0f, 0xFFFFFFFF, true);
            label.setText((CharSequence)lockRowTexts[li]);
            label.setTextColor(this.makeSettingTextColor(0xFFFFFFFF, 0xFFFFFFFF));
            rowLeft.addView((View)label, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -2));
            final TextView desc = this.tv(10.5f, 0x99FFFFFF, false);
            desc.setText((CharSequence)lockRowDesc[li]);
            desc.setTextColor(this.makeSettingTextColor(0x99FFFFFF, 0xC9FFFFFF));
            final LinearLayout.LayoutParams descLp = new LinearLayout.LayoutParams(-1, -2);
            descLp.topMargin = this.p(3);
            rowLeft.addView((View)desc, (ViewGroup.LayoutParams)descLp);
            row.addView((View)rowLeft, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(0, -2, 1.0f));
            final View value;
            if (li == 0) {
                value = this.buildSwitchView(this.lockEnabled());
                row.addView((View)value, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(this.p(42), this.p(22)));
            }
            else {
                final TextView valueText = this.tv(11.5f, 0xFFFFFFFF, true);
                valueText.setTextColor(this.makeSettingTextColor(0xCCFFFFFF, 0xFFFFFFFF));
                value = valueText;
                row.addView((View)value, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-2, -2));
            }
            final LinearLayout.LayoutParams rowLp = new LinearLayout.LayoutParams(settingCardWidth, -2);
            rowLp.topMargin = this.p(12);
            lockCards.addView((View)row, (ViewGroup.LayoutParams)rowLp);
            this.lockSettingRows.add((View)row);
        }
        this.lockPage.addView((View)lockCards, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -2));
        final LinearLayout.LayoutParams lockHintLp = new LinearLayout.LayoutParams(-1, -2);
        lockHintLp.topMargin = this.p(14);
        this.lockPage.addView((View)this.pageHint("\u4e0a\u4e0b\u952e\u9009\u62e9\uff0cOK \u786e\u8ba4 / \u8fdb\u5165\uff0c\u5de6\u53f3\u952e\u56de\u6807\u7b7e\u680f"), (ViewGroup.LayoutParams)lockHintLp);
        frameLayout.addView((View)this.lockPage, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        this.wpOverlay.addView((View)linearLayout4, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        contentView.addView((View)this.wpOverlay, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        (this.allAppsOverlay = new FrameLayout((Context)this)).setBackgroundColor(0xFFEDEEF0);
        this.allAppsOverlay.setClipChildren(false);
        this.allAppsOverlay.setVisibility(8);
        final LinearLayout linearLayout6 = new LinearLayout((Context)this);
        linearLayout6.setOrientation(1);
        linearLayout6.setClipChildren(false);
        linearLayout6.setPadding(this.p(48), this.p(28), this.p(48), this.p(20));
        final TextView tv9 = this.tv(24.0f, 0xFF1E242B, true);
        tv9.setText((CharSequence)"\u6240\u6709\u5e94\u7528");
        linearLayout6.addView((View)tv9, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -2));
        this.allAppsHint = this.tv(10.5f, 0x99374048, false);
        final LinearLayout.LayoutParams linearLayout_LayoutParams10 = new LinearLayout.LayoutParams(-1, -2);
        linearLayout_LayoutParams10.topMargin = this.p(4);
        linearLayout6.addView((View)this.allAppsHint, (ViewGroup.LayoutParams)linearLayout_LayoutParams10);
        (this.allAppsScroll = new ScrollView((Context)this)).setVerticalScrollBarEnabled(false);
        this.allAppsScroll.setClipChildren(false);
        this.allAppsScroll.setClipToPadding(false);
        (this.allAppsGrid = new LinearLayout((Context)this)).setOrientation(1);
        this.allAppsGrid.setClipChildren(false);
        // 顶部留足空间，焦点放大时卡片上边框不会被裁掉
        this.allAppsGrid.setPadding(0, this.p(30), this.p(18), this.p(22));
        this.allAppsScroll.addView((View)this.allAppsGrid);
        final LinearLayout.LayoutParams linearLayout_LayoutParams11 = new LinearLayout.LayoutParams(-1, 0, 1.0f);
        linearLayout_LayoutParams11.topMargin = this.p(8);
        linearLayout6.addView((View)this.allAppsScroll, (ViewGroup.LayoutParams)linearLayout_LayoutParams11);
        this.allAppsOverlay.addView((View)linearLayout6, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        contentView.addView((View)this.allAppsOverlay, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        this.buildLockOverlay(contentView);
        this.setContentView((View)contentView);
    }

    // ===== 密码锁屏界面 =====
    private void buildLockOverlay(final FrameLayout contentView) {
        this.lockOverlay = new FrameLayout((Context)this);
        this.lockOverlay.setBackgroundColor(-16777216);
        this.lockOverlay.setVisibility(8);
        final LinearLayout root = new LinearLayout((Context)this);
        root.setOrientation(1);
        root.setGravity(17);
        this.lockOverlay.addView((View)root, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));

        this.lockTitleView = this.tv(24.0f, -1, true);
        this.lockTitleView.setGravity(17);
        root.addView((View)this.lockTitleView, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -2));

        this.lockHintView = this.tv(12.0f, -1711276033, false);
        this.lockHintView.setGravity(17);
        final LinearLayout.LayoutParams hintLp = new LinearLayout.LayoutParams(-1, -2);
        hintLp.topMargin = this.p(10);
        root.addView((View)this.lockHintView, (ViewGroup.LayoutParams)hintLp);

        this.lockDotsView = this.tv(30.0f, -1, true);
        this.lockDotsView.setGravity(17);
        final LinearLayout.LayoutParams dotsLp = new LinearLayout.LayoutParams(-1, -2);
        dotsLp.topMargin = this.p(28);
        dotsLp.bottomMargin = this.p(28);
        root.addView((View)this.lockDotsView, (ViewGroup.LayoutParams)dotsLp);

        // 数字键盘：1-9 + 删除 + 0 + 确认（3x4 布局）
        final int keySize = this.p(72);
        final String[] keys = { "1", "2", "3", "4", "5", "6", "7", "8", "9", "\u5220\u9664", "0", "\u786e\u8ba4" };
        this.lockKeyViews.clear();
        this.lockKeyLabels.clear();
        LinearLayout keyRow = null;
        for (int i = 0; i < keys.length; ++i) {
            if (i % 3 == 0) {
                keyRow = new LinearLayout((Context)this);
                keyRow.setOrientation(0);
                keyRow.setGravity(17);
                final LinearLayout.LayoutParams rowLp = new LinearLayout.LayoutParams(-2, -2);
                if (i > 0) {
                    rowLp.topMargin = this.p(10);
                }
                root.addView((View)keyRow, (ViewGroup.LayoutParams)rowLp);
            }
            final FrameLayout key = new FrameLayout((Context)this);
            key.setBackground(this.makeLockKeyBg());
            key.setFocusable(true);
            final TextView label = this.tv(20.0f, -1, true);
            label.setText((CharSequence)keys[i]);
            label.setGravity(17);
            key.addView((View)label, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
            final LinearLayout.LayoutParams keyLp = new LinearLayout.LayoutParams(keySize, this.p(56));
            keyLp.leftMargin = this.p(6);
            keyLp.rightMargin = this.p(6);
            keyRow.addView((View)key, (ViewGroup.LayoutParams)keyLp);
            this.lockKeyViews.add(key);
            this.lockKeyLabels.add(label);
        }
        contentView.addView((View)this.lockOverlay, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
    }

    private void showLock(final int mode) {
        this.showLock(mode, true);
    }

    private void showLock(final int mode, final boolean resetFirst) {
        this.lockMode = mode;
        this.lockInput.setLength(0);
        if (resetFirst) {
            this.lockFirstInput = null;
        }
        this.lockKeyIndex = 0;
        String title;
        String hint;
        if (mode == 0) {
            title = "\u8bf7\u8f93\u5165\u89e3\u9501\u5bc6\u7801";
            hint = "6 \u4f4d\u7eaf\u6570\u5b57\uff0c\u8f93\u6ee1\u81ea\u52a8\u786e\u8ba4";
        }
        else if (mode == 1 || mode == 2) {
            title = mode == 1 ? "\u8bbe\u7f6e\u65b0\u5bc6\u7801" : "\u518d\u6b21\u8f93\u5165\u65b0\u5bc6\u7801";
            hint = "6 \u4f4d\u7eaf\u6570\u5b57\uff0c\u8f93\u6ee1\u81ea\u52a8\u786e\u8ba4";
        }
        else {
            title = mode == 3 ? "\u8bbe\u7f6e\u5e94\u6025\u89e3\u9501\u7801" : "\u518d\u6b21\u8f93\u5165\u5e94\u6025\u7801";
            hint = "\u5fd8\u8bb0\u4e3b\u5bc6\u7801\u65f6\u53ef\u7528\u6b64\u7801\u89e3\u9501";
        }
        this.lockTitleView.setText((CharSequence)title);
        this.lockHintView.setText((CharSequence)hint);
        this.refreshLockDots();
        this.refreshLockKeys();
        this.lockOverlay.setVisibility(0);
    }

    private void hideLock() {
        this.lockOverlay.setVisibility(8);
    }

    private void onLockSettingOK() {
        if (this.lockSettingRow == 0) {
            if (!this.lockEnabled() && this.lockPassword().length() == 0) {
                Toast.makeText((Context)this, (CharSequence)"\u8bf7\u5148\u8bbe\u7f6e 6 \u4f4d\u5bc6\u7801", 0).show();
                return;
            }
            this.setLockEnabled(!this.lockEnabled());
            this.refreshLockRow();
        }
        else if (this.lockSettingRow == 1) {
            this.showLock(1);
        }
        else if (this.lockSettingRow == 2) {
            this.showLock(3);
        }
    }

    // 刷新锁屏设置页三行的显示值与焦点
    private void refreshLockRow() {
        if (this.lockSettingRows.size() < 3) {
            return;
        }
        final boolean enabled = this.lockEnabled();
        this.updateSwitchView((View)((LinearLayout)this.lockSettingRows.get(0)).getChildAt(1), enabled);
        ((TextView)((LinearLayout)this.lockSettingRows.get(1)).getChildAt(1)).setText((CharSequence)(this.lockPassword().length() > 0 ? "\u5df2\u8bbe\u7f6e" : "\u672a\u8bbe\u7f6e"));
        ((TextView)((LinearLayout)this.lockSettingRows.get(2)).getChildAt(1)).setText((CharSequence)(this.lockBackupCode().length() > 0 ? "\u5df2\u8bbe\u7f6e" : "\u672a\u8bbe\u7f6e"));
        final boolean focused = this.settingsZone == 1 && this.settingsTab == 3;
        for (int i = 0; i < this.lockSettingRows.size(); ++i) {
            this.lockSettingRows.get(i).setSelected(focused && i == this.lockSettingRow);
        }
    }

    private boolean isLockShowing() {
        return this.lockOverlay != null && this.lockOverlay.getVisibility() == 0;
    }

    private void refreshLockDots() {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; ++i) {
            sb.append(i < this.lockInput.length() ? "\u25cf" : "\u25cb");
            if (i < 5) {
                sb.append(' ');
            }
        }
        this.lockDotsView.setText((CharSequence)sb.toString());
    }

    private void refreshLockKeys() {
        for (int i = 0; i < this.lockKeyViews.size(); ++i) {
            final boolean active = i == this.lockKeyIndex;
            this.lockKeyViews.get(i).setActivated(active);
            if (i < this.lockKeyLabels.size()) {
                // 选中键用白字，其余用浅灰字，进一步突出当前焦点
                this.lockKeyLabels.get(i).setTextColor(active ? 0xFFFFFFFF : 0xFFBFC7D0);
            }
        }
    }

    // 锁屏键盘按键分发，返回 true 表示已消费
    private boolean onLockKeyDown(final int keyCode) {
        final int n = this.lockKeyViews.size();
        if (keyCode == 4 || keyCode == 111) {
            // 返回键：解锁时不允许退出（防止绕过锁屏），设置模式则取消
            if (this.lockMode != 0) {
                this.hideLock();
                if (this.settingsZone == 1) {
                    this.refreshLockRow();
                }
            }
            return true;
        }
        final int col = this.lockKeyIndex % 3;
        if (keyCode == 19) {
            if (this.lockKeyIndex >= 3) {
                this.lockKeyIndex -= 3;
            }
        }
        else if (keyCode == 20) {
            if (this.lockKeyIndex + 3 < n) {
                this.lockKeyIndex += 3;
            }
        }
        else if (keyCode == 21) {
            if (col > 0) {
                --this.lockKeyIndex;
            }
        }
        else if (keyCode == 22) {
            if (col < 2 && this.lockKeyIndex + 1 < n) {
                ++this.lockKeyIndex;
            }
        }
        else if (keyCode == 23 || keyCode == 66) {
            this.onLockKeyOK();
            return true;
        }
        else {
            return true;
        }
        this.refreshLockKeys();
        return true;
    }

    private void onLockKeyOK() {
        final int idx = this.lockKeyIndex;
        if (idx == 9) {
            // 删除
            if (this.lockInput.length() > 0) {
                this.lockInput.setLength(this.lockInput.length() - 1);
            }
        }
        else if (idx == 11) {
            // 确认
            this.submitLockInput();
            return;
        }
        else {
            // 数字键 1-9 / 0
            if (this.lockInput.length() < 6) {
                this.lockInput.append(idx == 10 ? "0" : String.valueOf(idx + 1));
            }
        }
        this.refreshLockDots();
        // 输满 6 位自动提交（无需再导航到确认键）
        if (this.lockInput.length() == 6) {
            this.submitLockInput();
        }
    }

    private void submitLockInput() {
        final String input = this.lockInput.toString();
        if (input.length() != 6) {
            Toast.makeText((Context)this, (CharSequence)"\u8bf7\u8f93\u5165 6 \u4f4d\u5bc6\u7801", 0).show();
            return;
        }
        if (this.lockMode == 0) {
            if (input.equals(this.lockPassword()) || input.equals(this.lockBackupCode())) {
                this.hideLock();
            }
            else {
                Toast.makeText((Context)this, (CharSequence)"\u5bc6\u7801\u9519\u8bef\uff0c\u8bf7\u91cd\u8bd5", 0).show();
                this.lockInput.setLength(0);
                this.refreshLockDots();
            }
            return;
        }
        // 设置类模式：第一次输入 -> 确认输入
        if (this.lockMode == 1 || this.lockMode == 3) {
            this.lockFirstInput = input;
            this.showLock(this.lockMode + 1, false);
            return;
        }
        // 确认阶段 lockMode 2(主密码) / 4(应急码)
        if (!input.equals(this.lockFirstInput)) {
            Toast.makeText((Context)this, (CharSequence)"\u4e24\u6b21\u8f93\u5165\u4e0d\u4e00\u81f4\uff0c\u8bf7\u91cd\u8bbe", 0).show();
            this.showLock(this.lockMode == 2 ? 1 : 3);
            return;
        }
        if (this.lockMode == 2) {
            this.saveLockPassword(input);
            Toast.makeText((Context)this, (CharSequence)"\u5bc6\u7801\u5df2\u8bbe\u7f6e", 0).show();
        }
        else {
            this.saveLockBackupCode(input);
            Toast.makeText((Context)this, (CharSequence)"\u5e94\u6025\u7801\u5df2\u8bbe\u7f6e", 0).show();
        }
        this.hideLock();
        if (this.settingsZone == 1) {
            this.refreshLockRow();
        }
    }

    private void buildSourceColumn() {
        final TextView tv = this.tv(10.0f, -1, false);
        tv.setText((CharSequence)"\u4fe1\u53f7\u6e90");
        tv.setShadowLayer(1.0f, 1.0f, 1.0f, -16777216);
        tv.setPadding(this.p(10), 0, 0, this.p(2));
        this.sourceColumn.addView((View)tv, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -2));
        this.sourceViews.clear();
        int n = 0;
        while (true) {
            final SourceItem[] sources = this.SOURCES;
            if (n >= sources.length) {
                break;
            }
            final SourceItem sourceItem = sources[n];
            final TextView tv2 = this.tv(10.5f, -1, false);
            tv2.setText((CharSequence)sourceItem.label);
            tv2.setShadowLayer(1.0f, 1.0f, 1.0f, -16777216);
            tv2.setSingleLine(true);
            tv2.setGravity(16);
            tv2.setCompoundDrawablesWithIntrinsicBounds(this.makeSourceIcon(sourceItem.icon), (Drawable)null, (Drawable)null, (Drawable)null);
            tv2.setCompoundDrawablePadding(this.p(4));
            tv2.setFocusable(true);
            tv2.setBackground(this.makeItemBg());
            tv2.setPadding(this.p(10), 0, this.p(4), 0);
            final LinearLayout.LayoutParams linearLayout_LayoutParams = new LinearLayout.LayoutParams(-1, this.p(26));
            linearLayout_LayoutParams.leftMargin = this.p(7);
            linearLayout_LayoutParams.rightMargin = this.p(7);
            this.sourceColumn.addView((View)tv2, (ViewGroup.LayoutParams)linearLayout_LayoutParams);
            tv2.setOnFocusChangeListener(this.itemFocus);
            tv2.setOnClickListener((View.OnClickListener)new View.OnClickListener() {
                
                public void onClick(final View view) {
                    switchSource(sourceItem);
                }
            });
            this.sourceViews.add((View)tv2);
            ++n;
        }
        for (int i = 0; i < this.sourceViews.size(); ++i) {
            this.sourceViews.get(i).setId(i + 1000);
        }
        for (int j = 0; j < this.sourceViews.size(); ++j) {
            final View view = this.sourceViews.get(j);
            final List<View> sourceViews = this.sourceViews;
            int n2;
            if (j == 0) {
                n2 = sourceViews.size() - 1;
            }
            else {
                n2 = j - 1;
            }
            view.setNextFocusUpId(((View)sourceViews.get(n2)).getId());
            final List<View> sourceViews2 = this.sourceViews;
            int n3;
            if (j == sourceViews2.size() - 1) {
                n3 = 0;
            }
            else {
                n3 = j + 1;
            }
            view.setNextFocusDownId(((View)sourceViews2.get(n3)).getId());
        }
    }
    
    private void buildWallpaperRow() {
        ++this.wpThumbGen;
        ++this.movieThumbGen;
        this.movieThumbViews.clear();
        this.wpRow.removeAllViews();
        final boolean wpFolderMode = this.wpFolderMode;
        int i = 0;
        if (wpFolderMode) {
            final FrameLayout frameLayout = new FrameLayout((Context)this);
            frameLayout.setPadding(this.p(6), this.p(6), this.p(6), this.p(6));
            frameLayout.setBackground(this.makeThumbBg());
            final TextView tv = this.tv(15.0f, -419430401, true);
            tv.setText((CharSequence)"\u8fd4\u56de");
            tv.setGravity(17);
            frameLayout.addView((View)tv, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
            final LinearLayout.LayoutParams linearLayout_LayoutParams = new LinearLayout.LayoutParams(this.wpItemW + this.p(12), this.wpItemH + this.p(12));
            linearLayout_LayoutParams.rightMargin = this.p(20);
            this.wpRow.addView((View)frameLayout, (ViewGroup.LayoutParams)linearLayout_LayoutParams);
            this.movieThumbViews.clear();
            for (int j = 0; j < this.movieItems.size(); ++j) {
                final WpItem wpItem = this.movieItems.get(j);
                final FrameLayout frameLayout2 = new FrameLayout((Context)this);
                frameLayout2.setPadding(this.p(6), this.p(6), this.p(6), this.p(6));
                frameLayout2.setBackground(this.makeThumbBg());
                final ImageView imageView = new ImageView((Context)this);
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                imageView.setBackgroundColor(855638016);
                frameLayout2.addView((View)imageView, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
                final TextView tv2 = this.tv(11.0f, -419430401, false);
                tv2.setText((CharSequence)this.movieLabel(wpItem.label));
                tv2.setSingleLine(true);
                tv2.setGravity(17);
                tv2.setEllipsize(TextUtils.TruncateAt.END);
                tv2.setBackgroundColor(-1728053248);
                tv2.setPadding(this.p(4), this.p(3), this.p(4), this.p(3));
                frameLayout2.addView((View)tv2, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -2, 80));
                final LinearLayout.LayoutParams linearLayout_LayoutParams2 = new LinearLayout.LayoutParams(this.wpItemW + this.p(12), this.wpItemH + this.p(12));
                linearLayout_LayoutParams2.rightMargin = this.p(20);
                this.wpRow.addView((View)frameLayout2, (ViewGroup.LayoutParams)linearLayout_LayoutParams2);
                this.movieThumbViews.add(imageView);
            }
            this.loadMovieThumbs();
        }
        else {
            final FrameLayout frameLayout3 = new FrameLayout((Context)this);
            frameLayout3.setPadding(this.p(6), this.p(6), this.p(6), this.p(6));
            frameLayout3.setBackground(this.makeThumbBg());
            final LinearLayout linearLayout = new LinearLayout((Context)this);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(17);
            final TextView tv3 = this.tv(15.0f, -419430401, true);
            tv3.setText((CharSequence)"\u52a8\u6001\u58c1\u7eb8");
            tv3.setGravity(17);
            linearLayout.addView((View)tv3);
            final TextView tv4 = this.tv(11.0f, -855638017, false);
            tv4.setText((CharSequence)(this.movieItems.size() + " \u4e2a\u89c6\u9891"));
            tv4.setGravity(17);
            final LinearLayout.LayoutParams linearLayout_LayoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            linearLayout_LayoutParams3.topMargin = this.p(6);
            linearLayout.addView((View)tv4, (ViewGroup.LayoutParams)linearLayout_LayoutParams3);
            frameLayout3.addView((View)linearLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
            final LinearLayout.LayoutParams linearLayout_LayoutParams4 = new LinearLayout.LayoutParams(this.wpItemW + this.p(12), this.wpItemH + this.p(12));
            linearLayout_LayoutParams4.rightMargin = this.p(20);
            this.wpRow.addView((View)frameLayout3, (ViewGroup.LayoutParams)linearLayout_LayoutParams4);
            while (i < this.staticItems.size()) {
                final ImageView imageView2 = new ImageView((Context)this);
                imageView2.setPadding(this.p(6), this.p(6), this.p(6), this.p(6));
                imageView2.setBackground(this.makeThumbBg());
                final LinearLayout.LayoutParams linearLayout_LayoutParams5 = new LinearLayout.LayoutParams(this.wpItemW + this.p(12), this.wpItemH + this.p(12));
                linearLayout_LayoutParams5.rightMargin = this.p(20);
                this.wpRow.addView((View)imageView2, (ViewGroup.LayoutParams)linearLayout_LayoutParams5);
                ++i;
            }
            this.loadWallpaperThumbs(this.wpItemW, this.wpItemH);
        }
        this.refreshWpSel();
    }
    
    private void centerLockScroll(final HorizontalScrollView horizontalScrollView, final View view, final View view2) {
        final int width = horizontalScrollView.getWidth();
        final int width2 = view.getWidth();
        if (width > 0 && width2 > width) {
            final int n = view2.getLeft() + view2.getWidth() / 2 - width / 2;
            final int n2 = width2 - width;
            int n3;
            if ((n3 = n) < 0) {
                n3 = 0;
            }
            if (n3 > n2) {
                n3 = n2;
            }
            horizontalScrollView.smoothScrollTo(n3, 0);
            return;
        }
        horizontalScrollView.smoothScrollTo(0, 0);
    }
    
    private void clearMovieCache() {
        ++this.movieThumbGen;
        this.movieThumbCache.clear();
        final File[] listFiles = this.movieThumbDir().listFiles();
        int i;
        if (listFiles != null) {
            final int length = listFiles.length;
            int n = 0;
            int n2 = 0;
            while (true) {
                i = n2;
                if (n >= length) {
                    break;
                }
                final File file = listFiles[n];
                int n3 = n2;
                if (file.isFile()) {
                    n3 = n2;
                    if (file.delete()) {
                        n3 = n2 + 1;
                    }
                }
                ++n;
                n2 = n3;
            }
        }
        else {
            i = 0;
        }
        final Iterator<ImageView> iterator = this.movieThumbViews.iterator();
        while (iterator.hasNext()) {
            iterator.next().setImageDrawable((Drawable)null);
        }
        Toast.makeText((Context)this, (CharSequence)("\u5df2\u6e05\u9664 " + i + " \u4e2a\u52a8\u6001\u58c1\u7eb8\u7f13\u5b58"), 0).show();
    }
    
    private void closeAllApps() {
        this.handler.removeCallbacks(this.drawerLongPress);
        this.hideDrawerUninstall(this.drawerLongPressFired = false);
        this.drawerCell = null;
        this.allAppsOverlay.setVisibility(8);
        this.appScroll.setDescendantFocusability(131072);
        this.sourceColumn.setDescendantFocusability(131072);
        if (!this.appCards.isEmpty()) {
            final List<View> appCards = this.appCards;
            appCards.get(appCards.size() - 1).requestFocus();
        }
    }
    
    private void closeDesktopSettings() {
        ++this.wpThumbGen;
        this.handler.removeCallbacks(this.okLongPress);
        this.okLongPressFired = false;
        this.okUpConsumed = false;
        if (this.appSortMode) {
            this.appSortMode = false;
            final TextView appHint = this.appHint;
            if (appHint != null) {
                appHint.setText((CharSequence)"\u4e0a\u4e0b\u952e\u9009\u62e9\uff0cOK \u663e\u793a/\u9690\u85cf\uff0c\u957f\u6309 OK \u6392\u5e8f\uff0c\u5de6\u53f3\u952e\u56de\u6807\u7b7e\u680f");
            }
        }
        this.wpOverlay.setVisibility(8);
        if (!this.allApps.isEmpty()) {
            this.buildAppRow(this.visibleApps());
        }
        if (this.videoSource.length() > 0) {
            this.startVideoWallpaper(new File(this.videoSource));
        }
    }
    
    private Bitmap decodeStatic(final WpItem wpItem, final int n, final int n2) {
        if (wpItem == null) {
            return null;
        }
        try {
            final InputStream openStatic = this.openStatic(wpItem);
            final BitmapFactory.Options bitmapFactory_Options = new BitmapFactory.Options();
            int inSampleSize = 1;
            bitmapFactory_Options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(openStatic, (Rect)null, bitmapFactory_Options);
            openStatic.close();
            while (true) {
                final int outWidth = bitmapFactory_Options.outWidth;
                final int n3 = inSampleSize * 2;
                if (outWidth / n3 < n || bitmapFactory_Options.outHeight / n3 < n2) {
                    break;
                }
                inSampleSize = n3;
            }
            final InputStream openStatic2 = this.openStatic(wpItem);
            final BitmapFactory.Options bitmapFactory_Options2 = new BitmapFactory.Options();
            bitmapFactory_Options2.inSampleSize = inSampleSize;
            final Bitmap decodeStream = BitmapFactory.decodeStream(openStatic2, (Rect)null, bitmapFactory_Options2);
            openStatic2.close();
            return decodeStream;
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    private int dockIconDp() {
        return this.getSharedPreferences("launcher", 0).getInt("dock_icon", 64);
    }
    
    private boolean dockLabelsEnabled() {
        return this.getSharedPreferences("launcher", 0).getBoolean("dock_labels", true);
    }
    
    private void ensureDir(final File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
    }
    
    private void enterAppSortMode() {
        if (!this.appSortMode && !this.allApps.isEmpty()) {
            this.appSortMode = true;
            this.appSortStartIndex = this.appCfgIndex;
            this.appOrderBackup.clear();
            this.appOrderBackup.addAll(this.allApps);
            final TextView appHint = this.appHint;
            if (appHint != null) {
                appHint.setText((CharSequence)"\u6392\u5e8f\u6a21\u5f0f\uff1a\u4e0a\u4e0b\u952e\u79fb\u52a8\uff0cOK \u4fdd\u5b58\uff0c\u8fd4\u56de\u53d6\u6d88");
            }
            this.buildAppCfgList();
        }
    }
    
    private void enterSettingsContent() {
        if (this.settingsTab == 0 && this.wpRow.getChildCount() == 0) {
            return;
        }
        this.settingsZone = 1;
        this.refreshTabs();
        final int settingsTab = this.settingsTab;
        if (settingsTab == 0) {
            this.wpCacheFocus = false;
            this.refreshWpSel();
        }
        else if (settingsTab == 1) {
            final int appCfgIndex = this.appCfgIndex;
            if (appCfgIndex < 0 || appCfgIndex >= this.appCfgList.getChildCount()) {
                this.appCfgIndex = 0;
            }
            this.refreshAppCfgSel();
        }
        else if (settingsTab == 3) {
            this.refreshLockRow();
        }
        else {
            this.refreshDockRow();
        }
    }
    
    private void exitAppSortMode(final boolean b) {
        if (!this.appSortMode) {
            return;
        }
        this.appSortMode = false;
        if (!b) {
            this.allApps.clear();
            this.allApps.addAll(this.appOrderBackup);
            this.appCfgIndex = Math.max(0, Math.min(this.appSortStartIndex, this.allApps.size() - 1));
            this.persistAppConfig();
        }
        final TextView appHint = this.appHint;
        if (appHint != null) {
            appHint.setText((CharSequence)"\u4e0a\u4e0b\u952e\u9009\u62e9\uff0cOK \u663e\u793a/\u9690\u85cf\uff0c\u957f\u6309 OK \u6392\u5e8f\uff0c\u5de6\u53f3\u952e\u56de\u6807\u7b7e\u680f");
        }
        this.buildAppCfgList();
    }
    
    // 用 MediaCodec 硬解码首帧，拿到视频原始分辨率（MediaMetadataRetriever 在部分电视只返回缩略帧）
    private Bitmap extractHdMovieFrame(final WpItem wpItem, final int targetW, final int targetH) {
        if (wpItem == null || wpItem.file == null) {
            return null;
        }
        MediaExtractor extractor = null;
        MediaCodec codec = null;
        ImageReader reader = null;
        try {
            extractor = new MediaExtractor();
            extractor.setDataSource(wpItem.file.getAbsolutePath());
            int track = -1;
            MediaFormat fmt = null;
            for (int i = 0; i < extractor.getTrackCount(); ++i) {
                final MediaFormat f = extractor.getTrackFormat(i);
                final String mime = f.getString(MediaFormat.KEY_MIME);
                if (mime != null && mime.startsWith("video/")) {
                    track = i;
                    fmt = f;
                    break;
                }
            }
            if (fmt == null || track < 0) {
                return null;
            }
            final int srcWidth = fmt.getInteger(MediaFormat.KEY_WIDTH);
            final int srcHeight = fmt.getInteger(MediaFormat.KEY_HEIGHT);
            if (srcWidth <= 0 || srcHeight <= 0) {
                return null;
            }
            // 目标尺寸传 0 表示使用视频原始分辨率（4K 视频即 3840x2160，不缩放）
            final int outW = (targetW > 0 && targetH > 0) ? targetW : srcWidth;
            final int outH = (targetW > 0 && targetH > 0) ? targetH : srcHeight;
            extractor.selectTrack(track);
            reader = ImageReader.newInstance(srcWidth, srcHeight, 35, 2);
            final String mime = fmt.getString(MediaFormat.KEY_MIME);
            // 优先选软件解码器：硬解通常已被正在播放的动态壁纸占用，第二个实例会 start failed
            String swName = null;
            try {
                final MediaCodecInfo[] infos = new MediaCodecList(0).getCodecInfos();
                for (final MediaCodecInfo ci : infos) {
                    if (ci.isEncoder()) continue;
                    final String n = ci.getName();
                    if (n.contains("google") || n.contains("software")) {
                        final String[] types = ci.getSupportedTypes();
                        if (types != null) {
                            for (final String t : types) {
                                if (t.equalsIgnoreCase(mime)) { swName = n; break; }
                            }
                        }
                    }
                    if (swName != null) break;
                }
            }
            catch (final Exception ignored) {}
            codec = swName != null ? MediaCodec.createByCodecName(swName) : MediaCodec.createDecoderByType(mime);
            codec.configure(fmt, reader.getSurface(), null, 0);
            codec.start();
            final MediaCodec.BufferInfo info = new MediaCodec.BufferInfo();
            final ByteBuffer[] inputs = codec.getInputBuffers();
            boolean inputDone = false;
            Bitmap out = null;
            final long deadline = System.nanoTime() + 5000000000L;
            while (System.nanoTime() < deadline && out == null) {
                if (!inputDone) {
                    final int inIndex = codec.dequeueInputBuffer(100000L);
                    if (inIndex >= 0) {
                        inputs[inIndex].clear();
                        final int size = extractor.readSampleData(inputs[inIndex], 0);
                        if (size < 0) {
                            codec.queueInputBuffer(inIndex, 0, 0, 0L, 4);
                            inputDone = true;
                        }
                        else {
                            codec.queueInputBuffer(inIndex, 0, size, extractor.getSampleTime(), 0);
                            extractor.advance();
                        }
                    }
                }
                final int outIndex = codec.dequeueOutputBuffer(info, 100000L);
                if (outIndex >= 0) {
                    codec.releaseOutputBuffer(outIndex, true);
                    final Image image = reader.acquireLatestImage();
                    if (image != null) {
                        try {
                            out = this.yuv420ToBitmap(image, outW, outH);
                        }
                        finally {
                            image.close();
                        }
                    }
                }
            }
            if (out == null) {
                return null;
            }
            android.util.Log.d("QingLauncher", "hdFrame " + srcWidth + "x" + srcHeight + " -> " + outW + "x" + outH);
            if (out.getWidth() == outW && out.getHeight() == outH) {
                return out;
            }
            final Bitmap scaled = Bitmap.createScaledBitmap(out, outW, outH, true);
            if (scaled != out) {
                out.recycle();
            }
            return scaled;
        }
        catch (final Throwable ex) {
            android.util.Log.w("QingLauncher", "hdFrame failed: " + ex);
            return null;
        }
        finally {
            if (codec != null) {
                try { codec.stop(); } catch (final Exception ex) {}
                try { codec.release(); } catch (final Exception ex) {}
            }
            if (reader != null) {
                try { reader.close(); } catch (final Exception ex) {}
            }
            if (extractor != null) {
                try { extractor.release(); } catch (final Exception ex) {}
            }
        }
    }
    
    private Bitmap yuv420ToBitmap(final Image image, final int outW, final int outH) {
        final Image.Plane[] planes = image.getPlanes();
        if (planes == null || planes.length < 3) {
            return null;
        }
        final int w = image.getWidth();
        final int h = image.getHeight();
        final Image.Plane yPlane = planes[0];
        final Image.Plane uPlane = planes[1];
        final Image.Plane vPlane = planes[2];
        final ByteBuffer yBuf = yPlane.getBuffer();
        final ByteBuffer uBuf = uPlane.getBuffer();
        final ByteBuffer vBuf = vPlane.getBuffer();
        final int yRow = yPlane.getRowStride();
        final int uRow = uPlane.getRowStride();
        final int vRow = vPlane.getRowStride();
        final int uPix = uPlane.getPixelStride();
        final int vPix = vPlane.getPixelStride();
        final int[] argb = new int[outW * outH];
        for (int j = 0; j < outH; ++j) {
            final int srcY = j * h / outH;
            final int yOff = srcY * yRow;
            final int uvOff = (srcY / 2) * uRow;
            for (int i = 0; i < outW; ++i) {
                final int srcX = i * w / outW;
                final int yy = (yBuf.get(yOff + srcX) & 0xFF) - 16;
                final int u = (uBuf.get(uvOff + (srcX / 2) * uPix) & 0xFF) - 128;
                final int v = (vBuf.get(uvOff + (srcX / 2) * vPix) & 0xFF) - 128;
                int r = (298 * yy + 409 * v + 128) >> 8;
                int g = (298 * yy - 100 * u - 208 * v + 128) >> 8;
                int b = (298 * yy + 516 * u + 128) >> 8;
                if (r < 0) r = 0; else if (r > 255) r = 255;
                if (g < 0) g = 0; else if (g > 255) g = 255;
                if (b < 0) b = 0; else if (b > 255) b = 255;
                argb[j * outW + i] = (0xFF000000 | (r << 16) | (g << 8) | b);
            }
        }
        return Bitmap.createBitmap(argb, outW, outH, Bitmap.Config.ARGB_8888);
    }
    
    private Bitmap extractMovieFrame(final WpItem wpItem, final int n, final int n2) {
        if (wpItem != null) {
            if (wpItem.file != null) {
                final MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(wpItem.file.getAbsolutePath());
                    // 请求原始分辨率帧（API 27+），避免只拿到低清缩略帧；低版本反射失败则忽略
                    try {
                        final java.lang.reflect.Method m = MediaMetadataRetriever.class.getMethod("setScaleMode", int.class);
                        m.invoke(mediaMetadataRetriever, 1);
                    }
                    catch (final Exception ignored) {}
                    Bitmap best = null;
                    // 同时尝试 1 秒处与首帧，取分辨率最高的一帧（首帧常偏糊或偏黑）
                    final long[] times = { 1000000L, 0L };
                    for (final long t : times) {
                        Bitmap frame = null;
                        try {
                            frame = mediaMetadataRetriever.getFrameAtTime(t, 3);
                        }
                        catch (final Exception ignored) {}
                        if (frame == null) {
                            try {
                                frame = mediaMetadataRetriever.getFrameAtTime(t);
                            }
                            catch (final Exception ignored) {}
                        }
                        if (frame != null) {
                            if (best == null || frame.getWidth() > best.getWidth()) {
                                if (best != null) best.recycle();
                                best = frame;
                            }
                            else {
                                frame.recycle();
                            }
                        }
                        if (best != null && best.getWidth() >= n) {
                            break;
                        }
                    }
                    if (best == null) {
                        return null;
                    }
                    android.util.Log.d("QingLauncher", "extractFrame raw=" + best.getWidth() + "x" + best.getHeight() + " -> " + n + "x" + n2);
                    if (best.getWidth() == n && best.getHeight() == n2) {
                        return best;
                    }
                    final Bitmap scaledBitmap = Bitmap.createScaledBitmap(best, n, n2, true);
                    if (scaledBitmap != best) {
                        best.recycle();
                    }
                    return scaledBitmap;
                }
                catch (final Exception ex) {
                    return null;
                }
                finally {
                    try {
                        mediaMetadataRetriever.release();
                    }
                    catch (final Exception ex2) {}
                }
            }
        }
        return null;
    }
    
    private WpItem findMovie(final String anObject) {
        for (final WpItem wpItem : this.movieItems) {
            if (wpItem.source.equals(anObject)) {
                return wpItem;
            }
        }
        return null;
    }
    
    private WpItem findStatic(final String anObject) {
        for (final WpItem wpItem : this.staticItems) {
            if (wpItem.source.equals(anObject)) {
                return wpItem;
            }
        }
        return null;
    }
    
    private void hideDrawerUninstall(final boolean b) {
        final DrawerItem drawerUninstallItem = this.drawerUninstallItem;
        if (drawerUninstallItem == null) {
            return;
        }
        this.drawerUninstallItem = null;
        drawerUninstallItem.uninstall.setVisibility(8);
        if (b) {
            drawerUninstallItem.cell.requestFocus();
        }
    }
    
    private int indexOfMovie(final String anObject) {
        for (int i = 0; i < this.movieItems.size(); ++i) {
            if (this.movieItems.get(i).source.equals(anObject)) {
                return i;
            }
        }
        return -1;
    }
    
    private int indexOfStatic(final String anObject) {
        for (int i = 0; i < this.staticItems.size(); ++i) {
            if (this.staticItems.get(i).source.equals(anObject)) {
                return i;
            }
        }
        return -1;
    }
    
    private boolean isImageFile(String lowerCase) {
        lowerCase = lowerCase.toLowerCase(Locale.US);
        return lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".webp") || lowerCase.endsWith(".bmp");
    }
    
    private boolean isVideoFile(String lowerCase) {
        lowerCase = lowerCase.toLowerCase(Locale.US);
        return lowerCase.endsWith(".mp4") || lowerCase.endsWith(".mkv") || lowerCase.endsWith(".webm") || lowerCase.endsWith(".avi") || lowerCase.endsWith(".mov") || lowerCase.endsWith(".ts") || lowerCase.endsWith(".3gp") || lowerCase.endsWith(".m4v");
    }
    
    private void launchApp(final ComponentName component) {
        try {
            final Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setComponent(component);
            intent.addFlags(270532608);
            this.startActivity(intent);
        }
        catch (final Exception ex) {
            Toast.makeText((Context)this, (CharSequence)"\u65e0\u6cd5\u542f\u52a8\u5e94\u7528", 0).show();
        }
    }
    
    private void launchDrawerApp(final View view) {
        for (final DrawerItem drawerItem : this.drawerItems) {
            if (drawerItem.cell == view) {
                this.launchApp(drawerItem.app.component);
                this.closeAllApps();
            }
        }
    }
    
    private void loadAppsAsync() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                final List<AppEntry> apps = queryApps();
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        applyAppConfig(apps);
                        buildAppRow(visibleApps());
                        // 设置页的显示/隐藏、排序列表也随应用变化刷新（列表视图存在时才重建）
                        if (appCfgList != null) {
                            buildAppCfgList();
                        }
                        // "全部应用"覆盖层正在显示时同步重建网格，卸载/安装后图标即时消失/出现
                        if (allAppsOverlay.getVisibility() == 0) {
                            if (allApps.isEmpty()) {
                                closeAllApps();
                            }
                            else {
                                int focusIndex = 0;
                                for (int k = 0; k < drawerItems.size(); ++k) {
                                    if (drawerItems.get(k).cell.isFocused()) {
                                        focusIndex = k;
                                        break;
                                    }
                                }
                                drawerUninstallItem = null;
                                drawerCell = null;
                                android.util.Log.d("QingLauncher", "rebuild all-apps grid after package change, count=" + allApps.size());
                                buildAllAppsGrid();
                                allAppsHint.setText((CharSequence)("\u5171 " + allApps.size() + " \u4e2a\u5e94\u7528    \u957f\u6309 OK \u5378\u8f7d    \u8fd4\u56de \u5173\u95ed"));
                                final int target = Math.min(focusIndex, drawerItems.size() - 1);
                                if (target >= 0) {
                                    drawerItems.get(target).cell.requestFocus();
                                }
                            }
                        }
                    }
                });
            }
        }).start();
    }
    private void loadMovieThumbs() {
        final int w = this.wpItemW;
        final int h = this.wpItemH;
        final int gen = ++this.movieThumbGen;
        if (this.movieItems.isEmpty()) {
            return;
        }
        final boolean[] done = new boolean[this.movieItems.size()];
        for (int i = 0; i < this.movieItems.size(); ++i) {
            Bitmap bitmap = this.movieThumbCache.get(this.movieItems.get(i).source);
            if (bitmap == null || bitmap.isRecycled()) continue;
            if (i < this.movieThumbViews.size()) {
                this.movieThumbViews.get(i).setImageBitmap(bitmap);
            }
            done[i] = true;
        }
        final List<Integer> pending = new ArrayList<Integer>();
        int sel = this.wpFolderMode ? Math.max(0, Math.min(this.wpSel - 1, this.movieItems.size() - 1)) : 0;
        if (!done[sel]) {
            pending.add(sel);
        }
        for (int i = 0; i < this.movieItems.size(); ++i) {
            if (i != sel && !done[i]) {
                pending.add(i);
            }
        }
        if (pending.isEmpty()) {
            return;
        }
        new Thread(new Runnable() {
            @Override
            public void run() {
                for (int idx : pending) {
                    if (gen != movieThumbGen) return;
                    WpItem item = movieItems.get(idx);
                    Bitmap bmp = loadOrExtractMovieThumb(item, w, h);
                    if (bmp == null) continue;
                    if (gen != movieThumbGen) return;
                    saveMovieThumb(item, bmp);
                    if (!moviePosterFile(item).exists()) {
                        Bitmap poster = extractHdMovieFrame(item, 0, 0);
                        if (poster == null) {
                            poster = extractMovieFrame(item, 1920, 1080);
                        }
                        if (poster != null) {
                            saveMoviePoster(item, poster);
                        }
                    }
                    movieThumbCache.put(item.source, bmp);
                    final Bitmap out = bmp;
                    final int index = idx;
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            if (gen == movieThumbGen && index < movieThumbViews.size()) {
                                movieThumbViews.get(index).setImageBitmap(out);
                            }
                        }
                    });
                }
            }
        }).start();
    }
    private Bitmap loadOrExtractMovieThumb(final WpItem wpItem, final int n, final int n2) {
        final File movieThumbFile = this.movieThumbFile(wpItem);
        if (movieThumbFile.exists()) {
            final Bitmap decodeFile = BitmapFactory.decodeFile(movieThumbFile.getAbsolutePath());
            if (decodeFile != null) {
                return decodeFile;
            }
        }
        return this.extractMovieFrame(wpItem, n, n2);
    }
    
    private void loadWallpaperThumbs(final int itemW, final int itemH) {
        final int gen = ++this.wpThumbGen;
        final int count = this.staticItems.size();
        if (count == 0) {
            return;
        }
        int selStatic = this.wpSel - 1;
        if (selStatic < 0) selStatic = 0;
        if (selStatic >= count) selStatic = count - 1;
        final List<Integer> order = new ArrayList<Integer>();
        order.add(selStatic);
        for (int d = 1; d < count; ++d) {
            if (selStatic + d < count) order.add(selStatic + d);
            if (selStatic - d >= 0) order.add(selStatic - d);
        }
        new Thread(new Runnable() {
            @Override
            public void run() {
                for (int idx : order) {
                    if (gen != wpThumbGen) return;
                    Bitmap th = decodeStatic(staticItems.get(idx), itemW, itemH);
                    if (th != null) {
                        Bitmap scaled = Bitmap.createScaledBitmap(th, itemW, itemH, true);
                        if (scaled != th) th.recycle();
                        th = scaled;
                    }
                    final Bitmap bmp = th;
                    final int index = idx;
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            int child = 1 + index;
                            if (gen != wpThumbGen || child >= wpRow.getChildCount()) return;
                            View v = wpRow.getChildAt(child);
                            if (v instanceof ImageView) {
                                ((ImageView)v).setImageBitmap(bmp);
                            }
                        }
                    });
                }
            }
        }).start();
    }
    private Drawable makeAllAppsIcon() {
        final int p = this.p(this.dockIconDp());
        final Bitmap bitmap = Bitmap.createBitmap(p, p, Bitmap.Config.ARGB_8888);
        final Canvas canvas = new Canvas(bitmap);
        final Paint paint = new Paint(1);
        paint.setColor(-12747811);
        final float n = (float)p;
        final RectF rectF = new RectF(0.0f, 0.0f, n, n);
        final float n2 = 0.22f * n;
        canvas.drawRoundRect(rectF, n2, n2, paint);
        paint.setColor(-1);
        final float n3 = 0.21f * n;
        final float n4 = (n - 2.0f * n3) / 3.0f;
        final float n5 = 0.78f * n4;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                final float n6 = j * n4 + n3;
                final float n7 = i * n4 + n3;
                final RectF rectF2 = new RectF(n6, n7, n6 + n5, n7 + n5);
                final float n8 = 0.2f * n5;
                canvas.drawRoundRect(rectF2, n8, n8, paint);
            }
        }
        return (Drawable)new BitmapDrawable(this.getResources(), bitmap);
    }
    
    private Drawable makeBorder(final int n) {
        final GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setStroke((int)(this.dp * 4.0f), n);
        gradientDrawable.setCornerRadius(this.dp * 10.0f);
        return (Drawable)gradientDrawable;
    }
    
    private Drawable makeCacheBtnBg() {
        final StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[] { 16842913 }, this.makeBorder(-1));
        final GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(this.dp * 10.0f);
        stateListDrawable.addState(new int[0], (Drawable)gradientDrawable);
        return (Drawable)stateListDrawable;
    }
    
    private Drawable makeCardBg() {
        final StateListDrawable stateListDrawable = new StateListDrawable();
        final GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(1308622847);
        gradientDrawable.setCornerRadius(0.0f);
        stateListDrawable.addState(new int[] { 16842908 }, (Drawable)gradientDrawable);
        stateListDrawable.addState(new int[0], (Drawable)new ColorDrawable(0));
        return (Drawable)stateListDrawable;
    }

    // ===== 玻璃质感卡片背景 =====
    // 直角竖条：半透明白磨砂底 + 顶部高光斜面 + 细亮边 + 轻微外发光
    private final Paint glassBasePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint glassSheenPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint glassEdgePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint glassGlowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint glassShadowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);

    private class GlassCardDrawable extends Drawable
    {
        private final boolean focused;
        private final RectF box = new RectF();

        GlassCardDrawable(final boolean focused) {
            this.focused = focused;
            MainActivity.this.glassEdgePaint.setStyle(Paint.Style.STROKE);
        }

        @Override
        protected void onBoundsChange(final Rect bounds) {
            // 卡片本体与控件边界留出安全边距：
            // 焦点卡片会放大到 1.05 倍，若贴着控件边缘绘制，放大后就会溢出控件边界，
            // 第一行/第一列卡片最外圈的边框会被裁掉（向上约 4dp、向左约 2dp）
            final float insetLeft = MainActivity.this.p(7);
            final float insetRight = MainActivity.this.p(7);
            final float insetTop = MainActivity.this.p(6);
            final float insetBottom = MainActivity.this.p(16);
            this.box.set(bounds.left + insetLeft, bounds.top + insetTop,
                    bounds.right - insetRight, bounds.bottom - insetBottom);
        }

        @Override
        public void draw(final Canvas canvas) {
            if (this.box.isEmpty()) {
                return;
            }
            // 投影：多层向右下偏移堆叠，浓度靠近卡片处最重，向外快速衰减
            // 偏移量控制在卡片内缩留出的空间内，避免投影溢出控件被裁
            final int layers = 5;
            for (int i = layers; i >= 1; --i) {
                final float dx = i * MainActivity.this.p(1) * 1.2f;
                final float dy = i * MainActivity.this.p(1) * 1.2f;
                final int alpha = (this.focused ? 34 : 26) / i;
                MainActivity.this.glassShadowPaint.setColor(Color.argb(alpha, 22, 28, 40));
                final RectF shadowRect = new RectF(this.box.left + dx * 0.4f, this.box.top + dy * 0.6f,
                        this.box.right + dx, this.box.bottom + dy);
                canvas.drawRect(shadowRect, MainActivity.this.glassShadowPaint);
            }
            // 白色磨砂玻璃底（两种状态共用）
            MainActivity.this.glassBasePaint.setShader(new LinearGradient(0.0f, this.box.top, 0.0f, this.box.bottom,
                    new int[] { 0xC9FFFFFF, 0xA6FFFFFF }, null, Shader.TileMode.CLAMP));
            canvas.drawRect(this.box, MainActivity.this.glassBasePaint);
            // 斜向高光：模拟玻璃顶面反射
            MainActivity.this.glassSheenPaint.setShader(new LinearGradient(this.box.left, this.box.top, this.box.right, this.box.bottom,
                    new int[] { 0x66FFFFFF, 0x00FFFFFF, 0x22FFFFFF },
                    new float[] { 0.0f, 0.5f, 1.0f }, Shader.TileMode.CLAMP));
            canvas.drawRect(this.box, MainActivity.this.glassSheenPaint);
            if (this.focused) {
                // 选中态：蓝底比卡片边框内缩一圈，外圈仍露出玻璃底与细边
                final float inset = MainActivity.this.p(7);
                final RectF blueRect = new RectF(this.box.left + inset, this.box.top + inset,
                        this.box.right - inset, this.box.bottom - inset);
                MainActivity.this.glassBasePaint.setShader(new LinearGradient(0.0f, blueRect.top, 0.0f, blueRect.bottom,
                        new int[] { 0xFF3E7BEC, 0xFF2A5FC8 }, null, Shader.TileMode.CLAMP));
                canvas.drawRect(blueRect, MainActivity.this.glassBasePaint);
                // 顶部斜向高光，保留玻璃反射感
                MainActivity.this.glassSheenPaint.setShader(new LinearGradient(blueRect.left, blueRect.top, blueRect.right, blueRect.bottom,
                        new int[] { 0x3AFFFFFF, 0x00FFFFFF, 0x1AFFFFFF },
                        new float[] { 0.0f, 0.55f, 1.0f }, Shader.TileMode.CLAMP));
                canvas.drawRect(blueRect, MainActivity.this.glassSheenPaint);
                // 内缩蓝块自身的细描边
                MainActivity.this.glassEdgePaint.setStrokeWidth(Math.max(1, MainActivity.this.p(1)));
                MainActivity.this.glassEdgePaint.setColor(0x809FC6FF);
                canvas.drawRect(blueRect, MainActivity.this.glassEdgePaint);
            }
            // 统一 1px 灰色细边
            MainActivity.this.glassEdgePaint.setStrokeWidth(Math.max(1, MainActivity.this.p(1)));
            MainActivity.this.glassEdgePaint.setColor(this.focused ? 0x66203040 : 0x4D6E7A8C);
            canvas.drawRect(this.box, MainActivity.this.glassEdgePaint);
        }

        @Override
        public void setAlpha(final int alpha) {}

        @Override
        public void setColorFilter(final ColorFilter colorFilter) {}

        @Override
        public int getOpacity() {
            return android.graphics.PixelFormat.TRANSLUCENT;
        }
    }

    private Drawable makeGlassCardBg() {
        final StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[] { 16842908 }, (Drawable)new GlassCardDrawable(true));
        stateListDrawable.addState(new int[0], (Drawable)new GlassCardDrawable(false));
        return (Drawable)stateListDrawable;
    }

    private Drawable makeDockCardBg() {
        final StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[] { 16842908 }, (Drawable)new InsetDrawable((Drawable)new ColorDrawable(-13734952), this.p(2), this.p(2), this.p(4), this.p(2)));
        stateListDrawable.addState(new int[0], (Drawable)new ColorDrawable(0));
        return (Drawable)stateListDrawable;
    }
    
    private Drawable makeGlassBg() {
        final GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[] { 1090519039, 620756991 });
        gradientDrawable.setCornerRadius(0.0f);
        gradientDrawable.setStroke(Math.max(1, (int)this.dp), 1509949439);
        return (Drawable)gradientDrawable;
    }
    
    private Drawable makeItemBg() {
        final StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[] { 16842908 }, (Drawable)new InsetDrawable((Drawable)new ColorDrawable(-13734952), this.p(2), this.p(2), this.p(4), this.p(2)));
        stateListDrawable.addState(new int[0], (Drawable)new ColorDrawable(0));
        return (Drawable)stateListDrawable;
    }
    
    private Drawable makeSelBg() {
        return this.makeSelBg(-13734952);
    }
    
    private Drawable makeSelBg(final int n) {
        final StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[] { 16842913 }, (Drawable)new InsetDrawable((Drawable)new ColorDrawable(n), this.p(2), this.p(2), this.p(2), this.p(2)));
        stateListDrawable.addState(new int[0], (Drawable)new ColorDrawable(0));
        return (Drawable)stateListDrawable;
    }
    
    // 锁屏数字键专用背景：选中的键有明显高亮（响应 state_activated）
    private Drawable makeLockKeyBg() {
        final float radius = (float)this.p(10);
        final GradientDrawable active = new GradientDrawable();
        active.setShape(GradientDrawable.RECTANGLE);
        active.setCornerRadius(radius);
        active.setColor(0xFF2979FF);
        final GradientDrawable pressed = new GradientDrawable();
        pressed.setShape(GradientDrawable.RECTANGLE);
        pressed.setCornerRadius(radius);
        pressed.setColor(0xFF1E64D8);
        final GradientDrawable normal = new GradientDrawable();
        normal.setShape(GradientDrawable.RECTANGLE);
        normal.setCornerRadius(radius);
        normal.setColor(0xFF333333);
        final StateListDrawable d = new StateListDrawable();
        d.addState(new int[] { android.R.attr.state_pressed }, (Drawable)pressed);
        d.addState(new int[] { android.R.attr.state_activated }, (Drawable)active);
        d.addState(new int[0], (Drawable)normal);
        return (Drawable)d;
    }
    
    // 锁屏设置行背景：选中行亮蓝高亮，未选中透明（响应 state_activated）
    private Drawable makeLockRowBg() {
        final float radius = (float)this.p(8);
        final GradientDrawable active = new GradientDrawable();
        active.setShape(GradientDrawable.RECTANGLE);
        active.setCornerRadius(radius);
        active.setColor(0xFF2979FF);
        final GradientDrawable pressed = new GradientDrawable();
        pressed.setShape(GradientDrawable.RECTANGLE);
        pressed.setCornerRadius(radius);
        pressed.setColor(0xFF1E64D8);
        final StateListDrawable d = new StateListDrawable();
        d.addState(new int[] { android.R.attr.state_pressed }, (Drawable)pressed);
        d.addState(new int[] { android.R.attr.state_activated }, (Drawable)active);
        d.addState(new int[0], (Drawable)new ColorDrawable(0));
        return (Drawable)d;
    }
    
    private Drawable makeSourceIcon(final String anObject) {
        final int p = this.p(14);
        final Bitmap bitmap = Bitmap.createBitmap(p, p, Bitmap.Config.ARGB_8888);
        final Canvas canvas = new Canvas(bitmap);
        final Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(Math.max(1.5f, this.dp));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setShadowLayer(1.0f, 1.0f, 1.0f, -16777216);
        final float n = (float)p;
        if ("hdmi".equals(anObject)) {
            final Path path = new Path();
            final float n2 = 0.35f * n;
            path.moveTo(0.15f * n, n2);
            path.lineTo(0.85f * n, n2);
            final float n3 = 0.72f * n;
            path.lineTo(n3, n3);
            path.lineTo(0.28f * n, n3);
            path.close();
            canvas.drawPath(path, paint);
            final float n4 = n * 0.4f;
            final float n5 = n * 0.9f;
            canvas.drawLine(n4, n3, n4, n5, paint);
            final float n6 = n * 0.6f;
            canvas.drawLine(n6, n3, n6, n5, paint);
        }
        else if ("tv".equals(anObject)) {
            final float n7 = n * 0.12f;
            final float n8 = n * 0.38f;
            final RectF rectF = new RectF(n7, n8, 0.88f * n, 0.85f * n);
            final float n9 = 0.08f * n;
            canvas.drawRoundRect(rectF, n9, n9, paint);
            final float n10 = n * 0.5f;
            canvas.drawLine(n10, n8, n * 0.28f, n7, paint);
            canvas.drawLine(n10, n8, n * 0.72f, n7, paint);
        }
        else if ("av".equals(anObject)) {
            paint.setStyle(Paint.Style.FILL);
            for (int i = 0; i < 3; ++i) {
                paint.setColor((new int[] { -10929, -1, -1092784 })[i]);
                canvas.drawCircle((i * 0.28f + 0.22f) * n, n * 0.5f, 0.13f * n, paint);
            }
        }
        else {
            final float n11 = n * 0.5f;
            final float n12 = n * 0.85f;
            final float n13 = n * 0.45f;
            canvas.drawLine(n11, n12, n11, n13, paint);
            final float n14 = n * 0.3f;
            final float n15 = n * 0.25f;
            final float n16 = n * 0.7f;
            final float n17 = n * 0.65f;
            canvas.drawArc(new RectF(n14, n15, n16, n17), -90.0f, 90.0f, false, paint);
            canvas.drawArc(new RectF(n14, n15, n16, n17), 90.0f, 90.0f, false, paint);
            final float n18 = 0.1f * n;
            final float n19 = n * 0.05f;
            final float n20 = n * 0.9f;
            canvas.drawArc(new RectF(n18, n19, n20, n12), -90.0f, 90.0f, false, paint);
            canvas.drawArc(new RectF(n18, n19, n20, n12), 90.0f, 90.0f, false, paint);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(n11, n13, n * 0.07f, paint);
        }
        return (Drawable)new BitmapDrawable(this.getResources(), bitmap);
    }
    
    private Drawable makeTabBg(final boolean b, final boolean b2) {
        // b：焦点在标签栏；b2：该标签是当前页
        // 当前页恒为蓝底（焦点移到内容区时也能看出所在页），焦点在标签栏时边框更亮
        final GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.p(5));
        final int max = Math.max(1, (int)this.dp);
        if (b2) {
            gradientDrawable.setColor(0xFF2E7CD8);
            gradientDrawable.setStroke(max, b ? -1 : 0x66FFFFFF);
        }
        else {
            gradientDrawable.setColor(0x1AFFFFFF);
            gradientDrawable.setStroke(max, 0x33FFFFFF);
        }
        return (Drawable)gradientDrawable;
    }
    
    // ===== 桌面设置页：玻璃卡片样式 =====
    // 未选中：磨砂玻璃卡片（白 10% 底 + 白 20% 细边 + 圆角）
    // 选中  ：蓝色实底（与 Dock 栏选中的 #2E6BD8 同一色系），不再用高亮边框
    private Drawable makeSettingCardBg() {
        final GradientDrawable normal = new GradientDrawable();
        normal.setShape(GradientDrawable.RECTANGLE);
        normal.setCornerRadius(this.p(11));
        normal.setColor(0x1AFFFFFF);
        normal.setStroke(Math.max(1, (int)this.dp), 0x33FFFFFF);
        final GradientDrawable active = new GradientDrawable();
        active.setShape(GradientDrawable.RECTANGLE);
        active.setCornerRadius(this.p(11));
        active.setColor(0xFF2E6BD8);
        active.setStroke(Math.max(1, (int)this.dp), 0x66FFFFFF);
        final StateListDrawable d = new StateListDrawable();
        d.addState(new int[] { android.R.attr.state_selected }, (Drawable)active);
        d.addState(new int[0], (Drawable)normal);
        return (Drawable)d;
    }

    // 设置项文字颜色随选中态切换（选中=白字，未选中=浅灰白字）
    private ColorStateList makeSettingTextColor(final int normal, final int selected) {
        return new ColorStateList(new int[][] {
            new int[] { android.R.attr.state_selected },
            new int[] { }
        }, new int[] { selected, normal });
    }

    // 设置项右侧数值胶囊（步进器底板）
    private Drawable makeValueChipBg() {
        final GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.RECTANGLE);
        g.setColor(0x38000000);
        g.setCornerRadius(this.p(14));
        g.setStroke(Math.max(1, (int)this.dp), 0x4DFFFFFF);
        return (Drawable)g;
    }

    // 开关控件：轨道 + 白色滑块（滑块用子视图实现，位置准确）
    private Drawable makeSwitchTrackBg(final boolean on) {
        final GradientDrawable track = new GradientDrawable();
        track.setShape(GradientDrawable.RECTANGLE);
        track.setCornerRadius(this.p(11));
        track.setColor(on ? 0xFF4C8DFF : 0x33FFFFFF);
        track.setStroke(Math.max(1, (int)this.dp), 0x4DFFFFFF);
        return (Drawable)track;
    }

    private Drawable makeSwitchKnobBg() {
        final GradientDrawable knob = new GradientDrawable();
        knob.setShape(GradientDrawable.OVAL);
        knob.setColor(0xFFFFFFFF);
        return (Drawable)knob;
    }

    private FrameLayout.LayoutParams switchKnobLp(final boolean on) {
        final FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(this.p(16), this.p(16));
        // on：滑块靠右；off：滑块靠左
        lp.gravity = on ? (5 | 16) : (3 | 16);
        if (on) {
            lp.rightMargin = this.p(3);
        }
        else {
            lp.leftMargin = this.p(3);
        }
        return lp;
    }

    private View buildSwitchView(final boolean on) {
        final FrameLayout track = new FrameLayout((Context)this);
        track.setBackground(this.makeSwitchTrackBg(on));
        final View knob = new View((Context)this);
        knob.setBackground(this.makeSwitchKnobBg());
        ((ViewGroup)track).addView((View)knob, (ViewGroup.LayoutParams)this.switchKnobLp(on));
        return (View)track;
    }

    private void updateSwitchView(final View track, final boolean on) {
        if (track == null) {
            return;
        }
        track.setBackground(this.makeSwitchTrackBg(on));
        ((ViewGroup)track).removeAllViews();
        final View knob = new View((Context)this);
        knob.setBackground(this.makeSwitchKnobBg());
        ((ViewGroup)track).addView((View)knob, (ViewGroup.LayoutParams)this.switchKnobLp(on));
    }

    // 次要按钮（清除动态壁纸缓存）
    private Drawable makeGhostBtnBg() {
        final GradientDrawable normal = new GradientDrawable();
        normal.setShape(GradientDrawable.RECTANGLE);
        normal.setCornerRadius(this.p(8));
        normal.setColor(0x1AFFFFFF);
        normal.setStroke(Math.max(1, (int)this.dp), 0x42FFFFFF);
        final GradientDrawable active = new GradientDrawable();
        active.setShape(GradientDrawable.RECTANGLE);
        active.setCornerRadius(this.p(8));
        active.setColor(0x33FFFFFF);
        active.setStroke(Math.max(1, (int)this.dp), 0x99FFFFFF);
        final StateListDrawable d = new StateListDrawable();
        d.addState(new int[] { android.R.attr.state_selected }, (Drawable)active);
        d.addState(new int[0], (Drawable)normal);
        return (Drawable)d;
    }

    // 壁纸缩略图卡片：玻璃底 + 细边，选中时 2px 蓝边
    private Drawable makeThumbBg() {
        final GradientDrawable normal = new GradientDrawable();
        normal.setShape(GradientDrawable.RECTANGLE);
        normal.setCornerRadius(this.p(9));
        normal.setColor(0x14FFFFFF);
        normal.setStroke(Math.max(1, (int)this.dp), 0x33FFFFFF);
        final GradientDrawable active = new GradientDrawable();
        active.setShape(GradientDrawable.RECTANGLE);
        active.setCornerRadius(this.p(9));
        active.setColor(0x1AFFFFFF);
        active.setStroke(Math.max(1, (int)this.p(2)), 0xFF2E6BD8);
        final StateListDrawable d = new StateListDrawable();
        d.addState(new int[] { android.R.attr.state_selected }, (Drawable)active);
        d.addState(new int[0], (Drawable)normal);
        return (Drawable)d;
    }
    
    private Drawable makeUninstallBg() {
        final StateListDrawable stateListDrawable = new StateListDrawable();
        final GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-44462);
        gradientDrawable.setCornerRadius((float)this.p(6));
        gradientDrawable.setStroke(Math.max(1, (int)this.dp), -1);
        final GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-3790808);
        gradientDrawable2.setCornerRadius((float)this.p(6));
        stateListDrawable.addState(new int[] { 16842908 }, (Drawable)gradientDrawable);
        stateListDrawable.addState(new int[0], (Drawable)gradientDrawable2);
        return (Drawable)stateListDrawable;
    }
    
    private void moveAppCfg(int appCfgIndex) {
        appCfgIndex += this.appCfgIndex;
        if (appCfgIndex >= 0 && appCfgIndex < this.allApps.size()) {
            final AppEntry appEntry = this.allApps.get(this.appCfgIndex);
            final List<AppEntry> allApps = this.allApps;
            allApps.set(this.appCfgIndex, allApps.get(appCfgIndex));
            this.allApps.set(appCfgIndex, appEntry);
            this.appCfgIndex = appCfgIndex;
            this.persistAppConfig();
            this.buildAppCfgList();
        }
    }
    
    private String movieLabel(final String s) {
        final int lastIndex = s.lastIndexOf(46);
        String substring = s;
        if (lastIndex > 0) {
            substring = s.substring(0, lastIndex);
        }
        return substring;
    }
    
    private File movieThumbDir() {
        final File file = new File(this.getCacheDir(), "movie_thumbs");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }
    
    private File movieThumbFile(final WpItem wpItem) {
        return new File(this.movieThumbDir(), "v5_" + this.movieThumbKey(wpItem) + ".jpg");
    }
    
    private String movieThumbKey(final WpItem wpItem) {
        final String key = wpItem.file.getAbsolutePath() + "|" + wpItem.file.length() + "|" + wpItem.file.lastModified();
        try {
            final byte[] digest = MessageDigest.getInstance("MD5").digest(key.getBytes("UTF-8"));
            final StringBuilder sb = new StringBuilder();
            for (int length = digest.length, i = 0; i < length; ++i) {
                sb.append(String.format("%02x", digest[i]));
            }
            return sb.toString();
        }
        catch (final Exception ex) {
            return Integer.toHexString(key.hashCode());
        }
    }
    
    private boolean onSettingsKeyDown(final KeyEvent keyEvent) {
        final int keyCode = keyEvent.getKeyCode();
        if (keyCode != 23 && keyCode != 66) {
            this.handler.removeCallbacks(this.okLongPress);
            if (!this.appSortMode) {
                this.okLongPressFired = false;
            }
        }
        if (keyCode == 4 || keyCode == 111) {
            if (this.appSortMode) {
                this.exitAppSortMode(false);
            }
            else {
                this.closeDesktopSettings();
            }
            return true;
        }
        if (this.settingsZone == 0) {
            switch (keyCode) {
                default: {
                    return true;
                }
                case 22: {
                    if (this.settingsTab < this.tabViews.size() - 1) {
                        this.showTab(this.settingsTab + 1);
                    }
                    return true;
                }
                case 21: {
                    final int settingsTab = this.settingsTab;
                    if (settingsTab > 0) {
                        this.showTab(settingsTab - 1);
                    }
                    return true;
                }
                case 20:
                case 23:
                case 66: {
                    this.enterSettingsContent();
                    if (keyCode != 20) {
                        this.okUpConsumed = true;
                    }
                    return true;
                }
            }
        }
        else if (this.appSortMode) {
            switch (keyCode) {
                default: {
                    return true;
                }
                case 23:
                case 66: {
                    return true;
                }
                case 20: {
                    this.moveAppCfg(1);
                    return true;
                }
                case 19: {
                    this.moveAppCfg(-1);
                    return true;
                }
            }
        }
        else {
            switch (keyCode) {
                default: {
                    return true;
                }
                case 23:
                case 66: {
                    final int settingsTab2 = this.settingsTab;
                    if (settingsTab2 == 0) {
                        if (this.wpCacheFocus) {
                            this.clearMovieCache();
                        }
                        else {
                            int wpSel = this.wpSel;
                            if (wpSel == 0) {
                                if (this.wpFolderMode) {
                                    this.wpFolderMode = false;
                                    this.wpSel = 0;
                                }
                                else {
                                    this.wpFolderMode = true;
                                    this.wpSel = ((this.movieItems.isEmpty() ^ true) ? 1 : 0);
                                }
                                this.buildWallpaperRow();
                                this.updateWpHint();
                                this.ignoreNextOkUp = true;
                                this.wpScroll.post((Runnable)new Runnable() {
                                    
                                    @Override
                                    public void run() {
                                        scrollWpIntoView();
                                    }
                                });
                            }
                            else if (this.wpFolderMode) {
                                if (--wpSel >= 0 && wpSel < this.movieItems.size()) {
                                    final WpItem wpItem = this.movieItems.get(wpSel);
                                    this.videoSource = wpItem.source;
                                    this.getSharedPreferences("launcher", 0).edit().putString("video_source", wpItem.source).commit();
                                    this.startVideoWallpaper(wpItem.file);
                                }
                                this.ignoreNextOkUp = true;
                                this.closeDesktopSettings();
                            }
                            else {
                                if (--wpSel >= 0 && wpSel < this.staticItems.size()) {
                                    this.videoSource = "";
                                    this.getSharedPreferences("launcher", 0).edit().putString("video_source", "").commit();
                                    this.stopVideoWallpaper();
                                    this.applyStaticWallpaper(this.staticItems.get(wpSel));
                                }
                                this.ignoreNextOkUp = true;
                                this.closeDesktopSettings();
                            }
                        }
                    }
                    else if (settingsTab2 == 1) {
                        if (keyEvent.getRepeatCount() == 0) {
                            this.okLongPressFired = false;
                            this.handler.removeCallbacks(this.okLongPress);
                            this.handler.postDelayed(this.okLongPress, 550L);
                        }
                    }
                    else if (settingsTab2 == 3) {
                        this.onLockSettingOK();
                    }
                    else if (this.iconSettingRow == 0) {
                        this.setDockIconDp(64);
                        this.refreshDockRow();
                        if (!this.allApps.isEmpty()) {
                            this.buildAppRow(this.visibleApps());
                        }
                    }
                    else {
                        this.toggleDockLabels();
                    }
                    return true;
                }
                case 22: {
                    final int settingsTab3 = this.settingsTab;
                    if (settingsTab3 == 0) {
                        if (this.wpCacheFocus) {
                            return true;
                        }
                        if (this.wpSel < this.wpRow.getChildCount() - 1) {
                            ++this.wpSel;
                            this.refreshWpSel();
                            this.scrollWpIntoView();
                        }
                    }
                    else if (settingsTab3 == 1 || settingsTab3 == 3) {
                        this.backToTabBar();
                    }
                    else if (this.iconSettingRow == 0) {
                        this.adjustDockIcon(4);
                    }
                    else {
                        this.setDockLabelsAndRefresh(true);
                    }
                    return true;
                }
                case 21: {
                    final int settingsTab4 = this.settingsTab;
                    if (settingsTab4 == 0) {
                        if (this.wpCacheFocus) {
                            return true;
                        }
                        final int wpSel2 = this.wpSel;
                        if (wpSel2 > 0) {
                            this.wpSel = wpSel2 - 1;
                            this.refreshWpSel();
                            this.scrollWpIntoView();
                        }
                    }
                    else if (settingsTab4 == 1 || settingsTab4 == 3) {
                        this.backToTabBar();
                    }
                    else if (this.iconSettingRow == 0) {
                        this.adjustDockIcon(-4);
                    }
                    else {
                        this.setDockLabelsAndRefresh(false);
                    }
                    return true;
                }
                case 20: {
                    final int settingsTab5 = this.settingsTab;
                    if (settingsTab5 == 0) {
                        if (!this.wpCacheFocus) {
                            this.wpCacheFocus = true;
                            this.refreshWpSel();
                        }
                    }
                    else if (settingsTab5 == 1 && this.appCfgIndex < this.appCfgList.getChildCount() - 1) {
                        ++this.appCfgIndex;
                        this.refreshAppCfgSel();
                    }
                    else if (this.settingsTab == 2) {
                        final int iconSettingRow = this.iconSettingRow;
                        if (iconSettingRow < 1) {
                            this.iconSettingRow = iconSettingRow + 1;
                            this.refreshDockRow();
                        }
                    }
                    else if (this.settingsTab == 3) {
                        if (this.lockSettingRow < this.lockSettingRows.size() - 1) {
                            ++this.lockSettingRow;
                            this.refreshLockRow();
                        }
                    }
                    return true;
                }
                case 19: {
                    final int settingsTab6 = this.settingsTab;
                    if (settingsTab6 == 0 && this.wpCacheFocus) {
                        this.wpCacheFocus = false;
                        this.refreshWpSel();
                    }
                    else {
                        if (settingsTab6 == 1) {
                            final int appCfgIndex = this.appCfgIndex;
                            if (appCfgIndex > 0) {
                                this.appCfgIndex = appCfgIndex - 1;
                                this.refreshAppCfgSel();
                                return true;
                            }
                        }
                        if (settingsTab6 == 2) {
                            final int iconSettingRow2 = this.iconSettingRow;
                            if (iconSettingRow2 > 0) {
                                this.iconSettingRow = iconSettingRow2 - 1;
                                this.refreshDockRow();
                                return true;
                            }
                        }
                        if (settingsTab6 == 3) {
                            if (this.lockSettingRow > 0) {
                                --this.lockSettingRow;
                                this.refreshLockRow();
                                return true;
                            }
                        }
                        this.settingsZone = 0;
                        this.refreshTabs();
                        this.refreshWpSel();
                        this.refreshAppCfgSel();
                        this.refreshDockRow();
                    }
                    return true;
                }
            }
        }
    }
    
    private boolean onSettingsKeyUp(int n) {
        if (n != 23 && n != 66) {
            n = 0;
        }
        else {
            n = 1;
        }
        if (n != 0 && this.okUpConsumed) {
            this.okUpConsumed = false;
            return true;
        }
        if (n != 0 && this.settingsZone == 1 && this.settingsTab == 1) {
            this.handler.removeCallbacks(this.okLongPress);
            if (this.appSortMode) {
                if (this.okLongPressFired) {
                    this.okLongPressFired = false;
                }
                else {
                    this.exitAppSortMode(true);
                }
            }
            else if (this.okLongPressFired) {
                this.okLongPressFired = false;
            }
            else {
                this.toggleAppHidden();
            }
        }
        return true;
    }
    
    private void openAllApps() {
        if (this.allApps.isEmpty()) {
            Toast.makeText((Context)this, (CharSequence)"\u6ca1\u6709\u53ef\u542f\u52a8\u7684\u5e94\u7528", 0).show();
            return;
        }
        this.buildAllAppsGrid();
        this.allAppsHint.setText((CharSequence)("\u5171 " + this.allApps.size() + " \u4e2a\u5e94\u7528    \u957f\u6309 OK \u5378\u8f7d    \u8fd4\u56de \u5173\u95ed"));
        this.appScroll.setDescendantFocusability(393216);
        this.sourceColumn.setDescendantFocusability(393216);
        this.allAppsOverlay.setVisibility(0);
        this.allAppsScroll.scrollTo(0, 0);
        if (!this.drawerItems.isEmpty()) {
            this.drawerItems.get(0).cell.requestFocus();
        }
    }
    
    private void openDesktopSettings() {
        this.wpRow.removeAllViews();
        if (this.videoPreparedSource != null) {
            final VideoView videoWallpaper = this.videoWallpaper;
            if (videoWallpaper != null) {
                try {
                    videoWallpaper.pause();
                }
                catch (final Exception ex) {}
            }
        }
        this.appCfgIndex = 0;
        this.iconSettingRow = 0;
        this.lockSettingRow = 0;
        this.refreshLockRow();
        this.appSortMode = false;
        this.okLongPressFired = false;
        this.okUpConsumed = false;
        this.appOrderBackup.clear();
        this.handler.removeCallbacks(this.okLongPress);
        final TextView appHint = this.appHint;
        if (appHint != null) {
            appHint.setText((CharSequence)"\u4e0a\u4e0b\u952e\u9009\u62e9\uff0cOK \u663e\u793a/\u9690\u85cf\uff0c\u957f\u6309 OK \u6392\u5e8f\uff0c\u5de6\u53f3\u952e\u56de\u6807\u7b7e\u680f");
        }
        this.settingsZone = 0;
        this.settingsTab = 0;
        this.wpFolderMode = false;
        this.wpCacheFocus = false;
        final int wpItemW = (this.getResources().getDisplayMetrics().widthPixels - this.p(96)) / 3 - this.p(20);
        this.wpItemW = wpItemW;
        this.wpItemH = wpItemW * 9 / 16;
        int indexOfStatic;
        if (this.videoSource.length() > 0 && this.indexOfMovie(this.videoSource) >= 0) {
            indexOfStatic = 0;
        }
        else {
            indexOfStatic = this.indexOfStatic(this.staticSource);
            if (indexOfStatic < 0) {
                indexOfStatic = 0;
            }
            ++indexOfStatic;
        }
        this.wpSel = Math.max(0, Math.min(indexOfStatic, this.staticItems.size()));
        this.buildWallpaperRow();
        this.updateWpHint();
        this.buildAppCfgList();
        this.refreshDockRow();
        this.showTab(0);
        this.wpOverlay.setVisibility(0);
        this.wpScroll.post((Runnable)new Runnable() {
            
            @Override
            public void run() {
                scrollWpIntoView();
            }
        });
    }
    
    private InputStream openStatic(final WpItem wpItem) throws Exception {
        if (wpItem.file != null) {
            return new FileInputStream(wpItem.file);
        }
        return this.getAssets().open("wallpapers/" + wpItem.assetName);
    }
    
    private int p(final int n) {
        return (int)(n * this.dp + 0.5f);
    }
    
    private TextView pageHint(final String text) {
        final TextView tv = this.tv(10.5f, -1711276033, false);
        tv.setText((CharSequence)text);
        return tv;
    }
    
    // ===== 密码锁屏数据层（SharedPreferences: launcher）=====
    private boolean lockEnabled() {
        return this.getSharedPreferences("launcher", 0).getBoolean("lock_enabled", false);
    }

    private void setLockEnabled(final boolean enabled) {
        this.getSharedPreferences("launcher", 0).edit().putBoolean("lock_enabled", enabled).commit();
    }

    private String lockPassword() {
        return this.getSharedPreferences("launcher", 0).getString("lock_password", "");
    }

    private String lockBackupCode() {
        return this.getSharedPreferences("launcher", 0).getString("lock_backup", "");
    }

    private void saveLockPassword(final String password) {
        this.getSharedPreferences("launcher", 0).edit().putString("lock_password", password).commit();
    }

    private void saveLockBackupCode(final String code) {
        this.getSharedPreferences("launcher", 0).edit().putString("lock_backup", code).commit();
    }

    private void persistAppConfig() {
        final StringBuilder sb = new StringBuilder();
        for (final AppEntry appEntry : this.allApps) {
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append(this.appKey(appEntry));
        }
        final StringBuilder sb2 = new StringBuilder();
        for (final String str : this.hiddenApps) {
            if (sb2.length() > 0) {
                sb2.append('\n');
            }
            sb2.append(str);
        }
        this.getSharedPreferences("launcher", 0).edit().putString("app_order", sb.toString()).putString("app_hidden", sb2.toString()).commit();
    }
    
    private List<AppEntry> queryApps() {
        final PackageManager packageManager = this.getPackageManager();
        final LinkedHashSet set = new LinkedHashSet();
        final ArrayList list = new ArrayList();
        final Intent addCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LEANBACK_LAUNCHER");
        final Intent addCategory2 = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
        for (int i = 0; i < 2; ++i) {
            for (final ResolveInfo resolveInfo : packageManager.queryIntentActivities((new Intent[] { addCategory, addCategory2 })[i], 0)) {
                final String packageName = resolveInfo.activityInfo.packageName;
                if (packageName.equals(this.getPackageName())) {
                    continue;
                }
                if (!set.add(packageName + "/" + resolveInfo.activityInfo.name)) {
                    continue;
                }
                final AppEntry appEntry = new AppEntry();
                appEntry.label = String.valueOf(resolveInfo.loadLabel(packageManager));
                appEntry.icon = resolveInfo.loadIcon(packageManager);
                appEntry.component = new ComponentName(packageName, resolveInfo.activityInfo.name);
                list.add(appEntry);
            }
        }
        Collections.sort(list, new Comparator<AppEntry>() {
            
            @Override
            public int compare(final AppEntry appEntry, final AppEntry appEntry2) {
                return appEntry.label.compareToIgnoreCase(appEntry2.label);
            }
        });
        return list;
    }
    
    private void refreshAppCfgSel() {
        final boolean b = this.settingsZone == 1 && this.settingsTab == 1;
        for (int i = 0; i < this.appCfgList.getChildCount(); ++i) {
            this.appCfgList.getChildAt(i).setSelected(b && i == this.appCfgIndex);
        }
        this.applyAppCfgScroll();
    }

    // 应用列表滚动定位。
    // 1) 列表重建（buildAppCfgList）会先清空内容，ScrollView 的滚动位置随之归零，
    //    用 appCfgKeepScrollY 记住重建前的位置，布局完成后恢复；
    // 2) 恢复后再做一次最小幅度校正，保证当前选中项完整落在可视区内。
    private void applyAppCfgScroll() {
        final ScrollView scroll = this.appCfgScroll;
        final LinearLayout list = this.appCfgList;
        if (scroll == null || list == null) {
            return;
        }
        // 设置页未打开时没有有效滚动位置，清掉待恢复值，避免陈旧值泄漏到下次打开
        if (this.wpOverlay == null || this.wpOverlay.getVisibility() != 0
            || this.appPage == null || this.appPage.getVisibility() != 0) {
            this.appCfgKeepScrollY = -1;
            this.cancelAppCfgScrollListener();
            return;
        }
        final int index = this.appCfgIndex;
        if (index < 0 || index >= list.getChildCount()) {
            return;
        }
        final View child = list.getChildAt(index);
        if (child.getHeight() <= 0 || scroll.getHeight() <= 0) {
            // 重建瞬间子 View 尚未完成布局，位置信息不可信，等布局完成后再定位
            this.scheduleAppCfgScroll();
            return;
        }
        // 布局已就绪：先恢复重建前的滚动位置，再保证当前项完整可见
        if (this.appCfgKeepScrollY >= 0) {
            scroll.scrollTo(0, this.appCfgKeepScrollY);
            this.appCfgKeepScrollY = -1;
        }
        if (this.settingsZone == 1 && this.settingsTab == 1) {
            final int top = child.getTop();
            final int bottom = child.getBottom();
            final int scrollY = scroll.getScrollY();
            final int height = scroll.getHeight();
            if (top < scrollY) {
                scroll.scrollTo(0, top);
            }
            else if (bottom > scrollY + height) {
                scroll.scrollTo(0, bottom - height);
            }
        }
    }

    // 布局完成后回调一次，重新定位
    private void scheduleAppCfgScroll() {
        if (this.appCfgScrollListener != null) {
            return;
        }
        final ScrollView scroll = this.appCfgScroll;
        if (scroll == null) {
            return;
        }
        final ViewTreeObserver observer = scroll.getViewTreeObserver();
        if (observer == null || !observer.isAlive()) {
            return;
        }
        this.appCfgScrollListener = new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                cancelAppCfgScrollListener();
                applyAppCfgScroll();
            }
        };
        observer.addOnGlobalLayoutListener(this.appCfgScrollListener);
    }

    private void cancelAppCfgScrollListener() {
        final ViewTreeObserver.OnGlobalLayoutListener listener = this.appCfgScrollListener;
        this.appCfgScrollListener = null;
        if (listener == null) {
            return;
        }
        final ScrollView scroll = this.appCfgScroll;
        if (scroll == null) {
            return;
        }
        final ViewTreeObserver observer = scroll.getViewTreeObserver();
        if (observer != null && observer.isAlive()) {
            observer.removeOnGlobalLayoutListener(listener);
        }
    }
    
    private void refreshDockRow() {
        final int settingsZone = this.settingsZone;
        final boolean b = false;
        final boolean b2 = settingsZone == 1 && this.settingsTab == 2;
        final LinearLayout dockSizeRow = this.dockSizeRow;
        if (dockSizeRow != null) {
            dockSizeRow.setSelected(b2 && this.iconSettingRow == 0);
        }
        final LinearLayout dockLabelRow = this.dockLabelRow;
        if (dockLabelRow != null) {
            boolean selected = b;
            if (b2) {
                selected = b;
                if (this.iconSettingRow == 1) {
                    selected = true;
                }
            }
            dockLabelRow.setSelected(selected);
        }
        final TextView dockSizeText = this.dockSizeText;
        if (dockSizeText != null) {
            dockSizeText.setText((CharSequence)("\u2039 " + this.dockIconDp() + " \u203a"));
        }
        this.updateSwitchView(this.dockLabelSwitch, this.dockLabelsEnabled());
    }
    
    private void refreshTabs() {
        for (int i = 0; i < this.tabViews.size(); ++i) {
            final int settingsTab = this.settingsTab;
            boolean b = true;
            final boolean b2 = i == settingsTab;
            final TextView textView = this.tabViews.get(i);
            if (this.settingsZone != 0 || !b2) {
                b = false;
            }
            textView.setBackground(this.makeTabBg(b2, b));
        }
    }
    
    private void refreshWpSel() {
        final boolean b = this.settingsZone == 1 && this.settingsTab == 0 && !this.wpCacheFocus;
        for (int i = 0; i < this.wpRow.getChildCount(); ++i) {
            this.wpRow.getChildAt(i).setSelected(b && i == this.wpSel);
        }
        final FrameLayout wpCacheBtn = this.wpCacheBtn;
        if (wpCacheBtn != null) {
            wpCacheBtn.setSelected(this.wpCacheFocus);
        }
    }
    
    private void removeAppByPackage(final String s) {
        int i = this.allApps.size() - 1;
        int a = -1;
        while (i >= 0) {
            int n = a;
            if (this.allApps.get(i).component.getPackageName().equals(s)) {
                if ((n = a) < 0) {
                    n = i;
                }
                this.allApps.remove(i);
            }
            --i;
            a = n;
        }
        if (a < 0) {
            return;
        }
        final Iterator<String> iterator = this.hiddenApps.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().startsWith(s + "/")) {
                iterator.remove();
            }
        }
        this.persistAppConfig();
        if (!this.allApps.isEmpty()) {
            this.buildAppRow(this.visibleApps());
        }
        if (this.allAppsOverlay.getVisibility() == 0) {
            if (this.allApps.isEmpty()) {
                this.closeAllApps();
                return;
            }
            this.drawerUninstallItem = null;
            this.drawerCell = null;
            this.buildAllAppsGrid();
            this.allAppsHint.setText((CharSequence)("\u5171 " + this.allApps.size() + " \u4e2a\u5e94\u7528    \u957f\u6309 OK \u5378\u8f7d    \u8fd4\u56de \u5173\u95ed"));
            final int min = Math.min(a, this.drawerItems.size() - 1);
            if (min >= 0) {
                this.drawerItems.get(min).cell.requestFocus();
            }
        }
    }
    
    private void saveMovieThumb(final WpItem wpItem, final Bitmap bitmap) {
        try {
            final FileOutputStream fileOutputStream = new FileOutputStream(this.movieThumbFile(wpItem));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 88, (OutputStream)fileOutputStream);
            fileOutputStream.close();
        }
        catch (final Exception ex) {}
    }
    
    private File moviePosterFile(final WpItem wpItem) {
        return new File(this.movieThumbDir(), "poster_v6_" + this.movieThumbKey(wpItem) + ".jpg");
    }
    
    private Bitmap loadMoviePoster(final WpItem wpItem) {
        final File posterFile = this.moviePosterFile(wpItem);
        if (posterFile.exists()) {
            return BitmapFactory.decodeFile(posterFile.getAbsolutePath());
        }
        return null;
    }
    
    private void saveMoviePoster(final WpItem wpItem, final Bitmap bitmap) {
        try {
            final FileOutputStream fileOutputStream = new FileOutputStream(this.moviePosterFile(wpItem));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, (OutputStream)fileOutputStream);
            fileOutputStream.close();
        }
        catch (final Exception ex) {}
    }
    
    // 动态壁纸首帧海报：盖在视频上方，视频真正出画前遮住黑屏
    private void applyVideoPoster(final String path) {
        WpItem movie = this.findMovie(path);
        // 扫描尚未完成时（如开机瞬间）按路径构造一个临时项，保证仍能读到海报缓存
        if (movie == null && path != null && path.length() > 0) {
            final File f = new File(path);
            if (f.exists()) {
                movie = new WpItem();
                movie.file = f;
                movie.source = path;
                movie.label = f.getName();
            }
        }
        if (movie == null || this.videoCoverView == null) {
            return;
        }
        final Bitmap poster = this.loadMoviePoster(movie);
        if (poster != null) {
            this.videoCoverView.setImageBitmap(poster);
            this.videoCoverView.setVisibility(0);
            return;
        }
        final File thumbFile = this.movieThumbFile(movie);
        if (thumbFile.exists()) {
            final Bitmap thumb = BitmapFactory.decodeFile(thumbFile.getAbsolutePath());
            if (thumb != null) {
                this.videoCoverView.setImageBitmap(thumb);
                this.videoCoverView.setVisibility(0);
            }
        }
        final WpItem posterMovie = movie;
        new Thread(new Runnable() {
            @Override
            public void run() {
                Bitmap frame = extractHdMovieFrame(posterMovie, 0, 0);
                if (frame == null) {
                    frame = extractMovieFrame(posterMovie, 1920, 1080);
                }
                if (frame == null) {
                    return;
                }
                final Bitmap posterFrame = frame;
                saveMoviePoster(posterMovie, posterFrame);
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        if (path.equals(videoSource)) {
                            videoCoverView.setImageBitmap(posterFrame);
                            videoCoverView.setVisibility(0);
                        }
                    }
                });
            }
        }).start();
    }
    
    private void hideVideoCover() {
        if (this.videoCoverView != null) {
            this.videoCoverView.setVisibility(8);
        }
    }
    
    private void scanWallpapers() {
        this.staticItems.clear();
        this.movieItems.clear();
        ++this.movieThumbGen;
        this.movieThumbCache.clear();
        final int n = 0;
        try {
            final String[] list = this.getAssets().list("wallpapers");
            if (list != null) {
                Arrays.sort(list);
                for (final String label : list) {
                    final WpItem wpItem = new WpItem();
                    wpItem.assetName = label;
                    wpItem.source = "asset:" + label;
                    wpItem.label = label;
                    this.staticItems.add(wpItem);
                }
            }
        }
        catch (final Exception ex) {}
        final File file = new File("/sdcard/wallpager/static");
        this.ensureDir(file);
        final File[] listFiles = file.listFiles();
        if (listFiles != null) {
            Arrays.sort(listFiles, MainActivity.FILE_NAME_ORDER);
            for (final File file2 : listFiles) {
                if (file2.isFile() && this.isImageFile(file2.getName())) {
                    final WpItem wpItem2 = new WpItem();
                    wpItem2.file = file2;
                    wpItem2.source = file2.getAbsolutePath();
                    wpItem2.label = file2.getName();
                    this.staticItems.add(wpItem2);
                }
            }
        }
        final File file3 = new File("/sdcard/wallpager/movie");
        this.ensureDir(file3);
        final File[] listFiles2 = file3.listFiles();
        if (listFiles2 != null) {
            Arrays.sort(listFiles2, MainActivity.FILE_NAME_ORDER);
            for (int length3 = listFiles2.length, k = n; k < length3; ++k) {
                final File file4 = listFiles2[k];
                if (file4.isFile() && this.isVideoFile(file4.getName())) {
                    final WpItem wpItem3 = new WpItem();
                    wpItem3.file = file4;
                    wpItem3.source = file4.getAbsolutePath();
                    wpItem3.label = file4.getName();
                    this.movieItems.add(wpItem3);
                }
            }
        }
    }
    
    private void scrollCardIntoView(final View view) {
        this.centerLockScroll(this.appScroll, (View)this.appRow, view);
    }
    
    private void scrollWpIntoView() {
        final int wpSel = this.wpSel;
        if (wpSel >= 0 && wpSel < this.wpRow.getChildCount()) {
            final HorizontalScrollView wpScroll = this.wpScroll;
            final LinearLayout wpRow = this.wpRow;
            this.centerLockScroll(wpScroll, (View)wpRow, wpRow.getChildAt(this.wpSel));
        }
    }
    
    private void setDockIconDp(final int n) {
        this.getSharedPreferences("launcher", 0).edit().putInt("dock_icon", n).commit();
    }
    
    private void setDockLabelsAndRefresh(final boolean dockLabelsEnabled) {
        this.setDockLabelsEnabled(dockLabelsEnabled);
        this.updateSwitchView(this.dockLabelSwitch, dockLabelsEnabled);
        if (!this.allApps.isEmpty()) {
            this.buildAppRow(this.visibleApps());
        }
    }
    
    private void setDockLabelsEnabled(final boolean b) {
        this.getSharedPreferences("launcher", 0).edit().putBoolean("dock_labels", b).commit();
    }
    
    private void showDrawerUninstall() {
        while (true) {
            for (final DrawerItem drawerUninstallItem : this.drawerItems) {
                if (drawerUninstallItem.cell == this.drawerCell) {
                    if (drawerUninstallItem == null) {
                        return;
                    }
                    this.hideDrawerUninstall(false);
                    this.drawerUninstallItem = drawerUninstallItem;
                    drawerUninstallItem.uninstall.setVisibility(0);
                    drawerUninstallItem.uninstall.requestFocus();
                    return;
                }
            }
            DrawerItem drawerUninstallItem = null;
            continue;
        }
    }
    
    private void showTab(final int settingsTab) {
        this.settingsTab = settingsTab;
        final int n = 0;
        this.wpCacheFocus = false;
        final LinearLayout wpPage = this.wpPage;
        int visibility;
        if (settingsTab == 0) {
            visibility = 0;
        }
        else {
            visibility = 8;
        }
        wpPage.setVisibility(visibility);
        final LinearLayout appPage = this.appPage;
        int visibility2;
        if (settingsTab == 1) {
            visibility2 = 0;
        }
        else {
            visibility2 = 8;
        }
        appPage.setVisibility(visibility2);
        final LinearLayout iconPage = this.iconPage;
        int visibility3;
        if (settingsTab == 2) {
            visibility3 = n;
        }
        else {
            visibility3 = 8;
        }
        iconPage.setVisibility(visibility3);
        this.lockPage.setVisibility(settingsTab == 3 ? n : 8);
        this.refreshTabs();
        this.refreshWpSel();
        if (settingsTab == 1) {
            this.refreshAppCfgSel();
            this.appCfgScroll.post((Runnable)new Runnable() {
                
                @Override
                public void run() {
                    refreshAppCfgSel();
                }
            });
        }
        else if (settingsTab == 2) {
            this.refreshDockRow();
        }
        else if (settingsTab == 3) {
            this.refreshLockRow();
        }
    }
    
    private void startVideoWallpaper(final File file) {
        if (this.videoWallpaper == null || file == null || !file.exists()) {
            return;
        }
        final String absolutePath = file.getAbsolutePath();
        // 先盖上海报帧，遮住视频初始化/恢复期间的黑屏
        this.applyVideoPoster(absolutePath);
        if (absolutePath.equals(this.videoPreparedSource)) {
            this.videoWallpaper.setVisibility(0);
            if (!this.videoWallpaper.isPlaying()) {
                this.videoWallpaper.start();
            }
            // 已 prepared，封面稍后兜底隐藏（onInfo 通常已触发）
            this.handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (absolutePath.equals(videoSource)) {
                        hideVideoCover();
                    }
                }
            }, 300L);
            return;
        }
        if (absolutePath.equals(this.videoPreparingSource)) {
            return;
        }
        this.videoPreparingSource = absolutePath;
        // 关键：视频层始终可见，隐藏会导致小米电视上 Surface 无法渲染
        this.videoWallpaper.setVisibility(0);
        this.videoWallpaper.setVideoURI(Uri.fromFile(file));
        this.videoWallpaper.setOnPreparedListener((MediaPlayer.OnPreparedListener)new MediaPlayer.OnPreparedListener() {
            
            public void onPrepared(final MediaPlayer mediaPlayer) {
                videoPreparedSource = absolutePath;
                videoPreparingSource = null;
                mediaPlayer.setLooping(true);
                mediaPlayer.setVolume(0.0f, 0.0f);
                videoWallpaper.start();
                // 兜底：部分设备不回调 RENDERING_START，定时隐藏封面露出真实视频
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        if (absolutePath.equals(videoSource)) {
                            hideVideoCover();
                        }
                    }
                }, 400L);
            }
        });
        // 视频首帧真正渲染出来时再隐藏封面，做到无缝切换、无黑屏
        this.videoWallpaper.setOnInfoListener((MediaPlayer.OnInfoListener)new MediaPlayer.OnInfoListener() {
            
            public boolean onInfo(final MediaPlayer mediaPlayer, final int n, final int n2) {
                if (n == 7 && absolutePath.equals(videoSource)) {
                    hideVideoCover();
                }
                return false;
            }
        });
        this.videoWallpaper.setOnErrorListener((MediaPlayer.OnErrorListener)new MediaPlayer.OnErrorListener() {
            
            public boolean onError(final MediaPlayer mediaPlayer, final int n, final int n2) {
                videoPreparedSource = null;
                videoPreparingSource = null;
                videoWallpaper.setVisibility(8);
                hideVideoCover();
                // 播放失败只隐藏视频，不擦除已保存的壁纸设置：
                // 开机瞬时错误（解码器/存储未就绪）不应导致用户设置永久丢失，下次 onResume 会重试
                return true;
            }
        });
    }
    
    private void stopVideoWallpaper() {
        final VideoView videoWallpaper = this.videoWallpaper;
        if (videoWallpaper == null) {
            return;
        }
        try {
            videoWallpaper.pause();
        }
        catch (final Exception ex) {}
        this.videoWallpaper.setVisibility(8);
        this.hideVideoCover();
    }
    
    private void switchSource(final SourceItem sourceItem) {
        try {
            final Intent intent = new Intent(sourceItem.action);
            if (sourceItem.cls != null) {
                intent.setComponent(new ComponentName("com.xiaomi.mitv.tvplayer", sourceItem.cls));
            }
            if (sourceItem.inputId >= 0) {
                intent.putExtra("input", sourceItem.inputId);
            }
            intent.addFlags(268435456);
            this.startActivity(intent);
        }
        catch (final Exception ex) {
            Toast.makeText((Context)this, (CharSequence)("\u65e0\u6cd5\u5207\u6362\u4fe1\u53f7\u6e90: " + sourceItem.label), 0).show();
        }
    }
    
    private void toggleAppHidden() {
        final int appCfgIndex = this.appCfgIndex;
        if (appCfgIndex >= 0 && appCfgIndex < this.allApps.size()) {
            final String appKey = this.appKey(this.allApps.get(this.appCfgIndex));
            if (this.hiddenApps.contains(appKey)) {
                this.hiddenApps.remove(appKey);
            }
            else {
                this.hiddenApps.add(appKey);
            }
            this.persistAppConfig();
            this.buildAppCfgList();
        }
    }
    
    private void toggleDockLabels() {
        this.setDockLabelsAndRefresh(this.dockLabelsEnabled() ^ true);
    }
    
    private TextView tv(final float textSize, final int textColor, final boolean b) {
        final TextView textView = new TextView((Context)this);
        textView.setTextSize(textSize);
        textView.setTextColor(textColor);
        if (b) {
            textView.getPaint().setFakeBoldText(true);
        }
        textView.setShadowLayer((float)this.p(4), 0.0f, (float)this.p(1), Integer.MIN_VALUE);
        return textView;
    }
    
    private void uninstallApp(final AppEntry appEntry) {
        try {
            final Intent intent = new Intent("android.intent.action.DELETE");
            intent.setData(Uri.parse("package:" + appEntry.component.getPackageName()));
            intent.addFlags(268435456);
            this.startActivity(intent);
        }
        catch (final Exception ex) {
            Toast.makeText((Context)this, (CharSequence)("\u65e0\u6cd5\u5378\u8f7d\uff1a" + appEntry.label), 0).show();
        }
    }
    
    private void updateClock() {
        final Date date = new Date();
        this.clockView.setText((CharSequence)new SimpleDateFormat("HH:mm", Locale.getDefault()).format(date));
        this.dateView.setText((CharSequence)(new SimpleDateFormat("M\u6708d\u65e5", Locale.getDefault()).format(date) + "  " + (new String[] { "\u661f\u671f\u65e5", "\u661f\u671f\u4e00", "\u661f\u671f\u4e8c", "\u661f\u671f\u4e09", "\u661f\u671f\u56db", "\u661f\u671f\u4e94", "\u661f\u671f\u516d" })[Calendar.getInstance().get(7) - 1]));
    }
    
    private void updateWpHint() {
        final TextView wpHint = this.wpHint;
        if (wpHint == null) {
            return;
        }
        String text;
        if (this.wpFolderMode) {
            text = "\u5de6\u53f3\u952e\u9009\u62e9\u89c6\u9891\uff0cOK \u5e94\u7528\uff0c\u8fd4\u56de \u8fd4\u56de";
        }
        else {
            text = "\u5de6\u53f3\u952e\u9009\u62e9\uff0cOK \u5e94\u7528 / \u8fdb\u5165\u52a8\u6001\u58c1\u7eb8\u6587\u4ef6\u5939";
        }
        wpHint.setText((CharSequence)text);
    }
    
    private List<AppEntry> visibleApps() {
        final ArrayList list = new ArrayList();
        for (final AppEntry appEntry : this.allApps) {
            if (!this.hiddenApps.contains(this.appKey(appEntry))) {
                list.add(appEntry);
            }
        }
        return list;
    }
    
    private void wireSourceRight() {
        if (this.appCards.isEmpty()) {
            return;
        }
        final int id = this.appCards.get(0).getId();
        final Iterator<View> iterator = this.sourceViews.iterator();
        while (iterator.hasNext()) {
            iterator.next().setNextFocusRightId(id);
        }
    }
    
    public boolean dispatchKeyEvent(final KeyEvent keyEvent) {
        // 锁屏时所有按键交给锁屏界面，防止绕过
        if (this.isLockShowing()) {
            if (keyEvent.getAction() == 0) {
                return this.onLockKeyDown(keyEvent.getKeyCode());
            }
            return true;
        }
        if (this.ignoreNextOkUp && keyEvent.getAction() == 1) {
            final int keyCode = keyEvent.getKeyCode();
            if (keyCode == 23 || keyCode == 66) {
                this.ignoreNextOkUp = false;
                return true;
            }
        }
        if (this.allAppsOverlay.getVisibility() == 0) {
            // 网格内的方向键自己处理，保证按行列精确跳转、不会跳错行或跳出页面
            if (this.handleGridFocusKey(keyEvent)) {
                return true;
            }
            final int keyCode2 = keyEvent.getKeyCode();
            final boolean b = keyCode2 == 23 || keyCode2 == 66;
            if (keyEvent.getAction() == 0) {
                if (keyCode2 == 4 || keyCode2 == 111) {
                    if (this.drawerUninstallItem != null) {
                        this.hideDrawerUninstall(true);
                    }
                    else {
                        this.closeAllApps();
                    }
                    return true;
                }
                if (keyCode2 == 82) {
                    return true;
                }
                if (b && this.drawerCell != null) {
                    if (keyEvent.getRepeatCount() == 0) {
                        this.drawerLongPressFired = false;
                        this.handler.removeCallbacks(this.drawerLongPress);
                        this.handler.postDelayed(this.drawerLongPress, 550L);
                    }
                    return true;
                }
            }
            else if (keyEvent.getAction() == 1 && b) {
                this.handler.removeCallbacks(this.drawerLongPress);
                if (this.drawerLongPressFired) {
                    this.drawerLongPressFired = false;
                    return true;
                }
                final View drawerCell = this.drawerCell;
                if (drawerCell != null) {
                    this.launchDrawerApp(drawerCell);
                    return true;
                }
            }
            return super.dispatchKeyEvent(keyEvent);
        }
        if (this.wpOverlay.getVisibility() == 0) {
            if (keyEvent.getAction() == 0) {
                return this.onSettingsKeyDown(keyEvent);
            }
            return keyEvent.getAction() != 1 || this.onSettingsKeyUp(keyEvent.getKeyCode());
        }
        else {
            if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 82) {
                this.openDesktopSettings();
                return true;
            }
            return super.dispatchKeyEvent(keyEvent);
        }
    }
    
    public void onBackPressed() {
    }
    
    protected void onCreate(final Bundle bundle) {
        super.onCreate(bundle);
        this.dp = this.getResources().getDisplayMetrics().density;
        this.buildLayout();
        this.scanWallpapers();
        this.applySavedWallpaper();
        if (this.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
            this.requestPermissions(new String[] { "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE" }, 100);
        }
        this.buildSourceColumn();
        this.loadAppsAsync();
        this.updateClock();
        this.handler.postDelayed(this.clockTick, 1000L);
        // 开机后存储挂载/解码器就绪有先后：延迟重试一次动态壁纸恢复，让瞬时失败自愈
        this.handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                final String saved = getSharedPreferences("launcher", 0).getString("video_source", "");
                if (saved != null && saved.length() > 0 && !saved.equals(videoPreparedSource)) {
                    scanWallpapers();
                    applySavedWallpaper();
                }
            }
        }, 2500L);
        final IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addDataScheme("package");
        this.registerReceiver(this.packageReceiver, intentFilter);
        // 开机/冷启动首次进桌面：启用锁屏且有密码时锁一次（本次进程只锁一次）
        if (!this.lockFirstShown && this.lockEnabled() && this.lockPassword().length() > 0) {
            this.lockFirstShown = true;
            this.showLock(0);
        }
    }
    
    protected void onDestroy() {
        this.handler.removeCallbacks(this.clockTick);
        this.handler.removeCallbacks(this.okLongPress);
        this.handler.removeCallbacks(this.drawerLongPress);
        final VideoView videoWallpaper = this.videoWallpaper;
        if (videoWallpaper != null) {
            try {
                videoWallpaper.stopPlayback();
            }
            catch (final Exception ex) {}
        }
        try {
            this.unregisterReceiver(this.packageReceiver);
        }
        catch (final Exception ex2) {}
        super.onDestroy();
    }
    
    protected void onPause() {
        super.onPause();
        final VideoView videoWallpaper = this.videoWallpaper;
        if (videoWallpaper != null) {
            try {
                videoWallpaper.pause();
            }
            catch (final Exception ex) {}
        }
        // 回到桌面时强制重新 prepare，确保视频真正恢复播放；期间用封面遮住黑屏
        this.videoPreparedSource = null;
        this.videoPreparingSource = null;
    }
    
    public void onRequestPermissionsResult(final int n, final String[] array, final int[] array2) {
        super.onRequestPermissionsResult(n, array, array2);
        if (n == 100) {
            this.scanWallpapers();
            this.applySavedWallpaper();
        }
    }
    
    protected void onResume() {
        super.onResume();
        if (this.videoSource.length() > 0) {
            this.startVideoWallpaper(new File(this.videoSource));
        }
    }
    
    private static class AppEntry
    {
        ComponentName component;
        Drawable icon;
        String label;
    }
    
    private static class DockLayer extends LinearLayout
    {
        private final int[] selfLoc;
        private final Paint shadowPaint;
        private View shadowTarget;
        private final int[] targetLoc;
        private int widthLimit = -1;
        
        DockLayer(final Context context) {
            super(context);
            this.shadowPaint = new Paint(1);
            this.targetLoc = new int[2];
            this.selfLoc = new int[2];
            this.setWillNotDraw(false);
        }
        
        void setWidthLimit(final int limit) {
            this.widthLimit = limit;
        }
        
        // 宽度 wrap_content，但不超过 widthLimit（屏幕宽度减边距），超出由内部横向滚动处理
        protected void onMeasure(final int widthMeasureSpec, final int heightMeasureSpec) {
            int spec = widthMeasureSpec;
            if (this.widthLimit > 0) {
                final int size = android.view.View.MeasureSpec.getSize(spec);
                final int capped = Math.min(size, this.widthLimit);
                spec = android.view.View.MeasureSpec.makeMeasureSpec(capped, android.view.View.MeasureSpec.AT_MOST);
            }
            super.onMeasure(spec, heightMeasureSpec);
        }
        
        protected void dispatchDraw(final Canvas canvas) {
            final View shadowTarget = this.shadowTarget;
            if (shadowTarget != null && shadowTarget.getWidth() > 0 && shadowTarget.getHeight() > 0) {
                shadowTarget.getLocationInWindow(this.targetLoc);
                this.getLocationInWindow(this.selfLoc);
                final int[] targetLoc = this.targetLoc;
                final int n = targetLoc[0];
                final int[] selfLoc = this.selfLoc;
                final float n2 = (float)(n - selfLoc[0]);
                final float n3 = (float)(targetLoc[1] - selfLoc[1]);
                final float n4 = (float)shadowTarget.getWidth();
                final float n5 = (float)shadowTarget.getHeight();
                final float density = this.getResources().getDisplayMetrics().density;
                final float n6 = (float)(int)(2.0f * density + 0.5f);
                final float n7 = (float)(int)(density * 4.0f + 0.5f);
                this.shadowPaint.setColor(-16777216);
                for (int i = 5; i >= 1; --i) {
                    this.shadowPaint.setAlpha(30);
                    final float n8 = (float)i;
                    canvas.drawRect(n2 + n6, n3 + n6, n4 + n2 - n7 + n8, n5 + n3 - n6 + n8, this.shadowPaint);
                }
            }
            super.dispatchDraw(canvas);
        }
        
        View getShadowTarget() {
            return this.shadowTarget;
        }
        
        void setShadowTarget(final View shadowTarget) {
            if (this.shadowTarget == shadowTarget) {
                return;
            }
            this.shadowTarget = shadowTarget;
            this.invalidate();
        }
    }
    
    private static class DrawerItem
    {
        AppEntry app;
        View cell;
        TextView uninstall;
    }
    
    private static class SourceItem
    {
        final String action;
        final String cls;
        final String icon;
        final int inputId;
        final String label;
        
        SourceItem(final String label, final String action, final String cls, final int inputId, final String icon) {
            this.label = label;
            this.action = action;
            this.cls = cls;
            this.inputId = inputId;
            this.icon = icon;
        }
    }
    
    private static class WpItem
    {
        String assetName;
        File file;
        String label;
        String source;
    }
}
