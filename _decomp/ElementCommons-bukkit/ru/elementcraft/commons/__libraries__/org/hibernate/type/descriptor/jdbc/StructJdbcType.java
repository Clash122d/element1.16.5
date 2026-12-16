// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

public interface StructJdbcType extends AggregateJdbcType, SqlTypedJdbcType
{
    String getStructTypeName();
    
    default String getSqlTypeName() {
        return this.getStructTypeName();
    }
}
