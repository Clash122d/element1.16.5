// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import java.io.Serializable;

public final class RemoteInvocationOptions implements Serializable
{
    private static final long serialVersionUID = -7715968073286484802L;
    private Long ackTimeoutInMillis;
    private Long executionTimeoutInMillis;
    
    private RemoteInvocationOptions() {
    }
    
    public RemoteInvocationOptions(final RemoteInvocationOptions copy) {
        this.ackTimeoutInMillis = copy.ackTimeoutInMillis;
        this.executionTimeoutInMillis = copy.executionTimeoutInMillis;
    }
    
    public static RemoteInvocationOptions defaults() {
        return new RemoteInvocationOptions().expectAckWithin(1L, TimeUnit.SECONDS).expectResultWithin(30L, TimeUnit.SECONDS);
    }
    
    public Long getAckTimeoutInMillis() {
        return this.ackTimeoutInMillis;
    }
    
    public Long getExecutionTimeoutInMillis() {
        return this.executionTimeoutInMillis;
    }
    
    public boolean isAckExpected() {
        return this.ackTimeoutInMillis != null;
    }
    
    public boolean isResultExpected() {
        return this.executionTimeoutInMillis != null;
    }
    
    public RemoteInvocationOptions expectAckWithin(final long ackTimeoutInMillis) {
        this.ackTimeoutInMillis = ackTimeoutInMillis;
        return this;
    }
    
    public RemoteInvocationOptions expectAckWithin(final long ackTimeout, final TimeUnit timeUnit) {
        this.ackTimeoutInMillis = timeUnit.toMillis(ackTimeout);
        return this;
    }
    
    public RemoteInvocationOptions noAck() {
        this.ackTimeoutInMillis = null;
        return this;
    }
    
    public RemoteInvocationOptions expectResultWithin(final long executionTimeoutInMillis) {
        this.executionTimeoutInMillis = executionTimeoutInMillis;
        return this;
    }
    
    public RemoteInvocationOptions expectResultWithin(final long executionTimeout, final TimeUnit timeUnit) {
        this.executionTimeoutInMillis = timeUnit.toMillis(executionTimeout);
        return this;
    }
    
    public RemoteInvocationOptions noResult() {
        this.executionTimeoutInMillis = null;
        return this;
    }
    
    @Override
    public String toString() {
        return "RemoteInvocationOptions[ackTimeoutInMillis=" + this.ackTimeoutInMillis + ", executionTimeoutInMillis=" + this.executionTimeoutInMillis + ']';
    }
}
