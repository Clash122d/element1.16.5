// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.graph.SubGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;

public interface RootGraphImplementor<J> extends RootGraph<J>, GraphImplementor<J>
{
    boolean appliesTo(final EntityDomainType<?> p0);
    
    RootGraphImplementor<J> makeRootGraph(final String p0, final boolean p1);
    
    SubGraphImplementor<J> makeSubGraph(final boolean p0);
    
    default RootGraphImplementor<J> makeImmutableCopy(final String name) {
        return this.makeRootGraph(name, false);
    }
}
