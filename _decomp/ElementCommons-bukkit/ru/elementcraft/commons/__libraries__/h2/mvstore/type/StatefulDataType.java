// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.type;

import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.h2.mvstore.WriteBuffer;

public interface StatefulDataType<D>
{
    void save(final WriteBuffer p0, final MetaType<D> p1);
    
    Factory<D> getFactory();
    
    public interface Factory<D>
    {
        DataType<?> create(final ByteBuffer p0, final MetaType<D> p1, final D p2);
    }
}
