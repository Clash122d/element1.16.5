// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.client;

import ru.elementcraft.commons.__libraries__.org.apache.http.auth.AuthenticationException;
import ru.elementcraft.commons.__libraries__.org.apache.http.auth.AuthScheme;
import ru.elementcraft.commons.__libraries__.org.apache.http.auth.MalformedChallengeException;
import ru.elementcraft.commons.__libraries__.org.apache.http.Header;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponse;

@Deprecated
public interface AuthenticationHandler
{
    boolean isAuthenticationRequested(final HttpResponse p0, final HttpContext p1);
    
    Map<String, Header> getChallenges(final HttpResponse p0, final HttpContext p1) throws MalformedChallengeException;
    
    AuthScheme selectScheme(final Map<String, Header> p0, final HttpResponse p1, final HttpContext p2) throws AuthenticationException;
}
