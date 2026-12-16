// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.io.IOException;
import java.io.InputStream;
import java.io.DataInputStream;

class PackedDataInputStream extends DataInputStream
{
    static final int MAX_1BYTE = 127;
    
    public PackedDataInputStream(final InputStream in) {
        super(in);
    }
    
    public int readPackedU32() throws IOException {
        int i = 0;
        byte b;
        do {
            b = this.readByte();
            i = (i << 7 | (b & 0x7F));
        } while ((b & 0x80) == 0x80);
        return i;
    }
}
