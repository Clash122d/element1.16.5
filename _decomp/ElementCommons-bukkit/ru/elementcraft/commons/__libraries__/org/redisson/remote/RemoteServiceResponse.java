// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.remote;

import java.io.Serializable;

public class RemoteServiceResponse implements RRemoteServiceResponse, Serializable
{
    private static final long serialVersionUID = -1958922748139674253L;
    private Object result;
    private Throwable error;
    private String id;
    
    public RemoteServiceResponse() {
    }
    
    public RemoteServiceResponse(final String id, final Object result) {
        this.result = result;
        this.id = id;
    }
    
    public RemoteServiceResponse(final String id, final Throwable error) {
        this.error = error;
        this.id = id;
    }
    
    @Override
    public String getId() {
        return this.id;
    }
    
    public Throwable getError() {
        return this.error;
    }
    
    public Object getResult() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "RemoteServiceResponse{result=" + this.result + ", error=" + this.error + ", id='" + this.id + '\'' + '}';
    }
}
