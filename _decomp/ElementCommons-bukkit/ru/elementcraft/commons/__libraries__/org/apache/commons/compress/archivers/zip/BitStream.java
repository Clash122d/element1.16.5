// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.zip;

import java.io.IOException;
import java.nio.ByteOrder;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.utils.BitInputStream;

class BitStream extends BitInputStream
{
    BitStream(final InputStream in) {
        super(in, ByteOrder.LITTLE_ENDIAN);
    }
    
    int nextBit() throws IOException {
        return (int)this.readBits(1);
    }
    
    long nextBits(final int n) throws IOException {
        if (n < 0 || n > 8) {
            throw new IOException("Trying to read " + n + " bits, at most 8 are allowed");
        }
        return this.readBits(n);
    }
    
    int nextByte() throws IOException {
        return (int)this.readBits(8);
    }
}
