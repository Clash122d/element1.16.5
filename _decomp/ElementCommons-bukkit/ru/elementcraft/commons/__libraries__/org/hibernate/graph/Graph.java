// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;

public interface Graph<J> extends GraphNode<J>
{
    default <AJ> SubGraph<AJ> addPluralSubgraph(final PluralAttribute<? extends J, ?, AJ> attribute) {
        return this.addSubGraph(attribute.getName());
    }
    
    ManagedDomainType<J> getGraphedType();
    
    RootGraph<J> makeRootGraph(final String p0, final boolean p1) throws CannotBecomeEntityGraphException;
    
    SubGraph<J> makeSubGraph(final boolean p0);
    
    Graph<J> makeCopy(final boolean p0);
    
    List<AttributeNode<?>> getGraphAttributeNodes();
    
     <AJ> AttributeNode<AJ> findAttributeNode(final String p0);
    
     <AJ> AttributeNode<AJ> findAttributeNode(final PersistentAttribute<? extends J, AJ> p0);
    
    List<AttributeNode<?>> getAttributeNodeList();
    
     <AJ> AttributeNode<AJ> addAttributeNode(final String p0);
    
     <AJ> AttributeNode<AJ> addAttributeNode(final PersistentAttribute<? extends J, AJ> p0);
    
     <AJ> SubGraph<AJ> addSubGraph(final String p0) throws CannotContainSubGraphException;
    
     <AJ> SubGraph<AJ> addSubGraph(final String p0, final Class<AJ> p1) throws CannotContainSubGraphException;
    
     <AJ> SubGraph<AJ> addSubGraph(final PersistentAttribute<? extends J, AJ> p0) throws CannotContainSubGraphException;
    
     <AJ> SubGraph<? extends AJ> addSubGraph(final PersistentAttribute<? extends J, AJ> p0, final Class<? extends AJ> p1) throws CannotContainSubGraphException;
    
     <AJ> SubGraph<AJ> addKeySubGraph(final String p0) throws CannotContainSubGraphException;
    
     <AJ> SubGraph<AJ> addKeySubGraph(final String p0, final Class<AJ> p1) throws CannotContainSubGraphException;
    
     <AJ> SubGraph<AJ> addKeySubGraph(final PersistentAttribute<? extends J, AJ> p0) throws CannotContainSubGraphException;
    
     <AJ> SubGraph<? extends AJ> addKeySubGraph(final PersistentAttribute<? extends J, AJ> p0, final Class<? extends AJ> p1) throws CannotContainSubGraphException;
}
