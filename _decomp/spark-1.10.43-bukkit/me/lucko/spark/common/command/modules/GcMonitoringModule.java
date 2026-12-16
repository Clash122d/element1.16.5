// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.command.modules;

import me.lucko.spark.lib.adventure.text.ComponentBuilder;
import java.lang.management.MemoryUsage;
import com.sun.management.GarbageCollectionNotificationInfo;
import me.lucko.spark.common.monitor.memory.GarbageCollectionMonitor;
import me.lucko.spark.common.command.Arguments;
import me.lucko.spark.common.command.CommandResponseHandler;
import me.lucko.spark.common.command.sender.CommandSender;
import me.lucko.spark.common.SparkPlatform;
import java.util.Iterator;
import java.util.List;
import me.lucko.spark.common.util.FormatUtil;
import java.util.Map;
import me.lucko.spark.common.monitor.memory.GarbageCollectorStatistics;
import me.lucko.spark.lib.adventure.text.format.TextColor;
import me.lucko.spark.lib.adventure.text.format.TextDecoration;
import me.lucko.spark.lib.adventure.text.format.NamedTextColor;
import me.lucko.spark.lib.adventure.text.TextComponent;
import java.util.LinkedList;
import me.lucko.spark.lib.adventure.text.Component;
import me.lucko.spark.common.command.Command;
import java.util.function.Consumer;
import java.text.DecimalFormat;
import me.lucko.spark.common.command.CommandModule;

public class GcMonitoringModule implements CommandModule
{
    private static final DecimalFormat DF;
    private ReportingGcMonitor activeGcMonitor;
    
    public GcMonitoringModule() {
        this.activeGcMonitor = null;
    }
    
    @Override
    public void close() {
        if (this.activeGcMonitor != null) {
            this.activeGcMonitor.close();
            this.activeGcMonitor = null;
        }
    }
    
