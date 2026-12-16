// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EntityCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityValuedFetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityFetch;

public class EntityFetchJoinedImpl implements EntityFetch, FetchParent, InitializerProducer<EntityFetchJoinedImpl>
{
    private final FetchParent fetchParent;
    private final EntityValuedFetchable fetchContainer;
    private final EntityResultImpl entityResult;
    private final DomainResult<?> keyResult;
    private final NotFoundAction notFoundAction;
    private final boolean isAffectedByFilter;
    private final String sourceAlias;
    
    public EntityFetchJoinedImpl(final FetchParent fetchParent, final ToOneAttributeMapping toOneMapping, final TableGroup tableGroup, final DomainResult<?> keyResult, final boolean isAffectedByFilter, final NavigablePath navigablePath, final DomainResultCreationState creationState) {
        this.fetchContainer = toOneMapping;
        this.fetchParent = fetchParent;
        this.keyResult = keyResult;
        this.notFoundAction = toOneMapping.getNotFoundAction();
        this.sourceAlias = tableGroup.getSourceAlias();
        this.isAffectedByFilter = isAffectedByFilter;
        (this.entityResult = new EntityResultImpl(navigablePath, toOneMapping, tableGroup, null)).afterInitialize(this, creationState);
    }
    
    public EntityFetchJoinedImpl(final FetchParent fetchParent, final EntityCollectionPart collectionPart, final TableGroup tableGroup, final NavigablePath navigablePath, final DomainResultCreationState creationState) {
        this.fetchContainer = collectionPart;
        this.fetchParent = fetchParent;
        this.notFoundAction = collectionPart.getNotFoundAction();
        this.keyResult = null;
        this.sourceAlias = tableGroup.getSourceAlias();
        this.isAffectedByFilter = false;
        (this.entityResult = new EntityResultImpl(navigablePath, collectionPart, tableGroup, null)).afterInitialize(this, creationState);
    }
    
    protected EntityFetchJoinedImpl(final EntityFetchJoinedImpl original) {
        this.fetchContainer = original.fetchContainer;
        this.fetchParent = original.fetchParent;
        this.entityResult = original.entityResult;
        this.keyResult = original.keyResult;
        this.notFoundAction = original.notFoundAction;
        this.isAffectedByFilter = original.isAffectedByFilter;
        this.sourceAlias = original.sourceAlias;
    }
    
    @Override
    public EntityValuedFetchable getEntityValuedModelPart() {
        return this.fetchContainer;
    }
    
    @Override
    public EntityValuedFetchable getReferencedModePart() {
        return this.getEntityValuedModelPart();
    }
    
    @Override
    public EntityValuedFetchable getReferencedMappingType() {
        return this.getEntityValuedModelPart();
    }
    
    @Override
    public EntityValuedFetchable getFetchedMapping() {
        return this.getEntityValuedModelPart();
    }
    
    @Override
    public FetchParent getFetchParent() {
        return this.fetchParent;
    }
    
    @Override
    public DomainResultAssembler<?> createAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return this.buildEntityAssembler(creationState.resolveInitializer(this, parent, this).asEntityInitializer());
    }
    
    protected EntityAssembler buildEntityAssembler(final EntityInitializer<?> entityInitializer) {
        return new EntityAssembler(this.getFetchedMapping().getJavaType(), entityInitializer);
    }
    
    @Override
    public Initializer<?> createInitializer(final EntityFetchJoinedImpl resultGraphNode, final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return resultGraphNode.createInitializer(parent, creationState);
    }
    
    @Override
    public EntityInitializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new EntityInitializerImpl(this, this.sourceAlias, this.entityResult.getIdentifierFetch(), this.entityResult.getDiscriminatorFetch(), this.keyResult, this.entityResult.getRowIdResult(), this.notFoundAction, this.isAffectedByFilter, parent, false, creationState);
    }
    
    @Override
    public FetchTiming getTiming() {
        return FetchTiming.IMMEDIATE;
    }
    
    @Override
    public boolean hasTableGroup() {
        return true;
    }
    
    public EntityResultImpl getEntityResult() {
        return this.entityResult;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.entityResult.getNavigablePath();
    }
    
    @Override
    public ImmutableFetchList getFetches() {
        return this.entityResult.getFetches();
    }
    
    @Override
    public Fetch findFetch(final Fetchable fetchable) {
        return this.entityResult.findFetch(fetchable);
    }
    
    @Override
    public boolean hasJoinFetches() {
        return this.entityResult.hasJoinFetches();
    }
    
    @Override
    public boolean containsCollectionFetches() {
        return this.entityResult.containsCollectionFetches();
    }
    
    @Override
    public void collectValueIndexesToCache(final BitSet valueIndexes) {
        this.entityResult.collectValueIndexesToCache(valueIndexes);
    }
    
    protected DomainResult<?> getKeyResult() {
        return this.keyResult;
    }
    
    protected NotFoundAction getNotFoundAction() {
        return this.notFoundAction;
    }
    
    protected boolean isAffectedByFilter() {
        return this.isAffectedByFilter;
    }
    
    protected String getSourceAlias() {
        return this.sourceAlias;
    }
}
