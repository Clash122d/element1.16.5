// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.SubGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.CannotContainSubGraphException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.AttributeNode;
import java.util.List;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.CannotBecomeEntityGraphException;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.Graph;

public interface GraphImplementor<J> extends Graph<J>, GraphNodeImplementor<J>
{
    void merge(final GraphImplementor<? extends J> p0);
    
    RootGraphImplementor<J> makeRootGraph(final String p0, final boolean p1) throws CannotBecomeEntityGraphException;
    
    SubGraphImplementor<J> makeSubGraph(final boolean p0);
    
    GraphImplementor<J> makeCopy(final boolean p0);
    
    default void visitAttributeNodes(final Consumer<AttributeNodeImplementor<?>> consumer) {
        this.getAttributeNodeImplementors().forEach(consumer);
    }
    
    AttributeNodeImplementor<?> addAttributeNode(final AttributeNodeImplementor<?> p0);
    
    List<AttributeNodeImplementor<?>> getAttributeNodeImplementors();
    
    default List<AttributeNode<?>> getAttributeNodeList() {
        return (List<AttributeNode<?>>)this.getAttributeNodeImplementors();
    }
    
     <AJ> AttributeNodeImplementor<AJ> findAttributeNode(final String p0);
    
     <AJ> AttributeNodeImplementor<AJ> findAttributeNode(final PersistentAttribute<? extends J, AJ> p0);
    
     <AJ> AttributeNodeImplementor<AJ> addAttributeNode(final String p0) throws CannotContainSubGraphException;
    
     <AJ> AttributeNodeImplementor<AJ> addAttributeNode(final PersistentAttribute<? extends J, AJ> p0) throws CannotContainSubGraphException;
    
    default <AJ> AttributeNodeImplementor<AJ> findOrCreateAttributeNode(final String name) {
        PersistentAttribute<? super J, ?> attribute = this.getGraphedType().getAttribute(name);
        if (attribute instanceof SqmPathSource && ((SqmPathSource)attribute).isGeneric()) {
            attribute = this.getGraphedType().findConcreteGenericAttribute(name);
        }
        return this.findOrCreateAttributeNode((PersistentAttribute<? extends J, AJ>)attribute);
    }
    
     <AJ> AttributeNodeImplementor<AJ> findOrCreateAttributeNode(final PersistentAttribute<? extends J, AJ> p0);
    
    default <AJ> SubGraphImplementor<AJ> addSubGraph(final String attributeName) throws CannotContainSubGraphException {
        return this.findOrCreateAttributeNode(attributeName).makeSubGraph();
    }
    
    default <AJ> SubGraphImplementor<AJ> addSubGraph(final String attributeName, final Class<AJ> subType) throws CannotContainSubGraphException {
        return this.findOrCreateAttributeNode(attributeName).makeSubGraph(subType);
    }
    
    default <AJ> SubGraphImplementor<AJ> addSubGraph(final PersistentAttribute<? extends J, AJ> attribute) throws CannotContainSubGraphException {
        return this.findOrCreateAttributeNode(attribute).makeSubGraph();
    }
    
    default <AJ> SubGraphImplementor<? extends AJ> addSubGraph(final PersistentAttribute<? extends J, AJ> attribute, final Class<? extends AJ> subType) throws CannotContainSubGraphException {
        return this.findOrCreateAttributeNode(attribute).makeSubGraph(subType);
    }
    
    default <AJ> SubGraphImplementor<AJ> addKeySubGraph(final String attributeName) {
        return this.findOrCreateAttributeNode(attributeName).makeKeySubGraph();
    }
    
    default <AJ> SubGraphImplementor<AJ> addKeySubGraph(final String attributeName, final Class<AJ> subtype) {
        return this.findOrCreateAttributeNode(attributeName).makeKeySubGraph(subtype);
    }
    
    default <AJ> SubGraphImplementor<AJ> addKeySubGraph(final PersistentAttribute<? extends J, AJ> attribute) {
        return this.findOrCreateAttributeNode(attribute).makeKeySubGraph();
    }
    
    default <AJ> SubGraphImplementor<? extends AJ> addKeySubGraph(final PersistentAttribute<? extends J, AJ> attribute, final Class<? extends AJ> subType) throws CannotContainSubGraphException {
        return this.findOrCreateAttributeNode(attribute).makeKeySubGraph(subType);
    }
}
