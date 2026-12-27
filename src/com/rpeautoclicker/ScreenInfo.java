package com.phigrosautoclicker;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

import java.util.Locale;

final class ScreenInfo {
    public final int width;
    public final int height;

    private ScreenInfo(int width, int height) {
        this.width = width;
        this.height = height;
    }

    static ScreenInfo current(Context context) {
        DisplayMetrics metrics = new DisplayMetrics();
        WindowManager manager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        if (manager != null) {
            Display display = manager.getDefaultDisplay();
            if (display != null) {
                display.getRealMetrics(metrics);
            } else {
                metrics.setTo(context.getResources().getDisplayMetrics());
            }
        } else {
            metrics.setTo(context.getResources().getDisplayMetrics());
        }
        return new ScreenInfo(Math.max(1, metrics.widthPixels), Math.max(1, metrics.heightPixels));
    }

    boolean isLandscape() {
        return width >= height;
    }

    String ratioText() {
        int a = width;
        int b = height;
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        int gcd = Math.max(1, a);
        int rw = width / gcd;
        int rh = height / gcd;
        if (rh <= 30) return rw + ":" + rh;
        return String.format(Locale.US, "%.2f:1", width / (float) height);
    }

    String label() {
        return width + "×" + height + "（" + ratioText() + "，" + (isLandscape() ? "横屏" : "竖屏") + "）";
    }

    boolean is16_9Ratio() {
        double ratio = (double) width / height;
        return Math.abs(ratio - 16.0/9.0) < 0.1;
    }
    
    String mappingLabel() {
        if (is16_9Ratio()) {
            return String.format(Locale.US, "1 X = %.2f px (16:9 中心布局)", width * 0.05625);
        }
        return String.format(Locale.US, "1 X = %.2f px", width * 0.05625);
    }
}
