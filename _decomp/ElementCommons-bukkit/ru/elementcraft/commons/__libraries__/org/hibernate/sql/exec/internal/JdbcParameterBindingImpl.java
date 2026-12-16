// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinding;

public class JdbcParameterBindingImpl implements JdbcParameterBinding
{
    private final JdbcMapping jdbcMapping;
    private final Object bindValue;
    
    public JdbcParameterBindingImpl(final JdbcMapping jdbcMapping, final Object bindValue) {
        assert !(!jdbcMapping.getJdbcJavaType().isInstance(bindValue)) : String.format(Locale.ROOT, "Unexpected value type (expected : %s) : %s (%s)", jdbcMapping.getJdbcJavaType().getJavaTypeClass().getName(), bindValue, bindValue.getClass().getName());
        this.jdbcMapping = jdbcMapping;
        this.bindValue = bindValue;
    }
    
    @Override
    public JdbcMapping getBindType() {
        return this.jdbcMapping;
    }
    
    @Override
    public Object getBindValue() {
        return this.bindValue;
    }
}
