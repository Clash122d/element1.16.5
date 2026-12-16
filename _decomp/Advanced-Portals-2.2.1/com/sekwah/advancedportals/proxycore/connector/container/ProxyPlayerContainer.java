// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.proxycore.connector.container;

public interface ProxyPlayerContainer
{
    String getUUID();
    
    String getName();
    
    void sendServerPluginMessage(final byte[] p0);
}
