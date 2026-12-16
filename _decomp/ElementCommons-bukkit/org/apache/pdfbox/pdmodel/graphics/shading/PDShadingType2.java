// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.Paint;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSArray;

public class PDShadingType2 extends PDShading
{
    private COSArray coords;
    private COSArray domain;
    private COSArray extend;
    
    public PDShadingType2(final COSDictionary shadingDictionary) {
        super(shadingDictionary);
        this.coords = null;
        this.domain = null;
        this.extend = null;
    }
    
    @Override
    public int getShadingType() {
        return 2;
    }
    
    public COSArray getExtend() {
        if (this.extend == null) {
            this.extend = (COSArray)this.getCOSObject().getDictionaryObject(COSName.EXTEND);
        }
        return this.extend;
    }
    
    public void setExtend(final COSArray newExtend) {
        this.extend = newExtend;
        this.getCOSObject().setItem(COSName.EXTEND, newExtend);
    }
    
    public COSArray getDomain() {
        if (this.domain == null) {
            this.domain = (COSArray)this.getCOSObject().getDictionaryObject(COSName.DOMAIN);
        }
        return this.domain;
    }
    
    public void setDomain(final COSArray newDomain) {
        this.domain = newDomain;
        this.getCOSObject().setItem(COSName.DOMAIN, newDomain);
    }
    
    public COSArray getCoords() {
        if (this.coords == null) {
            this.coords = (COSArray)this.getCOSObject().getDictionaryObject(COSName.COORDS);
        }
        return this.coords;
    }
    
    public void setCoords(final COSArray newCoords) {
        this.coords = newCoords;
        this.getCOSObject().setItem(COSName.COORDS, newCoords);
    }
    
    @Override
    public Paint toPaint(final Matrix matrix) {
        return new AxialShadingPaint(this, matrix);
    }
}
