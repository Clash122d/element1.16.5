// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface RowTransformer<T>
{
    T transformRow(final Object[] p0);
    
    default int determineNumberOfResultElements(final int rawElementCount) {
        return rawElementCount;
    }
}
