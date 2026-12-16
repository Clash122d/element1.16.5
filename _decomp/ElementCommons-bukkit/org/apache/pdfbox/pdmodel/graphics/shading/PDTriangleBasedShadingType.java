// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.pdmodel.common.PDRange;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSArray;

abstract class PDTriangleBasedShadingType extends PDShading
{
    private COSArray decode;
    
    PDTriangleBasedShadingType(final COSDictionary shadingDictionary) {
        super(shadingDictionary);
        this.decode = null;
    }
    
    public int getBitsPerComponent() {
        return this.getCOSObject().getInt(COSName.BITS_PER_COMPONENT, -1);
    }
    
    public void setBitsPerComponent(final int bitsPerComponent) {
        this.getCOSObject().setInt(COSName.BITS_PER_COMPONENT, bitsPerComponent);
    }
    
    public int getBitsPerCoordinate() {
        return this.getCOSObject().getInt(COSName.BITS_PER_COORDINATE, -1);
    }
    
    public void setBitsPerCoordinate(final int bitsPerComponent) {
        this.getCOSObject().setInt(COSName.BITS_PER_COORDINATE, bitsPerComponent);
    }
    
    private COSArray getDecodeValues() {
        if (this.decode == null) {
            this.decode = (COSArray)this.getCOSObject().getDictionaryObject(COSName.DECODE);
        }
        return this.decode;
    }
    
    public void setDecodeValues(final COSArray decodeValues) {
        this.decode = decodeValues;
        this.getCOSObject().setItem(COSName.DECODE, decodeValues);
    }
    
    public PDRange getDecodeForParameter(final int paramNum) {
        PDRange retval = null;
        final COSArray decodeValues = this.getDecodeValues();
        if (decodeValues != null && decodeValues.size() >= paramNum * 2 + 1) {
            retval = new PDRange(decodeValues, paramNum);
        }
        return retval;
    }
}
