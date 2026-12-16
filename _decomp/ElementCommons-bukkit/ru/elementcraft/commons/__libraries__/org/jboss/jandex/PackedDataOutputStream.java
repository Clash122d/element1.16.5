// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.io.IOException;
import java.io.OutputStream;
import java.io.DataOutputStream;

class PackedDataOutputStream extends DataOutputStream
{
    static final int MAX_1BYTE = 127;
    static final int MAX_2BYTE = 16383;
    static final int MAX_3BYTE = 2097151;
    static final int MAX_4BYTE = 268435455;
    
    public PackedDataOutputStream(final OutputStream out) {
        super(out);
    }
    
    public void writePackedU32(final int i) throws IOException {
        if ((i & 0xFFFFFF80) == 0x0) {
            this.writeByte(i);
        }
        else if ((i & 0xFFFFC000) == 0x0) {
            this.writeByte((i >>> 7 & 0x7F) | 0x80);
            this.writeByte(i & 0x7F);
        }
        else if ((i & 0xFFE00000) == 0x0) {
            this.writeByte((i >>> 14 & 0x7F) | 0x80);
            this.writeByte((i >>> 7 & 0x7F) | 0x80);
            this.writeByte(i & 0x7F);
        }
        else if ((i & 0xF0000000) == 0x0) {
            this.writeByte((i >>> 21 & 0x7F) | 0x80);
            this.writeByte((i >>> 14 & 0x7F) | 0x80);
            this.writeByte((i >>> 7 & 0x7F) | 0x80);
            this.writeByte(i & 0x7F);
        }
        else {
            this.writeByte((i >>> 28 & 0x7F) | 0x80);
            this.writeByte((i >>> 21 & 0x7F) | 0x80);
            this.writeByte((i >>> 14 & 0x7F) | 0x80);
            this.writeByte((i >>> 7 & 0x7F) | 0x80);
            this.writeByte(i & 0x7F);
        }
    }
}
