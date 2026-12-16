// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.network;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.DataOutputStream;

public abstract class Packet
{
    private final PacketType<?> type;
    
    public Packet(final PacketType<?> type) {
        this.type = type;
    }
    
    public PacketType<?> getType() {
        return this.type;
    }
    
    public abstract void write(final ByteBuffer data);
    
    public abstract void read(final ByteBuffer in);
    
    protected void writeByteArray(final DataOutputStream data, final byte[] source) throws IOException {
        data.writeInt(source.length);
        for (final byte b : source) {
            data.writeByte(b);
        }
    }
    
    protected byte[] readByteArray(final DataInputStream in) throws IOException {
        final int len = in.readInt();
        final byte[] result = new byte[len];
        for (int i = 0; i < len; ++i) {
            result[i] = in.readByte();
        }
        return result;
    }
}
