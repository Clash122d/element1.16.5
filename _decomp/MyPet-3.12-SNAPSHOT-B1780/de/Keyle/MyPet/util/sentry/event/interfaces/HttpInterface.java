// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event.interfaces;

import javax.servlet.http.Cookie;
import java.util.Iterator;
import java.util.Enumeration;
import java.util.Collections;
import java.util.Arrays;
import java.util.HashMap;
import de.Keyle.MyPet.util.sentry.event.helper.RemoteAddressResolver;
import de.Keyle.MyPet.util.sentry.event.helper.BasicRemoteAddressResolver;
import javax.servlet.http.HttpServletRequest;
import java.util.Collection;
import java.util.Map;

public class HttpInterface implements SentryInterface
{
    public static final String HTTP_INTERFACE = "sentry.interfaces.Http";
    private final String requestUrl;
    private final String method;
    private final Map<String, Collection<String>> parameters;
    private final String queryString;
    private final Map<String, String> cookies;
    private final String remoteAddr;
    private final String serverName;
    private final int serverPort;
    private final String localAddr;
    private final String localName;
    private final int localPort;
    private final String protocol;
    private final boolean secure;
    private final boolean asyncStarted;
    private final String authType;
    private final String remoteUser;
    private final Map<String, Collection<String>> headers;
    private final String body;
    
    public HttpInterface(final HttpServletRequest request) {
        this(request, new BasicRemoteAddressResolver());
    }
    
    public HttpInterface(final HttpServletRequest request, final RemoteAddressResolver remoteAddressResolver) {
        this(request, remoteAddressResolver, null);
    }
    
    public HttpInterface(final HttpServletRequest request, final RemoteAddressResolver remoteAddressResolver, final String body) {
        this.requestUrl = request.getRequestURL().toString();
        this.method = request.getMethod();
        this.parameters = new HashMap<String, Collection<String>>();
        for (final Map.Entry<String, String[]> parameterMapEntry : request.getParameterMap().entrySet()) {
            this.parameters.put(parameterMapEntry.getKey(), (Collection<String>)Arrays.asList((Object[])parameterMapEntry.getValue()));
        }
        this.queryString = request.getQueryString();
        if (request.getCookies() != null) {
            this.cookies = new HashMap<String, String>();
            for (final Cookie cookie : request.getCookies()) {
                this.cookies.put(cookie.getName(), cookie.getValue());
            }
        }
        else {
            this.cookies = Collections.emptyMap();
        }
        this.remoteAddr = remoteAddressResolver.getRemoteAddress(request);
        this.serverName = request.getServerName();
        this.serverPort = request.getServerPort();
        this.localAddr = request.getLocalAddr();
        this.localName = request.getLocalName();
        this.localPort = request.getLocalPort();
        this.protocol = request.getProtocol();
        this.secure = request.isSecure();
        this.asyncStarted = request.isAsyncStarted();
        this.authType = request.getAuthType();
        this.remoteUser = request.getRemoteUser();
        this.headers = new HashMap<String, Collection<String>>();
        for (final String headerName : Collections.list((Enumeration<String>)request.getHeaderNames())) {
            this.headers.put(headerName, (Collection<String>)Collections.list((Enumeration<Object>)request.getHeaders(headerName)));
        }
        this.body = body;
    }
    
    public HttpInterface(final String requestUrl, final String method, final Map<String, Collection<String>> parameters, final String queryString, final Map<String, String> cookies, final String remoteAddr, final String serverName, final int serverPort, final String localAddr, final String localName, final int localPort, final String protocol, final boolean secure, final boolean asyncStarted, final String authType, final String remoteUser, final Map<String, Collection<String>> headers, final String body) {
        this.requestUrl = requestUrl;
        this.method = method;
        this.parameters = parameters;
        this.queryString = queryString;
        this.cookies = cookies;
        this.remoteAddr = remoteAddr;
        this.serverName = serverName;
        this.serverPort = serverPort;
        this.localAddr = localAddr;
        this.localName = localName;
        this.localPort = localPort;
        this.protocol = protocol;
        this.secure = secure;
        this.asyncStarted = asyncStarted;
        this.authType = authType;
        this.remoteUser = remoteUser;
        this.headers = headers;
        this.body = body;
    }
    
    @Override
    public String getInterfaceName() {
        return "sentry.interfaces.Http";
    }
    
    public String getRequestUrl() {
        return this.requestUrl;
    }
    
    public String getMethod() {
        return this.method;
    }
    
