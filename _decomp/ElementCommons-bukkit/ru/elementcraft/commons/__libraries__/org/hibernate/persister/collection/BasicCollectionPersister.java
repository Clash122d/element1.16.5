// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.StaticFilterAliasGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterAliasGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.CollectionRowDeleteBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableUpdateBuilderStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.MutableInteger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal.MutationQueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionIdentifierDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableInsertBuilderStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.OperationProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SoftDeleteMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateStandard;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnWriteFragment;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameterList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.RestrictedTableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.RemoveCoordinatorStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.RemoveCoordinatorNoOp;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.DeleteRowsCoordinatorStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.DeleteRowsCoordinatorNoOp;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.InsertRowsCoordinatorStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.InsertRowsCoordinatorNoOp;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.UpdateRowsCoordinatorStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.CollectionMutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.UpdateRowsCoordinatorNoOp;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ModelMutationLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.RemoveCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.DeleteRowsCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.UpdateRowsCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.InsertRowsCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.RowMutationOperations;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class BasicCollectionPersister extends AbstractCollectionPersister
{
    private final RowMutationOperations rowMutationOperations;
    private final InsertRowsCoordinator insertRowsCoordinator;
    private final UpdateRowsCoordinator updateCoordinator;
    private final DeleteRowsCoordinator deleteRowsCoordinator;
    private final RemoveCoordinator removeCoordinator;
    
    @Deprecated(since = "6.0")
    public BasicCollectionPersister(final Collection collectionBinding, final CollectionDataAccess cacheAccessStrategy, final PersisterCreationContext creationContext) throws MappingException, CacheException {
        this(collectionBinding, cacheAccessStrategy, (RuntimeModelCreationContext)creationContext);
    }
    
    public BasicCollectionPersister(final Collection collectionBinding, final CollectionDataAccess cacheAccessStrategy, final RuntimeModelCreationContext creationContext) throws MappingException, CacheException {
        super(collectionBinding, cacheAccessStrategy, creationContext);
        this.rowMutationOperations = this.buildRowMutationOperations();
        this.insertRowsCoordinator = this.buildInsertRowCoordinator();
        this.updateCoordinator = this.buildUpdateRowCoordinator();
        this.deleteRowsCoordinator = this.buildDeleteRowCoordinator();
        this.removeCoordinator = this.buildDeleteAllCoordinator();
    }
    
    @Override
    protected RowMutationOperations getRowMutationOperations() {
        return this.rowMutationOperations;
    }
    
    protected InsertRowsCoordinator getCreateEntryCoordinator() {
        return this.insertRowsCoordinator;
    }
    
    @Override
    public void recreate(final PersistentCollection<?> collection, final Object id, final SharedSessionContractImplementor session) {
        final InsertRowsCoordinator createEntryCoordinator = this.getCreateEntryCoordinator();
        Objects.requireNonNull(collection);
        createEntryCoordinator.insertRows(collection, id, collection::includeInRecreate, session);
    }
    
    @Override
    public void insertRows(final PersistentCollection<?> collection, final Object id, final SharedSessionContractImplementor session) throws HibernateException {
        final InsertRowsCoordinator createEntryCoordinator = this.getCreateEntryCoordinator();
        Objects.requireNonNull(collection);
        createEntryCoordinator.insertRows(collection, id, collection::includeInInsert, session);
    }
    
    protected UpdateRowsCoordinator getUpdateEntryCoordinator() {
        return this.updateCoordinator;
    }
    
    @Override
    public void updateRows(final PersistentCollection<?> collection, final Object id, final SharedSessionContractImplementor session) {
        this.getUpdateEntryCoordinator().updateRows(id, collection, session);
    }
    
    protected DeleteRowsCoordinator getRemoveEntryCoordinator() {
        return this.deleteRowsCoordinator;
    }
    
    @Override
    public void deleteRows(final PersistentCollection<?> collection, final Object id, final SharedSessionContractImplementor session) {
        this.getRemoveEntryCoordinator().deleteRows(collection, id, session);
    }
    
    @Override
    protected RemoveCoordinator getRemoveCoordinator() {
        return this.removeCoordinator;
    }
    
    @Override
    protected void doProcessQueuedOps(final PersistentCollection<?> collection, final Object id, final SharedSessionContractImplementor session) {
    }
    
    private UpdateRowsCoordinator buildUpdateRowCoordinator() {
        final boolean performUpdates = this.getCollectionSemantics().getCollectionClassification().isRowUpdatePossible() && ArrayHelper.isAnyTrue(this.elementColumnIsSettable) && !this.isInverse();
        if (!performUpdates) {
            if (ModelMutationLogging.MODEL_MUTATION_LOGGER.isDebugEnabled()) {
                ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Skipping collection row updates - %s", this.getRolePath());
            }
            return new UpdateRowsCoordinatorNoOp(this);
        }
        return new UpdateRowsCoordinatorStandard(this, this.rowMutationOperations, this.getFactory());
    }
    
    private InsertRowsCoordinator buildInsertRowCoordinator() {
        if (this.isInverse() || !this.isRowInsertEnabled()) {
            if (ModelMutationLogging.MODEL_MUTATION_LOGGER.isDebugEnabled()) {
                ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Skipping collection inserts - %s", this.getRolePath());
            }
            return new InsertRowsCoordinatorNoOp(this);
        }
        return new InsertRowsCoordinatorStandard(this, this.rowMutationOperations, this.getFactory().getServiceRegistry());
    }
    
    private DeleteRowsCoordinator buildDeleteRowCoordinator() {
        if (!this.needsRemove()) {
            if (ModelMutationLogging.MODEL_MUTATION_LOGGER.isDebugEnabled()) {
                ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Skipping collection row deletions - %s", this.getRolePath());
            }
            return new DeleteRowsCoordinatorNoOp(this);
        }
        return new DeleteRowsCoordinatorStandard(this, this.rowMutationOperations, this.hasPhysicalIndexColumn(), this.getFactory().getServiceRegistry());
    }
    
    private RemoveCoordinator buildDeleteAllCoordinator() {
        if (!this.needsRemove()) {
            if (ModelMutationLogging.MODEL_MUTATION_LOGGER.isDebugEnabled()) {
                ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Skipping collection removals - %s", this.getRolePath());
            }
            return new RemoveCoordinatorNoOp(this);
        }
        return new RemoveCoordinatorStandard(this, this::buildDeleteAllOperation, this.getFactory().getServiceRegistry());
    }
    
    @Override
    public RestrictedTableMutation<JdbcMutationOperation> generateDeleteAllAst(final MutatingTableReference tableReference) {
        assert this.getAttributeMapping() != null;
        final SoftDeleteMapping softDeleteMapping = this.getAttributeMapping().getSoftDeleteMapping();
        if (softDeleteMapping == null) {
            return super.generateDeleteAllAst(tableReference);
        }
        final ForeignKeyDescriptor fkDescriptor = this.getAttributeMapping().getKeyDescriptor();
        assert fkDescriptor != null;
        final int keyColumnCount = fkDescriptor.getJdbcTypeCount();
        final ColumnValueParameterList parameterBinders = new ColumnValueParameterList(tableReference, ParameterUsage.RESTRICT, keyColumnCount);
        final List<ColumnValueBinding> restrictionBindings = (List<ColumnValueBinding>)CollectionHelper.arrayList(keyColumnCount);
        this.applyKeyRestrictions(tableReference, parameterBinders, restrictionBindings);
        final ColumnReference softDeleteColumn = new ColumnReference(tableReference, softDeleteMapping);
        final ColumnWriteFragment nonDeletedLiteral = new ColumnWriteFragment(softDeleteMapping.getNonDeletedLiteralText(), Collections.emptyList(), softDeleteMapping.getJdbcMapping());
        final ColumnWriteFragment deletedLiteral = new ColumnWriteFragment(softDeleteMapping.getDeletedLiteralText(), Collections.emptyList(), softDeleteMapping.getJdbcMapping());
        restrictionBindings.add(new ColumnValueBinding(softDeleteColumn, nonDeletedLiteral));
        final List<ColumnValueBinding> valueBindings = List.of(new ColumnValueBinding(softDeleteColumn, deletedLiteral));
        return new TableUpdateStandard(tableReference, this, "soft-delete removal", valueBindings, restrictionBindings, null);
    }
    
    protected RowMutationOperations buildRowMutationOperations() {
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
        OperationProducer updateRowOperationProducer;
        RowMutationOperations.Values updateRowValues;
        RowMutationOperations.Restrictions updateRowRestrictions;
        if (this.getCollectionSemantics().getCollectionClassification().isRowUpdatePossible() && ArrayHelper.isAnyTrue(this.elementColumnIsSettable) && !this.isInverse()) {
            updateRowOperationProducer = this::generateUpdateRowOperation;
            updateRowValues = this::applyUpdateRowValues;
            updateRowRestrictions = this::applyUpdateRowRestrictions;
        }
        else {
            updateRowOperationProducer = null;
            updateRowValues = null;
            updateRowRestrictions = null;
        }
        OperationProducer deleteRowOperationProducer;
        RowMutationOperations.Restrictions deleteRowRestrictions;
        if (!this.isInverse() && this.isRowDeleteEnabled()) {
            deleteRowOperationProducer = this::generateDeleteRowOperation;
            deleteRowRestrictions = this::applyDeleteRowRestrictions;
        }
        else {
            deleteRowOperationProducer = null;
            deleteRowRestrictions = null;
        }
        return new RowMutationOperations(this, insertRowOperationProducer, insertRowValues, updateRowOperationProducer, updateRowValues, updateRowRestrictions, deleteRowOperationProducer, deleteRowRestrictions);
    }
    
    private JdbcMutationOperation generateInsertRowOperation(final MutatingTableReference tableReference) {
        if (this.getIdentifierTableMapping().getInsertDetails().getCustomSql() != null) {
            return this.buildCustomSqlInsertRowOperation(tableReference);
        }
        return this.buildGeneratedInsertRowOperation(tableReference);
    }
    
    private JdbcMutationOperation buildCustomSqlInsertRowOperation(final MutatingTableReference tableReference) {
        final TableInsertBuilderStandard insertBuilder = new TableInsertBuilderStandard(this, tableReference, this.getFactory());
        this.applyInsertDetails(insertBuilder);
        final TableInsert tableInsert = insertBuilder.buildMutation();
        return ((TableMutation<JdbcMutationOperation>)tableInsert).createMutationOperation(null, this.getFactory());
    }
    
    private void applyInsertDetails(final TableInsertBuilderStandard insertBuilder) {
        final PluralAttributeMapping attributeMapping = this.getAttributeMapping();
        final ForeignKeyDescriptor foreignKey = attributeMapping.getKeyDescriptor();
        foreignKey.getKeyPart().forEachSelectable(insertBuilder);
        final CollectionIdentifierDescriptor identifierDescriptor = attributeMapping.getIdentifierDescriptor();
        final CollectionPart indexDescriptor = attributeMapping.getIndexDescriptor();
        if (identifierDescriptor != null) {
            identifierDescriptor.forEachSelectable(insertBuilder);
        }
        else if (indexDescriptor != null) {
            indexDescriptor.forEachInsertable(insertBuilder);
        }
        attributeMapping.getElementDescriptor().forEachInsertable(insertBuilder);
        final SoftDeleteMapping softDeleteMapping = this.getAttributeMapping().getSoftDeleteMapping();
        if (softDeleteMapping != null) {
            insertBuilder.addValueColumn(softDeleteMapping);
        }
    }
    
    private JdbcMutationOperation buildGeneratedInsertRowOperation(final MutatingTableReference tableReference) {
        final TableMutation<JdbcMutationOperation> sqlAst = this.generateInsertRowAst(tableReference);
        final SqlAstTranslator<JdbcMutationOperation> translator = this.getFactory().getJdbcServices().getDialect().getSqlAstTranslatorFactory().buildModelMutationTranslator(sqlAst, this.getFactory());
        return translator.translate(null, MutationQueryOptions.INSTANCE);
    }
    
    private TableMutation<JdbcMutationOperation> generateInsertRowAst(final MutatingTableReference tableReference) {
        final PluralAttributeMapping pluralAttribute = this.getAttributeMapping();
        assert pluralAttribute != null;
        final ForeignKeyDescriptor fkDescriptor = pluralAttribute.getKeyDescriptor();
        assert fkDescriptor != null;
        final TableInsertBuilderStandard insertBuilder = new TableInsertBuilderStandard(this, tableReference, this.getFactory());
        this.applyInsertDetails(insertBuilder);
        return (TableMutation<JdbcMutationOperation>)insertBuilder.buildMutation();
    }
    
    private void applyInsertRowValues(final PersistentCollection<?> collection, final Object key, final Object rowValue, final int rowPosition, final SharedSessionContractImplementor session, final JdbcValueBindings jdbcValueBindings) {
        final PluralAttributeMapping attributeMapping = this.getAttributeMapping();
        if (key == null) {
            throw new IllegalArgumentException("null key for collection: " + this.getNavigableRole().getFullPath());
        }
        final ForeignKeyDescriptor foreignKey = attributeMapping.getKeyDescriptor();
        foreignKey.getKeyPart().decompose(key, 0, jdbcValueBindings, null, RowMutationOperations.DEFAULT_VALUE_SETTER, session);
        final MutableInteger columnPositionCount = new MutableInteger();
        if (attributeMapping.getIdentifierDescriptor() != null) {
            this.getAttributeMapping().getIdentifierDescriptor().decompose(collection.getIdentifier(rowValue, rowPosition), 0, jdbcValueBindings, null, RowMutationOperations.DEFAULT_VALUE_SETTER, session);
        }
        else if (attributeMapping.getIndexDescriptor() != null) {
            this.getAttributeMapping().getIndexDescriptor().decompose(this.incrementIndexByBase(collection.getIndex(rowValue, rowPosition, this)), 0, this.indexColumnIsSettable, jdbcValueBindings, (valueIndex, settable, bindings, jdbcValue, jdbcValueMapping) -> {
                if (!jdbcValueMapping.getContainingTableExpression().equals(this.getTableName())) {
                    return;
                }
                else {
                    if (settable[valueIndex]) {
                        bindings.bindValue(jdbcValue, jdbcValueMapping, ParameterUsage.SET);
                    }
                    return;
                }
            }, session);
            columnPositionCount.set(0);
        }
        attributeMapping.getElementDescriptor().decompose(collection.getElement(rowValue), 0, this.elementColumnIsSettable, jdbcValueBindings, (valueIndex, settable, bindings, jdbcValue, jdbcValueMapping) -> {
            if (settable[valueIndex]) {
                bindings.bindValue(jdbcValue, jdbcValueMapping, ParameterUsage.SET);
            }
        }, session);
    }
    
    private JdbcMutationOperation generateUpdateRowOperation(final MutatingTableReference tableReference) {
        final RestrictedTableMutation<JdbcMutationOperation> sqlAst = this.generateUpdateRowAst(tableReference);
        final SqlAstTranslator<JdbcMutationOperation> translator = this.getFactory().getJdbcServices().getDialect().getSqlAstTranslatorFactory().buildModelMutationTranslator(sqlAst, this.getFactory());
        return translator.translate(null, MutationQueryOptions.INSTANCE);
    }
    
    private RestrictedTableMutation<JdbcMutationOperation> generateUpdateRowAst(final MutatingTableReference tableReference) {
        final PluralAttributeMapping attribute = this.getAttributeMapping();
        assert attribute != null;
        final TableUpdateBuilderStandard<?> updateBuilder = new TableUpdateBuilderStandard<Object>(this, tableReference, this.getFactory(), this.sqlWhereString);
        attribute.getElementDescriptor().forEachUpdatable(updateBuilder);
        if (attribute.getIdentifierDescriptor() != null) {
            updateBuilder.addKeyRestrictionsLeniently(attribute.getIdentifierDescriptor());
        }
        else {
            updateBuilder.addKeyRestrictionsLeniently(attribute.getKeyDescriptor().getKeyPart());
            if (attribute.getIndexDescriptor() != null && !this.indexContainsFormula) {
                updateBuilder.addKeyRestrictionsLeniently(attribute.getIndexDescriptor());
            }
            else {
                updateBuilder.addKeyRestrictions(attribute.getElementDescriptor());
            }
        }
        return (RestrictedTableMutation<JdbcMutationOperation>)updateBuilder.buildMutation();
    }
    
    private void applyUpdateRowValues(final PersistentCollection<?> collection, final Object key, final Object entry, final int entryPosition, final SharedSessionContractImplementor session, final JdbcValueBindings jdbcValueBindings) {
        final Object element = collection.getElement(entry);
        final CollectionPart elementDescriptor = this.getAttributeMapping().getElementDescriptor();
        elementDescriptor.decompose(element, 0, jdbcValueBindings, null, (valueIndex, bindings, y, jdbcValue, jdbcValueMapping) -> {
            if (jdbcValueMapping.isUpdateable() && !jdbcValueMapping.isFormula()) {
                bindings.bindValue(jdbcValue, jdbcValueMapping, ParameterUsage.SET);
            }
        }, session);
    }
    
    private void applyUpdateRowRestrictions(final PersistentCollection<?> collection, final Object key, final Object entry, final int entryPosition, final SharedSessionContractImplementor session, final JdbcValueBindings jdbcValueBindings) {
        if (this.getAttributeMapping().getIdentifierDescriptor() != null) {
            final CollectionIdentifierDescriptor identifierDescriptor = this.getAttributeMapping().getIdentifierDescriptor();
            final Object identifier = collection.getIdentifier(entry, entryPosition);
            identifierDescriptor.decompose(identifier, 0, jdbcValueBindings, null, RowMutationOperations.DEFAULT_RESTRICTOR, session);
        }
        else {
            this.getAttributeMapping().getKeyDescriptor().getKeyPart().decompose(key, 0, jdbcValueBindings, null, RowMutationOperations.DEFAULT_RESTRICTOR, session);
            if (this.getAttributeMapping().getIndexDescriptor() != null && !this.indexContainsFormula) {
                final Object index = collection.getIndex(entry, entryPosition, this.getAttributeMapping().getCollectionDescriptor());
                final Object adjustedIndex = this.incrementIndexByBase(index);
                this.getAttributeMapping().getIndexDescriptor().decompose(adjustedIndex, 0, jdbcValueBindings, null, RowMutationOperations.DEFAULT_RESTRICTOR, session);
            }
            else {
                final Object snapshotElement = collection.getSnapshotElement(entry, entryPosition);
                this.getAttributeMapping().getElementDescriptor().decompose(snapshotElement, 0, jdbcValueBindings, null, (valueIndex, bindings, noop, jdbcValue, jdbcValueMapping) -> {
                    if (!jdbcValueMapping.isNullable() && !jdbcValueMapping.isFormula()) {
                        bindings.bindValue(jdbcValue, jdbcValueMapping, ParameterUsage.RESTRICT);
                    }
                }, session);
            }
        }
    }
    
    private JdbcMutationOperation generateDeleteRowOperation(final MutatingTableReference tableReference) {
        final RestrictedTableMutation<JdbcMutationOperation> sqlAst = this.generateDeleteRowAst(tableReference);
        final SqlAstTranslator<JdbcMutationOperation> translator = this.getFactory().getJdbcServices().getDialect().getSqlAstTranslatorFactory().buildModelMutationTranslator(sqlAst, this.getFactory());
        return translator.translate(null, MutationQueryOptions.INSTANCE);
    }
    
    private RestrictedTableMutation<JdbcMutationOperation> generateDeleteRowAst(final MutatingTableReference tableReference) {
        final PluralAttributeMapping pluralAttribute = this.getAttributeMapping();
        assert pluralAttribute != null;
        final SoftDeleteMapping softDeleteMapping = pluralAttribute.getSoftDeleteMapping();
        if (softDeleteMapping != null) {
            return this.generateSoftDeleteRowsAst(tableReference);
        }
        final ForeignKeyDescriptor fkDescriptor = pluralAttribute.getKeyDescriptor();
        assert fkDescriptor != null;
        final CollectionRowDeleteBuilder deleteBuilder = new CollectionRowDeleteBuilder(this, tableReference, this.getFactory(), this.sqlWhereString);
        if (pluralAttribute.getIdentifierDescriptor() != null) {
            deleteBuilder.addKeyRestrictionsLeniently(pluralAttribute.getIdentifierDescriptor());
        }
        else {
            deleteBuilder.addKeyRestrictionsLeniently(pluralAttribute.getKeyDescriptor().getKeyPart());
            if (this.hasIndex() && !this.indexContainsFormula) {
                assert pluralAttribute.getIndexDescriptor() != null;
                deleteBuilder.addKeyRestrictionsLeniently(pluralAttribute.getIndexDescriptor());
            }
            else {
                deleteBuilder.addKeyRestrictions(pluralAttribute.getElementDescriptor());
            }
        }
        return (RestrictedTableMutation<JdbcMutationOperation>)deleteBuilder.buildMutation();
    }
    
    protected RestrictedTableMutation<JdbcMutationOperation> generateSoftDeleteRowsAst(final MutatingTableReference tableReference) {
        final SoftDeleteMapping softDeleteMapping = this.getAttributeMapping().getSoftDeleteMapping();
        assert softDeleteMapping != null;
        final ForeignKeyDescriptor fkDescriptor = this.getAttributeMapping().getKeyDescriptor();
        assert fkDescriptor != null;
        final TableUpdateBuilderStandard<JdbcMutationOperation> updateBuilder = new TableUpdateBuilderStandard<JdbcMutationOperation>(this, tableReference, this.getFactory(), this.sqlWhereString);
        if (this.getAttributeMapping().getIdentifierDescriptor() != null) {
            updateBuilder.addKeyRestrictionsLeniently(this.getAttributeMapping().getIdentifierDescriptor());
        }
        else {
            updateBuilder.addKeyRestrictionsLeniently(this.getAttributeMapping().getKeyDescriptor().getKeyPart());
            if (this.hasIndex() && !this.indexContainsFormula) {
                assert this.getAttributeMapping().getIndexDescriptor() != null;
                updateBuilder.addKeyRestrictionsLeniently(this.getAttributeMapping().getIndexDescriptor());
            }
            else {
                updateBuilder.addKeyRestrictions(this.getAttributeMapping().getElementDescriptor());
            }
        }
        updateBuilder.addLiteralRestriction(softDeleteMapping.getColumnName(), softDeleteMapping.getNonDeletedLiteralText(), softDeleteMapping.getJdbcMapping());
        updateBuilder.addValueColumn(softDeleteMapping.getColumnName(), softDeleteMapping.getDeletedLiteralText(), softDeleteMapping.getJdbcMapping());
        return updateBuilder.buildMutation();
    }
    
    private void applyDeleteRowRestrictions(final PersistentCollection<?> collection, final Object keyValue, final Object rowValue, final int rowPosition, final SharedSessionContractImplementor session, final JdbcValueBindings jdbcValueBindings) {
        final PluralAttributeMapping attributeMapping = this.getAttributeMapping();
        if (attributeMapping.getIdentifierDescriptor() != null) {
            attributeMapping.getIdentifierDescriptor().decompose(rowValue, 0, jdbcValueBindings, null, RowMutationOperations.DEFAULT_RESTRICTOR, session);
        }
        else {
            this.getAttributeMapping().getKeyDescriptor().getKeyPart().decompose(keyValue, 0, jdbcValueBindings, null, RowMutationOperations.DEFAULT_RESTRICTOR, session);
            if (this.hasPhysicalIndexColumn()) {
                attributeMapping.getIndexDescriptor().decompose(this.incrementIndexByBase(rowValue), 0, jdbcValueBindings, null, RowMutationOperations.DEFAULT_RESTRICTOR, session);
            }
            else {
                attributeMapping.getElementDescriptor().decompose(rowValue, 0, jdbcValueBindings, null, (valueIndex, bindings, noop, jdbcValue, jdbcValueMapping) -> {
                    if (!jdbcValueMapping.isNullable() && !jdbcValueMapping.isFormula()) {
                        bindings.bindValue(jdbcValue, jdbcValueMapping, ParameterUsage.RESTRICT);
                    }
                }, session);
            }
        }
    }
    
    @Override
    public boolean consumesEntityAlias() {
        return false;
    }
    
    @Override
    public boolean consumesCollectionAlias() {
        return true;
    }
    
    @Override
    public boolean isOneToMany() {
        return false;
    }
    
    @Override
    public boolean isManyToMany() {
        return this.elementType instanceof EntityType;
    }
    
    @Override
    public FilterAliasGenerator getFilterAliasGenerator(final String rootAlias) {
        return new StaticFilterAliasGenerator(rootAlias);
    }
    
    @Override
    public FilterAliasGenerator getFilterAliasGenerator(final TableGroup tableGroup) {
        return this.getFilterAliasGenerator(tableGroup.getPrimaryTableReference().getIdentificationVariable());
    }
}
