// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.geom.Point2D;

class Vertex
{
    public Point2D point;
    public float[] color;
    
    Vertex(final Point2D p, final float[] c) {
        this.point = p;
        this.color = c.clone();
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        for (final float f : this.color) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(String.format("%3.2f", f));
        }
        return "Vertex{ " + this.point + ", colors=[" + (Object)sb + "] }";
    }
}
