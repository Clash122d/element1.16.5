// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor.params;

public class ScheduledWithFixedDelayParameters extends ScheduledParameters
{
    private long delay;
    private String executorId;
    
    public ScheduledWithFixedDelayParameters() {
    }
    
    public ScheduledWithFixedDelayParameters(final String requestId) {
        super(requestId);
    }
    
    public long getDelay() {
        return this.delay;
    }
    
    public void setDelay(final long delay) {
        this.delay = delay;
    }
    
    public String getExecutorId() {
        return this.executorId;
    }
    
    public void setExecutorId(final String executorId) {
        this.executorId = executorId;
    }
}
