// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.conn;

import ru.elementcraft.commons.__libraries__.org.apache.http.config.ConnectionConfig;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpConnection;

public interface HttpConnectionFactory<T, C extends HttpConnection>
{
    C create(final T p0, final ConnectionConfig p1);
}
