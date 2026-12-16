// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.type;

import java.util.Arrays;

public class MultiLineString implements Geometry
{
    private final LineString[] lines;
    
    public MultiLineString(final LineString[] lines) {
        this.lines = lines;
    }
    
    public LineString[] getLines() {
        return this.lines;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("MULTILINESTRING(");
        int indexLine = 0;
        for (final LineString ls : this.lines) {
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
        return sb.toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o != null && o instanceof MultiLineString && this.toString().equals(o.toString()));
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.lines);
    }
}
