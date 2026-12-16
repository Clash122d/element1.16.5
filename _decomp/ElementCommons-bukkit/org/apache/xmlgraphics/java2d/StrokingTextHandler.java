// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d;

import java.io.IOException;
import java.awt.Shape;
import java.awt.font.GlyphVector;
import java.awt.font.FontRenderContext;
import java.awt.Font;
import java.awt.Graphics2D;

public class StrokingTextHandler implements TextHandler
{
    @Override
    public void drawString(final Graphics2D g2d, final String text, final float x, final float y) throws IOException {
        final Font awtFont = g2d.getFont();
        final FontRenderContext frc = g2d.getFontRenderContext();
        final GlyphVector gv = awtFont.createGlyphVector(frc, text);
        final Shape glyphOutline = gv.getOutline(x, y);
        g2d.fill(glyphOutline);
    }
}
