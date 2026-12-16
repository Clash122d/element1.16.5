// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import java.nio.charset.Charset;
import java.io.InputStream;

public class InputStreamPart extends FileLikePart
{
    private final InputStream inputStream;
    private final long contentLength;
    
    public InputStreamPart(final String name, final InputStream inputStream, final String fileName) {
        this(name, inputStream, fileName, -1L);
    }
    
    public InputStreamPart(final String name, final InputStream inputStream, final String fileName, final long contentLength) {
        this(name, inputStream, fileName, contentLength, null);
    }
    
    public InputStreamPart(final String name, final InputStream inputStream, final String fileName, final long contentLength, final String contentType) {
        this(name, inputStream, fileName, contentLength, contentType, null);
    }
    
    public InputStreamPart(final String name, final InputStream inputStream, final String fileName, final long contentLength, final String contentType, final Charset charset) {
        this(name, inputStream, fileName, contentLength, contentType, charset, null);
    }
    
    public InputStreamPart(final String name, final InputStream inputStream, final String fileName, final long contentLength, final String contentType, final Charset charset, final String contentId) {
        this(name, inputStream, fileName, contentLength, contentType, charset, contentId, null);
    }
    
    public InputStreamPart(final String name, final InputStream inputStream, final String fileName, final long contentLength, final String contentType, final Charset charset, final String contentId, final String transferEncoding) {
        super(name, contentType, charset, fileName, contentId, transferEncoding);
        this.inputStream = Assertions.assertNotNull(inputStream, "inputStream");
        this.contentLength = contentLength;
    }
    
    public InputStream getInputStream() {
        return this.inputStream;
    }
    
    public long getContentLength() {
        return this.contentLength;
    }
}
