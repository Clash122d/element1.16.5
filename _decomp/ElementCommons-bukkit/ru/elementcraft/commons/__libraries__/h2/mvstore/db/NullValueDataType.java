// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.db;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.h2.mvstore.WriteBuffer;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;

public final class NullValueDataType implements DataType<Value>
{
    public static final NullValueDataType INSTANCE;
    
    private NullValueDataType() {
    }
    
    @Override
    public int compare(final Value value, final Value value2) {
        return 0;
    }
    
    @Override
    public int binarySearch(final Value value, final Object o, final int n, final int n2) {
        return 0;
    }
    
    @Override
    public int getMemory(final Value value) {
        return 0;
    }
    
    @Override
    public boolean isMemoryEstimationAllowed() {
        return true;
    }
    
    @Override
    public void write(final WriteBuffer writeBuffer, final Value value) {
    }
    
    @Override
    public void write(final WriteBuffer writeBuffer, final Object o, final int n) {
    }
    
    @Override
    public Value read(final ByteBuffer byteBuffer) {
        return ValueNull.INSTANCE;
    }
    
    @Override
    public void read(final ByteBuffer byteBuffer, final Object o, final int toIndex) {
        Arrays.fill((Object[])o, 0, toIndex, ValueNull.INSTANCE);
    }
    
    @Override
    public Value[] createStorage(final int n) {
        return new Value[n];
    }
    
    static {
        INSTANCE = new NullValueDataType();
    }
}
