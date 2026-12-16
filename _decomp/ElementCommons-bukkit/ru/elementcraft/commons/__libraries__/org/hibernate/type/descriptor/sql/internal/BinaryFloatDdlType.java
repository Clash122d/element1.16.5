// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public class BinaryFloatDdlType extends DdlTypeImpl
{
    private static final double LOG_BASE2OF10;
    
    public BinaryFloatDdlType(final Dialect dialect) {
        this("float($p)", dialect);
    }
    
    public BinaryFloatDdlType(final String typeNamePattern, final Dialect dialect) {
        super(6, typeNamePattern, dialect);
    }
    
    @Override
    public String getTypeName(final Long size, final Integer precision, final Integer scale) {
        if (precision != null) {
            return super.getTypeName(size, (int)(precision / BinaryFloatDdlType.LOG_BASE2OF10), scale);
        }
        return super.getTypeName(size, precision, scale);
    }
    
    static {
        LOG_BASE2OF10 = Math.log(10.0) / Math.log(2.0);
    }
}
