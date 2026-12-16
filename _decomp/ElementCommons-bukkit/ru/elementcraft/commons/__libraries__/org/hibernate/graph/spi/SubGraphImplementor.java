// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.Graph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.AttributeNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.CannotContainSubGraphException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.CannotBecomeEntityGraphException;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.SubGraph;

public interface SubGraphImplementor<J> extends SubGraph<J>, GraphImplementor<J>
{
    SubGraphImplementor<J> makeCopy(final boolean p0);
    
    default SubGraphImplementor<J> makeSubGraph(final boolean mutable) {
        return (!mutable && !this.isMutable()) ? this : this.makeCopy(mutable);
    }
    
    RootGraphImplementor<J> makeRootGraph(final String p0, final boolean p1) throws CannotBecomeEntityGraphException;
    
     <AJ> SubGraphImplementor<AJ> addKeySubGraph(final String p0);
    
     <AJ> AttributeNodeImplementor<AJ> addAttributeNode(final PersistentAttribute<? extends J, AJ> p0);
    
    default <AJ> SubGraphImplementor<? extends AJ> addKeySubGraph(final PersistentAttribute<? extends J, AJ> attribute, final Class<? extends AJ> subType) throws CannotContainSubGraphException {
        return null;
    }
}
