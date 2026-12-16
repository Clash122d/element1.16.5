// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.impl;

import java.io.Writer;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.io.PrintWriter;
import java.time.Duration;

public class AbandonedConfig
{
    private static final Duration DEFAULT_REMOVE_ABANDONED_TIMEOUT_DURATION;
    private boolean removeAbandonedOnBorrow;
    private boolean removeAbandonedOnMaintenance;
    private Duration removeAbandonedTimeoutDuration;
    private boolean logAbandoned;
    private boolean requireFullStackTrace;
    private PrintWriter logWriter;
    private boolean useUsageTracking;
    
    public static AbandonedConfig copy(final AbandonedConfig abandonedConfig) {
        return (abandonedConfig == null) ? null : new AbandonedConfig(abandonedConfig);
    }
    
    public AbandonedConfig() {
        this.removeAbandonedTimeoutDuration = AbandonedConfig.DEFAULT_REMOVE_ABANDONED_TIMEOUT_DURATION;
        this.requireFullStackTrace = true;
        this.logWriter = new PrintWriter(new OutputStreamWriter(System.out, Charset.defaultCharset()));
    }
    
    private AbandonedConfig(final AbandonedConfig abandonedConfig) {
        this.removeAbandonedTimeoutDuration = AbandonedConfig.DEFAULT_REMOVE_ABANDONED_TIMEOUT_DURATION;
        this.requireFullStackTrace = true;
        this.logWriter = new PrintWriter(new OutputStreamWriter(System.out, Charset.defaultCharset()));
        this.setLogAbandoned(abandonedConfig.getLogAbandoned());
        this.setLogWriter(abandonedConfig.getLogWriter());
        this.setRemoveAbandonedOnBorrow(abandonedConfig.getRemoveAbandonedOnBorrow());
        this.setRemoveAbandonedOnMaintenance(abandonedConfig.getRemoveAbandonedOnMaintenance());
        this.setRemoveAbandonedTimeout(abandonedConfig.getRemoveAbandonedTimeoutDuration());
        this.setUseUsageTracking(abandonedConfig.getUseUsageTracking());
        this.setRequireFullStackTrace(abandonedConfig.getRequireFullStackTrace());
    }
    
    public boolean getLogAbandoned() {
        return this.logAbandoned;
    }
    
    public PrintWriter getLogWriter() {
        return this.logWriter;
    }
    
    public boolean getRemoveAbandonedOnBorrow() {
        return this.removeAbandonedOnBorrow;
    }
    
    public boolean getRemoveAbandonedOnMaintenance() {
        return this.removeAbandonedOnMaintenance;
    }
    
    @Deprecated
    public int getRemoveAbandonedTimeout() {
        return (int)this.removeAbandonedTimeoutDuration.getSeconds();
    }
    
    public Duration getRemoveAbandonedTimeoutDuration() {
        return this.removeAbandonedTimeoutDuration;
    }
    
    public boolean getRequireFullStackTrace() {
        return this.requireFullStackTrace;
    }
    
    public boolean getUseUsageTracking() {
        return this.useUsageTracking;
    }
    
    public void setLogAbandoned(final boolean logAbandoned) {
        this.logAbandoned = logAbandoned;
    }
    
    public void setLogWriter(final PrintWriter logWriter) {
        this.logWriter = logWriter;
    }
    
    public void setRemoveAbandonedOnBorrow(final boolean removeAbandonedOnBorrow) {
        this.removeAbandonedOnBorrow = removeAbandonedOnBorrow;
    }
    
    public void setRemoveAbandonedOnMaintenance(final boolean removeAbandonedOnMaintenance) {
        this.removeAbandonedOnMaintenance = removeAbandonedOnMaintenance;
    }
    
    public void setRemoveAbandonedTimeout(final Duration removeAbandonedTimeout) {
        this.removeAbandonedTimeoutDuration = PoolImplUtils.nonNull(removeAbandonedTimeout, AbandonedConfig.DEFAULT_REMOVE_ABANDONED_TIMEOUT_DURATION);
    }
    
    @Deprecated
    public void setRemoveAbandonedTimeout(final int removeAbandonedTimeoutSeconds) {
        this.setRemoveAbandonedTimeout(Duration.ofSeconds(removeAbandonedTimeoutSeconds));
    }
    
    public void setRequireFullStackTrace(final boolean requireFullStackTrace) {
        this.requireFullStackTrace = requireFullStackTrace;
    }
    
    public void setUseUsageTracking(final boolean useUsageTracking) {
        this.useUsageTracking = useUsageTracking;
    }
    
    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder();
        builder.append("AbandonedConfig [removeAbandonedOnBorrow=");
        builder.append(this.removeAbandonedOnBorrow);
        builder.append(", removeAbandonedOnMaintenance=");
        builder.append(this.removeAbandonedOnMaintenance);
        builder.append(", removeAbandonedTimeoutDuration=");
        builder.append(this.removeAbandonedTimeoutDuration);
        builder.append(", logAbandoned=");
        builder.append(this.logAbandoned);
        builder.append(", logWriter=");
        builder.append(this.logWriter);
        builder.append(", useUsageTracking=");
        builder.append(this.useUsageTracking);
        builder.append("]");
        return builder.toString();
    }
    
    static {
        DEFAULT_REMOVE_ABANDONED_TIMEOUT_DURATION = Duration.ofMinutes(5L);
    }
}
