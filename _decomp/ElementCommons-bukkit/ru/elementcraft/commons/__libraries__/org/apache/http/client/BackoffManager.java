// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.client;

import ru.elementcraft.commons.__libraries__.org.apache.http.conn.routing.HttpRoute;

public interface BackoffManager
{
    void backOff(final HttpRoute p0);
    
    void probe(final HttpRoute p0);
}
