// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor.params;

public class ScheduledParameters extends TaskParameters
{
    private long startTime;
    
    public ScheduledParameters() {
    }
    
    public ScheduledParameters(final String requestId) {
        super(requestId);
    }
    
    public ScheduledParameters(final String id, final String className, final byte[] classBody, final byte[] lambdaBody, final byte[] state, final long startTime) {
        super(id, className, classBody, lambdaBody, state);
        this.startTime = startTime;
    }
    
    public long getStartTime() {
        return this.startTime;
    }
    
    public void setStartTime(final long startTime) {
        this.startTime = startTime;
    }
}
