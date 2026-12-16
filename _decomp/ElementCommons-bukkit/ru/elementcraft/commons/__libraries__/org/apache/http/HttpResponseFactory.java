// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http;

import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;

public interface HttpResponseFactory
{
    HttpResponse newHttpResponse(final ProtocolVersion p0, final int p1, final HttpContext p2);
    
    HttpResponse newHttpResponse(final StatusLine p0, final HttpContext p1);
}
