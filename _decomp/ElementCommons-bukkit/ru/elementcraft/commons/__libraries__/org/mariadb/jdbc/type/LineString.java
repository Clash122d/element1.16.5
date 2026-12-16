// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.type;

import java.util.Arrays;
import java.util.Objects;

public class LineString implements Geometry
{
    private final Point[] points;
    private final boolean open;
    
    public LineString(final Point[] points, final boolean open) {
        this.points = points;
        this.open = open;
    }
    
    public Point[] getPoints() {
        return this.points;
    }
    
    public boolean isOpen() {
        return this.open;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("LINESTRING(");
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
        return this == o || (o != null && o instanceof LineString && this.open == ((LineString)o).isOpen() && this.toString().equals(o.toString()));
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hash(this.open);
        result = 31 * result + Arrays.hashCode(this.points);
        return result;
    }
}
