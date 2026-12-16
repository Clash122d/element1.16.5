// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.util;

import io.netty.handler.codec.http.HttpHeaderValues;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Param;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ThreadLocalRandom;
import java.nio.charset.Charset;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import io.netty.util.AsciiString;

public class HttpUtils
{
    public static final AsciiString ACCEPT_ALL_HEADER_VALUE;
    public static final AsciiString GZIP_DEFLATE;
    private static final String CONTENT_TYPE_CHARSET_ATTRIBUTE = "charset=";
    private static final String CONTENT_TYPE_BOUNDARY_ATTRIBUTE = "boundary=";
    private static final String BROTLY_ACCEPT_ENCODING_SUFFIX = ", br";
    private static byte[] MULTIPART_CHARS;
    
    private HttpUtils() {
    }
    
    public static String hostHeader(final Uri uri) {
        final String host = uri.getHost();
        final int port = uri.getPort();
        return (port == -1 || port == uri.getSchemeDefaultPort()) ? host : (host + ":" + port);
    }
    
    public static String originHeader(final Uri uri) {
        final StringBuilder sb = StringBuilderPool.DEFAULT.stringBuilder();
        sb.append(uri.isSecured() ? "https://" : "http://").append(uri.getHost());
        if (uri.getExplicitPort() != uri.getSchemeDefaultPort()) {
            sb.append(':').append(uri.getPort());
        }
        return sb.toString();
    }
    
    public static Charset extractContentTypeCharsetAttribute(final String contentType) {
        final String charsetName = extractContentTypeAttribute(contentType, "charset=");
        return (charsetName != null) ? Charset.forName(charsetName) : null;
    }
    
    public static String extractContentTypeBoundaryAttribute(final String contentType) {
        return extractContentTypeAttribute(contentType, "boundary=");
    }
    
    private static String extractContentTypeAttribute(final String contentType, final String attribute) {
        if (contentType == null) {
            return null;
        }
        int i = 0;
        while (i < contentType.length()) {
            if (contentType.regionMatches(true, i, attribute, 0, attribute.length())) {
                int start;
                for (start = i + attribute.length(); start < contentType.length(); ++start) {
                    final char c = contentType.charAt(start);
                    if (c != ' ' && c != '\'' && c != '\"') {
                        break;
                    }
                }
                if (start == contentType.length()) {
                    break;
                }
                int end;
                for (end = start + 1; end < contentType.length(); ++end) {
                    final char c2 = contentType.charAt(end);
                    if (c2 == ' ' || c2 == '\'' || c2 == '\"') {
                        break;
                    }
                    if (c2 == ';') {
                        break;
                    }
                }
                return contentType.substring(start, end);
            }
            else {
                ++i;
            }
        }
        return null;
    }
    
    public static byte[] computeMultipartBoundary() {
        final ThreadLocalRandom random = ThreadLocalRandom.current();
        final byte[] bytes = new byte[random.nextInt(11) + 30];
        for (int i = 0; i < bytes.length; ++i) {
            bytes[i] = HttpUtils.MULTIPART_CHARS[random.nextInt(HttpUtils.MULTIPART_CHARS.length)];
        }
        return bytes;
    }
    
    public static String patchContentTypeWithBoundaryAttribute(final CharSequence base, final byte[] boundary) {
        final StringBuilder sb = StringBuilderPool.DEFAULT.stringBuilder().append(base);
        if (base.length() != 0 && base.charAt(base.length() - 1) != ';') {
            sb.append(';');
        }
        return sb.append(' ').append("boundary=").append(new String(boundary, StandardCharsets.US_ASCII)).toString();
    }
    
    public static boolean followRedirect(final AsyncHttpClientConfig config, final Request request) {
        return (request.getFollowRedirect() != null) ? request.getFollowRedirect() : config.isFollowRedirect();
    }
    
    public static ByteBuffer urlEncodeFormParams(final List<Param> params, final Charset charset) {
        return StringUtils.charSequence2ByteBuffer(urlEncodeFormParams0(params, charset), StandardCharsets.US_ASCII);
    }
    
    private static StringBuilder urlEncodeFormParams0(final List<Param> params, final Charset charset) {
        final StringBuilder sb = StringBuilderPool.DEFAULT.stringBuilder();
        for (final Param param : params) {
            encodeAndAppendFormParam(sb, param.getName(), param.getValue(), charset);
        }
        sb.setLength();
        return sb;
    }
    
    private static void encodeAndAppendFormParam(final StringBuilder sb, final String name, final String value, final Charset charset) {
        encodeAndAppendFormField(sb, name, charset);
        if (value != null) {
            sb.append('=');
            encodeAndAppendFormField(sb, value, charset);
        }
        sb.append('&');
    }
    
    private static void encodeAndAppendFormField(final StringBuilder sb, final String field, final Charset charset) {
        if (charset.equals(StandardCharsets.UTF_8)) {
            Utf8UrlEncoder.encodeAndAppendFormElement(sb, field);
        }
        else {
            try {
                sb.append(URLEncoder.encode(field, charset.name()));
            }
            catch (final UnsupportedEncodingException ex) {}
        }
    }
    
    public static CharSequence filterOutBrotliFromAcceptEncoding(final String acceptEncoding) {
        if (acceptEncoding.endsWith(", br")) {
            return acceptEncoding.subSequence(0, acceptEncoding.length() - ", br".length());
        }
        return acceptEncoding;
    }
    
    static {
        ACCEPT_ALL_HEADER_VALUE = new AsciiString((CharSequence)"*/*");
        GZIP_DEFLATE = new AsciiString((CharSequence)(HttpHeaderValues.GZIP + "," + HttpHeaderValues.DEFLATE));
        HttpUtils.MULTIPART_CHARS = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".getBytes(StandardCharsets.US_ASCII);
    }
}
