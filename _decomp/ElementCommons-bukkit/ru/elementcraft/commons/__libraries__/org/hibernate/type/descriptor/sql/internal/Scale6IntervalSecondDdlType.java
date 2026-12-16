// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public class Scale6IntervalSecondDdlType extends DdlTypeImpl
{
    public Scale6IntervalSecondDdlType(final Dialect dialect) {
        this("interval second($s)", dialect);
    }
    
    public Scale6IntervalSecondDdlType(final String typeNamePattern, final Dialect dialect) {
        super(3100, typeNamePattern, dialect);
    }
    
    @Override
    public String getTypeName(final Long size, final Integer precision, final Integer scale) {
        if (scale == null || scale > 6) {
            throw new IllegalStateException("Illegal attempt to use interval second type with scale > 6");
        }
        return super.getTypeName(size, precision, scale);
    }
}
