// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value.lob;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

public final class LobDataInMemory extends LobData
{
    private final byte[] small;
    
    public LobDataInMemory(final byte[] small) {
        if (small == null) {
            throw new IllegalStateException();
        }
        this.small = small;
    }
    
    @Override
    public InputStream getInputStream(final long n) {
        return new ByteArrayInputStream(this.small);
    }
    
    public byte[] getSmall() {
        return this.small;
    }
    
    @Override
    public int getMemory() {
        return this.small.length + 127;
    }
}
