// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal.JdbcValueDescriptorImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;

public abstract class AbstractJdbcMutation implements JdbcMutationOperation
{
    private final TableMapping tableDetails;
    private final MutationTarget<?> mutationTarget;
    private final String sql;
    private final boolean callable;
    private final Expectation expectation;
    private final List<JdbcValueDescriptor> jdbcValueDescriptors;
    private final List<? extends JdbcParameterBinder> parameterBinders;
    
    public AbstractJdbcMutation(final TableMapping tableDetails, final MutationTarget<?> mutationTarget, final String sql, final boolean callable, final Expectation expectation, final List<? extends JdbcParameterBinder> parameterBinders) {
        this.tableDetails = tableDetails;
        this.mutationTarget = mutationTarget;
        this.sql = sql;
        this.callable = callable;
        this.expectation = expectation;
        this.parameterBinders = parameterBinders;
        this.jdbcValueDescriptors = (List<JdbcValueDescriptor>)CollectionHelper.arrayList(parameterBinders.size());
        for (int i = 0; i < parameterBinders.size(); ++i) {
            final JdbcValueDescriptorImpl parameterDescriptor = new JdbcValueDescriptorImpl((JdbcParameterBinder)parameterBinders.get(i), expectation.getNumberOfParametersUsed() + i + 1);
            this.jdbcValueDescriptors.add(parameterDescriptor);
        }
    }
    
    @Override
    public TableMapping getTableDetails() {
        return this.tableDetails;
    }
    
    @Override
    public MutationTarget<?> getMutationTarget() {
        return this.mutationTarget;
    }
    
    @Override
    public String getSqlString() {
        return this.sql;
    }
    
    @Override
    public List<JdbcParameterBinder> getParameterBinders() {
        return (List<JdbcParameterBinder>)this.parameterBinders;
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
    public boolean isCallable() {
        return this.callable;
    }
    
    @Override
    public Expectation getExpectation() {
        return this.expectation;
    }
}
