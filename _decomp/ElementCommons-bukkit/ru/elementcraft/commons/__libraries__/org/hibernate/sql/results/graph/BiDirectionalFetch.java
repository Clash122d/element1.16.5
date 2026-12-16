// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public interface BiDirectionalFetch extends Fetch
{
    NavigablePath getReferencedPath();
    
    default void collectValueIndexesToCache(final BitSet valueIndexes) {
    }
}
