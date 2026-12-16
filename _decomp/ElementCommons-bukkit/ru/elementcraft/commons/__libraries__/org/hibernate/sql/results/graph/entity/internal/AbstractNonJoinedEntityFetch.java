// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityFetch;

public abstract class AbstractNonJoinedEntityFetch implements EntityFetch, InitializerProducer<AbstractNonJoinedEntityFetch>
{
    private final NavigablePath navigablePath;
    private final ToOneAttributeMapping fetchedModelPart;
    private final FetchParent fetchParent;
    private final DomainResult<?> keyResult;
    private final BasicFetch<?> discriminatorFetch;
    private final boolean selectByUniqueKey;
    
    public AbstractNonJoinedEntityFetch(final NavigablePath navigablePath, final ToOneAttributeMapping fetchedModelPart, final FetchParent fetchParent, final DomainResult<?> keyResult, final boolean selectDiscriminator, final boolean selectByUniqueKey, final DomainResultCreationState creationState) {
        this.navigablePath = navigablePath;
        this.fetchedModelPart = fetchedModelPart;
        this.fetchParent = fetchParent;
        this.keyResult = keyResult;
        this.discriminatorFetch = (selectDiscriminator ? creationState.visitDiscriminatorFetch(this) : null);
        this.selectByUniqueKey = selectByUniqueKey;
    }
    
    protected AbstractNonJoinedEntityFetch(final NavigablePath navigablePath, final ToOneAttributeMapping fetchedModelPart, final FetchParent fetchParent, final DomainResult<?> keyResult, final BasicFetch<?> discriminatorFetch, final boolean selectByUniqueKey) {
        this.navigablePath = navigablePath;
        this.fetchedModelPart = fetchedModelPart;
        this.fetchParent = fetchParent;
        this.keyResult = keyResult;
        this.discriminatorFetch = discriminatorFetch;
        this.selectByUniqueKey = selectByUniqueKey;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public ToOneAttributeMapping getFetchedMapping() {
        return this.fetchedModelPart;
    }
    
    @Override
    public ToOneAttributeMapping getEntityValuedModelPart() {
        return this.fetchedModelPart;
    }
    
    @Override
    public FetchParent getFetchParent() {
        return this.fetchParent;
    }
    
    @Override
    public ImmutableFetchList getFetches() {
        return ImmutableFetchList.EMPTY;
    }
    
    @Override
    public Fetch findFetch(final Fetchable fetchable) {
        return null;
    }
    
    @Override
    public boolean hasJoinFetches() {
        return false;
    }
    
    @Override
    public boolean containsCollectionFetches() {
        return false;
    }
    
    @Override
    public boolean hasTableGroup() {
        return false;
    }
    
    @Override
    public void collectValueIndexesToCache(final BitSet valueIndexes) {
        if (this.keyResult != null) {
            this.keyResult.collectValueIndexesToCache(valueIndexes);
        }
        if (this.discriminatorFetch != null) {
            this.discriminatorFetch.collectValueIndexesToCache(valueIndexes);
        }
    }
    
    @Override
    public EntityMappingType getReferencedMappingType() {
        return this.fetchedModelPart.getEntityMappingType();
    }
    
    public DomainResult<?> getKeyResult() {
        return this.keyResult;
    }
    
    public BasicFetch<?> getDiscriminatorFetch() {
        return this.discriminatorFetch;
    }
    
    public boolean isSelectByUniqueKey() {
        return this.selectByUniqueKey;
    }
    
    @Override
    public DomainResultAssembler<?> createAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        final EntityInitializer<?> entityInitializer = creationState.resolveInitializer(this, parent, this).asEntityInitializer();
        assert entityInitializer != null;
        return this.buildEntityAssembler(entityInitializer);
    }
    
    @Override
    public EntityInitializer<?> createInitializer(final AbstractNonJoinedEntityFetch resultGraphNode, final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return resultGraphNode.createInitializer(parent, creationState);
    }
    
    @Override
    public abstract EntityInitializer<?> createInitializer(final InitializerParent<?> p0, final AssemblerCreationState p1);
    
    protected EntityAssembler buildEntityAssembler(final EntityInitializer<?> entityInitializer) {
        return new EntityAssembler(this.getFetchedMapping().getJavaType(), entityInitializer);
    }
}
