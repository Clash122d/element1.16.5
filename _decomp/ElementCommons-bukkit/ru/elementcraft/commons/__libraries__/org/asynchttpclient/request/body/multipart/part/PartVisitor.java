// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.part;

import io.netty.buffer.ByteBuf;

public interface PartVisitor
{
    void withBytes(final byte[] p0);
    
    void withByte(final byte p0);
    
    public static class CounterPartVisitor implements PartVisitor
    {
        private int count;
        
        public CounterPartVisitor() {
            this.count = 0;
        }
        
        @Override
        public void withBytes(final byte[] bytes) {
            this.count += bytes.length;
        }
        
        @Override
        public void withByte(final byte b) {
            ++this.count;
        }
        
        public int getCount() {
            return this.count;
        }
    }
    
    public static class ByteBufVisitor implements PartVisitor
    {
        private final ByteBuf target;
        
        public ByteBufVisitor(final ByteBuf target) {
            this.target = target;
        }
        
        @Override
        public void withBytes(final byte[] bytes) {
            this.target.writeBytes(bytes);
        }
        
        @Override
        public void withByte(final byte b) {
            this.target.writeByte((int)b);
        }
    }
}
