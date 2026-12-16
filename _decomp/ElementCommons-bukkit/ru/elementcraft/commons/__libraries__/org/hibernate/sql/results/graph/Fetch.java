// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface Fetch extends DomainResultGraphNode
{
    NavigablePath getNavigablePath();
    
    FetchParent getFetchParent();
    
    default FetchParent asFetchParent() {
        return null;
    }
    
    Fetchable getFetchedMapping();
    
    FetchTiming getTiming();
    
    boolean hasTableGroup();
    
    default boolean containsAnyNonScalarResults() {
        return true;
    }
    
    DomainResultAssembler<?> createAssembler(final InitializerParent<?> p0, final AssemblerCreationState p1);
}
