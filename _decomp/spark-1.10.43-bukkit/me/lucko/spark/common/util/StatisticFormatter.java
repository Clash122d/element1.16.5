// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.util;

import me.lucko.spark.lib.adventure.text.ComponentBuilder;
import com.google.common.base.Strings;
import java.lang.management.MemoryUsage;
import java.util.Locale;
import me.lucko.spark.api.statistic.misc.DoubleAverageInfo;
import me.lucko.spark.lib.adventure.text.format.TextColor;
import me.lucko.spark.lib.adventure.text.Component;
import me.lucko.spark.lib.adventure.text.format.NamedTextColor;
import me.lucko.spark.lib.adventure.text.TextComponent;

public enum StatisticFormatter
{
    private static final String BAR_TRUE_CHARACTER = "\u2503";
    private static final String BAR_FALSE_CHARACTER = "\u257b";
    
    public static TextComponent formatTps(final double tps) {
        TextColor color;
        if (tps > 18.0) {
            color = NamedTextColor.GREEN;
        }
        else if (tps > 16.0) {
            color = NamedTextColor.YELLOW;
        }
        else {
            color = NamedTextColor.RED;
        }
        return Component.text(((tps > 20.0) ? "*" : "") + Math.min(Math.round(tps * 100.0) / 100.0, 20.0), color);
    }
    
    public static TextComponent formatTickDurations(final DoubleAverageInfo average) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(formatTickDuration(average.min()))).append(Component.text('/', NamedTextColor.GRAY))).append(formatTickDuration(average.median()))).append(Component.text('/', NamedTextColor.GRAY))).append(formatTickDuration(average.percentile95th()))).append(Component.text('/', NamedTextColor.GRAY))).append(formatTickDuration(average.max()))).build();
    }
    
    public static TextComponent formatTickDuration(final double duration) {
        TextColor color;
        if (duration >= 50.0) {
            color = NamedTextColor.RED;
        }
        else if (duration >= 40.0) {
            color = NamedTextColor.YELLOW;
        }
        else {
            color = NamedTextColor.GREEN;
        }
        return Component.text(String.format(Locale.ENGLISH, "%.1f", duration), color);
    }
    
    public static TextComponent formatCpuUsage(final double usage) {
        TextColor color;
        if (usage > 0.9) {
            color = NamedTextColor.RED;
        }
        else if (usage > 0.65) {
            color = NamedTextColor.YELLOW;
        }
        else {
            color = NamedTextColor.GREEN;
        }
        return Component.text(FormatUtil.percent(usage, 1.0), color);
    }
    
    public static TextComponent formatPingRtts(final double min, final double median, final double percentile95th, final double max) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(formatPingRtt(min))).append(Component.text('/', NamedTextColor.GRAY))).append(formatPingRtt(median))).append(Component.text('/', NamedTextColor.GRAY))).append(formatPingRtt(percentile95th))).append(Component.text('/', NamedTextColor.GRAY))).append(formatPingRtt(max))).build();
    }
    
    public static TextComponent formatPingRtt(final double ping) {
        TextColor color;
        if (ping >= 200.0) {
            color = NamedTextColor.RED;
        }
        else if (ping >= 100.0) {
            color = NamedTextColor.YELLOW;
        }
        else {
            color = NamedTextColor.GREEN;
        }
        return Component.text((int)Math.ceil(ping), color);
    }
    
    public static TextComponent generateMemoryUsageDiagram(final MemoryUsage usage, final int length) {
        final double used = (double)usage.getUsed();
        final double committed = (double)usage.getCommitted();
        final double max = (double)usage.getMax();
        final int usedChars = (int)(used * length / max);
        final int committedChars = (int)(committed * length / max);
        final TextComponent.Builder line = ((ComponentBuilder<C, TextComponent.Builder>)Component.text().content(Strings.repeat("\u2503", usedChars))).color((TextColor)NamedTextColor.YELLOW);
        if (committedChars > usedChars) {
            line.append(Component.text(Strings.repeat("\u257b", committedChars - usedChars - 1), NamedTextColor.GRAY));
            line.append(Component.text("\u257b", NamedTextColor.RED));
        }
        if (length > committedChars) {
            line.append(Component.text(Strings.repeat("\u257b", length - committedChars), NamedTextColor.GRAY));
        }
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(Component.text("[", NamedTextColor.DARK_GRAY))).append(((ComponentBuilder<Component, B>)line).build())).append(Component.text("]", NamedTextColor.DARK_GRAY))).build();
    }
    
    public static TextComponent generateMemoryPoolDiagram(final MemoryUsage usage, final MemoryUsage collectionUsage, final int length) {
        double collectionUsed;
        final double used = collectionUsed = (double)usage.getUsed();
        if (collectionUsage != null) {
            collectionUsed = (double)collectionUsage.getUsed();
        }
        final double committed = (double)usage.getCommitted();
        final double max = (double)usage.getMax();
        final int usedChars = (int)(used * length / max);
        final int collectionUsedChars = (int)(collectionUsed * length / max);
        final int committedChars = (int)(committed * length / max);
        final TextComponent.Builder line = ((ComponentBuilder<C, TextComponent.Builder>)Component.text().content(Strings.repeat("\u2503", collectionUsedChars))).color((TextColor)NamedTextColor.YELLOW);
        if (usedChars > collectionUsedChars) {
            line.append(Component.text("\u2503", NamedTextColor.RED));
            line.append(Component.text(Strings.repeat("\u2503", usedChars - collectionUsedChars - 1), NamedTextColor.YELLOW));
        }
        if (committedChars > usedChars) {
            line.append(Component.text(Strings.repeat("\u257b", committedChars - usedChars - 1), NamedTextColor.GRAY));
            line.append(Component.text("\u257b", NamedTextColor.YELLOW));
        }
        if (length > committedChars) {
            line.append(Component.text(Strings.repeat("\u257b", length - committedChars), NamedTextColor.GRAY));
        }
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(Component.text("[", NamedTextColor.DARK_GRAY))).append(((ComponentBuilder<Component, B>)line).build())).append(Component.text("]", NamedTextColor.DARK_GRAY))).build();
    }
    
    public static TextComponent generateDiskUsageDiagram(final double used, final double max, final int length) {
        final int usedChars = (int)(used * length / max);
        final int freeChars = length - usedChars;
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(Component.text("[", NamedTextColor.DARK_GRAY))).append(Component.text(Strings.repeat("\u2503", usedChars), NamedTextColor.YELLOW))).append(Component.text(Strings.repeat("\u257b", freeChars), NamedTextColor.GRAY))).append(Component.text("]", NamedTextColor.DARK_GRAY))).build();
    }
}
