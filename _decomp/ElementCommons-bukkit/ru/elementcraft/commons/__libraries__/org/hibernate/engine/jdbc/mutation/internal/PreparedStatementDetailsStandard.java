// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal;

import java.sql.SQLException;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.PreparableMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import java.sql.PreparedStatement;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;

public class PreparedStatementDetailsStandard implements PreparedStatementDetails
{
    private final TableMapping mutatingTableDetails;
    private final String sql;
    private final Supplier<PreparedStatement> jdbcStatementCreator;
    private final Expectation expectation;
    private final JdbcServices jdbcServices;
    private PreparedStatement statement;
    
    public PreparedStatementDetailsStandard(final PreparableMutationOperation tableMutation, final Supplier<PreparedStatement> jdbcStatementCreator, final JdbcServices jdbcServices) {
        this(tableMutation, tableMutation.getSqlString(), jdbcStatementCreator, tableMutation.getExpectation(), jdbcServices);
    }
    
    public PreparedStatementDetailsStandard(final PreparableMutationOperation tableMutation, final String sql, final Supplier<PreparedStatement> jdbcStatementCreator, final Expectation expectation, final JdbcServices jdbcServices) {
        this.mutatingTableDetails = tableMutation.getTableDetails();
        this.sql = sql;
        this.jdbcStatementCreator = jdbcStatementCreator;
        this.expectation = expectation;
        this.jdbcServices = jdbcServices;
    }
    
    @Override
    public TableMapping getMutatingTableDetails() {
        return this.mutatingTableDetails;
    }
    
    @Override
    public void releaseStatement(final SharedSessionContractImplementor session) {
        if (this.statement != null) {
            session.getJdbcCoordinator().getLogicalConnection().getResourceRegistry().release(this.statement);
            this.statement = null;
        }
    }
    
    @Override
    public String getSqlString() {
        return this.sql;
    }
    
    @Override
    public PreparedStatement getStatement() {
        return this.statement;
    }
    
    @Override
    public PreparedStatement resolveStatement() {
        if (this.statement == null) {
            this.statement = this.jdbcStatementCreator.get();
            try {
                this.expectation.prepare(this.statement);
            }
            catch (final SQLException e) {
                throw this.jdbcServices.getSqlExceptionHelper().convert(e, "Unable to prepare for expectation", this.sql);
            }
        }
        return this.statement;
    }
    
    @Override
    public Expectation getExpectation() {
        return this.expectation;
    }
    
    @Override
    public String toString() {
        return "PreparedStatementDetails(" + this.sql;
    }
}
