// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.client;

import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;
import ru.elementcraft.commons.__libraries__.org.apache.http.auth.AuthState;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.AuthenticationStrategy;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponse;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpHost;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

@Deprecated
public class HttpAuthenticator extends ru.elementcraft.commons.__libraries__.org.apache.http.impl.auth.HttpAuthenticator
{
    public HttpAuthenticator(final Log log) {
        super(log);
    }
    
    public HttpAuthenticator() {
    }
    
    public boolean authenticate(final HttpHost host, final HttpResponse response, final AuthenticationStrategy authStrategy, final AuthState authState, final HttpContext context) {
        return this.handleAuthChallenge(host, response, authStrategy, authState, context);
    }
}
