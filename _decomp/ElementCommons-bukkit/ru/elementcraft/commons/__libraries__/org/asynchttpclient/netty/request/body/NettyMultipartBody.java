// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.Body;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.MultipartBody;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.MultipartUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;
import io.netty.handler.codec.http.HttpHeaders;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.Part;
import java.util.List;

public class NettyMultipartBody extends NettyBodyBody
{
    private final String contentTypeOverride;
    
    public NettyMultipartBody(final List<Part> parts, final HttpHeaders headers, final AsyncHttpClientConfig config) {
        this(MultipartUtils.newMultipartBody(parts, headers), config);
    }
    
    private NettyMultipartBody(final MultipartBody body, final AsyncHttpClientConfig config) {
        super(body, config);
        this.contentTypeOverride = body.getContentType();
    }
    
    @Override
    public String getContentTypeOverride() {
        return this.contentTypeOverride;
    }
}
