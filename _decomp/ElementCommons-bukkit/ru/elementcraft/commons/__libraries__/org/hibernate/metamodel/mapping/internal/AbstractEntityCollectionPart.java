// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.PropertyMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IndexedCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.StandardTableGroup;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.PluralTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal.EntityFetchJoinedImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal.EagerCollectionFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AssociationKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;

public abstract class AbstractEntityCollectionPart implements EntityCollectionPart, FetchOptions, TableGroupProducer
{
    private final NavigableRole navigableRole;
    private final CollectionPart.Nature nature;
    private final CollectionPersister collectionDescriptor;
    private final EntityMappingType associatedEntityTypeDescriptor;
    private final NotFoundAction notFoundAction;
    protected final Set<String> targetKeyPropertyNames;
    
    public AbstractEntityCollectionPart(final CollectionPart.Nature nature, final Collection collectionBootDescriptor, final CollectionPersister collectionDescriptor, final EntityMappingType associatedEntityTypeDescriptor, final NotFoundAction notFoundAction, final MappingModelCreationProcess creationProcess) {
        this.navigableRole = collectionDescriptor.getNavigableRole().appendContainer(nature.getName());
        this.nature = nature;
        this.collectionDescriptor = collectionDescriptor;
        this.associatedEntityTypeDescriptor = associatedEntityTypeDescriptor;
        this.notFoundAction = notFoundAction;
        this.targetKeyPropertyNames = resolveTargetKeyPropertyNames(nature, collectionDescriptor, collectionBootDescriptor, associatedEntityTypeDescriptor, creationProcess);
    }
    
    protected AbstractEntityCollectionPart(final AbstractEntityCollectionPart original) {
        this.navigableRole = original.navigableRole;
        this.nature = original.nature;
        this.collectionDescriptor = original.collectionDescriptor;
        this.associatedEntityTypeDescriptor = original.associatedEntityTypeDescriptor;
        this.notFoundAction = original.notFoundAction;
        this.targetKeyPropertyNames = original.targetKeyPropertyNames;
    }
    
    @Override
    public String toString() {
        return "EntityCollectionPart(" + this.navigableRole.getFullPath() + ")@" + System.identityHashCode(this);
    }
    
    public CollectionPersister getCollectionDescriptor() {
        return this.collectionDescriptor;
    }
    
    @Override
    public EntityMappingType getMappedType() {
        return this.getAssociatedEntityMappingType();
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.navigableRole;
    }
    
    @Override
    public CollectionPart.Nature getNature() {
        return this.nature;
    }
    
    @Override
    public PluralAttributeMapping getCollectionAttribute() {
        return this.collectionDescriptor.getAttributeMapping();
    }
    
    @Override
    public String getFetchableName() {
        return this.nature.getName();
    }
    
    @Override
    public int getFetchableKey() {
        return (this.nature != CollectionPart.Nature.INDEX && this.collectionDescriptor.hasIndex()) ? 1 : 0;
    }
    
    @Override
    public EntityMappingType getAssociatedEntityMappingType() {
        return this.associatedEntityTypeDescriptor;
    }
    
    @Override
    public NotFoundAction getNotFoundAction() {
        return this.notFoundAction;
    }
    
    @Override
    public FetchOptions getMappedFetchOptions() {
        return this;
    }
    
    @Override
    public FetchStyle getStyle() {
        return FetchStyle.JOIN;
    }
    
    @Override
    public FetchTiming getTiming() {
        return FetchTiming.IMMEDIATE;
    }
    
    @Override
    public boolean incrementFetchDepth() {
        return false;
    }
    
    @Override
    public boolean isOptional() {
        return false;
    }
    
    @Override
    public boolean isUnwrapProxy() {
        return false;
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return this.collectionDescriptor.getAttributeMapping().findContainingEntityMapping();
    }
    
    @Override
    public int getNumberOfFetchables() {
        return this.getAssociatedEntityMappingType().getNumberOfFetchables();
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        final TableGroup partTableGroup = this.resolveTableGroup(navigablePath, creationState);
        return this.associatedEntityTypeDescriptor.createDomainResult(navigablePath, partTableGroup, resultVariable, creationState);
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        if (value == null) {
            return null;
        }
        return this.getAssociatedEntityMappingType().getIdentifierMapping().getIdentifier(value);
    }
    
