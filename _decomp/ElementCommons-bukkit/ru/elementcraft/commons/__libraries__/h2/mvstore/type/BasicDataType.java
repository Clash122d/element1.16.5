// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.type;

import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.h2.mvstore.WriteBuffer;

public abstract class BasicDataType<T> implements DataType<T>
{
    @Override
    public abstract int getMemory(final T p0);
    
    @Override
    public abstract void write(final WriteBuffer p0, final T p1);
    
    @Override
    public abstract T read(final ByteBuffer p0);
    
    @Override
    public int compare(final T t, final T t2) {
        throw DataUtils.newUnsupportedOperationException("Can not compare");
    }
    
    @Override
    public boolean isMemoryEstimationAllowed() {
        return true;
    }
    
    @Override
    public int binarySearch(final T t, final Object o, final int n, final int n2) {
        final Object[] cast = this.cast(o);
        int i = 0;
        int n3 = n - 1;
        int n4 = n2 - 1;
        if (n4 < 0 || n4 > n3) {
            n4 = n3 >>> 1;
        }
        while (i <= n3) {
            final int compare = this.compare(t, cast[n4]);
            if (compare > 0) {
                i = n4 + 1;
            }
            else {
                if (compare >= 0) {
                    return n4;
                }
                n3 = n4 - 1;
            }
            n4 = i + n3 >>> 1;
        }
        return ~i;
    }
    
    @Override
    public void write(final WriteBuffer writeBuffer, final Object o, final int n) {
        for (int i = 0; i < n; ++i) {
            this.write(writeBuffer, this.cast(o)[i]);
        }
    }
    
    @Override
    public void read(final ByteBuffer byteBuffer, final Object o, final int n) {
        for (int i = 0; i < n; ++i) {
            this.cast(o)[i] = this.read(byteBuffer);
        }
    }
    
    @Override
    public int hashCode() {
        return this.getClass().getName().hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o != null && this.getClass().equals(o.getClass());
    }
    
    protected final T[] cast(final Object o) {
        return (T[])o;
    }
}
