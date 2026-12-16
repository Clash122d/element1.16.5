// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.MutationStatementPreparer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableInsertStandard;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableInsertCustomSql;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal.PreparedStatementGroupSingleTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal.MutationQueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableDeleteStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableDeleteCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.util.Iterator;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.BindingGroup;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.Binding;
import java.util.Locale;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.PreparableMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ModelMutationLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.UpdateValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal.JdbcValueDescriptorImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.OptionalTableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityTableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityMutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.SelfExecutingUpdateOperation;

public class OptionalTableUpdateOperation implements SelfExecutingUpdateOperation
{
    private final EntityMutationTarget mutationTarget;
    private final EntityTableMapping tableMapping;
    private final Expectation expectation;
    private final List<ColumnValueBinding> valueBindings;
    private final List<ColumnValueBinding> keyBindings;
    private final List<ColumnValueBinding> optimisticLockBindings;
    private final List<ColumnValueParameter> parameters;
    private final List<JdbcValueDescriptor> jdbcValueDescriptors;
    
    public OptionalTableUpdateOperation(final MutationTarget<?> mutationTarget, final OptionalTableUpdate upsert, final SessionFactoryImplementor factory) {
        this.mutationTarget = (EntityMutationTarget)mutationTarget;
        this.tableMapping = (EntityTableMapping)upsert.getMutatingTable().getTableMapping();
        this.expectation = upsert.getExpectation();
        this.valueBindings = upsert.getValueBindings();
        this.keyBindings = upsert.getKeyBindings();
        this.optimisticLockBindings = upsert.getOptimisticLockBindings();
        this.parameters = upsert.getParameters();
        this.jdbcValueDescriptors = (List<JdbcValueDescriptor>)CollectionHelper.arrayList(this.parameters.size());
        for (int i = 0; i < this.parameters.size(); ++i) {
            final ColumnValueParameter valueParameter = this.parameters.get(i);
            this.jdbcValueDescriptors.add(new JdbcValueDescriptorImpl(valueParameter, i + 1));
        }
    }
    
    @Override
    public MutationType getMutationType() {
        return MutationType.UPDATE;
    }
    
    @Override
    public MutationTarget<?> getMutationTarget() {
        return this.mutationTarget;
    }
    
    @Override
    public TableMapping getTableDetails() {
        return this.tableMapping;
    }
    
    @Override
    public JdbcValueDescriptor findValueDescriptor(final String columnName, final ParameterUsage usage) {
        for (int i = 0; i < this.jdbcValueDescriptors.size(); ++i) {
            final JdbcValueDescriptor descriptor = this.jdbcValueDescriptors.get(i);
            if (descriptor.getColumnName().equals(columnName) && descriptor.getUsage() == usage) {
                return descriptor;
            }
        }
        return null;
    }
    
    @Override
    public void performMutation(final JdbcValueBindings jdbcValueBindings, final ValuesAnalysis incomingValuesAnalysis, final SharedSessionContractImplementor session) {
        final UpdateValuesAnalysis valuesAnalysis = (UpdateValuesAnalysis)incomingValuesAnalysis;
        if (!valuesAnalysis.getTablesNeedingUpdate().contains(this.tableMapping) && !valuesAnalysis.getTablesNeedingDynamicUpdate().contains(this.tableMapping)) {
            return;
        }
        try {
            if (!valuesAnalysis.getTablesWithNonNullValues().contains(this.tableMapping)) {
                if (valuesAnalysis.getTablesWithPreviousNonNullValues().contains(this.tableMapping)) {
                    this.performDelete(jdbcValueBindings, session);
                }
            }
            else {
                final boolean wasUpdated = valuesAnalysis.getTablesWithPreviousNonNullValues().contains(this.tableMapping) && this.performUpdate(jdbcValueBindings, session);
                if (!wasUpdated) {
                    ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Upsert update altered no rows - inserting : %s", this.tableMapping.getTableName());
                    this.performInsert(jdbcValueBindings, session);
                }
            }
        }
        finally {
            jdbcValueBindings.afterStatement(this.tableMapping);
        }
    }
    
    private void performDelete(final JdbcValueBindings jdbcValueBindings, final SharedSessionContractImplementor session) {
        final JdbcDeleteMutation jdbcDelete = this.createJdbcDelete(session);
        final PreparedStatement deleteStatement = createStatementDetails(jdbcDelete, session);
        session.getJdbcServices().getSqlStatementLogger().logStatement(jdbcDelete.getSqlString());
        this.bindKeyValues(jdbcValueBindings, deleteStatement, jdbcDelete, session);
        session.getJdbcCoordinator().getResultSetReturn().executeUpdate(deleteStatement, jdbcDelete.getSqlString());
    }
    
