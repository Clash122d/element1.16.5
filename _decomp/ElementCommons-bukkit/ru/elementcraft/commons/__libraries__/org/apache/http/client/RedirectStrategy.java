// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.client;

import ru.elementcraft.commons.__libraries__.org.apache.http.client.methods.HttpUriRequest;
import ru.elementcraft.commons.__libraries__.org.apache.http.ProtocolException;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponse;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpRequest;

public interface RedirectStrategy
{
    boolean isRedirected(final HttpRequest p0, final HttpResponse p1, final HttpContext p2) throws ProtocolException;
    
    HttpUriRequest getRedirect(final HttpRequest p0, final HttpResponse p1, final HttpContext p2) throws ProtocolException;
}
