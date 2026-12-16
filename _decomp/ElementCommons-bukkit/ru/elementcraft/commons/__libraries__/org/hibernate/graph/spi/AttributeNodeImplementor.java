// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Subgraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.SubGraph;
import java.util.function.BiConsumer;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.AttributeNode;

public interface AttributeNodeImplementor<J> extends AttributeNode<J>, GraphNodeImplementor<J>
{
    Map<Class<? extends J>, SubGraphImplementor<? extends J>> getSubGraphMap();
    
    Map<Class<? extends J>, SubGraphImplementor<? extends J>> getKeySubGraphMap();
    
    default void visitSubGraphs(final BiConsumer<Class<? extends J>, SubGraphImplementor<? extends J>> consumer) {
        this.getSubGraphMap().forEach(consumer);
    }
    
    default void visitKeySubGraphs(final BiConsumer<Class<? extends J>, SubGraphImplementor<? extends J>> consumer) {
        this.getKeySubGraphMap().forEach(consumer);
    }
    
    default Map<Class<? extends J>, SubGraph<? extends J>> getSubGraphs() {
        return (Map<Class<? extends J>, SubGraph<? extends J>>)this.getSubGraphMap();
    }
    
    default Map<Class<? extends J>, SubGraph<? extends J>> getKeySubGraphs() {
        return (Map<Class<? extends J>, SubGraph<? extends J>>)this.getKeySubGraphMap();
    }
    
    default Map<Class, Subgraph> getSubgraphs() {
        return (Map<Class, Subgraph>)this.getSubGraphMap();
    }
    
    default Map<Class, Subgraph> getKeySubgraphs() {
        return (Map<Class, Subgraph>)this.getKeySubGraphMap();
    }
    
    AttributeNodeImplementor<J> makeCopy(final boolean p0);
    
    SubGraphImplementor<J> makeSubGraph();
    
    SubGraphImplementor<J> makeKeySubGraph();
    
     <S extends J> SubGraphImplementor<S> makeSubGraph(final Class<S> p0);
    
     <S extends J> SubGraphImplementor<S> makeKeySubGraph(final Class<S> p0);
    
     <S extends J> SubGraphImplementor<S> makeSubGraph(final ManagedDomainType<S> p0);
    
     <S extends J> SubGraphImplementor<S> makeKeySubGraph(final ManagedDomainType<S> p0);
    
    void merge(final AttributeNodeImplementor<?> p0);
    
    void addSubGraph(final SubGraphImplementor<? extends J> p0);
}
