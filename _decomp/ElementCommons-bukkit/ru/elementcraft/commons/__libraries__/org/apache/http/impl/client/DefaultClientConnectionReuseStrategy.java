// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.client;

import ru.elementcraft.commons.__libraries__.org.apache.http.TokenIterator;
import ru.elementcraft.commons.__libraries__.org.apache.http.Header;
import ru.elementcraft.commons.__libraries__.org.apache.http.HeaderIterator;
import ru.elementcraft.commons.__libraries__.org.apache.http.message.BasicTokenIterator;
import ru.elementcraft.commons.__libraries__.org.apache.http.message.BasicHeaderIterator;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpRequest;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponse;
import ru.elementcraft.commons.__libraries__.org.apache.http.impl.DefaultConnectionReuseStrategy;

public class DefaultClientConnectionReuseStrategy extends DefaultConnectionReuseStrategy
{
    public static final DefaultClientConnectionReuseStrategy INSTANCE;
    
    @Override
    public boolean keepAlive(final HttpResponse response, final HttpContext context) {
        final HttpRequest request = (HttpRequest)context.getAttribute("http.request");
        if (request != null) {
            final Header[] connHeaders = request.getHeaders("Connection");
            if (connHeaders.length != 0) {
                final TokenIterator ti = new BasicTokenIterator(new BasicHeaderIterator(connHeaders, null));
                while (ti.hasNext()) {
                    final String token = ti.nextToken();
                    if ("Close".equalsIgnoreCase(token)) {
                        return false;
                    }
                }
            }
        }
        return super.keepAlive(response, context);
    }
    
    static {
        INSTANCE = new DefaultClientConnectionReuseStrategy();
    }
}
