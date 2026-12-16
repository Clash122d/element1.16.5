// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation;

import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.TableDetails;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.ColumnValuesTableMutationBuilder;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicEntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableInsertBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.OnExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValuesMutationDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableInsertBuilderStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableMutationBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.MutationGroupBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.MutationExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.TableInclusionChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity.EntityMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.internal.BasicBatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperationGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class InsertCoordinatorStandard extends AbstractMutationCoordinator implements InsertCoordinator
{
    private final MutationOperationGroup staticInsertGroup;
    private final BasicBatchKey batchKey;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    public InsertCoordinatorStandard(final AbstractEntityPersister entityPersister, final SessionFactoryImplementor factory) {
        super(entityPersister, factory);
        if (entityPersister.isIdentifierAssignedByInsert() || entityPersister.hasInsertGeneratedProperties()) {
            this.batchKey = null;
        }
        else {
            this.batchKey = new BasicBatchKey(entityPersister.getEntityName() + "#INSERT", (Expectation)null);
        }
        if (entityPersister.getEntityMetamodel().isDynamicInsert()) {
            this.staticInsertGroup = null;
        }
        else {
            this.staticInsertGroup = this.generateStaticOperationGroup();
        }
    }
    
    @Override
    public MutationOperationGroup getStaticMutationOperationGroup() {
        return this.staticInsertGroup;
    }
    
    @Override
    protected BatchKey getBatchKey() {
        return this.batchKey;
    }
    
    @Override
    public GeneratedValues insert(final Object entity, final Object[] values, final SharedSessionContractImplementor session) {
        return this.coordinateInsert(null, values, entity, session);
    }
    
    @Override
    public GeneratedValues insert(final Object entity, final Object id, final Object[] values, final SharedSessionContractImplementor session) {
        return this.coordinateInsert(id, values, entity, session);
    }
    
    public GeneratedValues coordinateInsert(final Object id, final Object[] values, final Object entity, final SharedSessionContractImplementor session) {
        final boolean needsDynamicInsert = this.preInsertInMemoryValueGeneration(values, entity, session);
        final EntityMetamodel entityMetamodel = this.entityPersister().getEntityMetamodel();
        final boolean forceIdentifierBinding = this.entityPersister().getGenerator().generatedOnExecution() && id != null;
        if (entityMetamodel.isDynamicInsert() || needsDynamicInsert || forceIdentifierBinding) {
            return this.doDynamicInserts(id, values, entity, session, forceIdentifierBinding);
        }
        return this.doStaticInserts(id, values, entity, session);
    }
    
    protected boolean preInsertInMemoryValueGeneration(final Object[] values, final Object entity, final SharedSessionContractImplementor session) {
        final AbstractEntityPersister persister = this.entityPersister();
        final EntityMetamodel entityMetamodel = persister.getEntityMetamodel();
        boolean foundStateDependentGenerator = false;
        if (entityMetamodel.hasPreInsertGeneratedValues()) {
            final Generator[] generators = entityMetamodel.getGenerators();
            for (int i = 0; i < generators.length; ++i) {
                final Generator generator = generators[i];
                if (generator != null && !generator.generatedOnExecution(entity, session) && generator.generatesOnInsert()) {
                    persister.setPropertyValue(entity, i, values[i] = ((BeforeExecutionGenerator)generator).generate(session, entity, values[i], EventType.INSERT));
                    foundStateDependentGenerator = (foundStateDependentGenerator || generator.generatedOnExecution());
                }
            }
        }
        return foundStateDependentGenerator;
    }
    
    protected GeneratedValues doStaticInserts(final Object id, final Object[] values, final Object object, final SharedSessionContractImplementor session) {
        final InsertValuesAnalysis insertValuesAnalysis = new InsertValuesAnalysis(this.entityPersister(), values);
        final TableInclusionChecker tableInclusionChecker = getTableInclusionChecker(insertValuesAnalysis);
        final MutationExecutor mutationExecutor = this.executor(session, this.staticInsertGroup, false);
        this.decomposeForInsert(mutationExecutor, id, values, this.staticInsertGroup, this.entityPersister().getPropertyInsertability(), tableInclusionChecker, session);
        try {
            return mutationExecutor.execute(object, insertValuesAnalysis, tableInclusionChecker, (statementDetails, affectedRowCount, batchPosition) -> {
                statementDetails.getExpectation().verifyOutcome(affectedRowCount, statementDetails.getStatement(), batchPosition, statementDetails.getSqlString());
                return true;
            }, session);
        }
        finally {
            mutationExecutor.release();
        }
    }
    
    protected void decomposeForInsert(final MutationExecutor mutationExecutor, final Object id, final Object[] values, final MutationOperationGroup mutationGroup, final boolean[] propertyInclusions, final TableInclusionChecker tableInclusionChecker, final SharedSessionContractImplementor session) {
        final JdbcValueBindings jdbcValueBindings = mutationExecutor.getJdbcValueBindings();
        final AttributeMappingsList attributeMappings = this.entityPersister().getAttributeMappings();
        for (int position = 0; position < mutationGroup.getNumberOfOperations(); ++position) {
            final MutationOperation operation = mutationGroup.getOperation(position);
            final EntityTableMapping tableDetails = (EntityTableMapping)operation.getTableDetails();
            if (tableInclusionChecker.include(tableDetails)) {
                final int[] attributeIndexes = tableDetails.getAttributeIndexes();
                for (int i = 0; i < attributeIndexes.length; ++i) {
                    final int attributeIndex = attributeIndexes[i];
                    if (propertyInclusions[attributeIndex]) {
                        final AttributeMapping mapping = attributeMappings.get(attributeIndex);
                        this.decomposeAttribute(values[attributeIndex], session, jdbcValueBindings, mapping);
                    }
                }
            }
        }
        if (id == null) {
            assert this.entityPersister().getInsertDelegate() != null;
        }
        else {
            for (int position = 0; position < mutationGroup.getNumberOfOperations(); ++position) {
                final MutationOperation jdbcOperation = mutationGroup.getOperation(position);
                final EntityTableMapping tableDetails = (EntityTableMapping)jdbcOperation.getTableDetails();
                this.breakDownJdbcValue(id, session, jdbcValueBindings, tableDetails);
            }
        }
    }
    
    protected void breakDownJdbcValue(final Object id, final SharedSessionContractImplementor session, final JdbcValueBindings jdbcValueBindings, final EntityTableMapping tableDetails) {
        final String tableName = tableDetails.getTableName();
        tableDetails.getKeyMapping().breakDownKeyJdbcValues(id, (jdbcValue, columnMapping) -> jdbcValueBindings.bindValue(jdbcValue, tableName, columnMapping.getColumnName(), ParameterUsage.SET), session);
    }
    
    protected void decomposeAttribute(final Object value, final SharedSessionContractImplementor session, final JdbcValueBindings jdbcValueBindings, final AttributeMapping mapping) {
        if (!(mapping instanceof PluralAttributeMapping)) {
            mapping.decompose(value, 0, jdbcValueBindings, null, (valueIndex, bindings, noop, jdbcValue, selectableMapping) -> {
                if (selectableMapping.isInsertable()) {
                    bindings.bindValue(jdbcValue, this.entityPersister().physicalTableNameForMutation(selectableMapping), selectableMapping.getSelectionExpression(), ParameterUsage.SET);
                }
            }, session);
        }
    }
    
    protected GeneratedValues doDynamicInserts(final Object id, final Object[] values, final Object object, final SharedSessionContractImplementor session, final boolean forceIdentifierBinding) {
        final boolean[] insertability = this.getPropertiesToInsert(values);
        final MutationOperationGroup insertGroup = this.generateDynamicInsertSqlGroup(insertability, object, session, forceIdentifierBinding);
        final MutationExecutor mutationExecutor = this.executor(session, insertGroup, true);
        final InsertValuesAnalysis insertValuesAnalysis = new InsertValuesAnalysis(this.entityPersister(), values);
        final TableInclusionChecker tableInclusionChecker = getTableInclusionChecker(insertValuesAnalysis);
        this.decomposeForInsert(mutationExecutor, id, values, insertGroup, insertability, tableInclusionChecker, session);
        try {
            return mutationExecutor.execute(object, insertValuesAnalysis, tableInclusionChecker, (statementDetails, affectedRowCount, batchPosition) -> {
                statementDetails.getExpectation().verifyOutcome(affectedRowCount, statementDetails.getStatement(), batchPosition, statementDetails.getSqlString());
                return true;
            }, session);
        }
        finally {
            mutationExecutor.release();
        }
    }
    
    private MutationExecutor executor(final SharedSessionContractImplementor session, final MutationOperationGroup group, final boolean dynamicUpdate) {
        return this.mutationExecutorService.createExecutor(this.resolveBatchKeyAccess(dynamicUpdate, session), group, session);
    }
    
    protected static TableInclusionChecker getTableInclusionChecker(final InsertValuesAnalysis insertValuesAnalysis) {
        return tableMapping -> !tableMapping.isOptional() || insertValuesAnalysis.hasNonNullBindings(tableMapping);
    }
    
    public boolean[] getPropertiesToInsert(final Object[] fields) {
        final boolean[] notNull = new boolean[fields.length];
        final boolean[] insertable = this.entityPersister().getPropertyInsertability();
        for (int i = 0; i < fields.length; ++i) {
            notNull[i] = (insertable[i] && fields[i] != null);
        }
        return notNull;
    }
    
    protected MutationOperationGroup generateDynamicInsertSqlGroup(final boolean[] insertable, final Object object, final SharedSessionContractImplementor session, final boolean forceIdentifierBinding) {
        final MutationGroupBuilder insertGroupBuilder = new MutationGroupBuilder(MutationType.INSERT, this.entityPersister());
        this.entityPersister().forEachMutableTable(tableMapping -> insertGroupBuilder.addTableDetailsBuilder(this.createTableInsertBuilder(tableMapping, forceIdentifierBinding)));
        this.applyTableInsertDetails(insertGroupBuilder, insertable, object, session, forceIdentifierBinding);
        return this.createOperationGroup(null, insertGroupBuilder.buildMutationGroup());
    }
    
    public MutationOperationGroup generateStaticOperationGroup() {
        final MutationGroupBuilder insertGroupBuilder = new MutationGroupBuilder(MutationType.INSERT, this.entityPersister());
        this.entityPersister().forEachMutableTable(tableMapping -> insertGroupBuilder.addTableDetailsBuilder(this.createTableInsertBuilder(tableMapping, false)));
        this.applyTableInsertDetails(insertGroupBuilder, this.entityPersister().getPropertyInsertability(), null, null, false);
        return this.createOperationGroup(null, insertGroupBuilder.buildMutationGroup());
    }
    
    private TableMutationBuilder<?> createTableInsertBuilder(final EntityTableMapping tableMapping, final boolean forceIdentifierBinding) {
        final GeneratedValuesMutationDelegate delegate = this.entityPersister().getInsertDelegate();
        if (tableMapping.isIdentifierTable() && delegate != null && !forceIdentifierBinding) {
            return delegate.createTableMutationBuilder(tableMapping.getInsertExpectation(), this.factory());
        }
        return new TableInsertBuilderStandard(this.entityPersister(), tableMapping, this.factory());
    }
    
    private void applyTableInsertDetails(final MutationGroupBuilder insertGroupBuilder, final boolean[] attributeInclusions, final Object object, final SharedSessionContractImplementor session, final boolean forceIdentifierBinding) {
        final AttributeMappingsList attributeMappings = this.entityPersister().getAttributeMappings();
        insertGroupBuilder.forEachTableMutationBuilder(builder -> {
            final EntityTableMapping tableMapping = (EntityTableMapping)builder.getMutatingTable().getTableMapping();
            if (!InsertCoordinatorStandard.$assertionsDisabled && tableMapping.isInverse()) {
                throw new AssertionError();
            }
            else {
                final int[] attributeIndexes = tableMapping.getAttributeIndexes();
                for (int i = 0; i < attributeIndexes.length; ++i) {
                    final int attributeIndex = attributeIndexes[i];
                    final AttributeMapping attributeMapping = attributeMappings.get(attributeIndex);
                    if (attributeInclusions[attributeIndex]) {
                        attributeMapping.forEachInsertable(insertGroupBuilder);
                    }
                    else {
                        final Generator generator = attributeMapping.getGenerator();
                        if (isValueGenerated(generator)) {
                            if (session != null && !generator.generatedOnExecution(object, session)) {
                                attributeInclusions[attributeIndex] = true;
                                attributeMapping.forEachInsertable(insertGroupBuilder);
                            }
                            else if (isValueGenerationInSql(generator, this.factory().getJdbcServices().getDialect())) {
                                this.handleValueGeneration(attributeMapping, insertGroupBuilder, (OnExecutionGenerator)generator);
                            }
                        }
                    }
                }
                return;
            }
        });
        this.entityPersister().addDiscriminatorToInsertGroup(insertGroupBuilder);
        this.entityPersister().addSoftDeleteToInsertGroup(insertGroupBuilder);
        insertGroupBuilder.forEachTableMutationBuilder(tableMutationBuilder -> {
            final TableInsertBuilder tableInsertBuilder = (TableInsertBuilder)tableMutationBuilder;
            final EntityTableMapping tableMapping2 = (EntityTableMapping)tableInsertBuilder.getMutatingTable().getTableMapping();
            if (tableMapping2.isIdentifierTable() && this.entityPersister().isIdentifierAssignedByInsert() && !forceIdentifierBinding) {
                if (!InsertCoordinatorStandard.$assertionsDisabled && this.entityPersister().getInsertDelegate() == null) {
                    throw new AssertionError();
                }
                else {
                    final OnExecutionGenerator generator2 = (OnExecutionGenerator)this.entityPersister().getGenerator();
                    if (generator2.referenceColumnsInSql(this.dialect())) {
                        final BasicEntityIdentifierMapping identifierMapping = (BasicEntityIdentifierMapping)this.entityPersister().getIdentifierMapping();
                        final String[] columnValues = generator2.getReferencedColumnValues(this.dialect);
                        tableMapping2.getKeyMapping().forEachKeyColumn((i, column) -> tableInsertBuilder.addKeyColumn(column.getColumnName(), columnValues[i], identifierMapping.getJdbcMapping()));
                    }
                }
            }
            else {
                tableMapping2.getKeyMapping();
                final ColumnValuesTableMutationBuilder obj;
                Objects.requireNonNull(obj);
                final EntityTableMapping.KeyMapping keyMapping;
                keyMapping.forEachKeyColumn(obj::addKeyColumn);
            }
        });
    }
    
    private static boolean isValueGenerated(final Generator generator) {
        return generator != null && generator.generatesOnInsert() && generator.generatedOnExecution();
    }
    
    private static boolean isValueGenerationInSql(final Generator generator, final Dialect dialect) {
        assert isValueGenerated(generator);
        return ((OnExecutionGenerator)generator).referenceColumnsInSql(dialect);
    }
    
    @Deprecated
    public BasicBatchKey getInsertBatchKey() {
        return this.batchKey;
    }
    
    public static class InsertValuesAnalysis implements ValuesAnalysis
    {
        private final List<TableMapping> tablesWithNonNullValues;
        
        public InsertValuesAnalysis(final EntityMutationTarget mutationTarget, final Object[] values) {
            this.tablesWithNonNullValues = new ArrayList<TableMapping>();
            mutationTarget.forEachMutableTable(tableMapping -> {
                final int[] tableAttributeIndexes = tableMapping.getAttributeIndexes();
                int i = 0;
                while (i < tableAttributeIndexes.length) {
                    if (values[tableAttributeIndexes[i]] != null) {
                        this.tablesWithNonNullValues.add(tableMapping);
                        break;
                    }
                    else {
                        ++i;
                    }
                }
            });
        }
        
        public boolean hasNonNullBindings(final TableMapping tableMapping) {
            return this.tablesWithNonNullValues.contains(tableMapping);
        }
    }
}
