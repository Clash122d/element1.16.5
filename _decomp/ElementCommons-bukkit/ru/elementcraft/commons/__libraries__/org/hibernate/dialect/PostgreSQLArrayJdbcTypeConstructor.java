// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeConstructor;

public class PostgreSQLArrayJdbcTypeConstructor implements JdbcTypeConstructor
{
    public static final PostgreSQLArrayJdbcTypeConstructor INSTANCE;
    
    @Override
    public JdbcType resolveType(final TypeConfiguration typeConfiguration, final Dialect dialect, final BasicType<?> elementType, final ColumnTypeInformation columnTypeInformation) {
        return this.resolveType(typeConfiguration, dialect, elementType.getJdbcType(), columnTypeInformation);
    }
    
    @Override
    public JdbcType resolveType(final TypeConfiguration typeConfiguration, final Dialect dialect, final JdbcType elementType, final ColumnTypeInformation columnTypeInformation) {
        return new PostgreSQLArrayJdbcType(elementType);
    }
    
    @Override
    public int getDefaultSqlTypeCode() {
        return 2003;
    }
    
    static {
        INSTANCE = new PostgreSQLArrayJdbcTypeConstructor();
    }
}
