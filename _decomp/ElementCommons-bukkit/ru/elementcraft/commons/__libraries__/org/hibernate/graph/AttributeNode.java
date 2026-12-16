// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.Subgraph;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;

public interface AttributeNode<J> extends GraphNode<J>, ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeNode<J>
{
    PersistentAttribute<?, J> getAttributeDescriptor();
    
    Map<Class<? extends J>, SubGraph<? extends J>> getSubGraphs();
    
    Map<Class<? extends J>, SubGraph<? extends J>> getKeySubGraphs();
    
    default Map<Class, Subgraph> getSubgraphs() {
        return (Map<Class, Subgraph>)this.getSubGraphs();
    }
    
    default Map<Class, Subgraph> getKeySubgraphs() {
        return (Map<Class, Subgraph>)this.getKeySubGraphs();
    }
    
     <S extends J> void addSubGraph(final Class<S> p0, final SubGraph<S> p1);
    
     <S extends J> void addKeySubGraph(final Class<S> p0, final SubGraph<S> p1);
    
    SubGraph<J> makeSubGraph();
    
    SubGraph<J> makeKeySubGraph();
    
     <S extends J> SubGraph<S> makeSubGraph(final Class<S> p0);
    
     <S extends J> SubGraph<S> makeKeySubGraph(final Class<S> p0);
}
