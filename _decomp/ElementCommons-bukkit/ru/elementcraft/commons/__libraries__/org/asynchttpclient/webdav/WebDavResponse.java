// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.webdav;

import java.net.SocketAddress;
import io.netty.handler.codec.http.cookie.Cookie;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import java.nio.charset.Charset;
import java.io.InputStream;
import java.nio.ByteBuffer;
import org.w3c.dom.Document;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Response;

public class WebDavResponse implements Response
{
    private final Response response;
    private final Document document;
    
    WebDavResponse(final Response response, final Document document) {
        this.response = response;
        this.document = document;
    }
    
    @Override
    public int getStatusCode() {
        return this.response.getStatusCode();
    }
    
    @Override
    public String getStatusText() {
        return this.response.getStatusText();
    }
    
    @Override
    public byte[] getResponseBodyAsBytes() {
        return this.response.getResponseBodyAsBytes();
    }
    
    @Override
    public ByteBuffer getResponseBodyAsByteBuffer() {
        return this.response.getResponseBodyAsByteBuffer();
    }
    
    @Override
    public InputStream getResponseBodyAsStream() {
        return this.response.getResponseBodyAsStream();
    }
    
    @Override
    public String getResponseBody() {
        return this.response.getResponseBody();
    }
    
    @Override
    public String getResponseBody(final Charset charset) {
        return this.response.getResponseBody(charset);
    }
    
    @Override
    public Uri getUri() {
        return this.response.getUri();
    }
    
    @Override
    public String getContentType() {
        return this.response.getContentType();
    }
    
    @Override
    public String getHeader(final CharSequence name) {
        return this.response.getHeader(name);
    }
    
    @Override
    public List<String> getHeaders(final CharSequence name) {
        return this.response.getHeaders(name);
    }
    
    @Override
    public HttpHeaders getHeaders() {
        return this.response.getHeaders();
    }
    
    @Override
    public boolean isRedirected() {
        return this.response.isRedirected();
    }
    
    @Override
    public List<Cookie> getCookies() {
        return this.response.getCookies();
    }
    
    @Override
    public boolean hasResponseStatus() {
        return this.response.hasResponseStatus();
    }
    
    @Override
    public boolean hasResponseHeaders() {
        return this.response.hasResponseHeaders();
    }
    
    @Override
    public boolean hasResponseBody() {
        return this.response.hasResponseBody();
    }
    
    @Override
    public SocketAddress getRemoteAddress() {
        return this.response.getRemoteAddress();
    }
    
    @Override
    public SocketAddress getLocalAddress() {
        return this.response.getLocalAddress();
    }
    
    public Document getBodyAsXML() {
        return this.document;
    }
}
