// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityRowIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AbstractFetchParent;

public abstract class AbstractEntityResultGraphNode extends AbstractFetchParent implements EntityResultGraphNode
{
    private Fetch identifierFetch;
    private BasicFetch<?> discriminatorFetch;
    private DomainResult<Object> rowIdResult;
    private final EntityValuedModelPart fetchContainer;
    
    public AbstractEntityResultGraphNode(final EntityValuedModelPart referencedModelPart, final NavigablePath navigablePath) {
        super(navigablePath);
        this.fetchContainer = referencedModelPart;
    }
    
    @Override
    public void afterInitialize(final FetchParent fetchParent, final DomainResultCreationState creationState) {
        final NavigablePath navigablePath = this.getNavigablePath();
        final TableGroup entityTableGroup = creationState.getSqlAstCreationState().getFromClauseAccess().getTableGroup(navigablePath);
        final EntityResultGraphNode entityResultGraphNode = (EntityResultGraphNode)fetchParent;
        final Fetch idFetch = creationState.visitIdentifierFetch(entityResultGraphNode);
        if (navigablePath.getParent() == null && !creationState.forceIdentifierSelection() && (idFetch.asFetchParent() == null || !idFetch.asFetchParent().containsCollectionFetches())) {
            this.identifierFetch = null;
        }
        else {
            this.identifierFetch = idFetch;
        }
        this.discriminatorFetch = creationState.visitDiscriminatorFetch(entityResultGraphNode);
        final EntityRowIdMapping rowIdMapping = this.getEntityValuedModelPart().getEntityMappingType().getRowIdMapping();
        if (rowIdMapping == null) {
            this.rowIdResult = null;
        }
        else {
            this.rowIdResult = rowIdMapping.createDomainResult(navigablePath.append(rowIdMapping.getRowIdName()), entityTableGroup, "rowid_", creationState);
        }
        super.afterInitialize(fetchParent, creationState);
    }
    
    @Override
    public EntityMappingType getReferencedMappingContainer() {
        return this.getEntityValuedModelPart().getEntityMappingType();
    }
    
    @Override
    public EntityValuedModelPart getEntityValuedModelPart() {
        return this.fetchContainer;
    }
    
    @Override
    public FetchableContainer getFetchContainer() {
        return this.fetchContainer;
    }
    
    @Override
    public JavaType<?> getResultJavaType() {
        return this.getEntityValuedModelPart().getEntityMappingType().getMappedJavaType();
    }
    
    public Fetch getIdentifierFetch() {
        return this.identifierFetch;
    }
    
    public BasicFetch<?> getDiscriminatorFetch() {
        return this.discriminatorFetch;
    }
    
    public DomainResult<Object> getRowIdResult() {
        return this.rowIdResult;
    }
    
    @Override
    public void collectValueIndexesToCache(final BitSet valueIndexes) {
        final EntityPersister entityPersister = this.fetchContainer.getEntityMappingType().getEntityPersister();
        if (this.identifierFetch != null) {
            this.identifierFetch.collectValueIndexesToCache(valueIndexes);
        }
        if (!entityPersister.useShallowQueryCacheLayout()) {
            if (this.discriminatorFetch != null) {
                this.discriminatorFetch.collectValueIndexesToCache(valueIndexes);
            }
            if (this.rowIdResult != null) {
                this.rowIdResult.collectValueIndexesToCache(valueIndexes);
            }
            super.collectValueIndexesToCache(valueIndexes);
        }
        else if (entityPersister.storeDiscriminatorInShallowQueryCacheLayout() && this.discriminatorFetch != null) {
            this.discriminatorFetch.collectValueIndexesToCache(valueIndexes);
        }
    }
}
