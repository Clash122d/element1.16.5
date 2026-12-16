// 
// Decompiled by Procyon v0.6.0
// 

package de.rototor.pdfbox.graphics2d;

import java.awt.Shape;

public class PdfBoxGraphics2DDrawControlDefault implements IPdfBoxGraphics2DDrawControl
{
    public static final PdfBoxGraphics2DDrawControlDefault INSTANCE;
    
    protected PdfBoxGraphics2DDrawControlDefault() {
    }
    
    @Override
    public Shape transformShapeBeforeFill(final Shape shape, final IDrawControlEnv env) {
        return shape;
    }
    
    @Override
    public Shape transformShapeBeforeDraw(final Shape shape, final IDrawControlEnv env) {
        return shape;
    }
    
    @Override
    public void afterShapeFill(final Shape shape, final IDrawControlEnv env) {
    }
    
    @Override
    public void afterShapeDraw(final Shape shape, final IDrawControlEnv env) {
    }
    
    static {
        INSTANCE = new PdfBoxGraphics2DDrawControlDefault();
    }
}
