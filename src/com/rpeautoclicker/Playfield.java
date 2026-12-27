package com.phigrosautoclicker;

import java.util.Locale;

public final class Playfield {
    public final int screenWidth;
    public final int screenHeight;
    public final float x;
    public final float y;
    public final float width;
    public final float height;

    public Playfield(int screenWidth, int screenHeight, float x, float y, float width, float height) {
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public static Playfield forScreen(int screenWidth, int screenHeight) {
        if (screenWidth > screenHeight) {
            double aspect = screenWidth / (double) screenHeight;
            if (aspect > 16.0 / 9.0 + 1e-6) {
                float playWidth = screenHeight * (16.0f / 9.0f);
                float offset = (screenWidth - playWidth) * 0.5f;
                return new Playfield(screenWidth, screenHeight, offset, 0f, playWidth, screenHeight);
            }
        }
        return new Playfield(screenWidth, screenHeight, 0f, 0f, screenWidth, screenHeight);
    }

    public float right() {
        return x + width;
    }

    public float bottom() {
        return y + height;
    }

    public boolean isLetterboxed() {
        return x > 0.5f || y > 0.5f;
    }

    public String label() {
        if (isLetterboxed()) {
            return String.format(Locale.US, "Phigros 画面区：%d×%d（16:9 居中，左右留 %.0f px）",
                    Math.round(width), Math.round(height), x);
        }
        return "Phigros 画面区：全屏 " + screenWidth + "×" + screenHeight;
    }

    public String shortLabel() {
        if (isLetterboxed()) {
            return String.format(Locale.US, "画面区 %d×%d（16:9 居中，左右 %.0f px）",
                    Math.round(width), Math.round(height), x);
        }
        return "画面区 = 全屏";
    }
}
