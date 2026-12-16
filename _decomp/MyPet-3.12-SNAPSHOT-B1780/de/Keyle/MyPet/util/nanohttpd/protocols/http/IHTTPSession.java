// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.http;

import java.util.List;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.request.Method;
import java.io.InputStream;
import java.util.Map;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.content.CookieHandler;
import java.io.IOException;

public interface IHTTPSession
{
    void execute() throws IOException;
    
    CookieHandler getCookies();
    
    Map<String, String> getHeaders();
    
    InputStream getInputStream();
    
    Method getMethod();
    
    @Deprecated
    Map<String, String> getParms();
    
    Map<String, List<String>> getParameters();
    
    String getQueryParameterString();
    
    String getUri();
    
    void parseBody(final Map<String, String> p0) throws IOException, NanoHTTPD.ResponseException;
    
    String getRemoteIpAddress();
}