    public Map<String, Collection<String>> getParameters() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends Collection<String>>)this.parameters);
    }
    
    public String getQueryString() {
        return this.queryString;
    }
    
    public Map<String, String> getCookies() {
        return this.cookies;
    }
    
    public String getRemoteAddr() {
        return this.remoteAddr;
    }
    
    public String getServerName() {
        return this.serverName;
    }
    
    public int getServerPort() {
        return this.serverPort;
    }
    
    public String getLocalAddr() {
        return this.localAddr;
    }
    
    public String getLocalName() {
        return this.localName;
    }
    
    public int getLocalPort() {
        return this.localPort;
    }
    
    public String getProtocol() {
        return this.protocol;
    }
    
    public boolean isSecure() {
        return this.secure;
    }
    
    public boolean isAsyncStarted() {
        return this.asyncStarted;
    }
    
    public String getAuthType() {
        return this.authType;
    }
    
    public String getRemoteUser() {
        return this.remoteUser;
    }
    
    public String getBody() {
        return this.body;
    }
    
    public Map<String, Collection<String>> getHeaders() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends Collection<String>>)this.headers);
    }
    
    @Override
    public String toString() {
        return "HttpInterface{requestUrl='" + this.requestUrl + '\'' + ", method='" + this.method + '\'' + ", queryString='" + this.queryString + '\'' + ", parameters=" + this.parameters + '}';
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final HttpInterface that = (HttpInterface)o;
        if (this.asyncStarted != that.asyncStarted) {
            return false;
        }
        if (this.localPort != that.localPort) {
            return false;
        }
        if (this.secure != that.secure) {
            return false;
        }
        if (this.serverPort != that.serverPort) {
            return false;
        }
        Label_0114: {
            if (this.authType != null) {
                if (this.authType.equals(that.authType)) {
                    break Label_0114;
                }
            }
            else if (that.authType == null) {
                break Label_0114;
            }
            return false;
        }
        if (!this.cookies.equals(that.cookies)) {
            return false;
        }
        if (!this.headers.equals(that.headers)) {
            return false;
        }
        Label_0183: {
            if (this.localAddr != null) {
                if (this.localAddr.equals(that.localAddr)) {
                    break Label_0183;
                }
            }
            else if (that.localAddr == null) {
                break Label_0183;
            }
            return false;
        }
        Label_0216: {
            if (this.localName != null) {
                if (this.localName.equals(that.localName)) {
                    break Label_0216;
                }
            }
            else if (that.localName == null) {
                break Label_0216;
            }
            return false;
        }
        Label_0249: {
            if (this.method != null) {
                if (this.method.equals(that.method)) {
                    break Label_0249;
                }
            }
            else if (that.method == null) {
                break Label_0249;
            }
            return false;
        }
        if (!this.parameters.equals(that.parameters)) {
            return false;
        }
        Label_0300: {
            if (this.protocol != null) {
                if (this.protocol.equals(that.protocol)) {
                    break Label_0300;
                }
            }
            else if (that.protocol == null) {
                break Label_0300;
            }
            return false;
        }
        Label_0333: {
            if (this.queryString != null) {
                if (this.queryString.equals(that.queryString)) {
                    break Label_0333;
                }
            }
            else if (that.queryString == null) {
                break Label_0333;
            }
            return false;
        }
        Label_0366: {
            if (this.remoteAddr != null) {
                if (this.remoteAddr.equals(that.remoteAddr)) {
                    break Label_0366;
                }
            }
            else if (that.remoteAddr == null) {
                break Label_0366;
            }
            return false;
        }
        Label_0399: {
            if (this.remoteUser != null) {
                if (this.remoteUser.equals(that.remoteUser)) {
                    break Label_0399;
                }
            }
            else if (that.remoteUser == null) {
                break Label_0399;
            }
            return false;
        }
        if (!this.requestUrl.equals(that.requestUrl)) {
            return false;
        }
        Label_0448: {
            if (this.serverName != null) {
                if (this.serverName.equals(that.serverName)) {
                    break Label_0448;
                }
            }
            else if (that.serverName == null) {
                break Label_0448;
            }
            return false;
        }
        if (this.body != null) {
            if (this.body.equals(that.body)) {
                return true;
            }
        }
        else if (that.body == null) {
            return true;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = this.requestUrl.hashCode();
        result = 31 * result + ((this.method != null) ? this.method.hashCode() : 0);
        result = 31 * result + this.parameters.hashCode();
        return result;
    }
}
