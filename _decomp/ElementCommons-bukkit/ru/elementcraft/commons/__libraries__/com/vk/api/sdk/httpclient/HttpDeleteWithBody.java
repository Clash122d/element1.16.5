// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.httpclient;

import java.net.URI;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.methods.HttpEntityEnclosingRequestBase;

public class HttpDeleteWithBody extends HttpEntityEnclosingRequestBase
{
    public HttpDeleteWithBody(final String uri) {
        this(URI.create(uri));
    }
    
    public HttpDeleteWithBody(final URI uri) {
        this.setURI(uri);
    }
    
    @Override
    public String getMethod() {
        return "DELETE";
    }
}
