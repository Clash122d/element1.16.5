// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import java.net.SocketAddress;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;

public abstract class HttpResponseStatus
{
    private final Uri uri;
    
    public HttpResponseStatus(final Uri uri) {
        this.uri = uri;
    }
    
    public Uri getUri() {
        return this.uri;
    }
    
    public abstract int getStatusCode();
    
    public abstract String getStatusText();
    
    public abstract String getProtocolName();
    
    public abstract int getProtocolMajorVersion();
    
    public abstract int getProtocolMinorVersion();
    
    public abstract String getProtocolText();
    
    public abstract SocketAddress getRemoteAddress();
    
    public abstract SocketAddress getLocalAddress();
    
    @Override
    public String toString() {
        return this.getStatusCode() + " " + this.getStatusText();
    }
}
