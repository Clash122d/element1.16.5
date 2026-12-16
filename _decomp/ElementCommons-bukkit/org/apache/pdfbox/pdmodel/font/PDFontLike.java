// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.util.Vector;
import java.io.IOException;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.util.Matrix;

public interface PDFontLike
{
    String getName();
    
    PDFontDescriptor getFontDescriptor();
    
    Matrix getFontMatrix();
    
    BoundingBox getBoundingBox() throws IOException;
    
    Vector getPositionVector(final int p0);
    
    @Deprecated
    float getHeight(final int p0) throws IOException;
    
    float getWidth(final int p0) throws IOException;
    
    boolean hasExplicitWidth(final int p0) throws IOException;
    
    float getWidthFromFont(final int p0) throws IOException;
    
    boolean isEmbedded();
    
    boolean isDamaged();
    
    float getAverageFontWidth();
}
