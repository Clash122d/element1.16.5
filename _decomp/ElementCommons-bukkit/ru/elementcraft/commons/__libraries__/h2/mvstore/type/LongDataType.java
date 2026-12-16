// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.type;

import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.h2.mvstore.WriteBuffer;

public class LongDataType extends BasicDataType<Long>
{
    public static final LongDataType INSTANCE;
    private static final Long[] EMPTY_LONG_ARR;
    
    private LongDataType() {
    }
    
    @Override
    public int getMemory(final Long n) {
        return 8;
    }
    
    @Override
    public void write(final WriteBuffer writeBuffer, final Long n) {
        writeBuffer.putVarLong(n);
    }
    
    @Override
    public Long read(final ByteBuffer byteBuffer) {
        return DataUtils.readVarLong(byteBuffer);
    }
    
    @Override
    public Long[] createStorage(final int n) {
        return (n == 0) ? LongDataType.EMPTY_LONG_ARR : new Long[n];
    }
    
    @Override
    public int compare(final Long n, final Long n2) {
        return Long.compare(n, n2);
    }
    
    @Override
    public int binarySearch(final Long n, final Object o, final int n2, final int n3) {
        final long longValue = n;
        final Long[] array = this.cast(o);
        final int n4 = 0;
        final int n5 = n2 - 1;
        int n6 = n3 - 1;
        if (n6 < 0 || n6 > n5) {
            n6 = n5 >>> 1;
        }
        return binarySearch(longValue, array, n4, n5, n6);
    }
    
    private static int binarySearch(final long n, final Long[] array, int i, int n2, int n3) {
        while (i <= n2) {
            final long longValue = array[n3];
            if (n > longValue) {
                i = n3 + 1;
            }
            else {
                if (n >= longValue) {
                    return n3;
                }
                n2 = n3 - 1;
            }
            n3 = i + n2 >>> 1;
        }
        return -(i + 1);
    }
    
    static {
        INSTANCE = new LongDataType();
        EMPTY_LONG_ARR = new Long[0];
    }
}
