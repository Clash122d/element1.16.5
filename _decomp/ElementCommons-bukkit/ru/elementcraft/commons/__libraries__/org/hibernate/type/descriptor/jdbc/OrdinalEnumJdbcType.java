// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

public class OrdinalEnumJdbcType extends EnumJdbcType
{
    public static final OrdinalEnumJdbcType INSTANCE;
    
    @Override
    public int getDefaultSqlTypeCode() {
        return 6002;
    }
    
    static {
        INSTANCE = new OrdinalEnumJdbcType();
    }
}
