// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor.params;

public class ScheduledCronExpressionParameters extends ScheduledParameters
{
    private String cronExpression;
    private String timezone;
    private String executorId;
    
    public ScheduledCronExpressionParameters() {
    }
    
    public ScheduledCronExpressionParameters(final String requestId) {
        super(requestId);
    }
    
    public String getCronExpression() {
        return this.cronExpression;
    }
    
    public void setCronExpression(final String cronExpression) {
        this.cronExpression = cronExpression;
    }
    
    public String getTimezone() {
        return this.timezone;
    }
    
    public void setTimezone(final String timezone) {
        this.timezone = timezone;
    }
    
    public String getExecutorId() {
        return this.executorId;
    }
    
    public void setExecutorId(final String executorId) {
        this.executorId = executorId;
    }
}
