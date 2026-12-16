// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;

public interface ProxyServerSelector
{
    public static final ProxyServerSelector NO_PROXY_SELECTOR = uri -> null;
    
    ProxyServer select(final Uri p0);
}
