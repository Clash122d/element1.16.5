// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.OneToManyCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableUpdateBuilderStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EntityCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.CollectionRowDeleteByUpdateSetNullBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal.MutationQueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.RemoveCoordinatorStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.RemoveCoordinatorTablePerSubclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.RemoveCoordinatorNoOp;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.DeleteRowsCoordinatorStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.DeleteRowsCoordinatorTablePerSubclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.DeleteRowsCoordinatorNoOp;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.UpdateRowsCoordinatorOneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.UpdateRowsCoordinatorTablePerSubclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.UpdateRowsCoordinatorNoOp;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.InsertRowsCoordinatorStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.InsertRowsCoordinatorTablePerSubclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.UnionSubclassEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.InsertRowsCoordinatorNoOp;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ModelMutationLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.OperationProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.CollectionMutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectations;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnWriteFragment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameterList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.RestrictedTableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterAliasGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Joinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.MutationExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.OperationResultChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.TableInclusionChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.MutationOperationGroupFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.internal.BasicBatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.CacheException;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi.PersisterCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CollectionDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.MutationExecutorService;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.RemoveCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.DeleteRowsCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.UpdateRowsCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.InsertRowsCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.RowMutationOperations;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class OneToManyPersister extends AbstractCollectionPersister
{
    private final RowMutationOperations rowMutationOperations;
    private final InsertRowsCoordinator insertRowsCoordinator;
    private final UpdateRowsCoordinator updateRowsCoordinator;
    private final DeleteRowsCoordinator deleteRowsCoordinator;
    private final RemoveCoordinator removeCoordinator;
    private final boolean keyIsNullable;
    private final MutationExecutorService mutationExecutorService;
    
    @Deprecated(since = "6.0")
    public OneToManyPersister(final Collection collectionBinding, final CollectionDataAccess cacheAccessStrategy, final PersisterCreationContext creationContext) throws MappingException, CacheException {
        this(collectionBinding, cacheAccessStrategy, (RuntimeModelCreationContext)creationContext);
    }
    
    public OneToManyPersister(final Collection collectionBinding, final CollectionDataAccess cacheAccessStrategy, final RuntimeModelCreationContext creationContext) throws MappingException, CacheException {
        super(collectionBinding, cacheAccessStrategy, creationContext);
        this.keyIsNullable = collectionBinding.getKey().isNullable();
        this.rowMutationOperations = this.buildRowMutationOperations();
        this.insertRowsCoordinator = this.buildInsertCoordinator();
        this.updateRowsCoordinator = this.buildUpdateCoordinator();
        this.deleteRowsCoordinator = this.buildDeleteCoordinator();
        this.removeCoordinator = this.buildDeleteAllCoordinator();
        this.mutationExecutorService = creationContext.getServiceRegistry().getService(MutationExecutorService.class);
    }
    
    @Override
    protected RowMutationOperations getRowMutationOperations() {
        return this.rowMutationOperations;
    }
    
    protected InsertRowsCoordinator getInsertRowsCoordinator() {
        return this.insertRowsCoordinator;
    }
    
    protected UpdateRowsCoordinator getUpdateRowsCoordinator() {
        return this.updateRowsCoordinator;
    }
    
    protected DeleteRowsCoordinator getDeleteRowsCoordinator() {
        return this.deleteRowsCoordinator;
    }
    
    @Override
    protected RemoveCoordinator getRemoveCoordinator() {
        return this.removeCoordinator;
    }
    
    @Override
    protected boolean isRowDeleteEnabled() {
        return super.isRowDeleteEnabled() && this.keyIsNullable;
    }
    
    @Override
    public void recreate(final PersistentCollection<?> collection, final Object id, final SharedSessionContractImplementor session) throws HibernateException {
        final InsertRowsCoordinator insertRowsCoordinator = this.getInsertRowsCoordinator();
        Objects.requireNonNull(collection);
        insertRowsCoordinator.insertRows(collection, id, collection::includeInRecreate, session);
        this.writeIndex(collection, collection.entries(this), id, true, session);
    }
    
    @Override
    public void insertRows(final PersistentCollection<?> collection, final Object id, final SharedSessionContractImplementor session) throws HibernateException {
        final InsertRowsCoordinator insertRowsCoordinator = this.getInsertRowsCoordinator();
        Objects.requireNonNull(collection);
        insertRowsCoordinator.insertRows(collection, id, collection::includeInInsert, session);
        this.writeIndex(collection, collection.entries(this), id, true, session);
    }
    
    @Override
    public void updateRows(final PersistentCollection<?> collection, final Object id, final SharedSessionContractImplementor session) {
        this.getUpdateRowsCoordinator().updateRows(id, collection, session);
    }
    
    @Override
    public void deleteRows(final PersistentCollection<?> collection, final Object key, final SharedSessionContractImplementor session) {
        this.getDeleteRowsCoordinator().deleteRows(collection, key, session);
    }
    
    @Override
    protected void doProcessQueuedOps(final PersistentCollection<?> collection, final Object id, final SharedSessionContractImplementor session) throws HibernateException {
        this.writeIndex(collection, collection.queuedAdditionIterator(), id, false, session);
    }
    
    private void writeIndex(final PersistentCollection<?> collection, final Iterator<?> entries, final Object key, final boolean resetIndex, final SharedSessionContractImplementor session) {
        if (!entries.hasNext()) {
            return;
        }
        final boolean doWrite = this.isInverse && this.hasIndex() && !this.indexContainsFormula && ArrayHelper.countTrue(this.indexColumnIsSettable) > 0;
        if (!doWrite) {
            return;
        }
        final JdbcMutationOperation updateRowOperation = this.rowMutationOperations.getUpdateRowOperation();
        final RowMutationOperations.Values updateRowValues = this.rowMutationOperations.getUpdateRowValues();
        final RowMutationOperations.Restrictions updateRowRestrictions = this.rowMutationOperations.getUpdateRowRestrictions();
        assert NullnessHelper.areAllNonNull(updateRowOperation, updateRowValues, updateRowRestrictions);
        final MutationExecutor mutationExecutor = this.mutationExecutorService.createExecutor(() -> new BasicBatchKey(this.getNavigableRole() + "#INDEX"), MutationOperationGroupFactory.singleOperation(MutationType.UPDATE, this, updateRowOperation), session);
        final JdbcValueBindings jdbcValueBindings = mutationExecutor.getJdbcValueBindings();
        try {
            int nextIndex = (resetIndex ? 0 : this.getSize(key, session)) + Math.max(this.getAttributeMapping().getIndexMetadata().getListIndexBase(), 0);
            while (entries.hasNext()) {
                final Object entry = entries.next();
                if (entry != null && collection.entryExists(entry, nextIndex)) {
                    updateRowValues.applyValues(collection, key, entry, nextIndex, session, jdbcValueBindings);
                    updateRowRestrictions.applyRestrictions(collection, key, entry, nextIndex, session, jdbcValueBindings);
                    mutationExecutor.execute(collection, null, null, null, session);
                    ++nextIndex;
                }
            }
        }
        finally {
            mutationExecutor.release();
        }
    }
    
    @Override
    public boolean consumesEntityAlias() {
        return true;
    }
    
    @Override
    public boolean consumesCollectionAlias() {
        return true;
    }
    
    @Override
    public boolean isOneToMany() {
        return true;
    }
    
    @Override
    public boolean isManyToMany() {
        return false;
    }
    
    @Override
    public String getTableName() {
        return ((Joinable)this.getElementPersister()).getTableName();
    }
    
    @Override
    protected void applyWhereFragments(final Consumer<Predicate> predicateConsumer, final String alias, final TableGroup tableGroup, final SqlAstCreationState astCreationState) {
        super.applyWhereFragments(predicateConsumer, alias, tableGroup, astCreationState);
        if (!astCreationState.supportsEntityNameUsage()) {
            this.getElementPersisterInternal().applyDiscriminator(predicateConsumer, alias, tableGroup, astCreationState);
        }
    }
    
    @Override
    public FilterAliasGenerator getFilterAliasGenerator(final String rootAlias) {
        return this.getElementPersister().getFilterAliasGenerator(rootAlias);
    }
    
    @Override
    public FilterAliasGenerator getFilterAliasGenerator(final TableGroup rootTableGroup) {
        return this.getElementPersister().getFilterAliasGenerator(rootTableGroup);
    }
    
    @Override
    public RestrictedTableMutation<JdbcMutationOperation> generateDeleteAllAst(final MutatingTableReference tableReference) {
        assert this.getAttributeMapping() != null;
        final ForeignKeyDescriptor fkDescriptor = this.getAttributeMapping().getKeyDescriptor();
        assert fkDescriptor != null;
        final int keyColumnCount = fkDescriptor.getJdbcTypeCount();
        final int valuesCount = this.hasIndex() ? (keyColumnCount + this.indexColumnNames.length) : keyColumnCount;
        final ColumnValueParameterList parameterBinders = new ColumnValueParameterList(tableReference, ParameterUsage.RESTRICT, keyColumnCount);
        final List<ColumnValueBinding> keyRestrictionBindings = (List<ColumnValueBinding>)CollectionHelper.arrayList(keyColumnCount);
        final List<ColumnValueBinding> valueBindings = (List<ColumnValueBinding>)CollectionHelper.arrayList(valuesCount);
        fkDescriptor.getKeyPart().forEachSelectable(parameterBinders);
        for (final ColumnValueParameter columnValueParameter : parameterBinders) {
            final ColumnReference columnReference = columnValueParameter.getColumnReference();
            keyRestrictionBindings.add(new ColumnValueBinding(columnReference, new ColumnWriteFragment("?", columnValueParameter, columnReference.getJdbcMapping())));
            valueBindings.add(new ColumnValueBinding(columnReference, new ColumnWriteFragment("null", columnReference.getJdbcMapping())));
        }
        if (this.hasIndex() && !this.indexContainsFormula) {
            this.getAttributeMapping().getIndexDescriptor().forEachSelectable((selectionIndex, selectableMapping) -> {
                if (!selectableMapping.isUpdateable()) {
                    return;
                }
                else {
                    new ColumnValueBinding(new ColumnReference(tableReference, selectableMapping), new ColumnWriteFragment("null", selectableMapping.getJdbcMapping()));
                    final ColumnValueBinding columnValueBinding;
                    valueBindings.add(columnValueBinding);
                    return;
                }
            });
        }
        return new TableUpdateStandard(tableReference, (MutationTarget<?>)this, "one-shot delete for " + this.getRolePath(), valueBindings, keyRestrictionBindings, (List<ColumnValueBinding>)null, (List<ColumnValueParameter>)parameterBinders, this.sqlWhereString, Expectations.NONE);
    }
    
    private RowMutationOperations buildRowMutationOperations() {
        OperationProducer insertRowOperationProducer;
        RowMutationOperations.Values insertRowValues;
        if (!this.isInverse() && this.isRowInsertEnabled()) {
            insertRowOperationProducer = this::generateInsertRowOperation;
            insertRowValues = this::applyInsertRowValues;
        }
        else {
            insertRowOperationProducer = null;
            insertRowValues = null;
        }
        final boolean needsWriteIndex = this.isInverse && this.hasIndex() && !this.indexContainsFormula && !ArrayHelper.isAllFalse(this.indexColumnIsSettable);
        OperationProducer writeIndexOperationProducer;
        RowMutationOperations.Values writeIndexValues;
        RowMutationOperations.Restrictions writeIndexRestrictions;
        if (needsWriteIndex) {
            writeIndexOperationProducer = this::generateWriteIndexOperation;
            writeIndexValues = this::applyWriteIndexValues;
            writeIndexRestrictions = this::applyWriteIndexRestrictions;
        }
        else {
            writeIndexOperationProducer = null;
            writeIndexValues = null;
            writeIndexRestrictions = null;
        }
        OperationProducer deleteEntryOperationProducer;
        RowMutationOperations.Restrictions deleteEntryRestrictions;
        if (!this.isInverse() && this.isRowDeleteEnabled()) {
            deleteEntryOperationProducer = this::generateDeleteRowOperation;
            deleteEntryRestrictions = this::applyDeleteRowRestrictions;
        }
        else {
            deleteEntryOperationProducer = null;
            deleteEntryRestrictions = null;
        }
        return new RowMutationOperations(this, insertRowOperationProducer, insertRowValues, writeIndexOperationProducer, writeIndexValues, writeIndexRestrictions, deleteEntryOperationProducer, deleteEntryRestrictions);
    }
    
    private InsertRowsCoordinator buildInsertCoordinator() {
        if (this.isInverse() || !this.isRowInsertEnabled()) {
            if (ModelMutationLogging.MODEL_MUTATION_LOGGER.isDebugEnabled()) {
                ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Skipping collection (re)creation - %s", this.getRolePath());
            }
            return new InsertRowsCoordinatorNoOp(this);
        }
        if (this.getElementPersisterInternal() != null && this.getElementPersisterInternal().hasSubclasses() && this.getElementPersisterInternal() instanceof UnionSubclassEntityPersister) {
            return new InsertRowsCoordinatorTablePerSubclass(this, this.rowMutationOperations, this.getFactory().getServiceRegistry());
        }
        return new InsertRowsCoordinatorStandard(this, this.rowMutationOperations, this.getFactory().getServiceRegistry());
    }
    
    private UpdateRowsCoordinator buildUpdateCoordinator() {
        if (!this.isRowDeleteEnabled() && !this.isRowInsertEnabled()) {
            if (ModelMutationLogging.MODEL_MUTATION_LOGGER.isDebugEnabled()) {
                ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Skipping collection row updates - %s", this.getRolePath());
            }
            return new UpdateRowsCoordinatorNoOp(this);
        }
        if (this.getElementPersisterInternal() != null && this.getElementPersisterInternal().hasSubclasses() && this.getElementPersisterInternal() instanceof UnionSubclassEntityPersister) {
            return new UpdateRowsCoordinatorTablePerSubclass(this, this.rowMutationOperations, this.getFactory());
        }
        return new UpdateRowsCoordinatorOneToMany(this, this.getRowMutationOperations(), this.getFactory());
    }
    
    private DeleteRowsCoordinator buildDeleteCoordinator() {
        if (!this.needsRemove()) {
            if (ModelMutationLogging.MODEL_MUTATION_LOGGER.isDebugEnabled()) {
                ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Skipping collection row deletions - %s", this.getRolePath());
            }
            return new DeleteRowsCoordinatorNoOp(this);
        }
        if (this.getElementPersisterInternal() != null && this.getElementPersisterInternal().hasSubclasses() && this.getElementPersisterInternal() instanceof UnionSubclassEntityPersister) {
            return new DeleteRowsCoordinatorTablePerSubclass(this, this.rowMutationOperations, false, this.getFactory().getServiceRegistry());
        }
        return new DeleteRowsCoordinatorStandard(this, this.rowMutationOperations, false, this.getFactory().getServiceRegistry());
    }
    
    private RemoveCoordinator buildDeleteAllCoordinator() {
        if (!this.needsRemove()) {
            if (ModelMutationLogging.MODEL_MUTATION_LOGGER.isDebugEnabled()) {
                ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Skipping collection removals - %s", this.getRolePath());
            }
            return new RemoveCoordinatorNoOp(this);
        }
        if (this.getElementPersisterInternal() != null && this.getElementPersisterInternal().hasSubclasses() && this.getElementPersisterInternal() instanceof UnionSubclassEntityPersister) {
            return new RemoveCoordinatorTablePerSubclass(this, this::buildDeleteAllOperation, this.getFactory().getServiceRegistry());
        }
        return new RemoveCoordinatorStandard(this, this::buildDeleteAllOperation, this.getFactory().getServiceRegistry());
    }
    
    private JdbcMutationOperation generateDeleteRowOperation(final MutatingTableReference tableReference) {
        final RestrictedTableMutation<JdbcMutationOperation> sqlAst = this.generateDeleteRowAst(tableReference);
        final SqlAstTranslator<JdbcMutationOperation> translator = this.getFactory().getJdbcServices().getDialect().getSqlAstTranslatorFactory().buildModelMutationTranslator(sqlAst, this.getFactory());
        return translator.translate(null, MutationQueryOptions.INSTANCE);
    }
    
    public RestrictedTableMutation<JdbcMutationOperation> generateDeleteRowAst(final MutatingTableReference tableReference) {
        final CollectionRowDeleteByUpdateSetNullBuilder<MutationOperation> updateBuilder = new CollectionRowDeleteByUpdateSetNullBuilder<MutationOperation>(this, tableReference, this.getFactory(), this.sqlWhereString);
        final ForeignKeyDescriptor keyDescriptor = this.getAttributeMapping().getKeyDescriptor();
        for (int keyTypeCount = keyDescriptor.getJdbcTypeCount(), i = 0; i < keyTypeCount; ++i) {
            final SelectableMapping selectable = keyDescriptor.getSelectable(i);
            if (!selectable.isFormula()) {
                if (selectable.isUpdateable()) {
                    updateBuilder.addValueColumn(selectable.getSelectionExpression(), "null", selectable.getJdbcMapping(), selectable.isLob());
                }
                updateBuilder.addKeyRestrictionLeniently(selectable);
            }
        }
        if (this.hasIndex() && !this.indexContainsFormula) {
            final CollectionPart indexDescriptor = this.getAttributeMapping().getIndexDescriptor();
            assert indexDescriptor != null;
            for (int indexTypeCount = indexDescriptor.getJdbcTypeCount(), j = 0; j < indexTypeCount; ++j) {
                final SelectableMapping selectable2 = indexDescriptor.getSelectable(j);
                if (selectable2.isUpdateable()) {
                    updateBuilder.addValueColumn(selectable2.getSelectionExpression(), "null", selectable2.getJdbcMapping(), selectable2.isLob());
                }
            }
        }
        final EntityCollectionPart entityPart = (EntityCollectionPart)this.getAttributeMapping().getElementDescriptor();
        final EntityIdentifierMapping entityId = entityPart.getAssociatedEntityMappingType().getIdentifierMapping();
        updateBuilder.addKeyRestrictionsLeniently(entityId);
        return updateBuilder.buildMutation();
    }
    
    private void applyDeleteRowRestrictions(final PersistentCollection<?> collection, final Object keyValue, final Object rowValue, final int rowPosition, final SharedSessionContractImplementor session, final JdbcValueBindings jdbcValueBindings) {
        final PluralAttributeMapping pluralAttribute = this.getAttributeMapping();
        pluralAttribute.getKeyDescriptor().decompose(keyValue, 0, jdbcValueBindings, null, RowMutationOperations.DEFAULT_RESTRICTOR, session);
        pluralAttribute.getElementDescriptor().decompose(rowValue, 0, jdbcValueBindings, null, RowMutationOperations.DEFAULT_RESTRICTOR, session);
    }
    
    private JdbcMutationOperation generateInsertRowOperation(final MutatingTableReference tableReference) {
        final TableUpdate<JdbcMutationOperation> tableUpdate = this.buildTableUpdate(tableReference);
        return tableUpdate.createMutationOperation(null, this.getFactory());
    }
    
    private TableUpdate<JdbcMutationOperation> buildTableUpdate(final MutatingTableReference tableReference) {
        final TableUpdateBuilderStandard<JdbcMutationOperation> updateBuilder = new TableUpdateBuilderStandard<JdbcMutationOperation>(this, tableReference, this.getFactory(), this.sqlWhereString);
        final PluralAttributeMapping attributeMapping = this.getAttributeMapping();
        attributeMapping.getKeyDescriptor().getKeyPart().forEachSelectable(updateBuilder);
        final CollectionPart indexDescriptor = attributeMapping.getIndexDescriptor();
        if (indexDescriptor != null) {
            indexDescriptor.forEachUpdatable(updateBuilder);
        }
        final EntityCollectionPart elementDescriptor = (EntityCollectionPart)attributeMapping.getElementDescriptor();
        final EntityMappingType elementType = elementDescriptor.getAssociatedEntityMappingType();
        assert elementType.containsTableReference(tableReference.getTableName());
        updateBuilder.addKeyRestrictionsLeniently(elementType.getIdentifierMapping());
        return (TableUpdate)updateBuilder.buildMutation();
    }
    
    private void applyInsertRowValues(final PersistentCollection<?> collection, final Object keyValue, final Object rowValue, final int rowPosition, final SharedSessionContractImplementor session, final JdbcValueBindings jdbcValueBindings) {
        final PluralAttributeMapping attributeMapping = this.getAttributeMapping();
        attributeMapping.getKeyDescriptor().getKeyPart().decompose(keyValue, 0, jdbcValueBindings, null, RowMutationOperations.DEFAULT_VALUE_SETTER, session);
        final CollectionPart indexDescriptor = attributeMapping.getIndexDescriptor();
        if (indexDescriptor != null) {
            indexDescriptor.decompose(this.incrementIndexByBase(collection.getIndex(rowValue, rowPosition, this)), 0, jdbcValueBindings, null, (valueIndex, bindings, noop, value, jdbcValueMapping) -> {
                if (!jdbcValueMapping.isUpdateable()) {
                    return;
                }
                else {
                    bindings.bindValue(value, jdbcValueMapping, ParameterUsage.SET);
                    return;
                }
            }, session);
        }
        final Object elementValue = collection.getElement(rowValue);
        final EntityCollectionPart elementDescriptor = (EntityCollectionPart)attributeMapping.getElementDescriptor();
        final EntityIdentifierMapping identifierMapping = elementDescriptor.getAssociatedEntityMappingType().getIdentifierMapping();
        identifierMapping.decompose(identifierMapping.getIdentifier(elementValue), 0, jdbcValueBindings, null, RowMutationOperations.DEFAULT_RESTRICTOR, session);
    }
    
    private JdbcMutationOperation generateWriteIndexOperation(final MutatingTableReference tableReference) {
        final TableUpdateBuilderStandard<JdbcMutationOperation> updateBuilder = new TableUpdateBuilderStandard<JdbcMutationOperation>(this, tableReference, this.getFactory(), this.sqlWhereString);
        final OneToManyCollectionPart elementDescriptor = (OneToManyCollectionPart)this.getAttributeMapping().getElementDescriptor();
        updateBuilder.addKeyRestrictionsLeniently(elementDescriptor.getAssociatedEntityMappingType().getIdentifierMapping());
        if (this.getAttributeMapping().getIdentifierDescriptor() != null) {
            updateBuilder.addKeyRestrictionsLeniently(this.getAttributeMapping().getIdentifierDescriptor());
        }
        this.getAttributeMapping().getIndexDescriptor().forEachUpdatable(updateBuilder);
        final RestrictedTableMutation<JdbcMutationOperation> tableUpdate = updateBuilder.buildMutation();
        return tableUpdate.createMutationOperation(null, this.getFactory());
    }
    
    private void applyWriteIndexValues(final PersistentCollection<?> collection, final Object key, final Object entry, final int entryPosition, final SharedSessionContractImplementor session, final JdbcValueBindings jdbcValueBindings) {
        final Object index = collection.getIndex(entry, entryPosition, this);
        this.getAttributeMapping().getIndexDescriptor().decompose(index, 0, jdbcValueBindings, null, (valueIndex, bindings, noop, jdbcValue, jdbcValueMapping) -> {
            if (!(!jdbcValueMapping.isUpdateable())) {
                bindings.bindValue(jdbcValue, jdbcValueMapping, ParameterUsage.SET);
            }
        }, session);
    }
    
    private void applyWriteIndexRestrictions(final PersistentCollection<?> collection, final Object key, final Object entry, final int entryPosition, final SharedSessionContractImplementor session, final JdbcValueBindings jdbcValueBindings) {
        final OneToManyCollectionPart elementDescriptor = (OneToManyCollectionPart)this.getAttributeMapping().getElementDescriptor();
        final EntityMappingType associatedType = elementDescriptor.getAssociatedEntityMappingType();
        final Object element = collection.getElement(entry);
        final Object elementIdentifier = associatedType.getIdentifierMapping().getIdentifier(element);
        associatedType.getIdentifierMapping().decompose(elementIdentifier, 0, jdbcValueBindings, null, RowMutationOperations.DEFAULT_RESTRICTOR, session);
        if (this.getAttributeMapping().getIdentifierDescriptor() != null) {
            final Object identifier = collection.getIdentifier(entry, entryPosition);
            this.getAttributeMapping().getIdentifierDescriptor().decompose(identifier, 0, jdbcValueBindings, null, RowMutationOperations.DEFAULT_RESTRICTOR, session);
        }
    }
}