    @Override
    public EntityFetch generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        final AssociationKey associationKey = this.resolveFetchAssociationKey();
        final boolean added = creationState.registerVisitedAssociationKey(associationKey);
        final TableGroup partTableGroup = this.resolveTableGroup(fetchablePath, creationState);
        final EntityFetch fetch = this.buildEntityFetchJoined(fetchParent, this, partTableGroup, fetchablePath, creationState);
        if (added) {
            creationState.removeVisitedAssociationKey(associationKey);
        }
        return fetch;
    }
    
    protected EagerCollectionFetch buildEagerCollectionFetch(final NavigablePath fetchedPath, final PluralAttributeMapping fetchedAttribute, final TableGroup collectionTableGroup, final FetchParent fetchParent, final DomainResultCreationState creationState) {
        return new EagerCollectionFetch(fetchedPath, fetchedAttribute, collectionTableGroup, true, fetchParent, creationState);
    }
    
    protected EntityFetch buildEntityFetchJoined(final FetchParent fetchParent, final AbstractEntityCollectionPart abstractEntityCollectionPart, final TableGroup partTableGroup, final NavigablePath fetchablePath, final DomainResultCreationState creationState) {
        return new EntityFetchJoinedImpl(fetchParent, abstractEntityCollectionPart, partTableGroup, fetchablePath, creationState);
    }
    
    protected abstract AssociationKey resolveFetchAssociationKey();
    
    private TableGroup resolveTableGroup(final NavigablePath fetchablePath, final DomainResultCreationState creationState) {
        final FromClauseAccess fromClauseAccess = creationState.getSqlAstCreationState().getFromClauseAccess();
        return fromClauseAccess.resolveTableGroup(fetchablePath, np -> {
            final PluralTableGroup parentTableGroup = (PluralTableGroup)fromClauseAccess.getTableGroup(np.getParent());
            switch (this.nature) {
                case ELEMENT: {
                    return parentTableGroup.getElementTableGroup();
                }
                case INDEX: {
                    return this.resolveIndexTableGroup(parentTableGroup, fetchablePath, fromClauseAccess, creationState);
                }
                default: {
                    throw new IllegalStateException("Could not find table group for: " + np);
                }
            }
        });
    }
    
    private TableGroup resolveIndexTableGroup(final PluralTableGroup collectionTableGroup, final NavigablePath fetchablePath, final FromClauseAccess fromClauseAccess, final DomainResultCreationState creationState) {
        return collectionTableGroup.getIndexTableGroup();
    }
    
    @Override
    public String getSqlAliasStem() {
        return this.getCollectionDescriptor().getAttributeMapping().getSqlAliasStem();
    }
    
    @Override
    public boolean containsTableReference(final String tableExpression) {
        return this.getAssociatedEntityMappingType().containsTableReference(tableExpression);
    }
    
    public TableGroup createTableGroupInternal(final boolean canUseInnerJoins, final NavigablePath navigablePath, final boolean fetched, final String sourceAlias, final SqlAliasBase sqlAliasBase, final SqlAstCreationState creationState) {
        final SqlAstCreationContext creationContext = creationState.getCreationContext();
        final TableReference primaryTableReference2;
        final TableReference primaryTableReference = primaryTableReference2 = this.getEntityMappingType().createPrimaryTableReference(sqlAliasBase, creationState);
        final boolean realTableGroup = true;
        final EntityMappingType rootEntityDescriptor = this.getEntityMappingType().getRootEntityDescriptor();
        Objects.requireNonNull(rootEntityDescriptor);
        final TableGroup tableGroup = new StandardTableGroup(canUseInnerJoins, navigablePath, (TableGroupProducer)this, fetched, sourceAlias, primaryTableReference2, realTableGroup, sqlAliasBase, rootEntityDescriptor::containsTableReference, (tableExpression, tg) -> this.getEntityMappingType().createTableReferenceJoin(tableExpression, sqlAliasBase, primaryTableReference, creationState), creationContext.getSessionFactory());
        tableGroup.getTableReference(null, this.resolveFetchAssociationKey().getTable(), true);
        return tableGroup;
    }
    
    private static Set<String> resolveTargetKeyPropertyNames(final CollectionPart.Nature nature, final CollectionPersister collectionDescriptor, final Collection collectionBootDescriptor, final EntityMappingType elementTypeDescriptor, final MappingModelCreationProcess creationProcess) {
        final Value bootModelValue = (nature == CollectionPart.Nature.INDEX) ? ((IndexedCollection)collectionBootDescriptor).getIndex() : collectionBootDescriptor.getElement();
        final PersistentClass entityBinding = creationProcess.getCreationContext().getMetadata().getEntityBinding(elementTypeDescriptor.getEntityName());
        String referencedPropertyName;
        if (bootModelValue instanceof OneToMany) {
            final String mappedByProperty = collectionDescriptor.getMappedByProperty();
            referencedPropertyName = (StringHelper.isEmpty(mappedByProperty) ? null : mappedByProperty);
        }
        else {
            final ToOne toOne = (ToOne)bootModelValue;
            referencedPropertyName = toOne.getReferencedPropertyName();
        }
        if (referencedPropertyName == null) {
            final Set<String> targetKeyPropertyNames = new HashSet<String>(2);
            targetKeyPropertyNames.add("{id}");
            Type propertyType;
            if (entityBinding.getIdentifierMapper() == null) {
                propertyType = entityBinding.getIdentifier().getType();
            }
            else {
                propertyType = entityBinding.getIdentifierMapper().getType();
            }
            if (entityBinding.getIdentifierProperty() == null) {
                final ComponentType compositeType;
                if (propertyType instanceof ComponentType && (compositeType = (ComponentType)propertyType).isEmbedded() && compositeType.getPropertyNames().length == 1) {
                    ToOneAttributeMapping.addPrefixedPropertyPaths(targetKeyPropertyNames, compositeType.getPropertyNames()[0], compositeType.getSubtypes()[0], creationProcess.getCreationContext().getSessionFactory());
                    ToOneAttributeMapping.addPrefixedPropertyNames(targetKeyPropertyNames, "{id}", propertyType, creationProcess.getCreationContext().getSessionFactory());
                }
                else {
                    ToOneAttributeMapping.addPrefixedPropertyPaths(targetKeyPropertyNames, null, propertyType, creationProcess.getCreationContext().getSessionFactory());
                }
            }
            else {
                ToOneAttributeMapping.addPrefixedPropertyPaths(targetKeyPropertyNames, entityBinding.getIdentifierProperty().getName(), propertyType, creationProcess.getCreationContext().getSessionFactory());
            }
            return targetKeyPropertyNames;
        }
        if (bootModelValue instanceof OneToMany) {
            final Set<String> targetKeyPropertyNames = new HashSet<String>(2);
            int dotIndex = -1;
            while ((dotIndex = referencedPropertyName.indexOf(46, dotIndex + 1)) != -1) {
                targetKeyPropertyNames.add(referencedPropertyName.substring(0, dotIndex));
            }
            final Type propertyType2 = ((PropertyMapping)elementTypeDescriptor.getEntityPersister()).toType(referencedPropertyName);
            ToOneAttributeMapping.addPrefixedPropertyPaths(targetKeyPropertyNames, referencedPropertyName, propertyType2, creationProcess.getCreationContext().getSessionFactory());
            return targetKeyPropertyNames;
        }
        final Type propertyType3 = entityBinding.getRecursiveProperty(referencedPropertyName).getType();
        final ComponentType compositeType2;
        if (propertyType3 instanceof ComponentType && (compositeType2 = (ComponentType)propertyType3).isEmbedded() && compositeType2.getPropertyNames().length == 1) {
            final Set<String> targetKeyPropertyNames2 = new HashSet<String>(2);
            ToOneAttributeMapping.addPrefixedPropertyPaths(targetKeyPropertyNames2, compositeType2.getPropertyNames()[0], compositeType2.getSubtypes()[0], creationProcess.getCreationContext().getSessionFactory());
            ToOneAttributeMapping.addPrefixedPropertyNames(targetKeyPropertyNames2, "{id}", propertyType3, creationProcess.getCreationContext().getSessionFactory());
            return targetKeyPropertyNames2;
        }
        final Set<String> targetKeyPropertyNames2 = new HashSet<String>(2);
        targetKeyPropertyNames2.add("{id}");
        targetKeyPropertyNames2.add(referencedPropertyName);
        final String mapsIdAttributeName;
        if ((mapsIdAttributeName = ToOneAttributeMapping.findMapsIdPropertyName(elementTypeDescriptor, referencedPropertyName)) != null) {
            ToOneAttributeMapping.addPrefixedPropertyPaths(targetKeyPropertyNames2, mapsIdAttributeName, elementTypeDescriptor.getEntityPersister().getIdentifierType(), creationProcess.getCreationContext().getSessionFactory());
        }
        else {
            ToOneAttributeMapping.addPrefixedPropertyPaths(targetKeyPropertyNames2, null, propertyType3, creationProcess.getCreationContext().getSessionFactory());
        }
        return targetKeyPropertyNames2;
    }
}
