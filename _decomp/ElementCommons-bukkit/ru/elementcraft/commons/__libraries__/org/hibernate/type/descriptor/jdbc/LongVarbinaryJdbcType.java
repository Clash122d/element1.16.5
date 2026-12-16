// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

public class LongVarbinaryJdbcType extends VarbinaryJdbcType
{
    public static final LongVarbinaryJdbcType INSTANCE;
    private final int jdbcTypeCode;
    
    public LongVarbinaryJdbcType() {
        this(-4);
    }
    
    public LongVarbinaryJdbcType(final int jdbcTypeCode) {
        this.jdbcTypeCode = jdbcTypeCode;
    }
    
    @Override
    public String toString() {
        return "LongVarbinaryTypeDescriptor";
    }
    
    @Override
    public int getJdbcTypeCode() {
        return this.jdbcTypeCode;
    }
    
    static {
        INSTANCE = new LongVarbinaryJdbcType();
    }
}
