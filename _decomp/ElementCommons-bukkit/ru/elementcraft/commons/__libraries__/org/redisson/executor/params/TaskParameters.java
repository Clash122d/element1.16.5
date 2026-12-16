// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor.params;

import java.io.Serializable;

public class TaskParameters implements Serializable
{
    private static final long serialVersionUID = -5662511632962297898L;
    private String className;
    private byte[] classBody;
    private byte[] lambdaBody;
    private byte[] state;
    private String requestId;
    private long ttl;
    
    public TaskParameters() {
    }
    
    public TaskParameters(final String requestId) {
        this.requestId = requestId;
    }
    
    public TaskParameters(final String requestId, final String className, final byte[] classBody, final byte[] lambdaBody, final byte[] state) {
        this.requestId = requestId;
        this.className = className;
        this.classBody = classBody;
        this.state = state;
        this.lambdaBody = lambdaBody;
    }
    
    public long getTtl() {
        return this.ttl;
    }
    
    public void setTtl(final long ttl) {
        this.ttl = ttl;
    }
    
    public byte[] getLambdaBody() {
        return this.lambdaBody;
    }
    
    public void setLambdaBody(final byte[] lambdaBody) {
        this.lambdaBody = lambdaBody;
    }
    
    public String getClassName() {
        return this.className;
    }
    
    public void setClassName(final String className) {
        this.className = className;
    }
    
    public byte[] getClassBody() {
        return this.classBody;
    }
    
    public void setClassBody(final byte[] classBody) {
        this.classBody = classBody;
    }
    
    public byte[] getState() {
        return this.state;
    }
    
    public void setState(final byte[] state) {
        this.state = state;
    }
    
    public String getRequestId() {
        return this.requestId;
    }
    
    public void setRequestId(final String requestId) {
        this.requestId = requestId;
    }
    
    @Override
    public String toString() {
        return "TaskParameters{className='" + this.className + '\'' + ", requestId='" + this.requestId + '\'' + '}';
    }
}
