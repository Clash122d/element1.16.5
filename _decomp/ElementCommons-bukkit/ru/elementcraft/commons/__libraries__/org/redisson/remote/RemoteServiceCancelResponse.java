// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.remote;

import java.io.Serializable;

public class RemoteServiceCancelResponse implements RRemoteServiceResponse, Serializable
{
    private static final long serialVersionUID = -4356901222132702182L;
    private String id;
    private boolean canceled;
    
    public RemoteServiceCancelResponse() {
    }
    
    public RemoteServiceCancelResponse(final String id, final boolean canceled) {
        this.canceled = canceled;
        this.id = id;
    }
    
    public boolean isCanceled() {
        return this.canceled;
    }
    
    @Override
    public String getId() {
        return this.id;
    }
}
