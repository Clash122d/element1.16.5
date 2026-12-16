// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.remote;

import java.io.Serializable;

public class RemoteServiceCancelRequest implements Serializable
{
    private static final long serialVersionUID = -4800574267648904260L;
    private boolean mayInterruptIfRunning;
    private boolean sendResponse;
    
    public RemoteServiceCancelRequest() {
    }
    
    public RemoteServiceCancelRequest(final boolean mayInterruptIfRunning, final boolean sendResponse) {
        this.mayInterruptIfRunning = mayInterruptIfRunning;
        this.sendResponse = sendResponse;
    }
    
    public boolean isSendResponse() {
        return this.sendResponse;
    }
    
    public boolean isMayInterruptIfRunning() {
        return this.mayInterruptIfRunning;
    }
}
