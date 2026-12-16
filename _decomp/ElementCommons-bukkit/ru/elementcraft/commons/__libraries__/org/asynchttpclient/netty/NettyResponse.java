// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty;

import java.util.Map;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.HttpUtils;
import java.nio.charset.Charset;
import java.nio.ByteBuffer;
import io.netty.handler.codec.http.EmptyHttpHeaders;
import java.net.SocketAddress;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import java.util.Iterator;
import java.util.Collections;
import io.netty.handler.codec.http.cookie.ClientCookieDecoder;
import java.util.ArrayList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.cookie.Cookie;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseStatus;
import io.netty.handler.codec.http.HttpHeaders;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseBodyPart;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Response;

public class NettyResponse implements Response
{
    private final List<HttpResponseBodyPart> bodyParts;
    private final HttpHeaders headers;
    private final HttpResponseStatus status;
    private List<Cookie> cookies;
    
    public NettyResponse(final HttpResponseStatus status, final HttpHeaders headers, final List<HttpResponseBodyPart> bodyParts) {
        this.bodyParts = bodyParts;
        this.headers = headers;
        this.status = status;
    }
    
    private List<Cookie> buildCookies() {
        List<String> setCookieHeaders = this.headers.getAll((CharSequence)HttpHeaderNames.SET_COOKIE2);
        if (!MiscUtils.isNonEmpty(setCookieHeaders)) {
            setCookieHeaders = this.headers.getAll((CharSequence)HttpHeaderNames.SET_COOKIE);
        }
        if (MiscUtils.isNonEmpty(setCookieHeaders)) {
            final List<Cookie> cookies = new ArrayList<Cookie>(1);
            for (final String value : setCookieHeaders) {
                final Cookie c = ClientCookieDecoder.STRICT.decode(value);
                if (c != null) {
                    cookies.add(c);
                }
            }
            return Collections.unmodifiableList((List<? extends Cookie>)cookies);
        }
        return Collections.emptyList();
    }
    
    @Override
    public final int getStatusCode() {
        return this.status.getStatusCode();
    }
    
    @Override
    public final String getStatusText() {
        return this.status.getStatusText();
    }
    
    @Override
    public final Uri getUri() {
        return this.status.getUri();
    }
    
    @Override
    public SocketAddress getRemoteAddress() {
        return this.status.getRemoteAddress();
    }
    
    @Override
    public SocketAddress getLocalAddress() {
        return this.status.getLocalAddress();
    }
    
    @Override
    public final String getContentType() {
        return (this.headers != null) ? this.getHeader((CharSequence)HttpHeaderNames.CONTENT_TYPE) : null;
    }
    
    @Override
    public final String getHeader(final CharSequence name) {
        return (this.headers != null) ? this.getHeaders().get(name) : null;
    }
    
    @Override
    public final List<String> getHeaders(final CharSequence name) {
        return (this.headers != null) ? this.getHeaders().getAll(name) : Collections.emptyList();
    }
    
    @Override
    public final HttpHeaders getHeaders() {
        return (HttpHeaders)((this.headers != null) ? this.headers : EmptyHttpHeaders.INSTANCE);
    }
    
    @Override
    public final boolean isRedirected() {
        switch (this.status.getStatusCode()) {
            case 301:
            case 302:
            case 303:
            case 307:
            case 308: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public List<Cookie> getCookies() {
        if (this.headers == null) {
            return Collections.emptyList();
        }
        if (this.cookies == null) {
            this.cookies = this.buildCookies();
        }
        return this.cookies;
    }
    
    @Override
    public boolean hasResponseStatus() {
        return this.status != null;
    }
    
    @Override
    public boolean hasResponseHeaders() {
        return this.headers != null && !this.headers.isEmpty();
    }
    
    @Override
    public boolean hasResponseBody() {
        return MiscUtils.isNonEmpty(this.bodyParts);
    }
    
    @Override
    public byte[] getResponseBodyAsBytes() {
        return this.getResponseBodyAsByteBuffer().array();
    }
    
    @Override
    public ByteBuffer getResponseBodyAsByteBuffer() {
        int length = 0;
        for (final HttpResponseBodyPart part : this.bodyParts) {
            length += part.length();
        }
        final ByteBuffer target = ByteBuffer.wrap(new byte[length]);
        for (final HttpResponseBodyPart part2 : this.bodyParts) {
            target.put(part2.getBodyPartBytes());
        }
        target.flip();
        return target;
    }
    
    @Override
    public String getResponseBody() {
        return this.getResponseBody(MiscUtils.withDefault(HttpUtils.extractContentTypeCharsetAttribute(this.getContentType()), StandardCharsets.UTF_8));
    }
    
    @Override
    public String getResponseBody(final Charset charset) {
        return new String(this.getResponseBodyAsBytes(), charset);
    }
    
    @Override
    public InputStream getResponseBodyAsStream() {
        return new ByteArrayInputStream(this.getResponseBodyAsBytes());
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.getClass().getSimpleName()).append(" {\n").append("\tstatusCode=").append(this.getStatusCode()).append("\n").append("\theaders=\n");
        for (final Map.Entry<String, String> header : this.getHeaders()) {
            sb.append("\t\t").append(header.getKey()).append(": ").append(header.getValue()).append("\n");
        }
        return sb.append("\tbody=\n").append(this.getResponseBody()).append("\n").append("}").toString();
    }
}