    private void bindKeyValues(final JdbcValueBindings jdbcValueBindings, final PreparedStatement statement, final JdbcDeleteMutation jdbcDelete, final SharedSessionContractImplementor session) {
        final BindingGroup bindingGroup = jdbcValueBindings.getBindingGroup(this.tableMapping.getTableName());
        if (bindingGroup == null) {
            throw new IllegalStateException(String.format(Locale.ROOT, "No value bindings for table on insert : %s", this.tableMapping.getTableName()));
        }
        int jdbcBindingPosition = 1;
        boolean foundKeyBindings = false;
        final Set<Binding> bindings = bindingGroup.getBindings();
        final Iterator<ColumnValueBinding> keyBindingsItr = this.keyBindings.iterator();
    Label_0227:
        for (final Binding binding : bindings) {
            final JdbcValueDescriptor valueDescriptor = this.jdbcValueDescriptors.get(binding.getPosition() - 1);
            if (valueDescriptor.getUsage() != ParameterUsage.RESTRICT) {
                continue;
            }
            while (keyBindingsItr.hasNext()) {
                final ColumnValueBinding valueBinding = keyBindingsItr.next();
                if (Objects.equals(valueBinding.getColumnReference().getColumnExpression(), binding.getColumnName())) {
                    foundKeyBindings = true;
                    bindKeyValue(jdbcBindingPosition++, binding, valueDescriptor, statement, jdbcDelete.getSqlString(), this.tableMapping, session);
                    break;
                }
                if (foundKeyBindings) {
                    break Label_0227;
                }
            }
        }
    }
    
    private static void bindKeyValue(final int jdbcPosition, final Binding binding, final JdbcValueDescriptor valueDescriptor, final PreparedStatement statement, final String sql, final EntityTableMapping tableMapping, final SharedSessionContractImplementor session) {
        try {
            binding.getValueBinder().bind(statement, binding.getValue(), jdbcPosition, session);
        }
        catch (final SQLException e) {
            throw session.getJdbcServices().getSqlExceptionHelper().convert(e, String.format(Locale.ROOT, "Unable to bind parameter for upsert insert : %s.%s", tableMapping.getTableName(), valueDescriptor.getColumnName()), sql);
        }
    }
    
    private JdbcDeleteMutation createJdbcDelete(final SharedSessionContractImplementor session) {
        TableDelete tableDelete;
        if (this.tableMapping.getDeleteDetails() != null && this.tableMapping.getDeleteDetails().getCustomSql() != null) {
            tableDelete = new TableDeleteCustomSql(new MutatingTableReference(this.tableMapping), this.getMutationTarget(), "upsert delete for " + this.mutationTarget.getRolePath(), this.keyBindings, this.optimisticLockBindings, this.parameters);
        }
        else {
            tableDelete = new TableDeleteStandard(new MutatingTableReference(this.tableMapping), this.getMutationTarget(), "upsert delete for " + this.mutationTarget.getRolePath(), this.keyBindings, this.optimisticLockBindings, this.parameters);
        }
        final SessionFactoryImplementor factory = session.getSessionFactory();
        final SqlAstTranslatorFactory sqlAstTranslatorFactory = factory.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory();
        final SqlAstTranslator<JdbcDeleteMutation> translator = sqlAstTranslatorFactory.buildModelMutationTranslator((TableMutation<JdbcDeleteMutation>)tableDelete, factory);
        return translator.translate(null, MutationQueryOptions.INSTANCE);
    }
    
