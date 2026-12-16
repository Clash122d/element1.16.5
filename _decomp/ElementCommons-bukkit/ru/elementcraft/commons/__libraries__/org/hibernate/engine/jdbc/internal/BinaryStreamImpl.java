// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal;

import java.io.IOException;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.BinaryStream;
import java.io.ByteArrayInputStream;

public final class BinaryStreamImpl extends ByteArrayInputStream implements BinaryStream
{
    private final int length;
    
    public BinaryStreamImpl(final byte[] bytes) {
        super(bytes);
        this.length = bytes.length;
    }
    
    @Override
    public InputStream getInputStream() {
        return this;
    }
    
    @Override
    public byte[] getBytes() {
        return this.buf;
    }
    
    @Override
    public long getLength() {
        return this.length;
    }
    
    @Override
    public void release() {
        try {
            super.close();
        }
        catch (final IOException ex) {}
    }
}
