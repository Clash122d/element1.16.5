// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity;

import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;

public interface EntityFetch extends EntityResultGraphNode, Fetch
{
    default boolean containsAnyNonScalarResults() {
        return true;
    }
    
    default FetchParent asFetchParent() {
        return this;
    }
    
    default void collectValueIndexesToCache(final BitSet valueIndexes) {
        super.collectValueIndexesToCache(valueIndexes);
    }
}
