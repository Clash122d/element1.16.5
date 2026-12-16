// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import java.util.HashMap;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.font.PDFont;
import java.lang.ref.SoftReference;
import org.apache.pdfbox.cos.COSObject;
import java.util.Map;

public class DefaultResourceCache implements ResourceCache
{
    private final Map<COSObject, SoftReference<PDFont>> fonts;
    private final Map<COSObject, SoftReference<PDColorSpace>> colorSpaces;
    private final Map<COSObject, SoftReference<PDXObject>> xobjects;
    private final Map<COSObject, SoftReference<PDExtendedGraphicsState>> extGStates;
    private final Map<COSObject, SoftReference<PDShading>> shadings;
    private final Map<COSObject, SoftReference<PDAbstractPattern>> patterns;
    private final Map<COSObject, SoftReference<PDPropertyList>> properties;
    
    public DefaultResourceCache() {
        this.fonts = new HashMap<COSObject, SoftReference<PDFont>>();
        this.colorSpaces = new HashMap<COSObject, SoftReference<PDColorSpace>>();
        this.xobjects = new HashMap<COSObject, SoftReference<PDXObject>>();
        this.extGStates = new HashMap<COSObject, SoftReference<PDExtendedGraphicsState>>();
        this.shadings = new HashMap<COSObject, SoftReference<PDShading>>();
        this.patterns = new HashMap<COSObject, SoftReference<PDAbstractPattern>>();
        this.properties = new HashMap<COSObject, SoftReference<PDPropertyList>>();
    }
    
    @Override
    public PDFont getFont(final COSObject indirect) throws IOException {
        final SoftReference<PDFont> font = this.fonts.get(indirect);
        if (font != null) {
            return font.get();
        }
        return null;
    }
    
    @Override
    public void put(final COSObject indirect, final PDFont font) throws IOException {
        this.fonts.put(indirect, new SoftReference<PDFont>(font));
    }
    
    @Override
    public PDColorSpace getColorSpace(final COSObject indirect) throws IOException {
        final SoftReference<PDColorSpace> colorSpace = this.colorSpaces.get(indirect);
        if (colorSpace != null) {
            return colorSpace.get();
        }
        return null;
    }
    
    @Override
    public void put(final COSObject indirect, final PDColorSpace colorSpace) throws IOException {
        this.colorSpaces.put(indirect, new SoftReference<PDColorSpace>(colorSpace));
    }
    
    @Override
    public PDExtendedGraphicsState getExtGState(final COSObject indirect) {
        final SoftReference<PDExtendedGraphicsState> extGState = this.extGStates.get(indirect);
        if (extGState != null) {
            return extGState.get();
        }
        return null;
    }
    
    @Override
    public void put(final COSObject indirect, final PDExtendedGraphicsState extGState) {
        this.extGStates.put(indirect, new SoftReference<PDExtendedGraphicsState>(extGState));
    }
    
    @Override
    public PDShading getShading(final COSObject indirect) throws IOException {
        final SoftReference<PDShading> shading = this.shadings.get(indirect);
        if (shading != null) {
            return shading.get();
        }
        return null;
    }
    
    @Override
    public void put(final COSObject indirect, final PDShading shading) throws IOException {
        this.shadings.put(indirect, new SoftReference<PDShading>(shading));
    }
    
    @Override
    public PDAbstractPattern getPattern(final COSObject indirect) throws IOException {
        final SoftReference<PDAbstractPattern> pattern = this.patterns.get(indirect);
        if (pattern != null) {
            return pattern.get();
        }
        return null;
    }
    
    @Override
    public void put(final COSObject indirect, final PDAbstractPattern pattern) throws IOException {
        this.patterns.put(indirect, new SoftReference<PDAbstractPattern>(pattern));
    }
    
    @Override
    public PDPropertyList getProperties(final COSObject indirect) {
        final SoftReference<PDPropertyList> propertyList = this.properties.get(indirect);
        if (propertyList != null) {
            return propertyList.get();
        }
        return null;
    }
    
    @Override
    public void put(final COSObject indirect, final PDPropertyList propertyList) {
        this.properties.put(indirect, new SoftReference<PDPropertyList>(propertyList));
    }
    
    @Override
    public PDXObject getXObject(final COSObject indirect) throws IOException {
        final SoftReference<PDXObject> xobject = this.xobjects.get(indirect);
        if (xobject != null) {
            return xobject.get();
        }
        return null;
    }
    
    @Override
    public void put(final COSObject indirect, final PDXObject xobject) throws IOException {
        this.xobjects.put(indirect, new SoftReference<PDXObject>(xobject));
    }
}
