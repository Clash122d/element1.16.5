// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import io.netty.resolver.NameResolver;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel.ChannelPoolPartitioning;
import java.nio.charset.Charset;
import java.io.File;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.Part;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator.BodyGenerator;
import java.io.InputStream;
import java.nio.ByteBuffer;
import io.netty.handler.codec.http.cookie.Cookie;
import java.util.List;
import io.netty.handler.codec.http.HttpHeaders;
import java.net.InetAddress;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;

public interface Request
{
    String getMethod();
    
    Uri getUri();
    
    String getUrl();
    
    InetAddress getAddress();
    
    InetAddress getLocalAddress();
    
    HttpHeaders getHeaders();
    
    List<Cookie> getCookies();
    
    byte[] getByteData();
    
    List<byte[]> getCompositeByteData();
    
    String getStringData();
    
    ByteBuffer getByteBufferData();
    
    InputStream getStreamData();
    
    BodyGenerator getBodyGenerator();
    
    List<Param> getFormParams();
    
    List<Part> getBodyParts();
    
    String getVirtualHost();
    
    List<Param> getQueryParams();
    
    ProxyServer getProxyServer();
    
    Realm getRealm();
    
    File getFile();
    
    Boolean getFollowRedirect();
    
    int getRequestTimeout();
    
    int getReadTimeout();
    
    long getRangeOffset();
    
    Charset getCharset();
    
    ChannelPoolPartitioning getChannelPoolPartitioning();
    
    NameResolver<InetAddress> getNameResolver();
    
    default RequestBuilder toBuilder() {
        return new RequestBuilder(this);
    }
}
