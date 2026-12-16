// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.util.Iterator;

@Incubating
public interface CloseableIterator<T> extends Iterator<T>, AutoCloseable
{
    void close();
}
