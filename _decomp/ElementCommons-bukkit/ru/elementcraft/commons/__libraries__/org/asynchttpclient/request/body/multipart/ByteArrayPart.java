// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import java.nio.charset.Charset;

public class ByteArrayPart extends FileLikePart
{
    private final byte[] bytes;
    
    public ByteArrayPart(final String name, final byte[] bytes) {
        this(name, bytes, null);
    }
    
    public ByteArrayPart(final String name, final byte[] bytes, final String contentType) {
        this(name, bytes, contentType, null);
    }
    
    public ByteArrayPart(final String name, final byte[] bytes, final String contentType, final Charset charset) {
        this(name, bytes, contentType, charset, null);
    }
    
    public ByteArrayPart(final String name, final byte[] bytes, final String contentType, final Charset charset, final String fileName) {
        this(name, bytes, contentType, charset, fileName, null);
    }
    
    public ByteArrayPart(final String name, final byte[] bytes, final String contentType, final Charset charset, final String fileName, final String contentId) {
        this(name, bytes, contentType, charset, fileName, contentId, null);
    }
    
    public ByteArrayPart(final String name, final byte[] bytes, final String contentType, final Charset charset, final String fileName, final String contentId, final String transferEncoding) {
        super(name, contentType, charset, fileName, contentId, transferEncoding);
        this.bytes = Assertions.assertNotNull(bytes, "bytes");
    }
    
    public byte[] getBytes() {
        return this.bytes;
    }
}
