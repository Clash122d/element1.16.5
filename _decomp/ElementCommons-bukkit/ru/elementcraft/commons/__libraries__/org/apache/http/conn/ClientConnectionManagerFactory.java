// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.conn;

import ru.elementcraft.commons.__libraries__.org.apache.http.conn.scheme.SchemeRegistry;
import ru.elementcraft.commons.__libraries__.org.apache.http.params.HttpParams;

@Deprecated
public interface ClientConnectionManagerFactory
{
    ClientConnectionManager newInstance(final HttpParams p0, final SchemeRegistry p1);
}
