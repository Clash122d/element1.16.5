// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.insert;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.StatementPreparer;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.internal.GeneratedValuesHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.sql.ResultSet;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.PostInsertIdentityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.AbstractGeneratedValuesMutationDelegate;

public abstract class AbstractSelectingDelegate extends AbstractGeneratedValuesMutationDelegate implements InsertGeneratedIdentifierDelegate
{
    @Deprecated(forRemoval = true, since = "6.5")
    protected AbstractSelectingDelegate(final PostInsertIdentityPersister persister) {
        super(persister, EventType.INSERT);
    }
    
    protected AbstractSelectingDelegate(final EntityPersister persister, final EventType timing, final boolean supportsArbitraryValues, final boolean supportsRowId) {
        super(persister, timing, supportsArbitraryValues, supportsRowId);
    }
    
    protected abstract String getSelectSQL();
    
    protected void bindParameters(final Object entity, final PreparedStatement ps, final SharedSessionContractImplementor session) throws SQLException {
    }
    
    @Deprecated(forRemoval = true, since = "6.5")
    protected Object extractGeneratedValues(final ResultSet resultSet, final SharedSessionContractImplementor session) throws SQLException {
        final GeneratedValues generatedValues = this.extractReturningValues(resultSet, session);
        return generatedValues.getGeneratedValue(this.persister.getIdentifierMapping());
    }
    
    private GeneratedValues extractReturningValues(final ResultSet resultSet, final SharedSessionContractImplementor session) throws SQLException {
        return GeneratedValuesHelper.getGeneratedValues(resultSet, this.persister, this.getTiming(), session);
    }
    
    @Override
    public PreparedStatement prepareStatement(final String insertSql, final SharedSessionContractImplementor session) {
        return session.getJdbcCoordinator().getMutationStatementPreparer().prepareStatement(insertSql, 2);
    }
    
    @Override
    public GeneratedValues performMutation(final PreparedStatementDetails statementDetails, final JdbcValueBindings jdbcValueBindings, final Object entity, final SharedSessionContractImplementor session) {
        final JdbcCoordinator jdbcCoordinator = session.getJdbcCoordinator();
        final JdbcServices jdbcServices = session.getJdbcServices();
        jdbcServices.getSqlStatementLogger().logStatement(statementDetails.getSqlString());
        try {
            jdbcValueBindings.beforeStatement(statementDetails);
            jdbcCoordinator.getResultSetReturn().executeUpdate(statementDetails.resolveStatement(), statementDetails.getSqlString());
        }
        finally {
            if (statementDetails.getStatement() != null) {
                statementDetails.releaseStatement(session);
            }
            jdbcValueBindings.afterStatement(statementDetails.getMutatingTableDetails());
            session.getJdbcCoordinator().afterStatementExecution();
        }
        final String idSelectSql = this.getSelectSQL();
        final PreparedStatement idSelect = jdbcCoordinator.getStatementPreparer().prepareStatement(idSelectSql);
        try {
            this.bindParameters(entity, idSelect, session);
            final ResultSet resultSet = session.getJdbcCoordinator().getResultSetReturn().extract(idSelect, idSelectSql);
            try {
                return this.extractReturningValues(resultSet, session);
            }
            catch (final SQLException e) {
                throw jdbcServices.getSqlExceptionHelper().convert(e, "Unable to execute post-insert id selection query", idSelectSql);
            }
            finally {
                session.getJdbcCoordinator().getLogicalConnection().getResourceRegistry().release(idSelect);
                session.getJdbcCoordinator().afterStatementExecution();
            }
        }
        catch (final SQLException e2) {
            throw jdbcServices.getSqlExceptionHelper().convert(e2, "Unable to bind parameters for post-insert id selection query", idSelectSql);
        }
    }
    
    @Override
    public final GeneratedValues performInsertReturning(final String sql, final SharedSessionContractImplementor session, final Binder binder) {
        final JdbcCoordinator jdbcCoordinator = session.getJdbcCoordinator();
        final StatementPreparer statementPreparer = jdbcCoordinator.getStatementPreparer();
        try {
            final PreparedStatement insert = statementPreparer.prepareStatement(sql, 2);
            try {
                binder.bindValues(insert);
                jdbcCoordinator.getResultSetReturn().executeUpdate(insert, sql);
            }
            finally {
                jdbcCoordinator.getLogicalConnection().getResourceRegistry().release(insert);
                jdbcCoordinator.afterStatementExecution();
            }
        }
        catch (final SQLException sqle) {
            throw session.getJdbcServices().getSqlExceptionHelper().convert(sqle, "could not insert: " + MessageHelper.infoString(this.persister), sql);
        }
        final String selectSQL = this.getSelectSQL();
        try {
            final PreparedStatement idSelect = statementPreparer.prepareStatement(selectSQL, false);
            try {
                this.bindParameters(binder.getEntity(), idSelect, session);
                final ResultSet resultSet = jdbcCoordinator.getResultSetReturn().extract(idSelect, selectSQL);
                try {
                    return this.extractReturningValues(resultSet, session);
                }
                finally {
                    jdbcCoordinator.getLogicalConnection().getResourceRegistry().release(resultSet, idSelect);
                }
            }
            finally {
                jdbcCoordinator.getLogicalConnection().getResourceRegistry().release(idSelect);
                jdbcCoordinator.afterStatementExecution();
            }
        }
        catch (final SQLException sqle2) {
            throw session.getJdbcServices().getSqlExceptionHelper().convert(sqle2, "could not retrieve generated id after insert: " + MessageHelper.infoString(this.persister), selectSQL);
        }
    }
}
