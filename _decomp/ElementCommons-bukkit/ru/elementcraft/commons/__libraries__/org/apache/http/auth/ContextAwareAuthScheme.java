// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.auth;

import ru.elementcraft.commons.__libraries__.org.apache.http.Header;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpRequest;

public interface ContextAwareAuthScheme extends AuthScheme
{
    Header authenticate(final Credentials p0, final HttpRequest p1, final HttpContext p2) throws AuthenticationException;
}
