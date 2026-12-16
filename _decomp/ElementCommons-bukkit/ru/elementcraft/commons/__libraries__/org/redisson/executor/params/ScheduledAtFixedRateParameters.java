// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor.params;

public class ScheduledAtFixedRateParameters extends ScheduledParameters
{
    private long period;
    private String executorId;
    private long spentTime;
    
    public ScheduledAtFixedRateParameters() {
    }
    
    public ScheduledAtFixedRateParameters(final String requestId) {
        super(requestId);
    }
    
    public long getSpentTime() {
        return this.spentTime;
    }
    
    public void setSpentTime(final long spentTime) {
        this.spentTime = spentTime;
    }
    
    public long getPeriod() {
        return this.period;
    }
    
    public void setPeriod(final long period) {
        this.period = period;
    }
    
    public String getExecutorId() {
        return this.executorId;
    }
    
    public void setExecutorId(final String executorId) {
        this.executorId = executorId;
    }
}
