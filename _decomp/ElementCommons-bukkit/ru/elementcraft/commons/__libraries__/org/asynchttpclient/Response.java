// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponse;
import java.util.ArrayList;
import java.net.SocketAddress;
import io.netty.handler.codec.http.cookie.Cookie;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import java.nio.charset.Charset;
import java.io.InputStream;
import java.nio.ByteBuffer;

public interface Response
{
    int getStatusCode();
    
    String getStatusText();
    
    byte[] getResponseBodyAsBytes();
    
    ByteBuffer getResponseBodyAsByteBuffer();
    
    InputStream getResponseBodyAsStream();
    
    String getResponseBody(final Charset p0);
    
    String getResponseBody();
    
    Uri getUri();
    
    String getContentType();
    
    String getHeader(final CharSequence p0);
    
    List<String> getHeaders(final CharSequence p0);
    
    HttpHeaders getHeaders();
    
    boolean isRedirected();
    
    String toString();
    
    List<Cookie> getCookies();
    
    boolean hasResponseStatus();
    
    boolean hasResponseHeaders();
    
    boolean hasResponseBody();
    
    SocketAddress getRemoteAddress();
    
    SocketAddress getLocalAddress();
    
    public static class ResponseBuilder
    {
        private final List<HttpResponseBodyPart> bodyParts;
        private HttpResponseStatus status;
        private HttpHeaders headers;
        
        public ResponseBuilder() {
            this.bodyParts = new ArrayList<HttpResponseBodyPart>(1);
        }
        
        public void accumulate(final HttpResponseStatus status) {
            this.status = status;
        }
        
        public void accumulate(final HttpHeaders headers) {
            this.headers = ((this.headers == null) ? headers : this.headers.add(headers));
        }
        
        public void accumulate(final HttpResponseBodyPart bodyPart) {
            if (bodyPart.length() > 0) {
                this.bodyParts.add(bodyPart);
            }
        }
        
        public Response build() {
            return (this.status == null) ? null : new NettyResponse(this.status, this.headers, this.bodyParts);
        }
        
        public void reset() {
            this.bodyParts.clear();
            this.status = null;
            this.headers = null;
        }
    }
}
