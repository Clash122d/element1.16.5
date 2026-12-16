// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.MutationOperationGroupFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal.MutationQueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.OptimisticLockStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.RestrictedTableMutationBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableUpdateBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableUpdateBuilderStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.AbstractTableUpdateBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValuesMutationDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableMutationBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableUpdateBuilderSkipped;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.MutationGroupBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.BatchKeyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal.NoBatchKeyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsList;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity.EntityMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.MutationExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal.ModelMutationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.OnExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Versioning;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SingularAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityVersionMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.internal.BasicBatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperationGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class UpdateCoordinatorStandard extends AbstractMutationCoordinator implements UpdateCoordinator
{
    private static final CoreMessageLogger LOG;
    private final MutationOperationGroup staticUpdateGroup;
    private final BatchKey batchKey;
    private final MutationOperationGroup versionUpdateGroup;
    private final BatchKey versionUpdateBatchkey;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    public UpdateCoordinatorStandard(final AbstractEntityPersister entityPersister, final SessionFactoryImplementor factory) {
        super(entityPersister, factory);
        this.staticUpdateGroup = this.buildStaticUpdateGroup();
        this.versionUpdateGroup = this.buildVersionUpdateGroup();
        if (entityPersister.hasUpdateGeneratedProperties()) {
            this.batchKey = null;
            this.versionUpdateBatchkey = null;
        }
        else {
            this.batchKey = new BasicBatchKey(entityPersister.getEntityName() + "#UPDATE", (Expectation)null);
            this.versionUpdateBatchkey = new BasicBatchKey(entityPersister.getEntityName() + "#UPDATE_VERSION", (Expectation)null);
        }
    }
    
    protected UpdateCoordinatorStandard(final AbstractEntityPersister entityPersister, final SessionFactoryImplementor factory, final MutationOperationGroup staticUpdateGroup, final BatchKey batchKey, final MutationOperationGroup versionUpdateGroup, final BatchKey versionUpdateBatchkey) {
        super(entityPersister, factory);
        this.staticUpdateGroup = staticUpdateGroup;
        this.batchKey = batchKey;
        this.versionUpdateGroup = versionUpdateGroup;
        this.versionUpdateBatchkey = versionUpdateBatchkey;
    }
    
    @Override
    public MutationOperationGroup getStaticMutationOperationGroup() {
        return this.staticUpdateGroup;
    }
    
    protected MutationOperationGroup getVersionUpdateGroup() {
        return this.versionUpdateGroup;
    }
    
    @Override
    protected BatchKey getBatchKey() {
        return this.batchKey;
    }
    
    public final boolean isModifiableEntity(final EntityEntry entry) {
        return (entry == null) ? this.entityPersister().isMutable() : entry.isModifiableEntity();
    }
    
    @Override
    public void forceVersionIncrement(final Object id, final Object currentVersion, final Object nextVersion, final SharedSessionContractImplementor session) {
        if (this.versionUpdateGroup == null) {
            throw new HibernateException("Cannot force version increment relative to sub-type; use the root type");
        }
        this.doVersionUpdate(null, id, nextVersion, currentVersion, session);
    }
    
    @Override
    public void forceVersionIncrement(final Object id, final Object currentVersion, final Object nextVersion, final boolean batching, final SharedSessionContractImplementor session) {
        if (this.versionUpdateGroup == null) {
            throw new HibernateException("Cannot force version increment relative to sub-type; use the root type");
        }
        this.doVersionUpdate(null, id, nextVersion, currentVersion, batching, session);
    }
    
    @Override
    public GeneratedValues update(final Object entity, final Object id, final Object rowId, final Object[] values, final Object oldVersion, final Object[] incomingOldValues, final int[] incomingDirtyAttributeIndexes, final boolean hasDirtyCollection, final SharedSessionContractImplementor session) {
        final EntityVersionMapping versionMapping = this.entityPersister().getVersionMapping();
        if (versionMapping != null) {
            final Supplier<GeneratedValues> generatedValuesAccess = this.handlePotentialImplicitForcedVersionIncrement(entity, id, values, oldVersion, incomingDirtyAttributeIndexes, session, versionMapping);
            if (generatedValuesAccess != null) {
                return generatedValuesAccess.get();
            }
        }
        final EntityEntry entry = session.getPersistenceContextInternal().getEntry(entity);
        if (entry == null && !this.entityPersister().isMutable()) {
            throw new IllegalStateException("Updating immutable entity that is not in session yet");
        }
        final int[] preUpdateGeneratedAttributeIndexes = this.preUpdateInMemoryValueGeneration(entity, values, session);
        final int[] dirtyAttributeIndexes = dirtyAttributeIndexes(incomingDirtyAttributeIndexes, preUpdateGeneratedAttributeIndexes);
        boolean[] attributeUpdateability;
        boolean forceDynamicUpdate;
        if (this.entityPersister().getEntityMetamodel().isDynamicUpdate() && dirtyAttributeIndexes != null) {
            attributeUpdateability = this.getPropertiesToUpdate(dirtyAttributeIndexes, hasDirtyCollection);
            forceDynamicUpdate = true;
        }
        else if (!this.isModifiableEntity(entry)) {
            attributeUpdateability = this.getPropertiesToUpdate((dirtyAttributeIndexes == null) ? ArrayHelper.EMPTY_INT_ARRAY : dirtyAttributeIndexes, hasDirtyCollection);
            forceDynamicUpdate = true;
        }
        else if (dirtyAttributeIndexes != null && this.entityPersister().hasUninitializedLazyProperties(entity) && this.entityPersister().hasLazyDirtyFields(dirtyAttributeIndexes)) {
            forceDynamicUpdate = true;
            attributeUpdateability = this.getPropertiesToUpdate(dirtyAttributeIndexes, hasDirtyCollection);
            final boolean[] propertyLaziness = this.entityPersister().getPropertyLaziness();
            for (int i = 0; i < propertyLaziness.length; ++i) {
                if (!propertyLaziness[i]) {
                    attributeUpdateability[i] = true;
                }
            }
        }
        else {
            attributeUpdateability = this.getPropertyUpdateability(entity);
            forceDynamicUpdate = this.entityPersister().hasUninitializedLazyProperties(entity);
        }
        return this.performUpdate(entity, id, rowId, values, oldVersion, incomingOldValues, hasDirtyCollection, session, versionMapping, dirtyAttributeIndexes, attributeUpdateability, forceDynamicUpdate);
    }
    
    protected GeneratedValues performUpdate(final Object entity, final Object id, final Object rowId, final Object[] values, final Object oldVersion, final Object[] incomingOldValues, final boolean hasDirtyCollection, final SharedSessionContractImplementor session, final EntityVersionMapping versionMapping, final int[] dirtyAttributeIndexes, final boolean[] attributeUpdateability, final boolean forceDynamicUpdate) {
        final InclusionChecker dirtinessChecker = (position, attribute) -> isDirty(hasDirtyCollection, versionMapping, dirtyAttributeIndexes, attributeUpdateability, position, attribute, this.entityPersister());
        final InclusionChecker lockingChecker = (position, attribute) -> includedInLock(versionMapping, dirtinessChecker, position, attribute, this.entityPersister());
        final InclusionChecker inclusionChecker = (position, attribute) -> attributeUpdateability[position];
        final UpdateValuesAnalysisImpl valuesAnalysis = this.analyzeUpdateValues(entity, values, oldVersion, incomingOldValues, dirtyAttributeIndexes, inclusionChecker, lockingChecker, dirtinessChecker, rowId, forceDynamicUpdate, session);
        if (valuesAnalysis.tablesNeedingUpdate.isEmpty() && valuesAnalysis.tablesNeedingDynamicUpdate.isEmpty()) {
            return null;
        }
        if (valuesAnalysis.needsDynamicUpdate()) {
            return this.doDynamicUpdate(entity, id, rowId, values, incomingOldValues, dirtinessChecker, valuesAnalysis, session);
        }
        return this.doStaticUpdate(entity, id, rowId, values, incomingOldValues, valuesAnalysis, session);
    }
    
    protected static int[] dirtyAttributeIndexes(final int[] incomingDirtyIndexes, final int[] preUpdateGeneratedIndexes) {
        if (preUpdateGeneratedIndexes.length == 0) {
            return incomingDirtyIndexes;
        }
        return (incomingDirtyIndexes == null) ? preUpdateGeneratedIndexes : ArrayHelper.join(incomingDirtyIndexes, preUpdateGeneratedIndexes);
    }
    
    private static boolean isDirty(final boolean hasDirtyCollection, final EntityVersionMapping versionMapping, final int[] dirtyAttributeIndexes, final boolean[] attributeUpdateability, final int position, final SingularAttributeMapping attribute, final EntityPersister persister) {
        if (!attributeUpdateability[position]) {
            return false;
        }
        if (versionMapping != null && versionMapping.getVersionAttribute() == attribute) {
            return Versioning.isVersionIncrementRequired(dirtyAttributeIndexes, hasDirtyCollection, persister.getPropertyVersionability());
        }
        return dirtyAttributeIndexes == null || ArrayHelper.contains(dirtyAttributeIndexes, position);
    }
    
    private static boolean includedInLock(final EntityVersionMapping versionMapping, final InclusionChecker dirtinessChecker, final int position, final SingularAttributeMapping attribute, final EntityPersister persister) {
        switch (persister.optimisticLockStyle()) {
            case NONE: {
                return false;
            }
            case VERSION: {
                return versionMapping != null && versionMapping.getVersionAttribute() == attribute;
            }
            case ALL: {
                return attribute.getAttributeMetadata().isIncludedInOptimisticLocking();
            }
            case DIRTY: {
                return attribute.getAttributeMetadata().isIncludedInOptimisticLocking() && dirtinessChecker.include(position, attribute);
            }
            default: {
                throw new AssertionFailure("unknown OptimisticLockStyle");
            }
        }
    }
    
    protected Supplier<GeneratedValues> handlePotentialImplicitForcedVersionIncrement(final Object entity, final Object id, final Object[] values, final Object oldVersion, final int[] incomingDirtyAttributeIndexes, final SharedSessionContractImplementor session, final EntityVersionMapping versionMapping) {
        boolean isSimpleVersionUpdate;
        Object newVersion;
        if (incomingDirtyAttributeIndexes != null) {
            if (incomingDirtyAttributeIndexes.length == 1 && versionMapping.getVersionAttribute() == this.entityPersister().getAttributeMapping(incomingDirtyAttributeIndexes[0])) {
                isSimpleVersionUpdate = true;
                newVersion = values[incomingDirtyAttributeIndexes[0]];
            }
            else if (incomingDirtyAttributeIndexes.length == 0 && oldVersion != null) {
                isSimpleVersionUpdate = !versionMapping.areEqual(values[versionMapping.getVersionAttribute().getStateArrayPosition()], oldVersion, session);
                newVersion = values[versionMapping.getVersionAttribute().getStateArrayPosition()];
            }
            else {
                isSimpleVersionUpdate = false;
                newVersion = null;
            }
        }
        else {
            isSimpleVersionUpdate = false;
            newVersion = null;
        }
        if (!isSimpleVersionUpdate) {
            return null;
        }
        assert newVersion != null;
        final GeneratedValues generatedValues = this.doVersionUpdate(entity, id, newVersion, oldVersion, session);
        return () -> generatedValues;
    }
    
    private static boolean isValueGenerated(final Generator generator) {
        return generator != null && generator.generatesOnUpdate() && generator.generatedOnExecution();
    }
    
    private static boolean isValueGenerationInSql(final Generator generator, final Dialect dialect) {
        assert isValueGenerated(generator);
        return ((OnExecutionGenerator)generator).referenceColumnsInSql(dialect);
    }
    
    public boolean[] getPropertyUpdateability(final Object entity) {
        return this.entityPersister().hasUninitializedLazyProperties(entity) ? this.entityPersister().getNonLazyPropertyUpdateability() : this.entityPersister().getPropertyUpdateability();
    }
    
    protected GeneratedValues doVersionUpdate(final Object entity, final Object id, final Object version, final Object oldVersion, final SharedSessionContractImplementor session) {
        return this.doVersionUpdate(entity, id, version, oldVersion, true, session);
    }
    
    protected GeneratedValues doVersionUpdate(final Object entity, final Object id, final Object version, final Object oldVersion, final boolean batching, final SharedSessionContractImplementor session) {
        assert this.versionUpdateGroup != null;
        final EntityTableMapping mutatingTableDetails = (EntityTableMapping)this.versionUpdateGroup.getSingleOperation().getTableDetails();
        final MutationExecutor mutationExecutor = this.updateVersionExecutor(session, this.versionUpdateGroup, false, batching);
        final EntityVersionMapping versionMapping = this.entityPersister().getVersionMapping();
        mutationExecutor.getJdbcValueBindings().bindValue(version, mutatingTableDetails.getTableName(), versionMapping.getSelectionExpression(), ParameterUsage.SET);
        mutatingTableDetails.getKeyMapping().breakDownKeyJdbcValues(id, (jdbcValue, columnMapping) -> mutationExecutor.getJdbcValueBindings().bindValue(jdbcValue, mutatingTableDetails.getTableName(), columnMapping.getColumnName(), ParameterUsage.RESTRICT), session);
        mutationExecutor.getJdbcValueBindings().bindValue(oldVersion, mutatingTableDetails.getTableName(), versionMapping.getSelectionExpression(), ParameterUsage.RESTRICT);
        try {
            return mutationExecutor.execute(entity, null, tableMapping -> tableMapping.getTableName().equals(this.entityPersister().getIdentifierTableName()), (statementDetails, affectedRowCount, batchPosition) -> ModelMutationHelper.identifiedResultsCheck(statementDetails, affectedRowCount, batchPosition, this.entityPersister(), id, this.factory()), session);
        }
        finally {
            mutationExecutor.release();
        }
    }
    
    private int[] preUpdateInMemoryValueGeneration(final Object object, final Object[] newValues, final SharedSessionContractImplementor session) {
        final EntityMetamodel entityMetamodel = this.entityPersister().getEntityMetamodel();
        if (!entityMetamodel.hasPreUpdateGeneratedValues()) {
            return ArrayHelper.EMPTY_INT_ARRAY;
        }
        final Generator[] generators = entityMetamodel.getGenerators();
        if (generators.length != 0) {
            final int[] fieldsPreUpdateNeeded = new int[generators.length];
            int count = 0;
            for (int i = 0; i < generators.length; ++i) {
                final Generator generator = generators[i];
                if (generator != null && !generator.generatedOnExecution(object, session) && generator.generatesOnUpdate()) {
                    newValues[i] = ((BeforeExecutionGenerator)generator).generate(session, object, newValues[i], EventType.UPDATE);
                    this.entityPersister().setPropertyValue(object, i, newValues[i]);
                    fieldsPreUpdateNeeded[count++] = i;
                }
            }
            if (count > 0) {
                return ArrayHelper.trim(fieldsPreUpdateNeeded, count);
            }
        }
        return ArrayHelper.EMPTY_INT_ARRAY;
    }
    
    protected boolean[] getPropertiesToUpdate(final int[] dirtyProperties, final boolean hasDirtyCollection) {
        final boolean[] updateability = this.entityPersister().getPropertyUpdateability();
        if (dirtyProperties == null) {
            return updateability;
        }
        final boolean[] propsToUpdate = new boolean[this.entityPersister().getNumberOfAttributeMappings()];
        for (final int property : dirtyProperties) {
            if (updateability[property]) {
                propsToUpdate[property] = true;
            }
        }
        if (this.entityPersister().isVersioned() && this.entityPersister().getVersionMapping().getVersionAttribute().isUpdateable()) {
            final int versionAttributeIndex = this.entityPersister().getVersionMapping().getVersionAttribute().getStateArrayPosition();
            propsToUpdate[versionAttributeIndex] = (propsToUpdate[versionAttributeIndex] || Versioning.isVersionIncrementRequired(dirtyProperties, hasDirtyCollection, this.entityPersister().getPropertyVersionability()));
        }
        return propsToUpdate;
    }
    
    private UpdateValuesAnalysisImpl analyzeUpdateValues(final Object entity, final Object[] values, final Object oldVersion, final Object[] oldValues, final int[] dirtyAttributeIndexes, final InclusionChecker inclusionChecker, final InclusionChecker lockingChecker, final InclusionChecker dirtinessChecker, final Object rowId, final boolean forceDynamicUpdate, final SharedSessionContractImplementor session) {
        final AbstractEntityPersister persister = this.entityPersister();
        final AttributeMappingsList attributeMappings = persister.getAttributeMappings();
        final UpdateValuesAnalysisImpl analysis = new UpdateValuesAnalysisImpl(values, oldValues, dirtyAttributeIndexes, dirtinessChecker, rowId, forceDynamicUpdate);
        final boolean[] propertyUpdateability = persister.getPropertyUpdateability();
        for (int attributeIndex = 0; attributeIndex < attributeMappings.size(); ++attributeIndex) {
            final AttributeMapping attributeMapping = attributeMappings.get(attributeIndex);
            analysis.startingAttribute(attributeMapping);
            try {
                if (attributeMapping.getJdbcTypeCount() > 0 && attributeMapping instanceof SingularAttributeMapping) {
                    final SingularAttributeMapping asSingularAttributeMapping = (SingularAttributeMapping)attributeMapping;
                    this.processAttribute(entity, analysis, attributeIndex, asSingularAttributeMapping, oldVersion, oldValues, inclusionChecker, lockingChecker, session);
                    if (analysis.currentAttributeAnalysis.getDirtynessStatus() == AttributeAnalysis.DirtynessStatus.DIRTY && !propertyUpdateability[attributeIndex]) {
                        UpdateCoordinatorStandard.LOG.ignoreImmutablePropertyModification(attributeMapping.getAttributeName(), persister.getEntityName());
                    }
                }
            }
            finally {
                analysis.finishedAttribute(attributeMapping);
            }
        }
        return analysis;
    }
    
    private void processAttribute(final Object entity, final UpdateValuesAnalysisImpl analysis, final int attributeIndex, final SingularAttributeMapping attributeMapping, final Object oldVersion, final Object[] oldValues, final InclusionChecker inclusionChecker, final InclusionChecker lockingChecker, final SharedSessionContractImplementor session) {
        final Generator generator = attributeMapping.getGenerator();
        final boolean generated = isValueGenerated(generator);
        final boolean needsDynamicUpdate = generated && session != null && !generator.generatedOnExecution(entity, session);
        final boolean generatedInSql = generated && isValueGenerationInSql(generator, this.dialect);
        if (generatedInSql && !needsDynamicUpdate && !((OnExecutionGenerator)generator).writePropertyValue()) {
            analysis.registerValueGeneratedInSqlNoWrite();
        }
        if (needsDynamicUpdate || generatedInSql || inclusionChecker.include(attributeIndex, attributeMapping)) {
            for (int jdbcTypeCount = attributeMapping.getJdbcTypeCount(), i = 0; i < jdbcTypeCount; ++i) {
                this.processSet(analysis, attributeMapping.getSelectable(i), needsDynamicUpdate);
            }
        }
        if (lockingChecker.include(attributeIndex, attributeMapping)) {
            final Object attributeLockValue = this.attributeLockValue(attributeIndex, attributeMapping, oldVersion, oldValues);
            this.processLock(analysis, attributeMapping, session, attributeLockValue);
        }
    }
    
    private Object attributeLockValue(final int attributeIndex, final SingularAttributeMapping attributeMapping, final Object oldVersion, final Object[] oldValues) {
        if (this.entityPersister().getVersionMapping() != null && this.entityPersister().getVersionMapping().getVersionAttribute() == attributeMapping) {
            return oldVersion;
        }
        return (oldValues == null) ? null : oldValues[attributeIndex];
    }
    
    private void processSet(final UpdateValuesAnalysisImpl analysis, final SelectableMapping selectable, final boolean needsDynamicUpdate) {
        if (selectable != null && !selectable.isFormula() && selectable.isUpdateable()) {
            final EntityTableMapping tableMapping = this.entityPersister().getPhysicalTableMappingForMutation(selectable);
            analysis.registerColumnSet(tableMapping, selectable.getSelectionExpression(), selectable.getWriteExpression());
            if (needsDynamicUpdate) {
                analysis.getTablesNeedingDynamicUpdate().add(tableMapping);
            }
        }
    }
    
    private void processLock(final UpdateValuesAnalysisImpl analysis, final SingularAttributeMapping attributeMapping, final SharedSessionContractImplementor session, final Object attributeLockValue) {
        attributeMapping.decompose(attributeLockValue, 0, analysis, null, (valueIndex, updateAnalysis, noop, jdbcValue, columnMapping) -> {
            if (!columnMapping.isFormula()) {
                final EntityTableMapping tableMapping = this.entityPersister().getPhysicalTableMappingForMutation(columnMapping);
                updateAnalysis.registerColumnOptLock(tableMapping, columnMapping.getSelectionExpression(), jdbcValue);
            }
        }, session);
    }
    
    protected GeneratedValues doStaticUpdate(final Object entity, final Object id, final Object rowId, final Object[] values, final Object[] oldValues, final UpdateValuesAnalysisImpl valuesAnalysis, final SharedSessionContractImplementor session) {
        final MutationExecutor mutationExecutor = this.executor(session, this.staticUpdateGroup, false);
        this.decomposeForUpdate(id, rowId, values, valuesAnalysis, mutationExecutor, this.staticUpdateGroup, (position, attribute) -> AttributeAnalysis.DirtynessStatus.CONSIDER_LIKE_DIRTY, session);
        this.bindPartitionColumnValueBindings(oldValues, session, mutationExecutor.getJdbcValueBindings());
        try {
            final MutationExecutor mutationExecutor2 = mutationExecutor;
            final TableSet tablesNeedingUpdate = valuesAnalysis.tablesNeedingUpdate;
            Objects.requireNonNull(tablesNeedingUpdate);
            return mutationExecutor2.execute(entity, valuesAnalysis, tablesNeedingUpdate::contains, (statementDetails, affectedRowCount, batchPosition) -> ModelMutationHelper.identifiedResultsCheck(statementDetails, affectedRowCount, batchPosition, this.entityPersister(), id, this.factory()), session);
        }
        finally {
            mutationExecutor.release();
        }
    }
    
    protected void decomposeForUpdate(final Object id, final Object rowId, final Object[] values, final UpdateValuesAnalysisImpl valuesAnalysis, final MutationExecutor mutationExecutor, final MutationOperationGroup jdbcOperationGroup, final DirtinessChecker dirtinessChecker, final SharedSessionContractImplementor session) {
        final JdbcValueBindings jdbcValueBindings = mutationExecutor.getJdbcValueBindings();
        for (int position = 0; position < jdbcOperationGroup.getNumberOfOperations(); ++position) {
            final MutationOperation operation = jdbcOperationGroup.getOperation(position);
            final EntityTableMapping tableMapping = (EntityTableMapping)operation.getTableDetails();
            if (valuesAnalysis.tablesNeedingUpdate.contains(tableMapping)) {
                final int[] attributeIndexes = tableMapping.getAttributeIndexes();
                for (int i = 0; i < attributeIndexes.length; ++i) {
                    this.decomposeAttributeForUpdate(values, valuesAnalysis, dirtinessChecker, session, jdbcValueBindings, tableMapping, attributeIndexes[i]);
                }
            }
        }
        for (int position = 0; position < jdbcOperationGroup.getNumberOfOperations(); ++position) {
            final MutationOperation operation = jdbcOperationGroup.getOperation(position);
            final EntityTableMapping tableMapping = (EntityTableMapping)operation.getTableDetails();
            this.breakDownKeyJdbcValues(id, rowId, session, jdbcValueBindings, tableMapping);
        }
    }
    
    private void decomposeAttributeForUpdate(final Object[] values, final UpdateValuesAnalysisImpl valuesAnalysis, final DirtinessChecker dirtinessChecker, final SharedSessionContractImplementor session, final JdbcValueBindings jdbcValueBindings, final EntityTableMapping tableMapping, final int attributeIndex) {
        final AttributeMapping attributeMapping = this.entityPersister().getAttributeMappings().get(attributeIndex);
        if (attributeMapping instanceof SingularAttributeMapping) {
            final AttributeAnalysis attributeAnalysisRef = valuesAnalysis.attributeAnalyses.get(attributeIndex);
            if (!attributeAnalysisRef.isSkipped()) {
                final IncludedAttributeAnalysis attributeAnalysis = (IncludedAttributeAnalysis)attributeAnalysisRef;
                if (attributeAnalysis.includeInSet() && this.includeInSet(dirtinessChecker, attributeIndex, attributeMapping, attributeAnalysis)) {
                    decomposeAttributeMapping(session, jdbcValueBindings, tableMapping, attributeMapping, values[attributeIndex]);
                }
                if (attributeAnalysis.includeInLocking()) {
                    optimisticLock(session, jdbcValueBindings, tableMapping, attributeAnalysis);
                }
            }
        }
    }
    
    private static void optimisticLock(final SharedSessionContractImplementor session, final JdbcValueBindings jdbcValueBindings, final EntityTableMapping tableMapping, final IncludedAttributeAnalysis attributeAnalysis) {
        attributeAnalysis.columnLockingAnalyses.forEach(columnLockingAnalysis -> {
            if (columnLockingAnalysis.getLockValue() != null) {
                jdbcValueBindings.bindValue(columnLockingAnalysis.getLockValue(), tableMapping.getTableName(), columnLockingAnalysis.getReadExpression(), ParameterUsage.RESTRICT);
            }
        });
    }
    
    private static void decomposeAttributeMapping(final SharedSessionContractImplementor session, final JdbcValueBindings jdbcValueBindings, final EntityTableMapping tableMapping, final AttributeMapping attributeMapping, final Object values) {
        attributeMapping.decompose(values, 0, jdbcValueBindings, tableMapping, (valueIndex, bindings, table, jdbcValue, jdbcMapping) -> {
            if (!jdbcMapping.isFormula() && jdbcMapping.isUpdateable()) {
                bindings.bindValue(jdbcValue, table.getTableName(), jdbcMapping.getSelectionExpression(), ParameterUsage.SET);
            }
        }, session);
    }
    
    private boolean includeInSet(final DirtinessChecker dirtinessChecker, final int attributeIndex, final AttributeMapping attributeMapping, final IncludedAttributeAnalysis attributeAnalysis) {
        return !attributeAnalysis.isValueGeneratedInSqlNoWrite() && ((this.entityPersister().isVersioned() && this.entityPersister().getVersionMapping().getVersionAttribute() == attributeMapping) || !this.entityPersister().getEntityMetamodel().isDynamicUpdate() || dirtinessChecker == null || (attributeAnalysis.includeInSet() && dirtinessChecker.isDirty(attributeIndex, attributeMapping).isDirty()));
    }
    
    protected GeneratedValues doDynamicUpdate(final Object entity, final Object id, final Object rowId, final Object[] values, final Object[] oldValues, final InclusionChecker dirtinessChecker, final UpdateValuesAnalysisImpl valuesAnalysis, final SharedSessionContractImplementor session) {
        final MutationOperationGroup dynamicUpdateGroup = this.generateDynamicUpdateGroup(entity, id, rowId, oldValues, valuesAnalysis, session);
        final MutationExecutor mutationExecutor = this.executor(session, dynamicUpdateGroup, true);
        this.decomposeForUpdate(id, rowId, values, valuesAnalysis, mutationExecutor, dynamicUpdateGroup, (attributeIndex, attribute) -> dirtinessChecker.include(attributeIndex, (SingularAttributeMapping)attribute) ? AttributeAnalysis.DirtynessStatus.CONSIDER_LIKE_DIRTY : AttributeAnalysis.DirtynessStatus.NOT_DIRTY, session);
        this.bindPartitionColumnValueBindings(oldValues, session, mutationExecutor.getJdbcValueBindings());
        try {
            return mutationExecutor.execute(entity, valuesAnalysis, tableMapping -> {
                if (tableMapping.isOptional() && !valuesAnalysis.tablesWithNonNullValues.contains(tableMapping)) {
                    return valuesAnalysis.dirtyAttributeIndexes.length > 0;
                }
                else {
                    return valuesAnalysis.tablesNeedingUpdate.contains(tableMapping);
                }
            }, (statementDetails, affectedRowCount, batchPosition) -> ModelMutationHelper.identifiedResultsCheck(statementDetails, affectedRowCount, batchPosition, this.entityPersister(), id, this.factory()), session);
        }
        finally {
            mutationExecutor.release();
        }
    }
    
    private MutationExecutor executor(final SharedSessionContractImplementor session, final MutationOperationGroup group, final boolean dynamicUpdate) {
        return this.mutationExecutorService.createExecutor(this.resolveBatchKeyAccess(dynamicUpdate, session), group, session);
    }
    
    private MutationExecutor updateVersionExecutor(final SharedSessionContractImplementor session, final MutationOperationGroup group, final boolean dynamicUpdate) {
        return this.mutationExecutorService.createExecutor(this.resolveUpdateVersionBatchKeyAccess(dynamicUpdate, session), group, session);
    }
    
    private MutationExecutor updateVersionExecutor(final SharedSessionContractImplementor session, final MutationOperationGroup group, final boolean dynamicUpdate, final boolean batching) {
        if (batching) {
            return this.updateVersionExecutor(session, group, dynamicUpdate);
        }
        return this.mutationExecutorService.createExecutor(NoBatchKeyAccess.INSTANCE, group, session);
    }
    
    protected BatchKeyAccess resolveUpdateVersionBatchKeyAccess(final boolean dynamicUpdate, final SharedSessionContractImplementor session) {
        if (!dynamicUpdate && session.getTransactionCoordinator() != null && session.getTransactionCoordinator().isTransactionActive()) {
            return this::getVersionUpdateBatchkey;
        }
        return NoBatchKeyAccess.INSTANCE;
    }
    
    protected BatchKey getVersionUpdateBatchkey() {
        return this.versionUpdateBatchkey;
    }
    
    protected MutationOperationGroup generateDynamicUpdateGroup(final Object entity, final Object id, final Object rowId, final Object[] oldValues, final UpdateValuesAnalysisImpl valuesAnalysis, final SharedSessionContractImplementor session) {
        final MutationGroupBuilder updateGroupBuilder = new MutationGroupBuilder(MutationType.UPDATE, this.entityPersister());
        this.entityPersister().forEachMutableTable(tableMapping -> {
            final MutatingTableReference tableReference = new MutatingTableReference(tableMapping);
            TableMutationBuilder<?> tableUpdateBuilder;
            if (!valuesAnalysis.tablesNeedingUpdate.contains(tableReference.getTableMapping())) {
                tableUpdateBuilder = new TableUpdateBuilderSkipped(tableReference);
            }
            else {
                tableUpdateBuilder = this.createTableUpdateBuilder(tableMapping);
            }
            updateGroupBuilder.addTableDetailsBuilder(tableUpdateBuilder);
            return;
        });
        this.applyTableUpdateDetails(entity, rowId, updateGroupBuilder, oldValues, valuesAnalysis, (position, attribute) -> valuesAnalysis.getAttributeAnalyses().get(position).getDirtynessStatus(), session);
        return this.createOperationGroup(valuesAnalysis, updateGroupBuilder.buildMutationGroup());
    }
    
    private TableMutationBuilder<?> createTableUpdateBuilder(final EntityTableMapping tableMapping) {
        final GeneratedValuesMutationDelegate delegate = tableMapping.isIdentifierTable() ? this.entityPersister().getUpdateDelegate() : null;
        if (delegate != null) {
            return delegate.createTableMutationBuilder(tableMapping.getInsertExpectation(), this.factory());
        }
        return this.newTableUpdateBuilder(tableMapping);
    }
    
    protected <O extends MutationOperation> AbstractTableUpdateBuilder<O> newTableUpdateBuilder(final EntityTableMapping tableMapping) {
        return new TableUpdateBuilderStandard<O>(this.entityPersister(), tableMapping, this.factory());
    }
    
    private void applyTableUpdateDetails(final Object entity, final Object rowId, final MutationGroupBuilder updateGroupBuilder, final Object[] oldValues, final UpdateValuesAnalysisImpl updateValuesAnalysis, final DirtinessChecker dirtinessChecker, final SharedSessionContractImplementor session) {
        final EntityVersionMapping versionMapping = this.entityPersister().getVersionMapping();
        final AttributeMappingsList attributeMappings = this.entityPersister().getAttributeMappings();
        final boolean[] versionability = this.entityPersister().getPropertyVersionability();
        final OptimisticLockStyle optimisticLockStyle = this.entityPersister().optimisticLockStyle();
        updateGroupBuilder.forEachTableMutationBuilder(builder -> {
            final EntityTableMapping tableMapping = (EntityTableMapping)builder.getMutatingTable().getTableMapping();
            final int[] attributeIndexes = tableMapping.getAttributeIndexes();
            for (int i = 0; i < attributeIndexes.length; ++i) {
                final int attributeIndex = attributeIndexes[i];
                final AttributeMapping attributeMapping = attributeMappings.get(attributeIndex);
                final AttributeAnalysis attributeAnalysis = updateValuesAnalysis.attributeAnalyses.get(attributeIndex);
                if (attributeAnalysis.includeInSet()) {
                    if (!UpdateCoordinatorStandard.$assertionsDisabled && !updateValuesAnalysis.tablesNeedingUpdate.contains(tableMapping) && !updateValuesAnalysis.tablesNeedingDynamicUpdate.contains(tableMapping)) {
                        throw new AssertionError();
                    }
                    else {
                        this.applyAttributeUpdateDetails(entity, updateGroupBuilder, dirtinessChecker, versionMapping, attributeIndex, attributeMapping, (TableUpdateBuilder<?>)builder, session);
                    }
                }
                if (attributeAnalysis.includeInLocking()) {
                    final boolean includeRestriction = includeInRestriction(oldValues, dirtinessChecker, versionMapping, versionability, optimisticLockStyle, attributeIndex, attributeMapping, attributeAnalysis);
                    if (includeRestriction) {
                        applyAttributeLockingDetails(oldValues, session, attributeIndex, attributeMapping, (TableUpdateBuilder<?>)builder);
                    }
                }
            }
            return;
        });
        updateGroupBuilder.forEachTableMutationBuilder(builder -> {
            final EntityTableMapping tableMapping2 = (EntityTableMapping)builder.getMutatingTable().getTableMapping();
            final TableUpdateBuilder<?> tableUpdateBuilder = (TableUpdateBuilder<?>)builder;
            AbstractMutationCoordinator.applyKeyRestriction(rowId, this.entityPersister(), tableUpdateBuilder, tableMapping2);
            this.applyPartitionKeyRestriction(tableUpdateBuilder);
        });
    }
    
    private void applyPartitionKeyRestriction(final TableUpdateBuilder<?> tableUpdateBuilder) {
        final AbstractEntityPersister persister = this.entityPersister();
        if (persister.hasPartitionedSelectionMapping()) {
            final AttributeMappingsList attributeMappings = persister.getAttributeMappings();
            for (int m = 0; m < attributeMappings.size(); ++m) {
                final AttributeMapping attributeMapping = attributeMappings.get(m);
                for (int jdbcTypeCount = attributeMapping.getJdbcTypeCount(), i = 0; i < jdbcTypeCount; ++i) {
                    final SelectableMapping selectableMapping = attributeMapping.getSelectable(i);
                    if (selectableMapping.isPartitioned()) {
                        tableUpdateBuilder.addKeyRestrictionLeniently(selectableMapping);
                    }
                }
            }
        }
    }
    
    private static void applyAttributeLockingDetails(final Object[] oldValues, final SharedSessionContractImplementor session, final int attributeIndex, final AttributeMapping attributeMapping, final TableUpdateBuilder<?> tableUpdateBuilder) {
        if (oldValues == null) {
            tableUpdateBuilder.addOptimisticLockRestrictions(attributeMapping);
        }
        else if (tableUpdateBuilder.getOptimisticLockBindings() != null) {
            attributeMapping.decompose(oldValues[attributeIndex], tableUpdateBuilder.getOptimisticLockBindings(), session);
        }
    }
    
    private static boolean includeInRestriction(final Object[] oldValues, final DirtinessChecker dirtinessChecker, final EntityVersionMapping versionMapping, final boolean[] versionability, final OptimisticLockStyle optimisticLockStyle, final int attributeIndex, final AttributeMapping attributeMapping, final AttributeAnalysis attributeAnalysis) {
        if (optimisticLockStyle == OptimisticLockStyle.VERSION && versionMapping != null && attributeMapping == versionMapping.getVersionAttribute()) {
            return true;
        }
        if (oldValues == null) {
            return false;
        }
        if (optimisticLockStyle == OptimisticLockStyle.ALL) {
            return versionability[attributeIndex];
        }
        return optimisticLockStyle == OptimisticLockStyle.DIRTY && dirtinessChecker != null && versionability[attributeIndex] && attributeAnalysis.includeInLocking() && dirtinessChecker.isDirty(attributeIndex, attributeMapping).isDirty();
    }
    
    private void applyAttributeUpdateDetails(final Object entity, final MutationGroupBuilder updateGroupBuilder, final DirtinessChecker dirtinessChecker, final EntityVersionMapping versionMapping, final int attributeIndex, final AttributeMapping attributeMapping, final TableUpdateBuilder<?> tableUpdateBuilder, final SharedSessionContractImplementor session) {
        final Generator generator = attributeMapping.getGenerator();
        if (isValueGenerated(generator) && ((session == null && generator.generatedOnExecution()) || generator.generatedOnExecution(entity, session)) && isValueGenerationInSql(generator, this.dialect)) {
            this.handleValueGeneration(attributeMapping, updateGroupBuilder, (OnExecutionGenerator)generator);
        }
        else if (versionMapping != null && versionMapping.getVersionAttribute() == attributeMapping) {
            tableUpdateBuilder.addValueColumn(versionMapping.getVersionAttribute());
        }
        else {
            final boolean includeInSet = !this.entityPersister().getEntityMetamodel().isDynamicUpdate() || dirtinessChecker == null || dirtinessChecker.isDirty(attributeIndex, attributeMapping).isDirty();
            if (includeInSet) {
                attributeMapping.forEachUpdatable(tableUpdateBuilder);
            }
        }
    }
    
    private MutationOperationGroup buildStaticUpdateGroup() {
        final UpdateValuesAnalysisImpl valuesAnalysis = this.analyzeUpdateValues(null, null, null, null, null, (index, attribute) -> (isValueGenerated(attribute.getGenerator()) && isValueGenerationInSql(attribute.getGenerator(), this.dialect())) || this.entityPersister().getPropertyUpdateability()[index], (index, attribute) -> {
            switch (this.entityPersister().optimisticLockStyle()) {
                case ALL: {
                    return true;
                }
                case VERSION: {
                    final EntityVersionMapping versionMapping = this.entityPersister().getVersionMapping();
                    return versionMapping != null && attribute == versionMapping.getVersionAttribute();
                }
                default: {
                    return false;
                }
            }
        }, (index, attribute) -> true, "", false, null);
        final MutationGroupBuilder updateGroupBuilder = new MutationGroupBuilder(MutationType.UPDATE, this.entityPersister());
        this.entityPersister().forEachMutableTable(tableMapping -> updateGroupBuilder.addTableDetailsBuilder(this.createTableUpdateBuilder(tableMapping)));
        this.applyTableUpdateDetails(null, "", updateGroupBuilder, null, valuesAnalysis, (position, attribute) -> valuesAnalysis.getAttributeAnalyses().get(position).getDirtynessStatus(), null);
        return this.createOperationGroup(valuesAnalysis, updateGroupBuilder.buildMutationGroup());
    }
    
    private MutationOperationGroup buildVersionUpdateGroup() {
        final EntityVersionMapping versionMapping = this.entityPersister().getVersionMapping();
        if (versionMapping == null) {
            return null;
        }
        final EntityTableMapping identifierTableMapping = this.entityPersister().getIdentifierTableMapping();
        final AbstractTableUpdateBuilder<JdbcMutationOperation> updateBuilder = this.newTableUpdateBuilder(identifierTableMapping);
        updateBuilder.setSqlComment("forced version increment for " + this.entityPersister().getRolePath());
        updateBuilder.addValueColumn(versionMapping);
        updateBuilder.addKeyRestrictionsLeniently(identifierTableMapping.getKeyMapping());
        updateBuilder.addOptimisticLockRestriction(versionMapping);
        this.applyPartitionKeyRestriction(updateBuilder);
        final JdbcMutationOperation jdbcMutation = this.factory().getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory().buildModelMutationTranslator(updateBuilder.buildMutation(), this.factory()).translate(null, MutationQueryOptions.INSTANCE);
        return MutationOperationGroupFactory.singleOperation(MutationType.UPDATE, this.entityPersister(), jdbcMutation);
    }
    
    @Override
    public String toString() {
        return "UpdateCoordinatorStandard(" + this.entityPersister().getEntityName();
    }
    
    static {
        LOG = CoreLogging.messageLogger(AbstractEntityPersister.class);
    }
    
    protected class UpdateValuesAnalysisImpl implements UpdateValuesAnalysis
    {
        private final Object[] values;
        private final int[] dirtyAttributeIndexes;
        private final InclusionChecker dirtinessChecker;
        private final TableSet tablesNeedingUpdate;
        private final TableSet tablesNeedingDynamicUpdate;
        private final TableSet tablesWithNonNullValues;
        private final TableSet tablesWithPreviousNonNullValues;
        private final List<AttributeAnalysis> attributeAnalyses;
        private AttributeAnalysisImplementor currentAttributeAnalysis;
        private boolean dirtyChecked;
        private boolean nullChecked;
        
        public UpdateValuesAnalysisImpl(final Object[] values, final Object[] oldValues, final int[] dirtyAttributeIndexes, final InclusionChecker dirtinessChecker, final Object rowId, final boolean forceDynamicUpdate) {
            this.tablesNeedingUpdate = new TableSet();
            this.tablesNeedingDynamicUpdate = new TableSet();
            this.tablesWithNonNullValues = new TableSet();
            this.tablesWithPreviousNonNullValues = new TableSet();
            this.attributeAnalyses = new ArrayList<AttributeAnalysis>();
            this.dirtyChecked = false;
            this.nullChecked = false;
            this.values = values;
            this.dirtyAttributeIndexes = dirtyAttributeIndexes;
            this.dirtinessChecker = dirtinessChecker;
            UpdateCoordinatorStandard.this.entityPersister().forEachMutableTable(tableMapping -> {
                if (values == null) {
                    this.tablesWithNonNullValues.add(tableMapping);
                }
                else {
                    int i = 0;
                    while (i < tableMapping.getAttributeIndexes().length) {
                        final int attributeIndex = tableMapping.getAttributeIndexes()[i];
                        if (values[attributeIndex] != null) {
                            this.tablesWithNonNullValues.add(tableMapping);
                            break;
                        }
                        else {
                            ++i;
                        }
                    }
                }
                if (dirtyAttributeIndexes == null && tableMapping.hasColumns()) {
                    this.tablesNeedingUpdate.add(tableMapping);
                }
                if (oldValues == null) {
                    this.tablesWithPreviousNonNullValues.add(tableMapping);
                }
                else {
                    int j = 0;
                    while (j < tableMapping.getAttributeIndexes().length) {
                        final int attributeIndex2 = tableMapping.getAttributeIndexes()[j];
                        if (oldValues[attributeIndex2] != null) {
                            this.tablesWithPreviousNonNullValues.add(tableMapping);
                            break;
                        }
                        else {
                            ++j;
                        }
                    }
                }
                if (tableMapping.getUpdateDetails().getCustomSql() == null) {
                    if (forceDynamicUpdate) {
                        this.tablesNeedingDynamicUpdate.add(tableMapping);
                    }
                    else if (dirtyAttributeIndexes != null) {
                        if (UpdateCoordinatorStandard.this.entityPersister().getEntityMetamodel().isDynamicUpdate() || UpdateCoordinatorStandard.this.entityPersister().optimisticLockStyle() == OptimisticLockStyle.DIRTY) {
                            this.tablesNeedingDynamicUpdate.add(tableMapping);
                        }
                        else if (rowId == null && AbstractMutationCoordinator.needsRowId(UpdateCoordinatorStandard.this.entityPersister(), tableMapping)) {
                            this.tablesNeedingDynamicUpdate.add(tableMapping);
                        }
                    }
                }
            });
        }
        
        @Override
        public Object[] getValues() {
            return this.values;
        }
        
        @Override
        public TableSet getTablesNeedingUpdate() {
            return this.tablesNeedingUpdate;
        }
        
        @Override
        public TableSet getTablesWithNonNullValues() {
            return this.tablesWithNonNullValues;
        }
        
        @Override
        public TableSet getTablesWithPreviousNonNullValues() {
            return this.tablesWithPreviousNonNullValues;
        }
        
        @Override
        public List<AttributeAnalysis> getAttributeAnalyses() {
            return this.attributeAnalyses;
        }
        
        public boolean needsDynamicUpdate() {
            return !this.tablesNeedingDynamicUpdate.isEmpty();
        }
        
        @Override
        public TableSet getTablesNeedingDynamicUpdate() {
            return this.tablesNeedingDynamicUpdate;
        }
        
        public void startingAttribute(final AttributeMapping attribute) {
            if (attribute.getJdbcTypeCount() < 1 || !(attribute instanceof SingularAttributeMapping)) {
                this.currentAttributeAnalysis = new SkippedAttributeAnalysis(attribute);
            }
            else {
                this.currentAttributeAnalysis = new IncludedAttributeAnalysis((SingularAttributeMapping)attribute);
                if (this.dirtyAttributeIndexes == null || ArrayHelper.contains(this.dirtyAttributeIndexes, attribute.getStateArrayPosition())) {
                    this.currentAttributeAnalysis.markDirty(this.dirtyAttributeIndexes != null);
                }
            }
            this.attributeAnalyses.add(this.currentAttributeAnalysis);
        }
        
        public void finishedAttribute(final AttributeMapping attribute) {
            assert this.currentAttributeAnalysis.getAttribute() == attribute;
            this.currentAttributeAnalysis = null;
            this.dirtyChecked = false;
            this.nullChecked = false;
        }
        
        public void registerColumnSet(final EntityTableMapping table, final String readExpression, final String writeExpression) {
            final IncludedAttributeAnalysis includedAttributeAnalysis = (IncludedAttributeAnalysis)this.currentAttributeAnalysis;
            includedAttributeAnalysis.columnValueAnalyses.add(new ColumnSetAnalysis(readExpression, writeExpression));
            if (!this.dirtyChecked) {
                final SingularAttributeMapping attribute = includedAttributeAnalysis.attribute;
                if (this.dirtinessChecker.include(attribute.getStateArrayPosition(), attribute)) {
                    this.tablesNeedingUpdate.add(table);
                }
                this.dirtyChecked = true;
            }
            if (this.values != null && !this.nullChecked) {
                final int attributePosition = this.currentAttributeAnalysis.getAttribute().getStateArrayPosition();
                if (this.values[attributePosition] != null) {
                    this.tablesWithNonNullValues.add(table);
                }
                this.nullChecked = true;
            }
        }
        
        public void registerColumnOptLock(final EntityTableMapping table, final String readExpression, final Object lockValue) {
            final IncludedAttributeAnalysis attributeAnalysis = (IncludedAttributeAnalysis)this.currentAttributeAnalysis;
            attributeAnalysis.columnLockingAnalyses.add(new ColumnLockingAnalysis(readExpression, lockValue));
            if (this.dirtyAttributeIndexes != null && lockValue == null) {
                this.tablesNeedingDynamicUpdate.add(table);
            }
        }
        
        public void registerValueGeneratedInSqlNoWrite() {
            final IncludedAttributeAnalysis attributeAnalysis = (IncludedAttributeAnalysis)this.currentAttributeAnalysis;
            attributeAnalysis.setValueGeneratedInSqlNoWrite(true);
        }
    }
    
    private static class SkippedAttributeAnalysis implements AttributeAnalysisImplementor
    {
        private final AttributeMapping attributeMapping;
        
        public SkippedAttributeAnalysis(final AttributeMapping attributeMapping) {
            this.attributeMapping = attributeMapping;
        }
        
        @Override
        public AttributeMapping getAttribute() {
            return this.attributeMapping;
        }
        
        @Override
        public boolean includeInSet() {
            return false;
        }
        
        @Override
        public boolean includeInLocking() {
            return false;
        }
        
        @Override
        public AttributeAnalysis.DirtynessStatus getDirtynessStatus() {
            return AttributeAnalysis.DirtynessStatus.NOT_DIRTY;
        }
        
        @Override
        public void markDirty(final boolean certainty) {
        }
        
        @Override
        public String toString() {
            return String.format(Locale.ROOT, "SkippedAttributeAnalysis(`%s`)", this.attributeMapping.getNavigableRole().getFullPath());
        }
    }
    
    private static class IncludedAttributeAnalysis implements AttributeAnalysisImplementor
    {
        private final SingularAttributeMapping attribute;
        private final List<ColumnSetAnalysis> columnValueAnalyses;
        private final List<ColumnLockingAnalysis> columnLockingAnalyses;
        private AttributeAnalysis.DirtynessStatus dirty;
        private boolean valueGeneratedInSqlNoWrite;
        
        public IncludedAttributeAnalysis(final SingularAttributeMapping attribute) {
            this.dirty = AttributeAnalysis.DirtynessStatus.NOT_DIRTY;
            this.attribute = attribute;
            this.columnValueAnalyses = (List<ColumnSetAnalysis>)CollectionHelper.arrayList(attribute.getJdbcTypeCount());
            this.columnLockingAnalyses = (List<ColumnLockingAnalysis>)CollectionHelper.arrayList(attribute.getJdbcTypeCount());
        }
        
        @Override
        public SingularAttributeMapping getAttribute() {
            return this.attribute;
        }
        
        @Override
        public boolean includeInSet() {
            return !this.columnValueAnalyses.isEmpty();
        }
        
        @Override
        public boolean includeInLocking() {
            return !this.columnLockingAnalyses.isEmpty();
        }
        
        @Override
        public AttributeAnalysis.DirtynessStatus getDirtynessStatus() {
            return this.dirty;
        }
        
        @Internal
        @Override
        public void markDirty(final boolean certain) {
            if (certain) {
                this.dirty = AttributeAnalysis.DirtynessStatus.DIRTY;
            }
            else if (this.dirty == AttributeAnalysis.DirtynessStatus.NOT_DIRTY) {
                this.dirty = AttributeAnalysis.DirtynessStatus.CONSIDER_LIKE_DIRTY;
            }
        }
        
        public boolean isValueGeneratedInSqlNoWrite() {
            return this.valueGeneratedInSqlNoWrite;
        }
        
        public void setValueGeneratedInSqlNoWrite(final boolean valueGeneratedInSqlNoWrite) {
            this.valueGeneratedInSqlNoWrite = valueGeneratedInSqlNoWrite;
        }
        
        @Override
        public String toString() {
            return String.format(Locale.ROOT, "IncludedAttributeAnalysis(`%s`)", this.attribute.getNavigableRole().getFullPath());
        }
    }
    
    private static class ColumnSetAnalysis
    {
        private final String readExpression;
        private final String writeExpression;
        
        public ColumnSetAnalysis(final String readExpression, final String writeExpression) {
            this.readExpression = readExpression;
            this.writeExpression = writeExpression;
        }
        
        public String getReadExpression() {
            return this.readExpression;
        }
        
        public String getWriteExpression() {
            return this.writeExpression;
        }
    }
    
    private static class ColumnLockingAnalysis
    {
        private final String readExpression;
        private final Object lockValue;
        
        public ColumnLockingAnalysis(final String readExpression, final Object lockValue) {
            assert readExpression != null;
            assert !readExpression.equals("?");
            this.readExpression = readExpression;
            this.lockValue = lockValue;
        }
        
        public String getReadExpression() {
            return this.readExpression;
        }
        
        public Object getLockValue() {
            return this.lockValue;
        }
    }
    
    @FunctionalInterface
    protected interface DirtinessChecker
    {
        AttributeAnalysis.DirtynessStatus isDirty(final int p0, final AttributeMapping p1);
    }
    
    @FunctionalInterface
    protected interface InclusionChecker
    {
        boolean include(final int p0, final SingularAttributeMapping p1);
    }
    
    private interface AttributeAnalysisImplementor extends AttributeAnalysis
    {
        void markDirty(final boolean p0);
    }
}
