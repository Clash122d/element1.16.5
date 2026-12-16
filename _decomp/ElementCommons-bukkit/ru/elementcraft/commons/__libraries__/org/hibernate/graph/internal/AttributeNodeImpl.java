// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphNodeImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphImplementor;
import java.util.function.Function;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SimpleDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.SubGraph;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.CannotContainSubGraphException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.DomainModelHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.SubGraphImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AttributeNodeImplementor;

public class AttributeNodeImpl<J> extends AbstractGraphNode<J> implements AttributeNodeImplementor<J>
{
    private final PersistentAttribute<?, J> attribute;
    private Map<Class<? extends J>, SubGraphImplementor<? extends J>> subGraphMap;
    private Map<Class<? extends J>, SubGraphImplementor<? extends J>> keySubGraphMap;
    private static final Logger log;
    
    public <X> AttributeNodeImpl(final PersistentAttribute<X, J> attribute, final boolean mutable) {
        this(attribute, null, null, mutable);
    }
    
    private AttributeNodeImpl(final PersistentAttribute<?, J> attribute, final Map<Class<? extends J>, SubGraphImplementor<? extends J>> subGraphMap, final Map<Class<? extends J>, SubGraphImplementor<? extends J>> keySubGraphMap, final boolean mutable) {
        super(mutable);
        this.attribute = attribute;
        this.subGraphMap = subGraphMap;
        this.keySubGraphMap = keySubGraphMap;
    }
    
    @Override
    public String getAttributeName() {
        return this.getAttributeDescriptor().getName();
    }
    
    @Override
    public PersistentAttribute<?, J> getAttributeDescriptor() {
        return this.attribute;
    }
    
    @Override
    public Map<Class<? extends J>, SubGraphImplementor<? extends J>> getSubGraphMap() {
        return (this.subGraphMap == null) ? Collections.emptyMap() : this.subGraphMap;
    }
    
    @Override
    public Map<Class<? extends J>, SubGraphImplementor<? extends J>> getKeySubGraphMap() {
        return (this.keySubGraphMap == null) ? Collections.emptyMap() : this.keySubGraphMap;
    }
    
    @Override
    public SubGraphImplementor<J> makeSubGraph() {
        return this.internalMakeSubgraph((Class<J>)null);
    }
    
    @Override
    public <S extends J> SubGraphImplementor<S> makeSubGraph(final Class<S> subtype) {
        return (SubGraphImplementor<S>)this.internalMakeSubgraph((Class<Object>)subtype);
    }
    
    @Override
    public <S extends J> SubGraphImplementor<S> makeSubGraph(final ManagedDomainType<S> subtype) {
        return (SubGraphImplementor<S>)this.internalMakeSubgraph((ManagedDomainType<Object>)subtype);
    }
    
    private <S extends J> SubGraphImplementor<S> internalMakeSubgraph(final ManagedDomainType<S> type) {
        assert type != null;
        AttributeNodeImpl.log.debugf("Making sub-graph : ( (%s) %s )", type.getTypeName(), this.getAttributeName());
        final SubGraphImplementor<S> subGraph = DomainModelHelper.makeSubGraph(type, type.getBindableJavaType());
        this.internalAddSubGraph((SubGraphImplementor<? extends J>)subGraph);
        return subGraph;
    }
    
    private <T extends J> ManagedDomainType<T> valueGraphTypeAsManaged() {
        final DomainType<?> valueGraphType = this.getAttributeDescriptor().getValueGraphType();
        if (valueGraphType instanceof ManagedDomainType) {
            return (ManagedDomainType)valueGraphType;
        }
        throw new CannotContainSubGraphException(String.format(Locale.ROOT, "Attribute [%s] (%s) cannot contain value sub-graphs", this.getAttributeName(), this.getAttributeDescriptor().getPersistentAttributeType().name()));
    }
    
    private <S extends J> SubGraphImplementor<S> internalMakeSubgraph(final Class<S> subType) {
        this.verifyMutability();
        final ManagedDomainType<S> managedType = this.valueGraphTypeAsManaged();
        return this.internalMakeSubgraph((ManagedDomainType<S>)DomainModelHelper.findSubType(managedType, (Class<S>)((subType == null) ? managedType.getJavaType() : subType)));
    }
    
    protected void internalAddSubGraph(final SubGraphImplementor<? extends J> subGraph) {
        AttributeNodeImpl.log.tracef("Adding sub-graph : ( (%s) %s )", subGraph.getGraphedType().getTypeName(), this.getAttributeName());
        if (this.subGraphMap == null) {
            this.subGraphMap = new HashMap<Class<? extends J>, SubGraphImplementor<? extends J>>();
        }
        final SubGraphImplementor<? extends J> previous = this.subGraphMap.put(subGraph.getClassType(), subGraph);
        if (previous != null) {
            AttributeNodeImpl.log.debugf("Adding sub-graph [%s] over-wrote existing [%s]", subGraph, previous);
        }
    }
    
    @Override
    public <S extends J> void addSubGraph(final Class<S> subType, final SubGraph<S> subGraph) {
        this.verifyMutability();
        assert subGraph.getClassType() == subType;
        this.internalAddSubGraph((SubGraphImplementor)subGraph);
    }
    
    @Override
    public void addSubGraph(final SubGraphImplementor<? extends J> subGraph) {
        this.internalAddSubGraph(subGraph);
    }
    
    @Override
    public SubGraphImplementor<J> makeKeySubGraph() {
        return this.internalMakeKeySubgraph((Class<J>)null);
    }
    
