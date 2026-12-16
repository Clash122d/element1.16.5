// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.net;

import ru.elementcraft.commons.__libraries__.jodd.util.CharUtil;
import java.util.regex.Matcher;
import java.nio.charset.StandardCharsets;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.util.regex.Pattern;

public class URLCoder
{
    private static final String SCHEME_PATTERN = "([^:/?#]+):";
    private static final String HTTP_PATTERN = "(http|https):";
    private static final String USERINFO_PATTERN = "([^@/]*)";
    private static final String HOST_PATTERN = "([^/?#:]*)";
    private static final String PORT_PATTERN = "(\\d*)";
    private static final String PATH_PATTERN = "([^?#]*)";
    private static final String QUERY_PATTERN = "([^#]*)";
    private static final String LAST_PATTERN = "(.*)";
    private static final Pattern URI_PATTERN;
    private static final Pattern HTTP_URL_PATTERN;
    
    private static String encodeUriComponent(final String source, final Charset encoding, final URIPart uriPart) {
        if (source == null) {
            return null;
        }
        final byte[] bytes = encodeBytes(source.getBytes(encoding), uriPart);
        final char[] chars = new char[bytes.length];
        for (int i = 0; i < bytes.length; ++i) {
            chars[i] = (char)bytes[i];
        }
        return new String(chars);
    }
    
    private static byte[] encodeBytes(final byte[] source, final URIPart uriPart) {
        final ByteArrayOutputStream bos = new ByteArrayOutputStream(source.length);
        for (byte b : source) {
            if (b < 0) {
                b += 256;
            }
            if (uriPart.isValid((char)b)) {
                bos.write(b);
            }
            else {
                bos.write(37);
                final char hex1 = Character.toUpperCase(Character.forDigit(b >> 4 & 0xF, 16));
                final char hex2 = Character.toUpperCase(Character.forDigit(b & 0xF, 16));
                bos.write(hex1);
                bos.write(hex2);
            }
        }
        return bos.toByteArray();
    }
    
    public static String encode(final String string, final Charset encoding) {
        return encodeUriComponent(string, encoding, URIPart.UNRESERVED);
    }
    
    public static String encode(final String string) {
        return encodeUriComponent(string, StandardCharsets.UTF_8, URIPart.UNRESERVED);
    }
    
    public static String encodeScheme(final String scheme, final Charset encoding) {
        return encodeUriComponent(scheme, encoding, URIPart.SCHEME);
    }
    
    public static String encodeScheme(final String scheme) {
        return encodeUriComponent(scheme, StandardCharsets.UTF_8, URIPart.SCHEME);
    }
    
    public static String encodeUserInfo(final String userInfo, final Charset encoding) {
        return encodeUriComponent(userInfo, encoding, URIPart.USER_INFO);
    }
    
    public static String encodeUserInfo(final String userInfo) {
        return encodeUriComponent(userInfo, StandardCharsets.UTF_8, URIPart.USER_INFO);
    }
    
    public static String encodeHost(final String host, final Charset encoding) {
        return encodeUriComponent(host, encoding, URIPart.HOST);
    }
    
    public static String encodeHost(final String host) {
        return encodeUriComponent(host, StandardCharsets.UTF_8, URIPart.HOST);
    }
    
    public static String encodePort(final String port, final Charset encoding) {
        return encodeUriComponent(port, encoding, URIPart.PORT);
    }
    
    public static String encodePort(final String port) {
        return encodeUriComponent(port, StandardCharsets.UTF_8, URIPart.PORT);
    }
    
    public static String encodePath(final String path, final Charset encoding) {
        return encodeUriComponent(path, encoding, URIPart.PATH);
    }
    
    public static String encodePath(final String path) {
        return encodeUriComponent(path, StandardCharsets.UTF_8, URIPart.PATH);
    }
    
    public static String encodePathSegment(final String segment, final Charset encoding) {
        return encodeUriComponent(segment, encoding, URIPart.PATH_SEGMENT);
    }
    
    public static String encodePathSegment(final String segment) {
        return encodeUriComponent(segment, StandardCharsets.UTF_8, URIPart.PATH_SEGMENT);
    }
    
    public static String encodeQuery(final String query, final Charset encoding) {
        return encodeUriComponent(query, encoding, URIPart.QUERY);
    }
    
    public static String encodeQuery(final String query) {
        return encodeUriComponent(query, StandardCharsets.UTF_8, URIPart.QUERY);
    }
    
    public static String encodeQueryParam(final String queryParam, final Charset encoding) {
        return encodeUriComponent(queryParam, encoding, URIPart.QUERY_PARAM);
    }
    
    public static String encodeQueryParam(final String queryParam) {
        return encodeUriComponent(queryParam, StandardCharsets.UTF_8, URIPart.QUERY_PARAM);
    }
    
    public static String encodeFragment(final String fragment, final Charset encoding) {
        return encodeUriComponent(fragment, encoding, URIPart.FRAGMENT);
    }
    
    public static String encodeFragment(final String fragment) {
        return encodeUriComponent(fragment, StandardCharsets.UTF_8, URIPart.FRAGMENT);
    }
    
    public static String encodeUri(final String uri) {
        return encodeUri(uri, StandardCharsets.UTF_8);
    }
    
    public static String encodeUri(final String uri, final Charset encoding) {
        final Matcher m = URLCoder.URI_PATTERN.matcher(uri);
        if (m.matches()) {
            final String scheme = m.group(2);
            final String authority = m.group(3);
            final String userinfo = m.group(5);
            final String host = m.group(6);
            final String port = m.group(8);
            final String path = m.group(9);
            final String query = m.group(11);
            final String fragment = m.group(13);
            return encodeUriComponents(scheme, authority, userinfo, host, port, path, query, fragment, encoding);
        }
        throw new IllegalArgumentException("Invalid URI: " + uri);
    }
    
