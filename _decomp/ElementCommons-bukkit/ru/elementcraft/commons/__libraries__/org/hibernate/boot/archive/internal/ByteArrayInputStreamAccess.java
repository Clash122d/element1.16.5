// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.internal;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.InputStreamAccess;

public class ByteArrayInputStreamAccess implements InputStreamAccess, Serializable
{
    private final String name;
    private final byte[] bytes;
    
    public ByteArrayInputStreamAccess(final String name, final byte[] bytes) {
        this.name = name;
        this.bytes = bytes;
    }
    
    @Override
    public String getStreamName() {
        return this.name;
    }
    
    @Override
    public InputStream accessInputStream() {
        return new ByteArrayInputStream(this.bytes);
    }
}
