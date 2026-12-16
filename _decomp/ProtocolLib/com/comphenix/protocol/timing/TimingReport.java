// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.timing;

import com.google.common.base.Strings;
import java.util.Iterator;
import com.comphenix.protocol.PacketType;
import java.util.Collection;
import java.util.TreeSet;
import java.io.IOException;
import com.google.common.collect.UnmodifiableIterator;
import java.io.BufferedWriter;
import java.io.Writer;
import java.util.Map;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import com.google.common.collect.ImmutableMap;
import java.util.Date;

public class TimingReport
{
    private static final String NEWLINE;
    private static final String META_STARTED;
    private static final String META_STOPPED;
    private static final String PLUGIN_HEADER;
    private static final String LISTENER_HEADER;
    private static final String SEPERATION_LINE;
    private static final String STATISTICS_HEADER;
    private static final String STATISTICS_ROW;
    private static final String SUM_MAIN_THREAD;
    private final Date startTime;
    private final Date stopTime;
    private final ImmutableMap<String, ImmutableMap<TimingListenerType, PluginTimingTracker>> trackerMap;
    
    public TimingReport(final Date startTime, final Date stopTime, final ImmutableMap<String, ImmutableMap<TimingListenerType, PluginTimingTracker>> trackerMap) {
        this.startTime = startTime;
        this.stopTime = stopTime;
        this.trackerMap = trackerMap;
    }
    
    public void saveTo(final Path path) throws IOException {
        final long seconds = Math.abs((this.stopTime.getTime() - this.startTime.getTime()) / 1000L);
        try (final BufferedWriter writer = Files.newBufferedWriter(path, new OpenOption[0])) {
            writer.write(String.format(TimingReport.META_STARTED, this.startTime));
            writer.write(String.format(TimingReport.META_STOPPED, this.stopTime, seconds));
            writer.write(TimingReport.NEWLINE);
            for (final Map.Entry<String, ImmutableMap<TimingListenerType, PluginTimingTracker>> pluginEntry : this.trackerMap.entrySet()) {
                writer.write(String.format(TimingReport.PLUGIN_HEADER, pluginEntry.getKey()));
                for (final Map.Entry<TimingListenerType, PluginTimingTracker> entry : pluginEntry.getValue().entrySet()) {
                    final TimingListenerType type = entry.getKey();
                    final PluginTimingTracker tracker = entry.getValue();
                    if (tracker.hasReceivedData()) {
                        writer.write(String.format(TimingReport.LISTENER_HEADER, type));
                        writer.write(TimingReport.SEPERATION_LINE);
                        this.saveStatistics(writer, tracker, type);
                        writer.write(TimingReport.SEPERATION_LINE);
                    }
                }
                writer.write(TimingReport.NEWLINE);
            }
        }
    }
    
    private void saveStatistics(final Writer destination, final PluginTimingTracker tracker, final TimingListenerType type) throws IOException {
        final Map<PacketType, StatisticsStream> streams = tracker.getStatistics();
        StatisticsStream sum = new StatisticsStream();
        int count = 0;
        destination.write(TimingReport.STATISTICS_HEADER);
        destination.write(TimingReport.SEPERATION_LINE);
        for (final PacketType key : new TreeSet(streams.keySet())) {
            final StatisticsStream stream = streams.get(key);
            if (stream != null && stream.getCount() > 0) {
                this.printStatistic(destination, key, stream);
                ++count;
                sum = sum.add(stream);
            }
        }
        if (count > 1) {
            this.printStatistic(destination, null, sum);
        }
        if (type == TimingListenerType.SYNC_OUTBOUND) {
            destination.write(String.format(TimingReport.SUM_MAIN_THREAD, this.nanoToMillis(sum.getCount() * sum.getMean())));
        }
    }
    
    private void printStatistic(final Writer destination, final PacketType key, final StatisticsStream stream) throws IOException {
        destination.write(String.format(TimingReport.STATISTICS_ROW, (key != null) ? key.getProtocol() : "SUM", (key != null) ? key.name() : "-", stream.getCount(), this.nanoToMillis(stream.getMinimum()), this.nanoToMillis(stream.getMaximum()), this.nanoToMillis(stream.getMean()), this.nanoToMillis(stream.getStandardDeviation())));
    }
    
    private double nanoToMillis(final double value) {
        return value / 1000000.0;
    }
    
    static {
        NEWLINE = System.getProperty("line.separator");
        META_STARTED = "Started: %s" + TimingReport.NEWLINE;
        META_STOPPED = "Stopped: %s (after %s seconds)" + TimingReport.NEWLINE;
        PLUGIN_HEADER = "=== PLUGIN %s ===" + TimingReport.NEWLINE;
        LISTENER_HEADER = " TYPE: %s " + TimingReport.NEWLINE;
        SEPERATION_LINE = " " + Strings.repeat("-", 139) + TimingReport.NEWLINE;
        STATISTICS_HEADER = " Protocol:      Name:                         Count:       Min (ms):       Max (ms):       Mean (ms):      Std (ms): " + TimingReport.NEWLINE;
        STATISTICS_ROW = " %-14s %-29s %-12d %-15.6f %-15.6f %-15.6f %.6f " + TimingReport.NEWLINE;
        SUM_MAIN_THREAD = " => Time on main thread: %.6f ms" + TimingReport.NEWLINE;
    }
}
