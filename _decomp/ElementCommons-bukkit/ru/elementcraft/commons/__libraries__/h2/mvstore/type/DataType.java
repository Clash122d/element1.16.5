// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.type;

import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.h2.mvstore.WriteBuffer;
import java.util.Comparator;

public interface DataType<T> extends Comparator<T>
{
    int compare(final T p0, final T p1);
    
    int binarySearch(final T p0, final Object p1, final int p2, final int p3);
    
    int getMemory(final T p0);
    
    boolean isMemoryEstimationAllowed();
    
    void write(final WriteBuffer p0, final T p1);
    
    void write(final WriteBuffer p0, final Object p1, final int p2);
    
    T read(final ByteBuffer p0);
    
    void read(final ByteBuffer p0, final Object p1, final int p2);
    
    T[] createStorage(final int p0);
}
