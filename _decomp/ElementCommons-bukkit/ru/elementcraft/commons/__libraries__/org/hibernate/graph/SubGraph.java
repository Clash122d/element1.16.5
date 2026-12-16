// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Subgraph;

public interface SubGraph<J> extends Graph<J>, Subgraph<J>
{
    default List<AttributeNode<?>> getAttributeNodes() {
        return (List<AttributeNode<?>>)this.getAttributeNodeList();
    }
    
    default void addAttributeNodes(final String... names) {
        if (names == null) {
            return;
        }
        for (final String name : names) {
            this.addAttributeNode(name);
        }
    }
    
    default void addAttributeNodes(final Attribute<J, ?>... attribute) {
        if (attribute == null) {
            return;
        }
        for (final Attribute<J, ?> node : attribute) {
            assert node instanceof PersistentAttribute;
            this.addAttributeNode((PersistentAttribute<?, Object>)(PersistentAttribute)node);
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
    
    default <X> SubGraph<X> addKeySubgraph(final String name, final Class<X> type) {
        return this.addKeySubGraph(name, type);
    }
    
    default Class<J> getClassType() {
        return this.getGraphedType().getJavaType();
    }
    
    default static {
        if (SubGraph$1.$assertionsDisabled) {}
    }
}
