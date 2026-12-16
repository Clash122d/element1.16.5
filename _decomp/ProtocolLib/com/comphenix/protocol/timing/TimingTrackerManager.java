// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.timing;

import java.util.concurrent.ConcurrentHashMap;
import com.comphenix.protocol.events.PacketListener;
import java.util.Calendar;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.Date;
import java.util.concurrent.atomic.AtomicBoolean;

public class TimingTrackerManager
{
    private static final AtomicBoolean IS_TRACKING;
    private static volatile Date startTime;
    private static volatile Date stopTime;
    private static final Map<String, ImmutableMap<TimingListenerType, PluginTimingTracker>> TRACKER_MAP;
    
    public static boolean startTracking() {
        if (TimingTrackerManager.IS_TRACKING.compareAndSet(false, true)) {
            TimingTrackerManager.startTime = Calendar.getInstance().getTime();
            return true;
        }
        return false;
    }
    
    public static boolean isTracking() {
        return TimingTrackerManager.IS_TRACKING.get();
    }
    
    public static boolean stopTracking() {
        if (TimingTrackerManager.IS_TRACKING.compareAndSet(true, false)) {
            TimingTrackerManager.stopTime = Calendar.getInstance().getTime();
            return true;
        }
        return false;
    }
    
    public static TimingReport createReportAndReset() {
        final TimingReport report = new TimingReport(TimingTrackerManager.startTime, TimingTrackerManager.stopTime, (ImmutableMap<String, ImmutableMap<TimingListenerType, PluginTimingTracker>>)ImmutableMap.copyOf((Map)TimingTrackerManager.TRACKER_MAP));
        TimingTrackerManager.TRACKER_MAP.clear();
        return report;
    }
    
    public static TimingTracker get(final PacketListener listener, final TimingListenerType type) {
        if (!TimingTrackerManager.IS_TRACKING.get()) {
            return TimingTracker.EMPTY;
        }
        final String plugin = listener.getPlugin().getName();
        return (TimingTracker)TimingTrackerManager.TRACKER_MAP.computeIfAbsent(plugin, k -> newTrackerMap()).get((Object)type);
    }
    
    private static ImmutableMap<TimingListenerType, PluginTimingTracker> newTrackerMap() {
        final ImmutableMap.Builder<TimingListenerType, PluginTimingTracker> builder = (ImmutableMap.Builder<TimingListenerType, PluginTimingTracker>)ImmutableMap.builder();
        for (final TimingListenerType type : TimingListenerType.values()) {
            builder.put((Object)type, (Object)new PluginTimingTracker());
        }
        return (ImmutableMap<TimingListenerType, PluginTimingTracker>)builder.build();
    }
    
    static {
        IS_TRACKING = new AtomicBoolean();
        TRACKER_MAP = new ConcurrentHashMap<String, ImmutableMap<TimingListenerType, PluginTimingTracker>>();
    }
}
