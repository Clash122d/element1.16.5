// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.remote;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RemoteInvocationOptions;
import java.io.Serializable;

public class RemoteServiceRequest implements Serializable
{
    private static final long serialVersionUID = -1711385312384040075L;
    private String id;
    private String executorId;
    private String methodName;
    private long[] signature;
    private Object[] args;
    private RemoteInvocationOptions options;
    private long date;
    
    public RemoteServiceRequest() {
    }
    
    public RemoteServiceRequest(final String id) {
        this.id = id;
    }
    
    public RemoteServiceRequest(final String executorId, final String id, final String methodName, final long[] signature, final Object[] args, final RemoteInvocationOptions options, final long date) {
        this.id = id;
        this.executorId = executorId;
        this.methodName = methodName;
        this.signature = signature;
        this.args = args;
        this.options = options;
        this.date = date;
    }
    
    public long getDate() {
        return this.date;
    }
    
    public String getExecutorId() {
        return this.executorId;
    }
    
    public String getId() {
        return this.id;
    }
    
    public Object[] getArgs() {
        return this.args;
    }
    
    public long[] getSignature() {
        return this.signature;
    }
    
    public RemoteInvocationOptions getOptions() {
        return this.options;
    }
    
    public String getMethodName() {
        return this.methodName;
    }
    
    @Override
    public String toString() {
        return "RemoteServiceRequest [requestId=" + this.id + ", methodName=" + this.methodName + ", signature=" + Arrays.toString(this.signature) + ", args=" + Arrays.toString(this.args) + ", options=" + this.options + ", date=" + this.date + "]";
    }
}
