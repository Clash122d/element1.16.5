// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.type;

import java.util.Arrays;

public class GeometryCollection implements Geometry
{
    private final Geometry[] geometries;
    
    public GeometryCollection(final Geometry[] geometries) {
        this.geometries = geometries;
    }
    
    public Geometry[] getGeometries() {
        return this.geometries;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("GEOMETRYCOLLECTION(");
        int indexpoly = 0;
        for (final Geometry geo : this.geometries) {
            if (indexpoly++ > 0) {
                sb.append(",");
            }
            sb.append(geo.toString());
        }
        sb.append(")");
        return sb.toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o != null && o instanceof GeometryCollection && this.toString().equals(o.toString()));
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.geometries);
    }
}