    public static String encodeHttpUrl(final String httpUrl) {
        return encodeHttpUrl(httpUrl, StandardCharsets.UTF_8);
    }
    
    public static String encodeHttpUrl(final String httpUrl, final Charset encoding) {
        final Matcher m = URLCoder.HTTP_URL_PATTERN.matcher(httpUrl);
        if (m.matches()) {
            final String scheme = m.group(1);
            final String authority = m.group(2);
            final String userinfo = m.group(4);
            final String host = m.group(5);
            final String portString = m.group(7);
            final String path = m.group(8);
            final String query = m.group(10);
            return encodeUriComponents(scheme, authority, userinfo, host, portString, path, query, null, encoding);
        }
        throw new IllegalArgumentException("Invalid HTTP URL: " + httpUrl);
    }
    
    private static String encodeUriComponents(final String scheme, final String authority, final String userInfo, final String host, final String port, final String path, final String query, final String fragment, final Charset encoding) {
        final StringBuilder sb = new StringBuilder();
        if (scheme != null) {
            sb.append(encodeScheme(scheme, encoding));
            sb.append(':');
        }
        if (authority != null) {
            sb.append("//");
            if (userInfo != null) {
                sb.append(encodeUserInfo(userInfo, encoding));
                sb.append('@');
            }
            if (host != null) {
                sb.append(encodeHost(host, encoding));
            }
            if (port != null) {
                sb.append(':');
                sb.append(encodePort(port, encoding));
            }
        }
        sb.append(encodePath(path, encoding));
        if (query != null) {
            sb.append('?');
            sb.append(encodeQuery(query, encoding));
        }
        if (fragment != null) {
            sb.append('#');
            sb.append(encodeFragment(fragment, encoding));
        }
        return sb.toString();
    }
    
    public static Builder build(final String path) {
        return build(path, true);
    }
    
    public static Builder build(final String path, final boolean encodePath) {
        return new Builder(path, encodePath, StandardCharsets.UTF_8);
    }
    
    static {
        URI_PATTERN = Pattern.compile("^(([^:/?#]+):)?(//(([^@/]*)@)?([^/?#:]*)(:(\\d*))?)?([^?#]*)(\\?([^#]*))?(#(.*))?");
        HTTP_URL_PATTERN = Pattern.compile("^(http|https):(//(([^@/]*)@)?([^/?#:]*)(:(\\d*))?)?([^?#]*)(\\?(.*))?");
    }
    
    enum URIPart
    {
        UNRESERVED {
            @Override
            public boolean isValid(final char c) {
                return CharUtil.isUnreserved(c);
            }
        }, 
        SCHEME {
            @Override
            public boolean isValid(final char c) {
                return CharUtil.isAlpha(c) || CharUtil.isDigit(c) || c == '+' || c == '-' || c == '.';
            }
        }, 
        USER_INFO {
            @Override
            public boolean isValid(final char c) {
                return CharUtil.isUnreserved(c) || CharUtil.isSubDelimiter(c) || c == ':';
            }
        }, 
        HOST {
            @Override
            public boolean isValid(final char c) {
                return CharUtil.isUnreserved(c) || CharUtil.isSubDelimiter(c);
            }
        }, 
        PORT {
            @Override
            public boolean isValid(final char c) {
                return CharUtil.isDigit(c);
            }
        }, 
        PATH {
            @Override
            public boolean isValid(final char c) {
                return CharUtil.isPchar(c) || c == '/';
            }
        }, 
        PATH_SEGMENT {
            @Override
            public boolean isValid(final char c) {
                return CharUtil.isPchar(c);
            }
        }, 
        QUERY {
            @Override
            public boolean isValid(final char c) {
                return CharUtil.isPchar(c) || c == '/' || c == '?';
            }
        }, 
        QUERY_PARAM {
            @Override
            public boolean isValid(final char c) {
                return c != '=' && c != '+' && c != '&' && c != ';' && (CharUtil.isPchar(c) || c == '/' || c == '?');
            }
        }, 
        FRAGMENT {
            @Override
            public boolean isValid(final char c) {
                return CharUtil.isPchar(c) || c == '/' || c == '?';
            }
        };
        
        public abstract boolean isValid(final char p0);
    }
    
    public static class Builder
    {
        protected final StringBuilder url;
        protected final Charset encoding;
        protected boolean hasParams;
        
        public Builder(final String path, final boolean encodePath, final Charset encoding) {
            this.encoding = encoding;
            this.url = new StringBuilder();
            if (encodePath) {
                this.url.append(URLCoder.encodeUri(path, encoding));
            }
            else {
                this.url.append(path);
            }
            this.hasParams = (this.url.indexOf("?") != -1);
        }
        
        public Builder queryParam(final String name, final Object value) {
            return this.queryParam(name, value.toString());
        }
        
        public Builder queryParam(final String name, final String value) {
            this.url.append(this.hasParams ? '&' : '?');
            this.hasParams = true;
            this.url.append(URLCoder.encodeQueryParam(name, this.encoding));
            if (value != null && value.length() > 0) {
                this.url.append('=');
                this.url.append(URLCoder.encodeQueryParam(value, this.encoding));
            }
            return this;
        }
        
        public String get() {
            return this.url.toString();
        }
    }
}
