// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.remote;

import java.io.Serializable;

public class RemoteServiceAck implements RRemoteServiceResponse, Serializable
{
    private static final long serialVersionUID = -6332680404562746984L;
    private String id;
    
    public RemoteServiceAck() {
    }
    
    public RemoteServiceAck(final String id) {
        this.id = id;
    }
    
    @Override
    public String getId() {
        return this.id;
    }
    
    @Override
    public String toString() {
        return "RemoteServiceAck [id=" + this.id + "]";
    }
}
