// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal;

import java.util.function.Predicate;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValuesMutationDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.PreparableMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementGroup;

public class PreparedStatementGroupSingleTable implements PreparedStatementGroup
{
    private final PreparableMutationOperation jdbcMutation;
    private final SharedSessionContractImplementor session;
    private final PreparedStatementDetails statementDetails;
    
    public PreparedStatementGroupSingleTable(final PreparableMutationOperation jdbcMutation, final SharedSessionContractImplementor session) {
        this(jdbcMutation, null, session);
    }
    
    public PreparedStatementGroupSingleTable(final PreparableMutationOperation jdbcMutation, final GeneratedValuesMutationDelegate delegate, final SharedSessionContractImplementor session) {
        this.jdbcMutation = jdbcMutation;
        this.statementDetails = ModelMutationHelper.standardPreparation(jdbcMutation, delegate, session);
        this.session = session;
    }
    
    protected TableMapping getMutatingTableDetails() {
        return this.jdbcMutation.getTableDetails();
    }
    
    @Override
    public int getNumberOfStatements() {
        return 1;
    }
    
    @Override
    public int getNumberOfActiveStatements() {
        return (this.statementDetails.getStatement() != null) ? 1 : 0;
    }
    
    @Override
    public PreparedStatementDetails getSingleStatementDetails() {
        return this.statementDetails;
    }
    
    @Override
    public void forEachStatement(final BiConsumer<String, PreparedStatementDetails> action) {
        action.accept(this.getMutatingTableDetails().getTableName(), this.statementDetails);
    }
    
    @Override
    public PreparedStatementDetails getPreparedStatementDetails(final String tableName) {
        if (this.statementDetails == null) {
            return null;
        }
        assert this.getMutatingTableDetails().getTableName().equals(tableName);
        return this.statementDetails;
    }
    
    @Override
    public PreparedStatementDetails resolvePreparedStatementDetails(final String tableName) {
        assert this.getMutatingTableDetails().getTableName().equals(tableName);
        return this.statementDetails;
    }
    
    @Override
    public boolean hasMatching(final Predicate<PreparedStatementDetails> filter) {
        return filter.test(this.statementDetails);
    }
    
    @Override
    public void release() {
        if (this.statementDetails != null) {
            this.statementDetails.releaseStatement(this.session);
        }
    }
}
