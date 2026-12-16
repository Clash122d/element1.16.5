// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.client;

import ru.elementcraft.commons.__libraries__.org.apache.http.ProtocolException;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponse;

@Deprecated
public interface RedirectHandler
{
    boolean isRedirectRequested(final HttpResponse p0, final HttpContext p1);
    
    URI getLocationURI(final HttpResponse p0, final HttpContext p1) throws ProtocolException;
}
