// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

public class NumericJdbcType extends DecimalJdbcType
{
    public static final NumericJdbcType INSTANCE;
    
    @Override
    public String toString() {
        return "NumericTypeDescriptor";
    }
    
    @Override
    public int getJdbcTypeCode() {
        return 2;
    }
    
    static {
        INSTANCE = new NumericJdbcType();
    }
}
