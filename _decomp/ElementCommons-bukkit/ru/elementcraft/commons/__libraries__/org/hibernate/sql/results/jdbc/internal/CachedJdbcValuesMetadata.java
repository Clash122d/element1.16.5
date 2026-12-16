// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;

public final class CachedJdbcValuesMetadata implements JdbcValuesMetadata, Serializable
{
    private final String[] columnNames;
    private final BasicType<?>[] types;
    
    public CachedJdbcValuesMetadata(final String[] columnNames, final BasicType<?>[] types) {
        this.columnNames = columnNames;
        this.types = types;
    }
    
    @Override
    public int getColumnCount() {
        return this.columnNames.length;
    }
    
    @Override
    public int resolveColumnPosition(final String columnName) {
        final int position = ArrayHelper.indexOf(this.columnNames, columnName) + 1;
        if (position == 0) {
            throw new IllegalStateException("Unexpected resolving of unavailable column: " + columnName);
        }
        return position;
    }
    
    @Override
    public String resolveColumnName(final int position) {
        final String name = this.columnNames[position - 1];
        if (name == null) {
            throw new IllegalStateException("Unexpected resolving of unavailable column at position: " + position);
        }
        return name;
    }
    
    @Override
    public <J> BasicType<J> resolveType(final int position, final JavaType<J> explicitJavaType, final TypeConfiguration typeConfiguration) {
        final BasicType<?> type = this.types[position - 1];
        if (type == null) {
            throw new IllegalStateException("Unexpected resolving of unavailable column at position: " + position);
        }
        if (explicitJavaType == null || type.getJavaTypeDescriptor() == explicitJavaType) {
            return (BasicType<J>)type;
        }
        return typeConfiguration.getBasicTypeRegistry().resolve(explicitJavaType, type.getJdbcType());
    }
}
