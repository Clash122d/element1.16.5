// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.Subgraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;

public interface RootGraph<J> extends Graph<J>, EntityGraph<J>
{
    RootGraph<J> makeRootGraph(final String p0, final boolean p1);
    
    SubGraph<J> makeSubGraph(final boolean p0);
    
     <T1> SubGraph<? extends T1> addSubclassSubgraph(final Class<? extends T1> p0);
    
    default List<AttributeNode<?>> getAttributeNodes() {
        return (List<AttributeNode<?>>)this.getAttributeNodeList();
    }
    
    default void addAttributeNodes(final String... names) {
        if (names != null) {
            for (final String name : names) {
                this.addAttributeNode(name);
            }
        }
    }
    
    default void addAttributeNodes(final Attribute<J, ?>... attributes) {
        if (attributes != null) {
            for (final Attribute<J, ?> attribute : attributes) {
                this.addAttributeNode((PersistentAttribute<?, Object>)(PersistentAttribute)attribute);
            }
        }
    }
    
    default <X> SubGraph<X> addSubgraph(final Attribute<J, X> attribute) {
        return this.addSubGraph((PersistentAttribute<?, X>)(PersistentAttribute)attribute);
    }
    
    default <X> SubGraph<? extends X> addSubgraph(final Attribute<J, X> attribute, final Class<? extends X> type) {
        return (SubGraph<? extends X>)this.addSubGraph((PersistentAttribute<?, Object>)(PersistentAttribute)attribute, (Class<?>)type);
    }
    
    default <X> SubGraph<X> addSubgraph(final String name) {
        return this.addSubGraph(name);
    }
    
    default <X> SubGraph<X> addSubgraph(final String name, final Class<X> type) {
        return this.addSubGraph(name, type);
    }
    
    default <X> SubGraph<X> addKeySubgraph(final Attribute<J, X> attribute) {
        return this.addKeySubGraph((PersistentAttribute<?, X>)(PersistentAttribute)attribute);
    }
    
    default <X> SubGraph<? extends X> addKeySubgraph(final Attribute<J, X> attribute, final Class<? extends X> type) {
        return (SubGraph<? extends X>)this.addKeySubGraph((PersistentAttribute<?, Object>)(PersistentAttribute)attribute, (Class<?>)type);
    }
    
    default <X> SubGraph<X> addKeySubgraph(final String name) {
        return this.addKeySubGraph(name);
    }
    
    default <X> Subgraph<X> addKeySubgraph(final String name, final Class<X> type) {
        return this.addKeySubGraph(name, type);
    }
}
