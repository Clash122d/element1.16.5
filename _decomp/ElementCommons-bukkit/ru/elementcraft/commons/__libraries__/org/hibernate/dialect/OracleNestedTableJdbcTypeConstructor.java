// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeConstructor;

public class OracleNestedTableJdbcTypeConstructor implements JdbcTypeConstructor
{
    @Override
    public JdbcType resolveType(final TypeConfiguration typeConfiguration, final Dialect dialect, final BasicType<?> elementType, final ColumnTypeInformation columnTypeInformation) {
        String typeName = (columnTypeInformation == null) ? null : columnTypeInformation.getTypeName();
        if (typeName == null || typeName.isBlank()) {
            typeName = OracleArrayJdbcType.getTypeName(elementType, dialect);
        }
        return new OracleNestedTableJdbcType(elementType.getJdbcType(), typeName);
    }
    
    @Override
    public JdbcType resolveType(final TypeConfiguration typeConfiguration, final Dialect dialect, final JdbcType elementType, final ColumnTypeInformation columnTypeInformation) {
        String typeName = (columnTypeInformation == null) ? null : columnTypeInformation.getTypeName();
        if (typeName == null || typeName.isBlank()) {
            Integer precision = null;
            Integer scale = null;
            if (columnTypeInformation != null) {
                precision = columnTypeInformation.getColumnSize();
                scale = columnTypeInformation.getDecimalDigits();
            }
            typeName = OracleArrayJdbcType.getTypeName(elementType.getJdbcRecommendedJavaTypeMapping(precision, scale, typeConfiguration), elementType, dialect);
        }
        return new OracleNestedTableJdbcType(elementType, typeName);
    }
    
    @Override
    public int getDefaultSqlTypeCode() {
        return 4000;
    }
}
