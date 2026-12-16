// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;

public interface JdbcValueDescriptor
{
    String getColumnName();
    
    ParameterUsage getUsage();
    
    int getJdbcPosition();
    
    JdbcMapping getJdbcMapping();
    
    default boolean matches(final String columnName, final ParameterUsage usage) {
        return this.getColumnName().equals(columnName) && this.getUsage() == usage;
    }
}
