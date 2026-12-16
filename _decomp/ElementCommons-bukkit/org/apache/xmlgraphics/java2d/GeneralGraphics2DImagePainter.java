// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d;

import java.awt.Graphics2D;
import org.apache.xmlgraphics.ps.PSGenerator;

public interface GeneralGraphics2DImagePainter extends Graphics2DImagePainter
{
    Graphics2D getGraphics(final boolean p0, final PSGenerator p1);
    
    void addFallbackFont(final String p0, final Object p1);
}
