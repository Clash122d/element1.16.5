// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.h2.util.geometry.EWKTUtils;

public final class ExtTypeInfoGeometry extends ExtTypeInfo
{
    private final int type;
    private final Integer srid;
    
    static StringBuilder toSQL(final StringBuilder sb, final int n, final Integer n2) {
        if (n == 0 && n2 == null) {
            return sb;
        }
        sb.append('(');
        if (n == 0) {
            sb.append("GEOMETRY");
        }
        else {
            EWKTUtils.formatGeometryTypeAndDimensionSystem(sb, n);
        }
        if (n2 != null) {
            sb.append(", ").append((int)n2);
        }
        return sb.append(')');
    }
    
    public ExtTypeInfoGeometry(final int type, final Integer srid) {
        this.type = type;
        this.srid = srid;
    }
    
    @Override
    public int hashCode() {
        return 31 * ((this.srid == null) ? 0 : this.srid.hashCode()) + this.type;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || o.getClass() != ExtTypeInfoGeometry.class) {
            return false;
        }
        final ExtTypeInfoGeometry extTypeInfoGeometry = (ExtTypeInfoGeometry)o;
        return this.type == extTypeInfoGeometry.type && Objects.equals(this.srid, extTypeInfoGeometry.srid);
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return toSQL(sb, this.type, this.srid);
    }
    
    public int getType() {
        return this.type;
    }
    
    public Integer getSrid() {
        return this.srid;
    }
}
