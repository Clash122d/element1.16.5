// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.type;

import java.util.Arrays;

public class MultiPoint implements Geometry
{
    private final Point[] points;
    
    public MultiPoint(final Point[] points) {
        this.points = points;
    }
    
    public Point[] getPoints() {
        return this.points;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("MULTIPOINT(");
        int index = 0;
        for (final Point pt : this.points) {
            if (index++ > 0) {
                sb.append(",");
            }
            sb.append(pt.getX()).append(" ").append(pt.getY());
        }
        sb.append(")");
        return sb.toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o != null && o instanceof MultiPoint && this.toString().equals(o.toString()));
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.points);
    }
}
