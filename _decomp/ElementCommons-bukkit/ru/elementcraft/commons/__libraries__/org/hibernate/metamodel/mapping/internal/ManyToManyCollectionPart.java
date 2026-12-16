// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.CollectionMutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicEntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CompositeIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IndexedCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.BasicCollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ManyToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.VirtualModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AssociationKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.LazyTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityAssociationMapping;

public class ManyToManyCollectionPart extends AbstractEntityCollectionPart implements EntityAssociationMapping, LazyTableGroup.ParentTableGroupUseChecker
{
    private ForeignKeyDescriptor foreignKey;
    private ValuedModelPart fkTargetModelPart;
    
    public ManyToManyCollectionPart(final CollectionPart.Nature nature, final Collection collectionBootDescriptor, final CollectionPersister collectionDescriptor, final EntityMappingType associatedEntityDescriptor, final MappingModelCreationProcess creationProcess) {
        this(nature, collectionBootDescriptor, collectionDescriptor, associatedEntityDescriptor, NotFoundAction.EXCEPTION, creationProcess);
    }
    
    public ManyToManyCollectionPart(final CollectionPart.Nature nature, final Collection collectionBootDescriptor, final CollectionPersister collectionDescriptor, final EntityMappingType associatedEntityDescriptor, final NotFoundAction notFoundAction, final MappingModelCreationProcess creationProcess) {
        super(nature, collectionBootDescriptor, collectionDescriptor, associatedEntityDescriptor, notFoundAction, creationProcess);
    }
    
    @Override
    public EntityCollectionPart.Cardinality getCardinality() {
        return EntityCollectionPart.Cardinality.MANY_TO_MANY;
    }
    
    @Override
    public ModelPart getInclusionCheckPart() {
        return this.getForeignKeyDescriptor().getKeyPart();
    }
    
    @Override
    protected AssociationKey resolveFetchAssociationKey() {
        assert this.getForeignKeyDescriptor() != null;
        return this.getForeignKeyDescriptor().getAssociationKey();
    }
    
    @Override
    public ModelPart findSubPart(final String name, final EntityMappingType targetType) {
        if (!this.getTargetKeyPropertyNames().contains(name)) {
            return super.findSubPart(name, targetType);
        }
        final ModelPart keyPart = this.foreignKey.getKeyPart();
        if (keyPart instanceof EmbeddableValuedModelPart && keyPart instanceof VirtualModelPart) {
            return ((ModelPartContainer)keyPart).findSubPart(name, targetType);
        }
        return keyPart;
    }
    
    @Override
    public Set<String> getTargetKeyPropertyNames() {
        return this.targetKeyPropertyNames;
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        return this.fkTargetModelPart.breakDownJdbcValues(domainValue, offset, x, y, valueConsumer, session);
    }
    
    @Override
    public SelectableMapping getSelectable(final int columnIndex) {
        return this.foreignKey.getKeyPart().getSelectable(columnIndex);
    }
    
    @Override
    public String getContainingTableExpression() {
        return this.fkTargetModelPart.getContainingTableExpression();
    }
    
