// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public interface JdbcTypeConstructor
{
    default JdbcType resolveType(final TypeConfiguration typeConfiguration, final Dialect dialect, final BasicType<?> elementType, final ColumnTypeInformation columnTypeInformation) {
        return this.resolveType(typeConfiguration, dialect, elementType.getJdbcType(), columnTypeInformation);
    }
    
    JdbcType resolveType(final TypeConfiguration p0, final Dialect p1, final JdbcType p2, final ColumnTypeInformation p3);
    
    int getDefaultSqlTypeCode();
}
