// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.conn.routing;

import ru.elementcraft.commons.__libraries__.org.apache.http.HttpException;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpRequest;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpHost;

public interface HttpRoutePlanner
{
    HttpRoute determineRoute(final HttpHost p0, final HttpRequest p1, final HttpContext p2) throws HttpException;
}
