// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.util;

import me.lucko.spark.lib.adventure.text.ComponentBuilder;
import me.lucko.spark.lib.adventure.text.TextComponent;
import me.lucko.spark.lib.adventure.text.Component;
import me.lucko.spark.lib.adventure.text.format.TextColor;
import java.util.Locale;

public enum FormatUtil
{
    private static final String[] SIZE_UNITS;
    
    public static String percent(final double value, final double max) {
        final double percent = value * 100.0 / max;
        return (int)percent + "%";
    }
    
    public static String formatBytes(final long bytes) {
        if (bytes <= 0L) {
            return "0 bytes";
        }
        final int sizeIndex = (int)(Math.log((double)bytes) / Math.log(1024.0));
        return String.format(Locale.ENGLISH, "%.1f", bytes / Math.pow(1024.0, sizeIndex)) + " " + FormatUtil.SIZE_UNITS[sizeIndex];
    }
    
    public static Component formatBytes(final long bytes, final TextColor color, final String suffix) {
        String value;
        String unit;
        if (bytes <= 0L) {
            value = "0";
            unit = "KB" + suffix;
        }
        else {
            final int sizeIndex = (int)(Math.log((double)bytes) / Math.log(1024.0));
            value = String.format(Locale.ENGLISH, "%.1f", bytes / Math.pow(1024.0, sizeIndex));
            unit = FormatUtil.SIZE_UNITS[sizeIndex] + suffix;
        }
        return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(Component.text(value, color))).append(Component.space())).append(Component.text(unit))).build();
    }
    
    public static String formatSeconds(final long seconds) {
        if (seconds <= 0L) {
            return "0s";
        }
        long second = seconds;
        final long minute = second / 60L;
        second %= 60L;
        final StringBuilder sb = new StringBuilder();
        if (minute != 0L) {
            sb.append(minute).append("m ");
        }
        if (second != 0L) {
            sb.append(second).append("s ");
        }
        return sb.toString().trim();
    }
    
    static {
        SIZE_UNITS = new String[] { "bytes", "KB", "MB", "GB", "TB", "PB", "EB", "ZB", "YB" };
    }
}
