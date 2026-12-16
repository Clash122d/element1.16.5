// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.geom.Point2D;

class CoordinateColorPair
{
    final Point2D coordinate;
    final float[] color;
    
    CoordinateColorPair(final Point2D p, final float[] c) {
        this.coordinate = p;
        this.color = c.clone();
    }
}