    @Override
    public void registerCommands(final Consumer<Command> consumer) {
        consumer.accept(Command.builder().aliases("gc").executor((platform, sender, resp, arguments) -> {
            resp.replyPrefixed(Component.text("Calculating GC statistics..."));
            final List<Component> report = new LinkedList<Component>();
            report.add(Component.empty());
            report.add(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(Component.text(">", NamedTextColor.DARK_GRAY, TextDecoration.BOLD))).append(Component.space())).append(Component.text("Garbage Collector statistics", NamedTextColor.GOLD))).build());
            final long serverUptime = System.currentTimeMillis() - platform.getServerNormalOperationStartTime();
            final Map<String, GarbageCollectorStatistics> collectorStats = GarbageCollectorStatistics.pollStatsSubtractInitial(platform.getStartupGcStatistics());
            collectorStats.entrySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Map.Entry<String, GarbageCollectorStatistics> collector = iterator.next();
                final String collectorName = collector.getKey();
                final double collectionTime = (double)collector.getValue().getCollectionTime();
                final long collectionCount = collector.getValue().getCollectionCount();
                report.add(Component.empty());
                if (collectionCount == 0L) {
                    report.add(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)Component.text().content("    ")).append(Component.text(collectorName + " collector:", NamedTextColor.GRAY))).build());
                    report.add(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text().content("      ")).append(Component.text(0, NamedTextColor.WHITE))).append(Component.text(" collections", NamedTextColor.GRAY))).build());
                }
                else {
                    final double averageCollectionTime = collectionTime / collectionCount;
                    final double averageFrequency = (serverUptime - collectionTime) / collectionCount;
                    report.add(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)Component.text().content("    ")).append(Component.text(collectorName + " collector:", NamedTextColor.GRAY))).build());
                    report.add(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text().content("      ")).append(Component.text(GcMonitoringModule.DF.format(averageCollectionTime), NamedTextColor.GOLD))).append(Component.text(" ms avg", NamedTextColor.GRAY))).append(Component.text(", ", NamedTextColor.DARK_GRAY))).append(Component.text(collectionCount, NamedTextColor.WHITE))).append(Component.text(" total collections", NamedTextColor.GRAY))).build());
                    report.add(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text().content("      ")).append(Component.text(FormatUtil.formatSeconds((long)averageFrequency / 1000L), NamedTextColor.WHITE))).append(Component.text(" avg frequency", NamedTextColor.GRAY))).build());
                }
            }
            if (collectorStats.isEmpty()) {
                resp.replyPrefixed(Component.text("No garbage collectors are reporting data."));
            }
            else {
                resp.reply(report);
            }
            return;
        }).build());
        consumer.accept(Command.builder().aliases("gcmonitor", "gcmonitoring").executor((platform, sender, resp, arguments) -> {
            if (this.activeGcMonitor == null) {
                this.activeGcMonitor = new ReportingGcMonitor(platform, resp);
                resp.broadcastPrefixed(Component.text("GC monitor enabled."));
            }
            else {
                this.close();
                resp.broadcastPrefixed(Component.text("GC monitor disabled."));
            }
        }).build());
    }
    
    static {
        DF = new DecimalFormat("#.##");
    }
    
    private static class ReportingGcMonitor extends GarbageCollectionMonitor implements Listener
    {
        private final SparkPlatform platform;
        private final CommandResponseHandler resp;
        
        ReportingGcMonitor(final SparkPlatform platform, final CommandResponseHandler resp) {
            this.platform = platform;
            this.resp = resp;
            this.addListener(this);
        }
        
        @Override
        public void onGc(final GarbageCollectionNotificationInfo data) {
            final String gcType = GarbageCollectionMonitor.getGcType(data);
            final String gcCause = (data.getGcCause() != null) ? (" (cause = " + data.getGcCause() + ")") : "";
            final Map<String, MemoryUsage> beforeUsages = data.getGcInfo().getMemoryUsageBeforeGc();
            final Map<String, MemoryUsage> afterUsages = data.getGcInfo().getMemoryUsageAfterGc();
            this.platform.getPlugin().executeAsync(() -> {
                final List<Component> report = new LinkedList<Component>();
                report.add(CommandResponseHandler.applyPrefix(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).color((TextColor)NamedTextColor.GRAY)).append(Component.text(gcType + " "))).append(Component.text("GC", NamedTextColor.RED))).append(Component.text(" lasting "))).append(Component.text(GcMonitoringModule.DF.format(data.getGcInfo().getDuration()), NamedTextColor.GOLD))).append(Component.text(" ms." + gcCause))).build()));
                afterUsages.entrySet().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Map.Entry<String, MemoryUsage> entry = iterator.next();
                    final String type = entry.getKey();
                    final MemoryUsage after = entry.getValue();
                    final MemoryUsage before = beforeUsages.get(type);
                    if (before == null) {
                        continue;
                    }
                    else {
                        final long diff = before.getUsed() - after.getUsed();
                        if (diff == 0L) {
                            continue;
                        }
                        else if (diff > 0L) {
                            report.add(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text().content("  ")).append(Component.text(FormatUtil.formatBytes(diff), NamedTextColor.GOLD))).append(Component.text(" freed from ", NamedTextColor.DARK_GRAY))).append(Component.text(type, NamedTextColor.GRAY))).build());
                            report.add(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text().content("    ")).append(Component.text(FormatUtil.formatBytes(before.getUsed()), NamedTextColor.GRAY))).append(Component.text(" \u2192 ", NamedTextColor.DARK_GRAY))).append(Component.text(FormatUtil.formatBytes(after.getUsed()), NamedTextColor.GRAY))).append(Component.space())).append(Component.text("(", NamedTextColor.DARK_GRAY))).append(Component.text(FormatUtil.percent((double)diff, (double)before.getUsed()), NamedTextColor.WHITE))).append(Component.text(")", NamedTextColor.DARK_GRAY))).build());
                        }
                        else {
                            report.add(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text().content("  ")).append(Component.text(FormatUtil.formatBytes(-diff), NamedTextColor.GOLD))).append(Component.text(" moved to ", NamedTextColor.DARK_GRAY))).append(Component.text(type, NamedTextColor.GRAY))).build());
                            report.add(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text().content("    ")).append(Component.text(FormatUtil.formatBytes(before.getUsed()), NamedTextColor.GRAY))).append(Component.text(" \u2192 ", NamedTextColor.DARK_GRAY))).append(Component.text(FormatUtil.formatBytes(after.getUsed()), NamedTextColor.GRAY))).build());
                        }
                    }
                }
                this.resp.broadcast(report);
            });
        }
    }
}
