// 
// Decompiled by Procyon v0.6.0
// 

package de.rototor.pdfbox.graphics2d;

import java.awt.geom.AffineTransform;
import java.awt.Stroke;
import java.awt.Graphics2D;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.awt.font.FontRenderContext;
import java.awt.Shape;
import java.awt.Paint;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.awt.FontMetrics;
import java.awt.Font;
import java.awt.FontFormatException;
import java.io.IOException;
import java.text.AttributedCharacterIterator;

public interface IPdfBoxGraphics2DFontTextDrawer
{
    boolean canDrawText(final AttributedCharacterIterator p0, final IFontTextDrawerEnv p1) throws IOException, FontFormatException;
    
    void drawText(final AttributedCharacterIterator p0, final IFontTextDrawerEnv p1) throws IOException, FontFormatException;
    
    FontMetrics getFontMetrics(final Font p0, final IFontTextDrawerEnv p1) throws IOException, FontFormatException;
    
    public interface IFontTextDrawerEnv
    {
        PDDocument getDocument();
        
        PDPageContentStream getContentStream();
        
        Font getFont();
        
        Paint getPaint();
        
        void applyPaint(final Paint p0, final Shape p1) throws IOException;
        
        FontRenderContext getFontRenderContext();
        
        PDRectangle getGraphicsBBox();
        
        PDResources getResources();
        
        Graphics2D getCalculationGraphics();
        
        void applyStroke(final Stroke p0) throws IOException;
        
        AffineTransform getCurrentEffectiveTransform();
    }
}
