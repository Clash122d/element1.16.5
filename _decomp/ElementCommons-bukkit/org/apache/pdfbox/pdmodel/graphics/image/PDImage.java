// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.image;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.filter.DecodeOptions;
import java.util.List;
import java.io.InputStream;
import java.awt.Paint;
import java.awt.Rectangle;
import java.awt.image.WritableRaster;
import java.io.IOException;
import java.awt.image.BufferedImage;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public interface PDImage extends COSObjectable
{
    BufferedImage getImage() throws IOException;
    
    WritableRaster getRawRaster() throws IOException;
    
    BufferedImage getRawImage() throws IOException;
    
    BufferedImage getImage(final Rectangle p0, final int p1) throws IOException;
    
    BufferedImage getStencilImage(final Paint p0) throws IOException;
    
    InputStream createInputStream() throws IOException;
    
    InputStream createInputStream(final List<String> p0) throws IOException;
    
    InputStream createInputStream(final DecodeOptions p0) throws IOException;
    
    boolean isEmpty();
    
    boolean isStencil();
    
    void setStencil(final boolean p0);
    
    int getBitsPerComponent();
    
    void setBitsPerComponent(final int p0);
    
    PDColorSpace getColorSpace() throws IOException;
    
    void setColorSpace(final PDColorSpace p0);
    
    int getHeight();
    
    void setHeight(final int p0);
    
    int getWidth();
    
    void setWidth(final int p0);
    
    void setDecode(final COSArray p0);
    
    COSArray getDecode();
    
    boolean getInterpolate();
    
    void setInterpolate(final boolean p0);
    
    String getSuffix();
}
