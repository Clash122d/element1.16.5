// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityTableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ModelMutationLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.OperationResultChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.TableInclusionChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.MutationExecutor;

public abstract class AbstractMutationExecutor implements MutationExecutor
{
    protected void prepareForNonBatchedWork(final BatchKey batchKey, final SharedSessionContractImplementor session) {
        session.getJdbcCoordinator().conditionallyExecuteBatch(batchKey);
    }
    
    @Override
    public final GeneratedValues execute(final Object modelReference, final ValuesAnalysis valuesAnalysis, final TableInclusionChecker inclusionChecker, final OperationResultChecker resultChecker, final SharedSessionContractImplementor session) {
        final GeneratedValues generatedValues = this.performNonBatchedOperations(modelReference, valuesAnalysis, inclusionChecker, resultChecker, session);
        this.performSelfExecutingOperations(valuesAnalysis, inclusionChecker, session);
        this.performBatchedOperations(valuesAnalysis, inclusionChecker);
        return generatedValues;
    }
    
    protected GeneratedValues performNonBatchedOperations(final Object modelReference, final ValuesAnalysis valuesAnalysis, final TableInclusionChecker inclusionChecker, final OperationResultChecker resultChecker, final SharedSessionContractImplementor session) {
        return null;
    }
    
    protected void performSelfExecutingOperations(final ValuesAnalysis valuesAnalysis, final TableInclusionChecker inclusionChecker, final SharedSessionContractImplementor session) {
    }
    
    protected void performBatchedOperations(final ValuesAnalysis valuesAnalysis, final TableInclusionChecker inclusionChecker) {
    }
    
    protected void performNonBatchedMutation(final PreparedStatementDetails statementDetails, final Object id, final JdbcValueBindings valueBindings, final TableInclusionChecker inclusionChecker, final OperationResultChecker resultChecker, final SharedSessionContractImplementor session) {
        if (statementDetails == null) {
            return;
        }
        final TableMapping tableDetails = statementDetails.getMutatingTableDetails();
        if (inclusionChecker != null && !inclusionChecker.include(tableDetails)) {
            if (ModelMutationLogging.MODEL_MUTATION_LOGGER.isTraceEnabled()) {
                ModelMutationLogging.MODEL_MUTATION_LOGGER.tracef("Skipping execution of secondary insert : %s", tableDetails.getTableName());
            }
            return;
        }
        if (id != null) {
            assert !tableDetails.isIdentifierTable() : "Unsupported identifier table with generated id";
            ((EntityTableMapping)tableDetails).getKeyMapping().breakDownKeyJdbcValues(id, (jdbcValue, columnMapping) -> valueBindings.bindValue(jdbcValue, tableDetails.getTableName(), columnMapping.getColumnName(), ParameterUsage.SET), session);
        }
        session.getJdbcServices().getSqlStatementLogger().logStatement(statementDetails.getSqlString());
        try {
            valueBindings.beforeStatement(statementDetails);
            final int affectedRowCount = session.getJdbcCoordinator().getResultSetReturn().executeUpdate(statementDetails.getStatement(), statementDetails.getSqlString());
            if (affectedRowCount == 0 && tableDetails.isOptional()) {
                return;
            }
            ModelMutationHelper.checkResults(resultChecker, statementDetails, affectedRowCount, -1);
        }
        catch (final SQLException e) {
            throw session.getJdbcServices().getSqlExceptionHelper().convert(e, String.format("Unable to execute mutation PreparedStatement against table `%s`", tableDetails.getTableName()), statementDetails.getSqlString());
        }
        finally {
            if (statementDetails.getStatement() != null) {
                statementDetails.releaseStatement(session);
            }
            valueBindings.afterStatement(tableDetails);
        }
    }
}
