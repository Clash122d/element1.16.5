// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.Binding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import java.sql.SQLException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcValueDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.UnknownParameterException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.BindingGroup;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;

public class JdbcValueBindingsImpl implements JdbcValueBindings
{
    private final MutationType mutationType;
    private final MutationTarget<?> mutationTarget;
    private final JdbcValueDescriptorAccess jdbcValueDescriptorAccess;
    private final SharedSessionContractImplementor session;
    private final Map<String, BindingGroup> bindingGroupMap;
    
    public JdbcValueBindingsImpl(final MutationType mutationType, final MutationTarget<?> mutationTarget, final JdbcValueDescriptorAccess jdbcValueDescriptorAccess, final SharedSessionContractImplementor session) {
        this.bindingGroupMap = new HashMap<String, BindingGroup>();
        this.mutationType = mutationType;
        this.mutationTarget = mutationTarget;
        this.jdbcValueDescriptorAccess = jdbcValueDescriptorAccess;
        this.session = session;
    }
    
    @Override
    public BindingGroup getBindingGroup(final String tableName) {
        return this.bindingGroupMap.get(tableName);
    }
    
    @Override
    public void bindValue(final Object value, final String tableName, final String columnName, final ParameterUsage usage) {
        final JdbcValueDescriptor jdbcValueDescriptor = this.jdbcValueDescriptorAccess.resolveValueDescriptor(tableName, columnName, usage);
        if (jdbcValueDescriptor == null) {
            throw new UnknownParameterException(this.mutationType, this.mutationTarget, tableName, columnName, usage);
        }
        this.resolveBindingGroup(this.jdbcValueDescriptorAccess.resolvePhysicalTableName(tableName)).bindValue(columnName, value, jdbcValueDescriptor);
    }
    
    private BindingGroup resolveBindingGroup(final String tableName) {
        final BindingGroup existing = this.bindingGroupMap.get(tableName);
        if (existing == null) {
            final BindingGroup created = new BindingGroup(tableName);
            this.bindingGroupMap.put(tableName, created);
            return created;
        }
        assert tableName.equals(existing.getTableName());
        return existing;
    }
    
    @Override
    public void beforeStatement(final PreparedStatementDetails statementDetails) {
        final BindingGroup bindingGroup = this.bindingGroupMap.get(statementDetails.getMutatingTableDetails().getTableName());
        if (bindingGroup == null) {
            statementDetails.resolveStatement();
        }
        else {
            bindingGroup.forEachBinding(binding -> {
                try {
                    binding.getValueBinder().bind(statementDetails.resolveStatement(), binding.getValue(), binding.getPosition(), this.session);
                }
                catch (final SQLException e) {
                    throw this.session.getJdbcServices().getSqlExceptionHelper().convert(e, String.format(Locale.ROOT, "Unable to bind parameter #%s - %s", binding.getPosition(), binding.getValue()));
                }
            });
        }
    }
    
    @Override
    public void afterStatement(final TableMapping mutatingTable) {
        final BindingGroup bindingGroup = this.bindingGroupMap.remove(mutatingTable.getTableName());
        if (bindingGroup == null) {
            return;
        }
        bindingGroup.clear();
    }
    
    public interface JdbcValueDescriptorAccess
    {
        default String resolvePhysicalTableName(final String tableName) {
            return tableName;
        }
        
        JdbcValueDescriptor resolveValueDescriptor(final String p0, final String p1, final ParameterUsage p2);
    }
}
