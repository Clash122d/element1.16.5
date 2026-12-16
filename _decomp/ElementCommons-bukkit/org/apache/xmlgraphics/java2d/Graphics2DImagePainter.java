// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d;

import java.awt.Dimension;
import java.awt.geom.Rectangle2D;
import java.awt.Graphics2D;

public interface Graphics2DImagePainter
{
    void paint(final Graphics2D p0, final Rectangle2D p1);
    
    Dimension getImageSize();
}
