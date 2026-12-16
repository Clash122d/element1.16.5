// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions.polyhedron;

import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.Vector3;

public class Triangle
{
    private String tag;
    private final Vector3[] vertices;
    private final Vector3 normal;
    private final double maxDotProduct;
    
    public Triangle(final Vector3 v0, final Vector3 v1, final Vector3 v2) {
        this.tag = "Triangle";
        Preconditions.checkNotNull((Object)v0);
        Preconditions.checkNotNull((Object)v1);
        Preconditions.checkNotNull((Object)v2);
        this.vertices = new Vector3[] { v0, v1, v2 };
        this.normal = v1.subtract(v0).cross(v2.subtract(v0)).normalize();
        this.maxDotProduct = Math.max(Math.max(this.normal.dot(v0), this.normal.dot(v1)), this.normal.dot(v2));
    }
    
    public Vector3 getVertex(final int index) {
        return this.vertices[index];
    }
    
    public Edge getEdge(final int index) {
        if (index == this.vertices.length - 1) {
            return new Edge(this.vertices[index], this.vertices[0]);
        }
        return new Edge(this.vertices[index], this.vertices[index + 1]);
    }
    
    public boolean below(final Vector3 pt) {
        Preconditions.checkNotNull((Object)pt);
        return this.normal.dot(pt) < this.maxDotProduct;
    }
    
    public boolean above(final Vector3 pt) {
        Preconditions.checkNotNull((Object)pt);
        return this.normal.dot(pt) > this.maxDotProduct;
    }
    
    public Triangle tag(final String tag) {
        Preconditions.checkNotNull((Object)tag);
        this.tag = tag;
        return this;
    }
    
    @Override
    public String toString() {
        return this.tag + "(" + this.vertices[0] + "," + this.vertices[1] + "," + this.vertices[2];
    }
}
