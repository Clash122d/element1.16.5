// 
// Decompiled by Procyon v0.6.0
// 

package de.rototor.pdfbox.graphics2d;

import java.awt.Shape;
import java.awt.Color;
import java.awt.Composite;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import java.awt.Paint;

public interface IPdfBoxGraphics2DPaintApplier
{
    PDShading applyPaint(final Paint p0, final PDPageContentStream p1, final AffineTransform p2, final IPaintEnv p3) throws IOException;
    
    public interface IPaintEnv
    {
        IPdfBoxGraphics2DColorMapper getColorMapper();
        
        IPdfBoxGraphics2DImageEncoder getImageEncoder();
        
        PDDocument getDocument();
        
        PDResources getResources();
        
        Composite getComposite();
        
        PdfBoxGraphics2D getGraphics2D();
        
        Color getXORMode();
        
        Shape getShapeToDraw();
    }
}
