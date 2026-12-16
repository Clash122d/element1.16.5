// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollableResults;

@Incubating
public interface ScrollableResultsImplementor<R> extends ScrollableResults<R>
{
    boolean isClosed();
}
