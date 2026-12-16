// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.util;

import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpMethod;

public final class HttpConstants
{
    private HttpConstants() {
    }
    
    public static final class Methods
    {
        public static final String CONNECT;
        public static final String DELETE;
        public static final String GET;
        public static final String HEAD;
        public static final String OPTIONS;
        public static final String PATCH;
        public static final String POST;
        public static final String PUT;
        public static final String TRACE;
        
        private Methods() {
        }
        
        static {
            CONNECT = HttpMethod.CONNECT.name();
            DELETE = HttpMethod.DELETE.name();
            GET = HttpMethod.GET.name();
            HEAD = HttpMethod.HEAD.name();
            OPTIONS = HttpMethod.OPTIONS.name();
            PATCH = HttpMethod.PATCH.name();
            POST = HttpMethod.POST.name();
            PUT = HttpMethod.PUT.name();
            TRACE = HttpMethod.TRACE.name();
        }
    }
    
    public static final class ResponseStatusCodes
    {
        public static final int CONTINUE_100;
        public static final int SWITCHING_PROTOCOLS_101;
        public static final int OK_200;
        public static final int MOVED_PERMANENTLY_301;
        public static final int FOUND_302;
        public static final int SEE_OTHER_303;
        public static final int TEMPORARY_REDIRECT_307;
        public static final int PERMANENT_REDIRECT_308;
        public static final int UNAUTHORIZED_401;
        public static final int PROXY_AUTHENTICATION_REQUIRED_407;
        
        private ResponseStatusCodes() {
        }
        
        static {
            CONTINUE_100 = HttpResponseStatus.CONTINUE.code();
            SWITCHING_PROTOCOLS_101 = HttpResponseStatus.SWITCHING_PROTOCOLS.code();
            OK_200 = HttpResponseStatus.OK.code();
            MOVED_PERMANENTLY_301 = HttpResponseStatus.MOVED_PERMANENTLY.code();
            FOUND_302 = HttpResponseStatus.FOUND.code();
            SEE_OTHER_303 = HttpResponseStatus.SEE_OTHER.code();
            TEMPORARY_REDIRECT_307 = HttpResponseStatus.TEMPORARY_REDIRECT.code();
            PERMANENT_REDIRECT_308 = HttpResponseStatus.PERMANENT_REDIRECT.code();
            UNAUTHORIZED_401 = HttpResponseStatus.UNAUTHORIZED.code();
            PROXY_AUTHENTICATION_REQUIRED_407 = HttpResponseStatus.PROXY_AUTHENTICATION_REQUIRED.code();
        }
    }
}
