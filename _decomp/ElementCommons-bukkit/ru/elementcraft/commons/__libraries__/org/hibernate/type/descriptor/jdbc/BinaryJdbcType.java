// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

public class BinaryJdbcType extends VarbinaryJdbcType
{
    public static final BinaryJdbcType INSTANCE;
    
    @Override
    public int getJdbcTypeCode() {
        return -2;
    }
    
    static {
        INSTANCE = new BinaryJdbcType();
    }
}