    @Override
    public int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        this.foreignKey.getKeyPart().forEachSelectable(offset, consumer);
        return this.getJdbcTypeCount();
    }
    
    @Override
    public void forEachInsertable(final SelectableConsumer consumer) {
        this.forEachSelectable((selectionIndex, selectableMapping) -> {
            if (!(!this.foreignKey.getKeyPart().getSelectable(selectionIndex).isInsertable())) {
                consumer.accept(selectionIndex, selectableMapping);
            }
        });
    }
    
    @Override
    public void forEachUpdatable(final SelectableConsumer consumer) {
        this.forEachSelectable((selectionIndex, selectableMapping) -> {
            if (!(!this.foreignKey.getKeyPart().getSelectable(selectionIndex).isUpdateable())) {
                consumer.accept(selectionIndex, selectableMapping);
            }
        });
    }
    
    @Override
    public <X, Y> int decompose(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        return this.foreignKey.getKeyPart().decompose(this.foreignKey.getAssociationKeyFromSide(domainValue, this.foreignKey.getTargetSide(), session), offset, x, y, valueConsumer, session);
    }
    
    @Override
    public ForeignKeyDescriptor getForeignKeyDescriptor() {
        return this.foreignKey;
    }
    
    @Override
    public ForeignKeyDescriptor.Nature getSideNature() {
        return ForeignKeyDescriptor.Nature.KEY;
    }
    
    @Override
    public SqlAstJoinType getDefaultSqlAstJoinType(final TableGroup parentTableGroup) {
        return SqlAstJoinType.INNER;
    }
    
    @Override
    public boolean isSimpleJoinPredicate(final Predicate predicate) {
        return this.getForeignKeyDescriptor().isSimpleJoinPredicate(predicate);
    }
    
    @Override
    public boolean isReferenceToPrimaryKey() {
        return this.getForeignKeyDescriptor().getTargetPart().isEntityIdentifierMapping();
    }
    
    @Override
    public boolean isFkOptimizationAllowed() {
        return true;
    }
    
    @Override
    public ModelPart getKeyTargetMatchPart() {
        if (this.fkTargetModelPart instanceof ToOneAttributeMapping) {
            return this.foreignKey.getKeyPart();
        }
        return this.fkTargetModelPart;
    }
    
    @Override
    public TableGroupJoin createTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType requestedJoinType, final boolean fetched, final boolean addsPredicate, final SqlAstCreationState creationState) {
        final SqlAstJoinType joinType = Objects.requireNonNullElse(requestedJoinType, SqlAstJoinType.INNER);
        final LazyTableGroup lazyTableGroup = this.createRootTableGroupJoin(navigablePath, lhs, explicitSourceAlias, explicitSqlAliasBase, requestedJoinType, fetched, null, creationState);
        final TableGroupJoin join = new TableGroupJoin(navigablePath, joinType, lazyTableGroup, null);
        lazyTableGroup.setTableGroupInitializerCallback(partTableGroup -> join.applyPredicate(this.foreignKey.generateJoinPredicate(partTableGroup.getPrimaryTableReference(), lhs.resolveTableReference(this.foreignKey.getKeyTable()), creationState)));
        return join;
    }
    
    @Override
    public LazyTableGroup createRootTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType requestedJoinType, final boolean fetched, final Consumer<Predicate> predicateConsumer, final SqlAstCreationState creationState) {
        final SqlAstJoinType joinType = Objects.requireNonNullElse(requestedJoinType, SqlAstJoinType.INNER);
        final boolean canUseInnerJoin = joinType == SqlAstJoinType.INNER || lhs.canUseInnerJoins();
        final SqlAliasBase sqlAliasBase = SqlAliasBase.from(explicitSqlAliasBase, explicitSourceAlias, this, creationState.getSqlAliasBaseGenerator());
        final LazyTableGroup lazyTableGroup = new LazyTableGroup(canUseInnerJoin, navigablePath, fetched, () -> this.createTableGroupInternal(canUseInnerJoin, navigablePath, fetched, null, sqlAliasBase, creationState), this, this, explicitSourceAlias, sqlAliasBase, creationState.getCreationContext().getSessionFactory(), lhs);
        if (predicateConsumer != null) {
            final TableReference keySideTableReference = lhs.resolveTableReference(navigablePath, this.foreignKey.getKeyTable());
            lazyTableGroup.setTableGroupInitializerCallback(tableGroup -> predicateConsumer.accept(this.foreignKey.generateJoinPredicate(tableGroup.getPrimaryTableReference(), keySideTableReference, creationState)));
        }
        return lazyTableGroup;
    }
    
    @Override
    public boolean canUseParentTableGroup(final TableGroupProducer producer, final NavigablePath navigablePath, final ValuedModelPart valuedModelPart) {
        return this.foreignKey.isKeyPart(valuedModelPart);
    }
    
    @Override
    public boolean hasPartitionedSelectionMapping() {
        return this.foreignKey.hasPartitionedSelectionMapping();
    }
    
    @Override
    public boolean finishInitialization(final CollectionPersister collectionDescriptor, final Collection bootCollectionDescriptor, final String fkTargetModelPartName, final MappingModelCreationProcess creationProcess) {
        if (fkTargetModelPartName != null) {
            this.fkTargetModelPart = resolveNamedTargetPart(fkTargetModelPartName, this.getAssociatedEntityMappingType(), collectionDescriptor);
        }
        else if (this.getNature() == CollectionPart.Nature.INDEX) {
            assert bootCollectionDescriptor.isIndexed();
            final PluralAttributeMapping pluralAttribute = collectionDescriptor.getAttributeMapping();
            final String mapKeyPropertyName = ((Map)bootCollectionDescriptor).getMapKeyPropertyName();
            if (StringHelper.isNotEmpty(mapKeyPropertyName)) {
                final EntityCollectionPart elementDescriptor = (EntityCollectionPart)pluralAttribute.getElementDescriptor();
                final EntityMappingType entityMappingType = elementDescriptor.getEntityMappingType();
                this.fkTargetModelPart = resolveNamedTargetPart(mapKeyPropertyName, entityMappingType, collectionDescriptor);
            }
            else {
                this.fkTargetModelPart = this.getAssociatedEntityMappingType().getIdentifierMappingForJoin();
            }
        }
        else {
            if (StringHelper.isNotEmpty(bootCollectionDescriptor.getMappedByProperty())) {
                final ModelPart mappedByPart = resolveNamedTargetPart(bootCollectionDescriptor.getMappedByProperty(), this.getAssociatedEntityMappingType(), collectionDescriptor);
                if (mappedByPart instanceof ToOneAttributeMapping) {
                    final ManyToOne elementDescriptor2 = (ManyToOne)bootCollectionDescriptor.getElement();
                    assert elementDescriptor2.isReferenceToPrimaryKey();
                    final String collectionTableName = ((BasicCollectionPersister)collectionDescriptor).getTableName();
                    if (this.getAssociatedEntityMappingType().getIdentifierMapping() == null) {
                        return false;
                    }
                    creationProcess.registerForeignKey(this, this.foreignKey = this.createJoinTablePartForeignKey(collectionTableName, elementDescriptor2, creationProcess));
                }
                else {
                    final PluralAttributeMapping manyToManyInverse = (PluralAttributeMapping)mappedByPart;
                    if (manyToManyInverse.getKeyDescriptor() == null) {
                        return false;
                    }
                    this.foreignKey = manyToManyInverse.getKeyDescriptor();
                }
                this.fkTargetModelPart = this.foreignKey.getTargetPart();
                return true;
            }
            this.fkTargetModelPart = this.getAssociatedEntityMappingType().getIdentifierMappingForJoin();
        }
        if (this.getNature() == CollectionPart.Nature.ELEMENT) {
            final Value element = bootCollectionDescriptor.getElement();
            this.foreignKey = this.createForeignKeyDescriptor(element, (EntityType)collectionDescriptor.getElementType(), this.fkTargetModelPart, creationProcess, collectionDescriptor.getFactory().getJdbcServices().getDialect());
        }
        else {
            assert bootCollectionDescriptor.isIndexed();
            final Value index = ((IndexedCollection)bootCollectionDescriptor).getIndex();
            this.foreignKey = this.createForeignKeyDescriptor(index, (EntityType)collectionDescriptor.getIndexType(), this.fkTargetModelPart, creationProcess, collectionDescriptor.getFactory().getJdbcServices().getDialect());
        }
        return true;
    }
    
    private ForeignKeyDescriptor createJoinTablePartForeignKey(final String collectionTableName, final ManyToOne elementBootDescriptor, final MappingModelCreationProcess creationProcess) {
        final EntityMappingType associatedEntityMapping = this.getAssociatedEntityMappingType();
        final EntityIdentifierMapping associatedIdMapping = associatedEntityMapping.getIdentifierMapping();
        assert associatedIdMapping != null;
        if (associatedIdMapping.getNature() != EntityIdentifierMapping.Nature.SIMPLE) {
            final CompositeIdentifierMapping targetModelPart = (CompositeIdentifierMapping)associatedIdMapping;
            final SelectableMappings keySelectableMappings = SelectableMappingsImpl.from(collectionTableName, elementBootDescriptor, MappingModelCreationHelper.getPropertyOrder(elementBootDescriptor, creationProcess), creationProcess.getCreationContext().getMetadata(), creationProcess.getCreationContext().getTypeConfiguration(), elementBootDescriptor.getColumnInsertability(), elementBootDescriptor.getColumnUpdateability(), creationProcess.getCreationContext().getDialect(), creationProcess.getSqmFunctionRegistry(), creationProcess.getCreationContext());
            return new EmbeddedForeignKeyDescriptor(collectionTableName, keySelectableMappings, MappingModelCreationHelper.createInverseModelPart(targetModelPart, associatedEntityMapping, this, keySelectableMappings, creationProcess), targetModelPart.getContainingTableExpression(), targetModelPart.getPartMappingType(), targetModelPart, !elementBootDescriptor.isNullable(), creationProcess);
        }
        final BasicEntityIdentifierMapping targetModelPart2 = (BasicEntityIdentifierMapping)associatedIdMapping;
        assert elementBootDescriptor.getColumns().size() == 1;
        final Column keyColumn = elementBootDescriptor.getColumns().get(0);
        final SelectableMapping keySelectableMapping = SelectableMappingImpl.from(collectionTableName, keyColumn, targetModelPart2.getJdbcMapping(), creationProcess.getCreationContext().getTypeConfiguration(), true, false, false, creationProcess.getCreationContext().getDialect(), creationProcess.getSqmFunctionRegistry(), creationProcess.getCreationContext());
        final BasicAttributeMapping keyModelPart = BasicAttributeMapping.withSelectableMapping(associatedEntityMapping, targetModelPart2, targetModelPart2.getPropertyAccess(), true, false, keySelectableMapping);
        return new SimpleForeignKeyDescriptor(keyModelPart, targetModelPart2, true, !elementBootDescriptor.isNullable(), false);
    }
    
    private static ValuedModelPart resolveNamedTargetPart(final String targetPartName, final EntityMappingType entityMappingType, final CollectionPersister collectionDescriptor) {
        final ModelPart namedPart = entityMappingType.findByPath(targetPartName);
        if (namedPart == null) {
            throw new IllegalStateException(String.format(Locale.ROOT, "Could not resolve path `%s` relative to `%s` for many-to-many foreign-key target mapping - `%s`", targetPartName, entityMappingType.getEntityName(), collectionDescriptor.getRole()));
        }
        return (ValuedModelPart)namedPart;
    }
    
    private ForeignKeyDescriptor createForeignKeyDescriptor(final Value fkBootDescriptorSource, final EntityType entityType, final ModelPart fkTargetModelPart, final MappingModelCreationProcess creationProcess, final Dialect dialect) {
        assert fkTargetModelPart != null;
        if (fkTargetModelPart instanceof ToOneAttributeMapping) {
            final ToOneAttributeMapping toOneAttributeMapping = (ToOneAttributeMapping)fkTargetModelPart;
            if (toOneAttributeMapping.getForeignKeyDescriptor() == null) {
                throw new IllegalStateException("Not yet ready: " + toOneAttributeMapping);
            }
            return this.determineForeignKey(toOneAttributeMapping.getForeignKeyDescriptor(), fkBootDescriptorSource, creationProcess);
        }
        else if (fkTargetModelPart instanceof ManyToManyCollectionPart) {
            final ManyToManyCollectionPart targetModelPart = (ManyToManyCollectionPart)fkTargetModelPart;
            if (targetModelPart.getForeignKeyDescriptor() == null) {
                throw new IllegalStateException("Not yet ready: " + targetModelPart);
            }
            return this.determineForeignKey(targetModelPart.getForeignKeyDescriptor(), fkBootDescriptorSource, creationProcess);
        }
        else {
            final String collectionTableName = ((CollectionMutationTarget)this.getCollectionDescriptor()).getCollectionTableMapping().getTableName();
            final BasicValuedModelPart basicFkTarget = fkTargetModelPart.asBasicValuedModelPart();
            if (basicFkTarget != null) {
                return this.createSimpleForeignKeyDescriptor(fkBootDescriptorSource, entityType, creationProcess, dialect, collectionTableName, basicFkTarget);
            }
            if (fkTargetModelPart instanceof EmbeddableValuedModelPart) {
                return MappingModelCreationHelper.buildEmbeddableForeignKeyDescriptor((EmbeddableValuedModelPart)fkTargetModelPart, fkBootDescriptorSource, this.findContainingEntityMapping(), this.getCollectionDescriptor().getAttributeMapping(), false, fkBootDescriptorSource.getColumnInsertability(), fkBootDescriptorSource.getColumnUpdateability(), dialect, creationProcess);
            }
            throw new UnsupportedOperationException("Could not create many-to-many foreign-key : " + this.getNavigableRole().getFullPath());
        }
    }
    
    private ForeignKeyDescriptor determineForeignKey(final ForeignKeyDescriptor foreignKeyDescriptor, final Value fkBootDescriptorSource, final MappingModelCreationProcess creationProcess) {
        final int selectableCount = foreignKeyDescriptor.getJdbcTypeCount();
        final ValuedModelPart keyPart = foreignKeyDescriptor.getKeyPart();
        for (int i = 0; i < selectableCount; ++i) {
            if (keyPart.getSelectable(i).isInsertable() != fkBootDescriptorSource.isColumnInsertable(i) || keyPart.getSelectable(i).isUpdateable() != fkBootDescriptorSource.isColumnUpdateable(i)) {
                final AttributeMapping attributeMapping = keyPart.asAttributeMapping();
                ManagedMappingType declaringType;
                if (attributeMapping == null) {
                    declaringType = null;
                }
                else {
                    declaringType = attributeMapping.getDeclaringType();
                }
                final SelectableMappings selectableMappings = SelectableMappingsImpl.from(keyPart.getContainingTableExpression(), fkBootDescriptorSource, MappingModelCreationHelper.getPropertyOrder(fkBootDescriptorSource, creationProcess), creationProcess.getCreationContext().getMetadata(), creationProcess.getCreationContext().getTypeConfiguration(), fkBootDescriptorSource.getColumnInsertability(), fkBootDescriptorSource.getColumnUpdateability(), creationProcess.getCreationContext().getDialect(), creationProcess.getSqmFunctionRegistry(), creationProcess.getCreationContext());
                final ManagedMappingType managedMappingType = declaringType;
                final SelectableMappings obj = selectableMappings;
                Objects.requireNonNull(obj);
                return foreignKeyDescriptor.withKeySelectionMapping(managedMappingType, this, obj::getSelectable, creationProcess);
            }
        }
        return foreignKeyDescriptor;
    }
    
    private SimpleForeignKeyDescriptor createSimpleForeignKeyDescriptor(final Value fkBootDescriptorSource, final EntityType entityType, final MappingModelCreationProcess creationProcess, final Dialect dialect, final String fkKeyTableName, final BasicValuedModelPart basicFkTargetPart) {
        boolean columnInsertable;
        boolean columnUpdateable;
        if (this.getNature() == CollectionPart.Nature.ELEMENT && !fkBootDescriptorSource.getSelectables().get(0).isFormula()) {
            columnInsertable = true;
            columnUpdateable = true;
        }
        else {
            columnInsertable = fkBootDescriptorSource.isColumnInsertable(0);
            columnUpdateable = fkBootDescriptorSource.isColumnUpdateable(0);
        }
        final SimpleValue fkValue = (SimpleValue)fkBootDescriptorSource;
        final SelectableMapping keySelectableMapping = SelectableMappingImpl.from(fkKeyTableName, fkBootDescriptorSource.getSelectables().get(0), basicFkTargetPart.getJdbcMapping(), creationProcess.getCreationContext().getTypeConfiguration(), columnInsertable, columnUpdateable, fkValue.isPartitionKey(), dialect, creationProcess.getSqmFunctionRegistry(), creationProcess.getCreationContext());
        return new SimpleForeignKeyDescriptor(this.getAssociatedEntityMappingType(), keySelectableMapping, basicFkTargetPart, entityType.isReferenceToPrimaryKey(), fkValue.isConstrained());
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        return this.getEntityMappingType().getJdbcMapping(index);
    }
}
