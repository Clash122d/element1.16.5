// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.UnknownParameterException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcValueDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface MutationOperation
{
    MutationType getMutationType();
    
    MutationTarget<?> getMutationTarget();
    
    TableMapping getTableDetails();
    
    JdbcValueDescriptor findValueDescriptor(final String p0, final ParameterUsage p1);
    
    default JdbcValueDescriptor getJdbcValueDescriptor(final String columnName, final ParameterUsage usage) {
        final JdbcValueDescriptor parameterDescriptor = this.findValueDescriptor(columnName, usage);
        if (parameterDescriptor == null) {
            throw new UnknownParameterException(this.getMutationType(), this.getMutationTarget(), this.getTableDetails().getTableName(), columnName, usage);
        }
        return parameterDescriptor;
    }
}
