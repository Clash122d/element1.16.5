// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.util.report;

import org.bukkit.plugin.Plugin;
import com.sk89q.worldedit.util.report.StackTraceReport;
import java.util.Arrays;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.bukkit.util.HandlerTracer;
import com.sk89q.worldguard.bukkit.event.debug.CancelAttempt;
import java.util.List;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import com.sk89q.worldedit.util.report.Report;

public class CancelReport implements Report
{
    private final Event event;
    private final Cancellable cancellable;
    private final List<CancelAttempt> cancels;
    private final HandlerTracer tracer;
    private final int stackTruncateLength;
    private boolean detectingPlugin;
    
    public <T extends Event & Cancellable> CancelReport(final T event, final List<CancelAttempt> cancels, final int stackTruncateLength) {
        this.detectingPlugin = true;
        Preconditions.checkNotNull((Object)event, (Object)"event");
        Preconditions.checkNotNull((Object)cancels, (Object)"cancels");
        this.event = event;
        this.cancellable = event;
        this.cancels = cancels;
        this.tracer = new HandlerTracer(event);
        this.stackTruncateLength = stackTruncateLength;
    }
    
    public boolean isDetectingPlugin() {
        return this.detectingPlugin;
    }
    
    public void setDetectingPlugin(final boolean detectingPlugin) {
        this.detectingPlugin = detectingPlugin;
    }
    
    private StackTraceElement[] truncateStackTrace(final StackTraceElement[] elements) {
        final int newLength = elements.length - this.stackTruncateLength;
        if (newLength <= 0) {
            return new StackTraceElement[0];
        }
        return Arrays.copyOf(elements, newLength);
    }
    
    public String getTitle() {
        return null;
    }
    
    @Override
    public String toString() {
        if (!this.cancels.isEmpty()) {
            final StringBuilder builder = new StringBuilder();
            builder.append("Was the action blocked? ").append(this.cancellable.isCancelled() ? "YES" : "NO").append("\n");
            if (this.cancels.size() != 1) {
                builder.append("Entry #1 had the last word.\n");
            }
            for (int i = this.cancels.size() - 1; i >= 0; --i) {
                final CancelAttempt cancel = this.cancels.get(i);
                final int index = this.cancels.size() - i;
                final StackTraceElement[] stackTrace = this.truncateStackTrace(cancel.getStackTrace());
                final Plugin cause = this.tracer.detectPlugin(stackTrace);
                builder.append("#").append(index).append(" ");
                builder.append(getCancelText(cancel.getAfter()));
                builder.append(" by ");
                if (this.detectingPlugin && cause != null) {
                    builder.append(cause.getName());
                }
                else {
                    builder.append(" (NOT KNOWN - use the stack trace below)");
                    builder.append("\n");
                    builder.append(new StackTraceReport(stackTrace).toString().replaceAll("(?m)^", "\t"));
                }
                builder.append("\n");
            }
            return builder.toString();
        }
        return "No plugins cancelled the event. Other causes for cancellation: (1) Bukkit may be using a different event for the action  (example: buckets have their own bucket events); or (2) Minecraft's spawn protection has not been disabled.";
    }
    
    private static String getCancelText(final boolean flag) {
        return flag ? "BLOCKED" : "ALLOWED";
    }
}
