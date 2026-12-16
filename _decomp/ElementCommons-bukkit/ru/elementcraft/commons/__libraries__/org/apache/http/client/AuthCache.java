// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.client;

import ru.elementcraft.commons.__libraries__.org.apache.http.auth.AuthScheme;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpHost;

public interface AuthCache
{
    void put(final HttpHost p0, final AuthScheme p1);
    
    AuthScheme get(final HttpHost p0);
    
    void remove(final HttpHost p0);
    
    void clear();
}
