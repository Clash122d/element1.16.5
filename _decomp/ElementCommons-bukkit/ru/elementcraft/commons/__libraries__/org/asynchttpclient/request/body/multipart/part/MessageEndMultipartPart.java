// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.part;

import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBufAllocator;
import java.io.IOException;
import java.nio.channels.WritableByteChannel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.PartBase;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.FileLikePart;

public class MessageEndMultipartPart extends MultipartPart<FileLikePart>
{
    private ByteBuf contentBuffer;
    
    public MessageEndMultipartPart(final byte[] boundary) {
        super(null, boundary);
        this.state = MultipartState.PRE_CONTENT;
    }
    
    @Override
    public long transferTo(final ByteBuf target) {
        return this.transfer(this.lazyLoadContentBuffer(), target, MultipartState.DONE);
    }
    
    @Override
    public long transferTo(final WritableByteChannel target) throws IOException {
        this.slowTarget = false;
        return this.transfer(this.lazyLoadContentBuffer(), target, MultipartState.DONE);
    }
    
    private ByteBuf lazyLoadContentBuffer() {
        if (this.contentBuffer == null) {
            this.contentBuffer = ByteBufAllocator.DEFAULT.buffer((int)this.getContentLength());
            this.contentBuffer.writeBytes(MessageEndMultipartPart.EXTRA_BYTES).writeBytes(this.boundary).writeBytes(MessageEndMultipartPart.EXTRA_BYTES).writeBytes(MessageEndMultipartPart.CRLF_BYTES);
        }
        return this.contentBuffer;
    }
    
    @Override
    protected int computePreContentLength() {
        return 0;
    }
    
    @Override
    protected ByteBuf computePreContentBytes(final int preContentLength) {
        return Unpooled.EMPTY_BUFFER;
    }
    
    @Override
    protected int computePostContentLength() {
        return 0;
    }
    
    @Override
    protected ByteBuf computePostContentBytes(final int postContentLength) {
        return Unpooled.EMPTY_BUFFER;
    }
    
    @Override
    protected long getContentLength() {
        return MessageEndMultipartPart.EXTRA_BYTES.length + this.boundary.length + MessageEndMultipartPart.EXTRA_BYTES.length + MessageEndMultipartPart.CRLF_BYTES.length;
    }
    
    @Override
    protected long transferContentTo(final ByteBuf target) {
        throw new UnsupportedOperationException("Not supposed to be called");
    }
    
    @Override
    protected long transferContentTo(final WritableByteChannel target) {
        throw new UnsupportedOperationException("Not supposed to be called");
    }
    
    @Override
    public void close() {
        super.close();
        if (this.contentBuffer != null) {
            this.contentBuffer.release();
        }
    }
}
