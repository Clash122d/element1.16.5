// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.client;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpException;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponse;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpRequest;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpHost;

@Deprecated
public interface RequestDirector
{
    HttpResponse execute(final HttpHost p0, final HttpRequest p1, final HttpContext p2) throws HttpException, IOException;
}
