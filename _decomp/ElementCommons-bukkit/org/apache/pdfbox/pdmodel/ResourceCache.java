// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.cos.COSObject;

public interface ResourceCache
{
    PDFont getFont(final COSObject p0) throws IOException;
    
    PDColorSpace getColorSpace(final COSObject p0) throws IOException;
    
    PDExtendedGraphicsState getExtGState(final COSObject p0);
    
    PDShading getShading(final COSObject p0) throws IOException;
    
    PDAbstractPattern getPattern(final COSObject p0) throws IOException;
    
    PDPropertyList getProperties(final COSObject p0);
    
    PDXObject getXObject(final COSObject p0) throws IOException;
    
    void put(final COSObject p0, final PDFont p1) throws IOException;
    
    void put(final COSObject p0, final PDColorSpace p1) throws IOException;
    
    void put(final COSObject p0, final PDExtendedGraphicsState p1);
    
    void put(final COSObject p0, final PDShading p1) throws IOException;
    
    void put(final COSObject p0, final PDAbstractPattern p1) throws IOException;
    
    void put(final COSObject p0, final PDPropertyList p1);
    
    void put(final COSObject p0, final PDXObject p1) throws IOException;
}
