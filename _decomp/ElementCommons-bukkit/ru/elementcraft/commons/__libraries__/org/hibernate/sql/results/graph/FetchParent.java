// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import java.util.Iterator;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.EntityIdentifierNavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface FetchParent extends DomainResultGraphNode
{
    FetchableContainer getReferencedMappingContainer();
    
    FetchableContainer getReferencedMappingType();
    
    default NavigablePath resolveNavigablePath(final Fetchable fetchable) {
        final String fetchableName = fetchable.getFetchableName();
        if (fetchable instanceof EntityIdentifierMapping) {
            return new EntityIdentifierNavigablePath(this.getNavigablePath(), fetchableName);
        }
        final FetchableContainer referencedMappingContainer = this.getReferencedMappingContainer();
        final EntityMappingType fetchableEntityType = fetchable.findContainingEntityMapping();
        EntityMappingType fetchParentType;
        if (referencedMappingContainer instanceof EmbeddableMappingType || referencedMappingContainer instanceof EmbeddableValuedModelPart) {
            fetchParentType = referencedMappingContainer.findContainingEntityMapping();
        }
        else if (referencedMappingContainer instanceof EntityMappingType) {
            fetchParentType = (EntityMappingType)referencedMappingContainer;
        }
        else {
            fetchParentType = fetchableEntityType;
        }
        if (fetchParentType != null && !fetchParentType.isTypeOrSuperType(fetchableEntityType)) {
            return this.getNavigablePath().treatAs(fetchableEntityType.getEntityName()).append(fetchableName);
        }
        return this.getNavigablePath().append(fetchableName);
    }
    
    default ModelPart getReferencedModePart() {
        return this.getReferencedMappingContainer();
    }
    
    NavigablePath getNavigablePath();
    
    ImmutableFetchList getFetches();
    
    Fetch findFetch(final Fetchable p0);
    
    boolean hasJoinFetches();
    
    boolean containsCollectionFetches();
    
    default int getCollectionFetchesCount() {
        return this.getFetches().getCollectionFetchesCount();
    }
    
    default void collectValueIndexesToCache(final BitSet valueIndexes) {
        for (final Fetch fetch : this.getFetches()) {
            fetch.collectValueIndexesToCache(valueIndexes);
        }
    }
    
    Initializer<?> createInitializer(final InitializerParent<?> p0, final AssemblerCreationState p1);
    
    default FetchParent getRoot() {
        if (this instanceof Fetch) {
            return ((Fetch)this).getFetchParent().getRoot();
        }
        return this;
    }
    
    default Fetch generateFetchableFetch(final Fetchable fetchable, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        return fetchable.generateFetch(this, fetchablePath, fetchTiming, selected, resultVariable, creationState);
    }
}
