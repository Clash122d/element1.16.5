// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util.logging;

import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.Bukkit;
import java.util.logging.LogRecord;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Filter;

public class LogFilter implements Filter
{
    private final List<String> loggedRecords;
    
    public LogFilter() {
        this.loggedRecords = new ArrayList<String>();
    }
    
    @Override
    public boolean isLoggable(final LogRecord record) {
        if (record.getMessage() == null && record.getThrown() == null) {
            return false;
        }
        String recordString = "";
        if (record.getMessage() != null) {
            if (!record.getMessage().contains("ProjectKorra")) {
                if (record.getThrown() == null) {
                    return false;
                }
                if (record.getThrown().getMessage() == null) {
                    return false;
                }
                if (!record.getThrown().getMessage().contains("ProjectKorra")) {
                    return false;
                }
            }
            recordString = this.buildString(record);
        }
        else if (record.getThrown() != null) {
            if (record.getThrown().getMessage() == null) {
                return false;
            }
            if (!record.getThrown().getMessage().contains("ProjectKorra")) {
                return false;
            }
            recordString = this.buildString(record);
        }
        if (this.loggedRecords.contains(recordString)) {
            return false;
        }
        if (!Bukkit.getServer().getPluginManager().isPluginEnabled(ProjectKorra.plugin.getName())) {
            return false;
        }
        final String toRecord = recordString;
        Bukkit.getScheduler().runTaskLater((Plugin)ProjectKorra.plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                LogFilter.this.loggedRecords.add(toRecord);
            }
        }, 10L);
        return true;
    }
    
    private String buildString(final LogRecord record) {
        final StringBuilder builder = new StringBuilder();
        if (record.getMessage() != null) {
            builder.append(record.getMessage());
        }
        if (record.getThrown() != null) {
            final StringWriter writer = new StringWriter();
            record.getThrown().printStackTrace(new PrintWriter(writer));
            builder.append(writer);
        }
        return builder.toString();
    }
}
