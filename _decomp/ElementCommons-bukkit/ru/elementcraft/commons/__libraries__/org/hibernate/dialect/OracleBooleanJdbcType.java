// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BooleanJdbcType;

public class OracleBooleanJdbcType extends BooleanJdbcType
{
    public static final OracleBooleanJdbcType INSTANCE;
    
    @Override
    public String getCheckCondition(final String columnName, final JavaType<?> javaType, final BasicValueConverter<?, ?> converter, final Dialect dialect) {
        return columnName + " in (0,1)";
    }
    
    static {
        INSTANCE = new OracleBooleanJdbcType();
    }
}
