// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.MutationStatementPreparer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.PreparableMutationOperation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValuesMutationDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.TooManyRowsAffectedException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.StaleStateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.StaleObjectStateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.OperationResultChecker;

public class ModelMutationHelper
{
    private ModelMutationHelper() {
    }
    
    public static void checkResults(final OperationResultChecker resultChecker, final PreparedStatementDetails statementDetails, final int affectedRowCount, final int batchPosition) throws SQLException {
        if (resultChecker != null) {
            resultChecker.checkResult(statementDetails, affectedRowCount, batchPosition);
        }
    }
    
    public static boolean identifiedResultsCheck(final PreparedStatementDetails statementDetails, final int affectedRowCount, final int batchPosition, final MutationTarget<?> mutationTarget, final Object id, final SessionFactoryImplementor sessionFactory) {
        try {
            statementDetails.getExpectation().verifyOutcome(affectedRowCount, statementDetails.getStatement(), batchPosition, statementDetails.getSqlString());
        }
        catch (final StaleStateException e) {
            if (!statementDetails.getMutatingTableDetails().isOptional() && affectedRowCount == 0) {
                final StatisticsImplementor statistics = sessionFactory.getStatistics();
                if (statistics.isStatisticsEnabled()) {
                    statistics.optimisticFailure(mutationTarget.getNavigableRole().getFullPath());
                }
                throw new StaleObjectStateException(mutationTarget.getNavigableRole().getFullPath(), id);
            }
            return false;
        }
        catch (final TooManyRowsAffectedException e2) {
            throw new HibernateException(String.format(Locale.ROOT, "Duplicate identifier in table (%s) - %s#%s", statementDetails.getMutatingTableDetails().getTableName(), mutationTarget.getNavigableRole().getFullPath(), id));
        }
        catch (final Throwable t) {
            return false;
        }
        return true;
    }
    
    public static PreparedStatementGroup toPreparedStatementGroup(final MutationType mutationType, final MutationTarget<?> mutationTarget, final GeneratedValuesMutationDelegate delegate, final List<PreparableMutationOperation> mutations, final SharedSessionContractImplementor session) {
        if (mutations == null || mutations.isEmpty()) {
            return PreparedStatementGroupNone.GROUP_OF_NONE;
        }
        if (mutations.size() == 1) {
            return new PreparedStatementGroupSingleTable(mutations.get(0), delegate, session);
        }
        return new PreparedStatementGroupStandard(mutationType, mutationTarget, delegate, mutations, session);
    }
    
    public static PreparedStatementDetails standardPreparation(final PreparableMutationOperation jdbcMutation, final GeneratedValuesMutationDelegate delegate, final SharedSessionContractImplementor session) {
        return new PreparedStatementDetailsStandard(jdbcMutation, () -> (delegate != null) ? delegateStatementPreparation(jdbcMutation, delegate, session) : standardStatementPreparation(jdbcMutation, session), session.getJdbcServices());
    }
    
    public static PreparedStatement delegateStatementPreparation(final PreparableMutationOperation jdbcMutation, final GeneratedValuesMutationDelegate delegate, final SharedSessionContractImplementor session) {
        final PreparedStatement statement = delegate.prepareStatement(jdbcMutation.getSqlString(), session);
        session.getJdbcCoordinator().getLogicalConnection().getResourceRegistry().register(null, statement);
        return statement;
    }
    
    public static PreparedStatement standardStatementPreparation(final PreparableMutationOperation jdbcMutation, final SharedSessionContractImplementor session) {
        final JdbcCoordinator jdbcCoordinator = session.getJdbcCoordinator();
        final MutationStatementPreparer statementPreparer = jdbcCoordinator.getMutationStatementPreparer();
        final PreparedStatement statement = statementPreparer.prepareStatement(jdbcMutation.getSqlString(), jdbcMutation.isCallable());
        session.getJdbcCoordinator().getLogicalConnection().getResourceRegistry().register(null, statement);
        return statement;
    }
}