    @Override
    public <S extends J> SubGraphImplementor<S> makeKeySubGraph(final Class<S> subtype) {
        return (SubGraphImplementor<S>)this.internalMakeKeySubgraph((Class<Object>)subtype);
    }
    
    @Override
    public <S extends J> SubGraphImplementor<S> makeKeySubGraph(final ManagedDomainType<S> subtype) {
        return (SubGraphImplementor<S>)this.internalMakeKeySubgraph((ManagedDomainType<Object>)subtype);
    }
    
    private <S extends J> SubGraphImplementor<S> internalMakeKeySubgraph(final ManagedDomainType<S> type) {
        assert type != null;
        AttributeNodeImpl.log.debugf("Making key sub-graph : ( (%s) %s )", type.getTypeName(), this.getAttributeName());
        final SubGraphImplementor<S> subGraph = DomainModelHelper.makeSubGraph(type, type.getBindableJavaType());
        this.internalAddKeySubGraph((SubGraph<? extends J>)subGraph);
        return subGraph;
    }
    
    private <S extends J> SubGraphImplementor<S> internalMakeKeySubgraph(final Class<S> type) {
        this.verifyMutability();
        final ManagedDomainType<S> managedType = this.keyGraphTypeAsManaged();
        return this.internalMakeKeySubgraph((type == null) ? managedType : DomainModelHelper.findSubType(managedType, type));
    }
    
    protected void internalAddKeySubGraph(final SubGraph<? extends J> subGraph) {
        AttributeNodeImpl.log.tracef("Adding key sub-graph : ( (%s) %s )", subGraph.getClassType().getName(), this.getAttributeName());
        if (this.keySubGraphMap == null) {
            this.keySubGraphMap = new HashMap<Class<? extends J>, SubGraphImplementor<? extends J>>();
        }
        final SubGraphImplementor<? extends J> previous = this.keySubGraphMap.put(subGraph.getClassType(), (SubGraphImplementor)subGraph);
        if (previous != null) {
            AttributeNodeImpl.log.debugf("Adding key sub-graph [%s] over-wrote existing [%]", subGraph, previous);
        }
    }
    
    private <T extends J> ManagedDomainType<T> keyGraphTypeAsManaged() {
        final SimpleDomainType<?> keyGraphType = this.getAttributeDescriptor().getKeyGraphType();
        if (keyGraphType instanceof ManagedDomainType) {
            return (ManagedDomainType)keyGraphType;
        }
        throw new CannotContainSubGraphException(String.format(Locale.ROOT, "Attribute [%s#%s] (%s) cannot contain key sub-graphs - %s", this.getAttributeDescriptor().getDeclaringType().getTypeName(), this.getAttributeName(), this.getAttributeDescriptor().getPersistentAttributeType().name(), keyGraphType));
    }
    
    @Override
    public <S extends J> void addKeySubGraph(final Class<S> subType, final SubGraph<S> subGraph) {
        assert subGraph.getClassType() == subType;
        this.internalAddKeySubGraph((SubGraph<? extends J>)subGraph);
    }
    
    @Override
    public AttributeNodeImplementor<J> makeCopy(final boolean mutable) {
        return new AttributeNodeImpl((PersistentAttribute<?, Object>)this.attribute, (Map<Class<?>, SubGraphImplementor<?>>)this.makeMapCopy(mutable, this.subGraphMap), (Map<Class<?>, SubGraphImplementor<?>>)this.makeMapCopy(mutable, this.keySubGraphMap), mutable);
    }
    
    private Map<Class<? extends J>, SubGraphImplementor<? extends J>> makeMapCopy(final boolean mutable, final Map<Class<? extends J>, SubGraphImplementor<? extends J>> nodeMap) {
        if (nodeMap == null) {
            return null;
        }
        return nodeMap.entrySet().stream().map(entry -> Map.entry((Object)entry.getKey(), entry.getValue().makeCopy(mutable))).collect(Collectors.toMap((Function<? super Object, ? extends Class<? extends J>>)Map.Entry::getKey, (Function<? super Object, ? extends SubGraphImplementor<? extends J>>)Map.Entry::getValue));
    }
    
    @Override
    public void merge(final AttributeNodeImplementor<?> attributeNode) {
        attributeNode.visitSubGraphs((incomingSubType, incomingGraph) -> {
            SubGraphImplementor<?> existing;
            if (this.subGraphMap == null) {
                this.subGraphMap = new HashMap<Class<? extends J>, SubGraphImplementor<? extends J>>();
                existing = null;
            }
            else {
                existing = this.subGraphMap.get(incomingSubType);
            }
            if (existing != null) {
                existing.merge(incomingGraph);
            }
            else {
                this.internalAddSubGraph(incomingGraph.makeCopy(true));
            }
            return;
        });
        attributeNode.visitKeySubGraphs((incomingSubType, incomingGraph) -> {
            SubGraphImplementor<?> existing2;
            if (this.keySubGraphMap == null) {
                this.keySubGraphMap = new HashMap<Class<? extends J>, SubGraphImplementor<? extends J>>();
                existing2 = null;
            }
            else {
                existing2 = this.keySubGraphMap.get(incomingSubType);
            }
            if (existing2 != null) {
                existing2.merge(incomingGraph);
            }
            else {
                this.internalAddKeySubGraph(incomingGraph.makeCopy(true));
            }
        });
    }
    
    static {
        log = Logger.getLogger(AttributeNodeImpl.class);
    }
}
