// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

public class DurationJdbcType extends NumericJdbcType
{
    public static final DurationJdbcType INSTANCE;
    
    @Override
    public int getDdlTypeCode() {
        return 2;
    }
    
    @Override
    public int getDefaultSqlTypeCode() {
        return 3015;
    }
    
    @Override
    public String getFriendlyName() {
        return "DURATION";
    }
    
    @Override
    public String toString() {
        return "DurationJdbcType";
    }
    
    static {
        INSTANCE = new DurationJdbcType();
    }
}
