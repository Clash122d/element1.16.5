// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.pattern;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;

public class PDShadingPattern extends PDAbstractPattern
{
    private PDExtendedGraphicsState extendedGraphicsState;
    private PDShading shading;
    
    public PDShadingPattern() {
        this.getCOSObject().setInt(COSName.PATTERN_TYPE, 2);
    }
    
    public PDShadingPattern(final COSDictionary resourceDictionary) {
        super(resourceDictionary);
    }
    
    @Override
    public int getPatternType() {
        return 2;
    }
    
    public PDExtendedGraphicsState getExtendedGraphicsState() {
        if (this.extendedGraphicsState == null) {
            final COSBase base = this.getCOSObject().getDictionaryObject(COSName.EXT_G_STATE);
            if (base instanceof COSDictionary) {
                this.extendedGraphicsState = new PDExtendedGraphicsState((COSDictionary)base);
            }
        }
        return this.extendedGraphicsState;
    }
    
    public void setExtendedGraphicsState(final PDExtendedGraphicsState extendedGraphicsState) {
        this.extendedGraphicsState = extendedGraphicsState;
        this.getCOSObject().setItem(COSName.EXT_G_STATE, extendedGraphicsState);
    }
    
    public PDShading getShading() throws IOException {
        if (this.shading == null) {
            final COSBase base = this.getCOSObject().getDictionaryObject(COSName.SHADING);
            if (base instanceof COSDictionary) {
                this.shading = PDShading.create((COSDictionary)base);
            }
        }
        return this.shading;
    }
    
    public void setShading(final PDShading shadingResources) {
        this.shading = shadingResources;
        this.getCOSObject().setItem(COSName.SHADING, shadingResources);
    }
}