    private boolean performUpdate(final JdbcValueBindings jdbcValueBindings, final SharedSessionContractImplementor session) {
        ModelMutationLogging.MODEL_MUTATION_LOGGER.tracef("#performUpdate(%s)", this.tableMapping.getTableName());
        TableUpdate<JdbcMutationOperation> tableUpdate;
        if (this.tableMapping.getUpdateDetails() != null && this.tableMapping.getUpdateDetails().getCustomSql() != null) {
            tableUpdate = new TableUpdateCustomSql(new MutatingTableReference(this.tableMapping), (MutationTarget<?>)this.mutationTarget, "upsert update for " + this.mutationTarget.getRolePath(), this.valueBindings, this.keyBindings, this.optimisticLockBindings, this.parameters);
        }
        else {
            tableUpdate = new TableUpdateStandard(new MutatingTableReference(this.tableMapping), (MutationTarget<?>)this.mutationTarget, "upsert update for " + this.mutationTarget.getRolePath(), this.valueBindings, this.keyBindings, this.optimisticLockBindings, this.parameters);
        }
        final SqlAstTranslator<JdbcMutationOperation> translator = session.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory().buildModelMutationTranslator(tableUpdate, session.getFactory());
        final JdbcMutationOperation jdbcUpdate = translator.translate(null, MutationQueryOptions.INSTANCE);
        final PreparedStatementGroupSingleTable statementGroup = new PreparedStatementGroupSingleTable(jdbcUpdate, session);
        final PreparedStatementDetails statementDetails = statementGroup.resolvePreparedStatementDetails(this.tableMapping.getTableName());
        try {
            final PreparedStatement updateStatement = statementDetails.resolveStatement();
            session.getJdbcServices().getSqlStatementLogger().logStatement(statementDetails.getSqlString());
            jdbcValueBindings.beforeStatement(statementDetails);
            final int rowCount = session.getJdbcCoordinator().getResultSetReturn().executeUpdate(updateStatement, statementDetails.getSqlString());
            if (rowCount == 0) {
                return false;
            }
            this.expectation.verifyOutcome(rowCount, updateStatement, -1, statementDetails.getSqlString());
            return true;
        }
        catch (final SQLException e) {
            throw session.getJdbcServices().getSqlExceptionHelper().convert(e, "Unable to execute mutation PreparedStatement against table `" + this.tableMapping.getTableName(), statementDetails.getSqlString());
        }
    }
    
    private void performInsert(final JdbcValueBindings jdbcValueBindings, final SharedSessionContractImplementor session) {
        final JdbcInsertMutation jdbcInsert = this.createJdbcInsert(session);
        final PreparedStatement insertStatement = createStatementDetails(jdbcInsert, session);
        try {
            session.getJdbcServices().getSqlStatementLogger().logStatement(jdbcInsert.getSqlString());
            final BindingGroup bindingGroup = jdbcValueBindings.getBindingGroup(this.tableMapping.getTableName());
            if (bindingGroup != null) {
                bindingGroup.forEachBinding(binding -> {
                    if (binding.getPosition() <= jdbcInsert.getParameterBinders().size()) {
                        try {
                            binding.getValueBinder().bind(insertStatement, binding.getValue(), binding.getPosition(), session);
                        }
                        catch (final SQLException e) {
                            throw session.getJdbcServices().getSqlExceptionHelper().convert(e, "Unable to bind parameter for upsert insert", jdbcInsert.getSqlString());
                        }
                    }
                    return;
                });
            }
            session.getJdbcCoordinator().getResultSetReturn().executeUpdate(insertStatement, jdbcInsert.getSqlString());
        }
        finally {
            session.getJdbcCoordinator().getLogicalConnection().getResourceRegistry().release(insertStatement);
        }
    }
    
    private JdbcInsertMutation createJdbcInsert(final SharedSessionContractImplementor session) {
        TableInsert tableInsert;
        if (this.tableMapping.getInsertDetails() != null && this.tableMapping.getInsertDetails().getCustomSql() != null) {
            tableInsert = new TableInsertCustomSql(new MutatingTableReference(this.tableMapping), this.getMutationTarget(), CollectionHelper.combine(this.valueBindings, this.keyBindings), this.parameters);
        }
        else {
            tableInsert = new TableInsertStandard(new MutatingTableReference(this.tableMapping), this.getMutationTarget(), CollectionHelper.combine(this.valueBindings, this.keyBindings), Collections.emptyList(), this.parameters);
        }
        final SessionFactoryImplementor factory = session.getSessionFactory();
        final SqlAstTranslatorFactory sqlAstTranslatorFactory = factory.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory();
        final SqlAstTranslator<JdbcInsertMutation> translator = sqlAstTranslatorFactory.buildModelMutationTranslator((TableMutation<JdbcInsertMutation>)tableInsert, factory);
        return translator.translate(null, MutationQueryOptions.INSTANCE);
    }
    
    private static PreparedStatement createStatementDetails(final PreparableMutationOperation operation, final SharedSessionContractImplementor session) {
        final JdbcCoordinator jdbcCoordinator = session.getJdbcCoordinator();
        final MutationStatementPreparer statementPreparer = jdbcCoordinator.getMutationStatementPreparer();
        final PreparedStatement statement = statementPreparer.prepareStatement(operation.getSqlString(), false);
        session.getJdbcCoordinator().getLogicalConnection().getResourceRegistry().register(null, statement);
        return statement;
    }
    
    @Override
    public String toString() {
        return "OptionalTableUpdateOperation(" + this.tableMapping;
    }
}
