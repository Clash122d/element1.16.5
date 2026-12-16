// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator;

import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.Body;

public final class ByteArrayBodyGenerator implements BodyGenerator
{
    private final byte[] bytes;
    
    public ByteArrayBodyGenerator(final byte[] bytes) {
        this.bytes = bytes;
    }
    
    @Override
    public Body createBody() {
        return new ByteBody();
    }
    
    protected final class ByteBody implements Body
    {
        private boolean eof;
        private int lastPosition;
        
        protected ByteBody() {
            this.eof = false;
            this.lastPosition = 0;
        }
        
        @Override
        public long getContentLength() {
            return ByteArrayBodyGenerator.this.bytes.length;
        }
        
        @Override
        public BodyState transferTo(final ByteBuf target) {
            if (this.eof) {
                return BodyState.STOP;
            }
            final int remaining = ByteArrayBodyGenerator.this.bytes.length - this.lastPosition;
            final int initialTargetWritableBytes = target.writableBytes();
            if (remaining <= initialTargetWritableBytes) {
                target.writeBytes(ByteArrayBodyGenerator.this.bytes, this.lastPosition, remaining);
                this.eof = true;
            }
            else {
                target.writeBytes(ByteArrayBodyGenerator.this.bytes, this.lastPosition, initialTargetWritableBytes);
                this.lastPosition += initialTargetWritableBytes;
            }
            return BodyState.CONTINUE;
        }
        
        @Override
        public void close() {
            this.lastPosition = 0;
            this.eof = false;
        }
    }
}
