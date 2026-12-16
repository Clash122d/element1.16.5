// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.SubGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.CannotContainSubGraphException;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.AttributeNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import java.util.HashMap;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.CannotBecomeEntityGraphException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AttributeNodeImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphImplementor;

public abstract class AbstractGraph<J> extends AbstractGraphNode<J> implements GraphImplementor<J>
{
    private final ManagedDomainType<J> managedType;
    private Map<PersistentAttribute<?, ?>, AttributeNodeImplementor<?>> attrNodeMap;
    
    public AbstractGraph(final ManagedDomainType<J> managedType, final boolean mutable) {
        super(mutable);
        this.managedType = managedType;
    }
    
    protected AbstractGraph(final GraphImplementor<J> original, final boolean mutable) {
        this(original.getGraphedType(), mutable);
        this.attrNodeMap = new ConcurrentHashMap<PersistentAttribute<?, ?>, AttributeNodeImplementor<?>>(original.getAttributeNodeList().size());
        original.visitAttributeNodes(node -> this.attrNodeMap.put(node.getAttributeDescriptor(), node.makeCopy(mutable)));
    }
    
    @Override
    public ManagedDomainType<J> getGraphedType() {
        return this.managedType;
    }
    
    @Override
    public RootGraphImplementor<J> makeRootGraph(final String name, final boolean mutable) {
        if (this.getGraphedType() instanceof EntityDomainType) {
            return new RootGraphImpl<J>(name, this, mutable);
        }
        throw new CannotBecomeEntityGraphException("Cannot transform Graph to RootGraph - " + this.getGraphedType() + " is not an EntityType");
    }
    
    @Override
    public void merge(final GraphImplementor<? extends J> other) {
        if (other == null) {
            return;
        }
        for (final AttributeNodeImplementor<?> attributeNode : other.getAttributeNodeImplementors()) {
            final AttributeNodeImplementor<?> localAttributeNode = this.findAttributeNode((PersistentAttribute<? extends J, ?>)attributeNode.getAttributeDescriptor());
            if (localAttributeNode != null) {
                localAttributeNode.merge(attributeNode);
            }
            else {
                this.addAttributeNode(attributeNode.makeCopy(true));
            }
        }
    }
    
    @Override
    public AttributeNodeImplementor<?> addAttributeNode(final AttributeNodeImplementor<?> incomingAttributeNode) {
        this.verifyMutability();
        AttributeNodeImplementor<?> attributeNode = null;
        if (this.attrNodeMap == null) {
            this.attrNodeMap = new HashMap<PersistentAttribute<?, ?>, AttributeNodeImplementor<?>>();
        }
        else {
            attributeNode = this.attrNodeMap.get(incomingAttributeNode.getAttributeDescriptor());
        }
        if (attributeNode == null) {
            attributeNode = incomingAttributeNode;
            this.attrNodeMap.put(incomingAttributeNode.getAttributeDescriptor(), attributeNode);
        }
        else {
            final AttributeNodeImplementor attributeNodeFinal = attributeNode;
            incomingAttributeNode.visitSubGraphs((subType, subGraph) -> attributeNodeFinal.addSubGraph(subGraph));
        }
        return attributeNode;
    }
    
    @Override
    public <AJ> AttributeNodeImplementor<AJ> findAttributeNode(final String attributeName) {
        PersistentAttribute<? super J, ?> attribute = this.managedType.findAttributeInSuperTypes(attributeName);
        if (attribute instanceof SqmPathSource && ((SqmPathSource)attribute).isGeneric()) {
            attribute = this.managedType.findConcreteGenericAttribute(attributeName);
        }
        return (AttributeNodeImplementor<AJ>)((attribute == null) ? null : this.findAttributeNode((PersistentAttribute<? extends J, ?>)attribute));
    }
    
    @Override
    public <AJ> AttributeNodeImplementor<AJ> findAttributeNode(final PersistentAttribute<? extends J, AJ> attribute) {
        return (this.attrNodeMap == null) ? null : ((AttributeNodeImplementor)this.attrNodeMap.get(attribute));
    }
    
    @Override
    public List<AttributeNode<?>> getGraphAttributeNodes() {
        return (List<AttributeNode<?>>)this.getAttributeNodeImplementors();
    }
    
    @Override
    public List<AttributeNodeImplementor<?>> getAttributeNodeImplementors() {
        return (this.attrNodeMap == null) ? Collections.emptyList() : new ArrayList<AttributeNodeImplementor<?>>(this.attrNodeMap.values());
    }
    
    @Override
    public <AJ> AttributeNodeImplementor<AJ> addAttributeNode(final String attributeName) throws CannotContainSubGraphException {
        return this.findOrCreateAttributeNode(attributeName);
    }
    
    @Override
    public <AJ> AttributeNodeImplementor<AJ> addAttributeNode(final PersistentAttribute<? extends J, AJ> attribute) throws CannotContainSubGraphException {
        return (AttributeNodeImplementor<AJ>)this.findOrCreateAttributeNode((PersistentAttribute<? extends J, Object>)attribute);
    }
    
    @Override
    public <AJ> AttributeNodeImplementor<AJ> findOrCreateAttributeNode(final PersistentAttribute<? extends J, AJ> attribute) {
        this.verifyMutability();
        AttributeNodeImplementor<AJ> attrNode = null;
        if (this.attrNodeMap == null) {
            this.attrNodeMap = new HashMap<PersistentAttribute<?, ?>, AttributeNodeImplementor<?>>();
        }
        else {
            attrNode = (AttributeNodeImplementor)this.attrNodeMap.get(attribute);
        }
        if (attrNode == null) {
            attrNode = new AttributeNodeImpl<AJ>((PersistentAttribute<X, AJ>)attribute, this.isMutable());
            this.attrNodeMap.put(attribute, attrNode);
        }
        return attrNode;
    }
}
