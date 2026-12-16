// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcValueDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.PreparableMutationOperation;

public abstract class AbstractSingleMutationExecutor extends AbstractMutationExecutor implements JdbcValueBindingsImpl.JdbcValueDescriptorAccess
{
    private final PreparableMutationOperation mutationOperation;
    private final JdbcValueBindingsImpl valueBindings;
    
    public AbstractSingleMutationExecutor(final PreparableMutationOperation mutationOperation, final SharedSessionContractImplementor session) {
        this.mutationOperation = mutationOperation;
        this.valueBindings = new JdbcValueBindingsImpl(mutationOperation.getMutationType(), mutationOperation.getMutationTarget(), this, session);
    }
    
    protected PreparableMutationOperation getMutationOperation() {
        return this.mutationOperation;
    }
    
    protected abstract PreparedStatementGroupSingleTable getStatementGroup();
    
    @Override
    public PreparedStatementDetails getPreparedStatementDetails(final String tableName) {
        final PreparedStatementDetails statementDetails = this.getStatementGroup().getSingleStatementDetails();
        assert statementDetails.getMutatingTableDetails().getTableName().equals(tableName);
        return statementDetails;
    }
    
    @Override
    public String resolvePhysicalTableName(final String tableName) {
        return this.mutationOperation.getTableDetails().getTableName();
    }
    
    @Override
    public JdbcValueDescriptor resolveValueDescriptor(final String tableName, final String columnName, final ParameterUsage usage) {
        assert this.mutationOperation.getTableDetails().containsTableName(tableName) : String.format(Locale.ROOT, "table names did not match : `%s` & `%s`", tableName, this.mutationOperation.getTableDetails().getTableName());
        return this.mutationOperation.findValueDescriptor(columnName, usage);
    }
    
    @Override
    public JdbcValueBindings getJdbcValueBindings() {
        return this.valueBindings;
    }
}
