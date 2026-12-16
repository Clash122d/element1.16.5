// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.part;

import java.io.IOException;
import java.nio.channels.WritableByteChannel;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.ByteArrayPart;

public class ByteArrayMultipartPart extends FileLikeMultipartPart<ByteArrayPart>
{
    private final ByteBuf contentBuffer;
    
    public ByteArrayMultipartPart(final ByteArrayPart part, final byte[] boundary) {
        super(part, boundary);
        this.contentBuffer = Unpooled.wrappedBuffer(part.getBytes());
    }
    
    @Override
    protected long getContentLength() {
        return ((ByteArrayPart)this.part).getBytes().length;
    }
    
    @Override
    protected long transferContentTo(final ByteBuf target) {
        return this.transfer(this.contentBuffer, target, MultipartState.POST_CONTENT);
    }
    
    @Override
    protected long transferContentTo(final WritableByteChannel target) throws IOException {
        return this.transfer(this.contentBuffer, target, MultipartState.POST_CONTENT);
    }
    
    @Override
    public void close() {
        super.close();
        this.contentBuffer.release();
    }
}
