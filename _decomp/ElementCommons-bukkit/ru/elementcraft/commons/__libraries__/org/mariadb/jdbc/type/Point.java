// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.type;

import java.util.Objects;

public class Point implements Geometry
{
    private final double x;
    private final double y;
    
    public Point(final double x, final double y) {
        this.x = x;
        this.y = y;
    }
    
    public double getX() {
        return this.x;
    }
    
    public double getY() {
        return this.y;
    }
    
    @Override
    public String toString() {
        return "POINT(" + this.x + " " + this.y + ")";
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o != null && o instanceof Point && this.toString().equals(o.toString()));
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.x, this.y);
    }
}
