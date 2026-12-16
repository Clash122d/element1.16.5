// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EntityCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.SubGraphImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AttributeNodeImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonAggregatedIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.JpaMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.EntityGraphTraversalState;

public class StandardEntityGraphTraversalStateImpl implements EntityGraphTraversalState
{
    private final GraphSemantic graphSemantic;
    private final JpaMetamodel metamodel;
    private GraphImplementor<?> currentGraphContext;
    
    public StandardEntityGraphTraversalStateImpl(final GraphSemantic graphSemantic, final RootGraphImplementor<?> rootGraphImplementor, final JpaMetamodel metamodel) {
        Objects.requireNonNull(graphSemantic, "graphSemantic cannot be null");
        Objects.requireNonNull(rootGraphImplementor, "rootGraphImplementor cannot be null");
        this.graphSemantic = graphSemantic;
        this.currentGraphContext = rootGraphImplementor;
        this.metamodel = metamodel;
    }
    
    @Override
    public void backtrack(final TraversalResult previousContext) {
        this.currentGraphContext = previousContext.getGraph();
    }
    
    @Override
    public TraversalResult traverse(final FetchParent fetchParent, final Fetchable fetchable, final boolean exploreKeySubgraph) {
        assert !(fetchable instanceof CollectionPart);
        if (fetchable instanceof NonAggregatedIdentifierMapping) {
            return new TraversalResult(this.currentGraphContext, new FetchStrategy(FetchTiming.IMMEDIATE, true));
        }
        final GraphImplementor<?> previousContextRoot = this.currentGraphContext;
        final AttributeNodeImplementor<?> attributeNode = this.appliesTo(fetchParent) ? this.currentGraphContext.findAttributeNode(fetchable.getFetchableName()) : null;
        this.currentGraphContext = null;
        FetchStrategy fetchStrategy;
        if (attributeNode != null) {
            fetchStrategy = new FetchStrategy(FetchTiming.IMMEDIATE, true);
            Map<? extends Class<?>, ? extends SubGraphImplementor<?>> subgraphMap;
            Class<?> subgraphMapKey;
            if (fetchable instanceof PluralAttributeMapping) {
                final PluralAttributeMapping pluralAttributeMapping = (PluralAttributeMapping)fetchable;
                if (exploreKeySubgraph) {
                    subgraphMap = attributeNode.getKeySubGraphMap();
                    subgraphMapKey = this.getEntityCollectionPartJavaClass(pluralAttributeMapping.getIndexDescriptor());
                }
                else {
                    subgraphMap = attributeNode.getSubGraphMap();
                    subgraphMapKey = this.getEntityCollectionPartJavaClass(pluralAttributeMapping.getElementDescriptor());
                }
            }
            else {
                assert !exploreKeySubgraph;
                subgraphMap = attributeNode.getSubGraphMap();
                subgraphMapKey = fetchable.getJavaType().getJavaTypeClass();
            }
            if (subgraphMap != null && subgraphMapKey != null) {
                this.currentGraphContext = (GraphImplementor)subgraphMap.get(subgraphMapKey);
            }
        }
        else if (this.graphSemantic == GraphSemantic.FETCH) {
            fetchStrategy = new FetchStrategy(FetchTiming.DELAYED, false);
        }
        else {
            fetchStrategy = null;
        }
        return new TraversalResult(previousContextRoot, fetchStrategy);
    }
    
    private Class<?> getEntityCollectionPartJavaClass(final CollectionPart collectionPart) {
        if (collectionPart instanceof EntityCollectionPart) {
            final EntityCollectionPart entityCollectionPart = (EntityCollectionPart)collectionPart;
            return entityCollectionPart.getEntityMappingType().getJavaType().getJavaTypeClass();
        }
        return null;
    }
    
    private boolean appliesTo(final FetchParent fetchParent) {
        return this.currentGraphContext != null && fetchParent.appliesTo(this.currentGraphContext, this.metamodel);
    }
}
