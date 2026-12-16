// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
@FunctionalInterface
public interface TupleTransformer<T>
{
    T transformTuple(final Object[] p0, final String[] p1);
}
