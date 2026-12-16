// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc;

import java.sql.SQLException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.util.Iterator;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.BindingGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.Binding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameter;
import java.util.List;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.PreparableMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal.PreparedStatementGroupSingleTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal.MutationQueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableDeleteStandard;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ModelMutationLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.UpdateValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.OptionalTableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityTableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityMutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.SelfExecutingUpdateOperation;

public class DeleteOrUpsertOperation implements SelfExecutingUpdateOperation
{
    private final EntityMutationTarget mutationTarget;
    private final EntityTableMapping tableMapping;
    private final UpsertOperation upsertOperation;
    private final OptionalTableUpdate optionalTableUpdate;
    
    public DeleteOrUpsertOperation(final EntityMutationTarget mutationTarget, final EntityTableMapping tableMapping, final UpsertOperation upsertOperation, final OptionalTableUpdate optionalTableUpdate) {
        this.mutationTarget = mutationTarget;
        this.tableMapping = tableMapping;
        this.upsertOperation = upsertOperation;
        this.optionalTableUpdate = optionalTableUpdate;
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
        return this.upsertOperation.findValueDescriptor(columnName, usage);
    }
    
    @Override
    public void performMutation(final JdbcValueBindings jdbcValueBindings, final ValuesAnalysis valuesAnalysis, final SharedSessionContractImplementor session) {
        final UpdateValuesAnalysis analysis = (UpdateValuesAnalysis)valuesAnalysis;
        if (!analysis.getTablesWithNonNullValues().contains(this.tableMapping)) {
            this.performDelete(jdbcValueBindings, session);
        }
        else {
            this.performUpsert(jdbcValueBindings, session);
        }
    }
    
    private void performDelete(final JdbcValueBindings jdbcValueBindings, final SharedSessionContractImplementor session) {
        ModelMutationLogging.MODEL_MUTATION_LOGGER.tracef("#performDelete(%s)", this.tableMapping.getTableName());
        final TableDeleteStandard upsertDeleteAst = new TableDeleteStandard(this.optionalTableUpdate.getMutatingTable(), this.mutationTarget, "upsert delete", this.optionalTableUpdate.getKeyBindings(), Collections.emptyList(), Collections.emptyList());
        final SqlAstTranslator<JdbcDeleteMutation> translator = session.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory().buildModelMutationTranslator((TableMutation<JdbcDeleteMutation>)upsertDeleteAst, session.getFactory());
        final JdbcDeleteMutation upsertDelete = translator.translate(null, MutationQueryOptions.INSTANCE);
        final PreparedStatementGroupSingleTable statementGroup = new PreparedStatementGroupSingleTable(upsertDelete, session);
        final PreparedStatementDetails statementDetails = statementGroup.resolvePreparedStatementDetails(this.tableMapping.getTableName());
        final PreparedStatement upsertDeleteStatement = statementDetails.resolveStatement();
        session.getJdbcServices().getSqlStatementLogger().logStatement(statementDetails.getSqlString());
        this.bindDeleteKeyValues(jdbcValueBindings, this.optionalTableUpdate.getParameters(), statementDetails, session);
        final int rowCount = session.getJdbcCoordinator().getResultSetReturn().executeUpdate(upsertDeleteStatement, statementDetails.getSqlString());
        ModelMutationLogging.MODEL_MUTATION_LOGGER.tracef("`%s` rows upsert-deleted from `%s`", rowCount, this.tableMapping.getTableName());
    }
    
    private void bindDeleteKeyValues(final JdbcValueBindings jdbcValueBindings, final List<ColumnValueParameter> parameters, final PreparedStatementDetails statementDetails, final SharedSessionContractImplementor session) {
        final PreparedStatement statement = statementDetails.resolveStatement();
        final BindingGroup bindingGroup = jdbcValueBindings.getBindingGroup(this.tableMapping.getTableName());
        final Set<Binding> bindings = bindingGroup.getBindings();
        int jdbcBindingPosition = 1;
        for (final Binding binding : bindings) {
            if (binding.getValueDescriptor().getUsage() != ParameterUsage.RESTRICT) {
                continue;
            }
            bindKeyValue(jdbcBindingPosition++, binding, binding.getValueDescriptor(), statement, statementDetails.getSqlString(), this.tableMapping, session);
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
    
    private void performUpsert(final JdbcValueBindings jdbcValueBindings, final SharedSessionContractImplementor session) {
        ModelMutationLogging.MODEL_MUTATION_LOGGER.tracef("#performUpsert(%s)", this.tableMapping.getTableName());
        final PreparedStatementGroupSingleTable statementGroup = new PreparedStatementGroupSingleTable(this.upsertOperation, session);
        final PreparedStatementDetails statementDetails = statementGroup.resolvePreparedStatementDetails(this.tableMapping.getTableName());
        final PreparedStatement updateStatement = statementDetails.resolveStatement();
        session.getJdbcServices().getSqlStatementLogger().logStatement(statementDetails.getSqlString());
        jdbcValueBindings.beforeStatement(statementDetails);
        final int rowCount = session.getJdbcCoordinator().getResultSetReturn().executeUpdate(updateStatement, statementDetails.getSqlString());
        ModelMutationLogging.MODEL_MUTATION_LOGGER.tracef("`%s` rows upserted into `%s`", rowCount, this.tableMapping.getTableName());
    }
}
