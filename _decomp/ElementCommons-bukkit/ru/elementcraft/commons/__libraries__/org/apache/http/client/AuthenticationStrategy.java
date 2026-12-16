// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.client;

import ru.elementcraft.commons.__libraries__.org.apache.http.auth.AuthScheme;
import ru.elementcraft.commons.__libraries__.org.apache.http.auth.AuthOption;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.apache.http.auth.MalformedChallengeException;
import ru.elementcraft.commons.__libraries__.org.apache.http.Header;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponse;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpHost;

public interface AuthenticationStrategy
{
    boolean isAuthenticationRequested(final HttpHost p0, final HttpResponse p1, final HttpContext p2);
    
    Map<String, Header> getChallenges(final HttpHost p0, final HttpResponse p1, final HttpContext p2) throws MalformedChallengeException;
    
    Queue<AuthOption> select(final Map<String, Header> p0, final HttpHost p1, final HttpResponse p2, final HttpContext p3) throws MalformedChallengeException;
    
    void authSucceeded(final HttpHost p0, final AuthScheme p1, final HttpContext p2);
    
    void authFailed(final HttpHost p0, final AuthScheme p1, final HttpContext p2);
}
