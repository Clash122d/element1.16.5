// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

public class CharJdbcType extends VarcharJdbcType
{
    public static final CharJdbcType INSTANCE;
    
    @Override
    public String toString() {
        return "CharTypeDescriptor";
    }
    
    @Override
    public int getJdbcTypeCode() {
        return 1;
    }
    
    @Override
    protected int resolveIndicatedJdbcTypeCode(final JdbcTypeIndicators indicators) {
        if (indicators.isLob()) {
            return indicators.isNationalized() ? 2011 : 2005;
        }
        return indicators.isNationalized() ? -15 : 1;
    }
    
    static {
        INSTANCE = new CharJdbcType();
    }
}
