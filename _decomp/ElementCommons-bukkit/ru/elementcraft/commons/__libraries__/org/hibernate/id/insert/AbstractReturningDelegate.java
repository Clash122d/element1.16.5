// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.insert;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.PostInsertIdentityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.AbstractGeneratedValuesMutationDelegate;

public abstract class AbstractReturningDelegate extends AbstractGeneratedValuesMutationDelegate implements InsertGeneratedIdentifierDelegate
{
    @Deprecated(forRemoval = true, since = "6.5")
    public AbstractReturningDelegate(final PostInsertIdentityPersister persister) {
        super(persister, EventType.INSERT);
    }
    
    public AbstractReturningDelegate(final EntityPersister persister, final EventType timing, final boolean supportsArbitraryValues, final boolean supportsRowId) {
        super(persister, timing, supportsArbitraryValues, supportsRowId);
    }
    
    @Override
    public GeneratedValues performMutation(final PreparedStatementDetails statementDetails, final JdbcValueBindings valueBindings, final Object entity, final SharedSessionContractImplementor session) {
        session.getJdbcServices().getSqlStatementLogger().logStatement(statementDetails.getSqlString());
        try {
            valueBindings.beforeStatement(statementDetails);
            return this.executeAndExtractReturning(statementDetails.getSqlString(), statementDetails.getStatement(), session);
        }
        finally {
            if (statementDetails.getStatement() != null) {
                statementDetails.releaseStatement(session);
            }
            valueBindings.afterStatement(statementDetails.getMutatingTableDetails());
            session.getJdbcCoordinator().afterStatementExecution();
        }
    }
    
    @Override
    public final GeneratedValues performInsertReturning(final String sql, final SharedSessionContractImplementor session, final Binder binder) {
        try {
            final PreparedStatement insert = this.prepareStatement(sql, session);
            try {
                binder.bindValues(insert);
                return this.executeAndExtractReturning(sql, insert, session);
            }
            finally {
                this.releaseStatement(insert, session);
            }
        }
        catch (final SQLException sqle) {
            throw session.getJdbcServices().getSqlExceptionHelper().convert(sqle, "could not insert: " + MessageHelper.infoString(this.persister), sql);
        }
    }
    
    @Deprecated(forRemoval = true, since = "6.5")
    protected Object executeAndExtract(final String sql, final PreparedStatement preparedStatement, final SharedSessionContractImplementor session) {
        final GeneratedValues generatedValues = this.executeAndExtractReturning(sql, preparedStatement, session);
        return generatedValues.getGeneratedValue(this.persister.getIdentifierMapping());
    }
    
    protected abstract GeneratedValues executeAndExtractReturning(final String p0, final PreparedStatement p1, final SharedSessionContractImplementor p2);
    
    protected void releaseStatement(final PreparedStatement preparedStatement, final SharedSessionContractImplementor session) {
        final JdbcCoordinator jdbcCoordinator = session.getJdbcCoordinator();
        jdbcCoordinator.getLogicalConnection().getResourceRegistry().release(preparedStatement);
        jdbcCoordinator.afterStatementExecution();
    }
}
