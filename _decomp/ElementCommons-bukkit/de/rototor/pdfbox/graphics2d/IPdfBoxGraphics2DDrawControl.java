// 
// Decompiled by Procyon v0.6.0
// 

package de.rototor.pdfbox.graphics2d;

import java.awt.Paint;
import java.awt.Shape;

public interface IPdfBoxGraphics2DDrawControl
{
    Shape transformShapeBeforeFill(final Shape p0, final IDrawControlEnv p1);
    
    Shape transformShapeBeforeDraw(final Shape p0, final IDrawControlEnv p1);
    
    void afterShapeFill(final Shape p0, final IDrawControlEnv p1);
    
    void afterShapeDraw(final Shape p0, final IDrawControlEnv p1);
    
    public interface IDrawControlEnv
    {
        Paint getPaint();
        
        PdfBoxGraphics2D getGraphics();
    }
}
