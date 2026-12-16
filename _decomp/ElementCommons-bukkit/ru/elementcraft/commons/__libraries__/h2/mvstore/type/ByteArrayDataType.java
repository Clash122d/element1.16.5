// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.type;

import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.h2.mvstore.WriteBuffer;

public final class ByteArrayDataType extends BasicDataType<byte[]>
{
    public static final ByteArrayDataType INSTANCE;
    
    private ByteArrayDataType() {
    }
    
    @Override
    public int getMemory(final byte[] array) {
        return array.length;
    }
    
    @Override
    public void write(final WriteBuffer writeBuffer, final byte[] array) {
        writeBuffer.putVarInt(array.length);
        writeBuffer.put(array);
    }
    
    @Override
    public byte[] read(final ByteBuffer byteBuffer) {
        final byte[] dst = new byte[DataUtils.readVarInt(byteBuffer)];
        byteBuffer.get(dst);
        return dst;
    }
    
    @Override
    public byte[][] createStorage(final int n) {
        return new byte[n][];
    }
    
    static {
        INSTANCE = new ByteArrayDataType();
    }
}
