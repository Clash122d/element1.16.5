// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.type;

import java.util.Arrays;

public class MultiPolygon implements Geometry
{
    private final Polygon[] polygons;
    
    public MultiPolygon(final Polygon[] polygons) {
        this.polygons = polygons;
    }
    
    public Polygon[] getPolygons() {
        return this.polygons;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("MULTIPOLYGON(");
        int indexpoly = 0;
        for (final Polygon poly : this.polygons) {
            if (indexpoly++ > 0) {
                sb.append(",");
            }
            sb.append("(");
            int indexLine = 0;
            for (final LineString ls : poly.getLines()) {
                if (indexLine++ > 0) {
                    sb.append(",");
                }
                sb.append("(");
                int index = 0;
                for (final Point pt : ls.getPoints()) {
                    if (index++ > 0) {
                        sb.append(",");
                    }
                    sb.append(pt.getX()).append(" ").append(pt.getY());
                }
                sb.append(")");
            }
            sb.append(")");
        }
        sb.append(")");
        return sb.toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o != null && o instanceof MultiPolygon && this.toString().equals(o.toString()));
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.polygons);
    }
}
