// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions.polyhedron;

import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.Vector3;

public class Edge
{
    private final Vector3 start;
    private final Vector3 end;
    
    public Edge(final Vector3 start, final Vector3 end) {
        Preconditions.checkNotNull((Object)start);
        Preconditions.checkNotNull((Object)end);
        this.start = start;
        this.end = end;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (!(other instanceof Edge)) {
            return false;
        }
        final Edge otherEdge = (Edge)other;
        return (this.start == otherEdge.end && this.end == otherEdge.start) || (this.end == otherEdge.end && this.start == otherEdge.start);
    }
    
    @Override
    public int hashCode() {
        return this.start.hashCode() ^ this.end.hashCode();
    }
    
    @Override
    public String toString() {
        return "(" + this.start + "," + this.end;
    }
    
    public Triangle createTriangle(final Vector3 vertex) {
        Preconditions.checkNotNull((Object)vertex);
        return new Triangle(this.start, this.end, vertex);
    }
    
    public Triangle createTriangle2(final Vector3 vertex) {
        Preconditions.checkNotNull((Object)vertex);
        return new Triangle(this.start, vertex, this.end);
    }
}
