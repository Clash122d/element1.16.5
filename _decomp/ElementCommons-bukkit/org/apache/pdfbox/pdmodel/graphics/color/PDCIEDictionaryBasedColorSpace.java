// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import java.awt.color.ColorSpace;
import org.apache.pdfbox.cos.COSDictionary;

public abstract class PDCIEDictionaryBasedColorSpace extends PDCIEBasedColorSpace
{
    protected COSDictionary dictionary;
    private static final ColorSpace CIEXYZ;
    protected float wpX;
    protected float wpY;
    protected float wpZ;
    
    protected PDCIEDictionaryBasedColorSpace(final COSName cosName) {
        this.wpX = 1.0f;
        this.wpY = 1.0f;
        this.wpZ = 1.0f;
        this.array = new COSArray();
        this.dictionary = new COSDictionary();
        this.array.add(cosName);
        this.array.add(this.dictionary);
        this.fillWhitepointCache(this.getWhitepoint());
    }
    
    protected PDCIEDictionaryBasedColorSpace(final COSArray rgb) {
        this.wpX = 1.0f;
        this.wpY = 1.0f;
        this.wpZ = 1.0f;
        this.array = rgb;
        this.dictionary = (COSDictionary)this.array.getObject(1);
        this.fillWhitepointCache(this.getWhitepoint());
    }
    
    private void fillWhitepointCache(final PDTristimulus whitepoint) {
        this.wpX = whitepoint.getX();
        this.wpY = whitepoint.getY();
        this.wpZ = whitepoint.getZ();
    }
    
    protected float[] convXYZtoRGB(float x, float y, float z) {
        if (x < 0.0f) {
            x = 0.0f;
        }
        if (y < 0.0f) {
            y = 0.0f;
        }
        if (z < 0.0f) {
            z = 0.0f;
        }
        return PDCIEDictionaryBasedColorSpace.CIEXYZ.toRGB(new float[] { x, y, z });
    }
    
    public final PDTristimulus getWhitepoint() {
        COSArray wp = (COSArray)this.dictionary.getDictionaryObject(COSName.WHITE_POINT);
        if (wp == null) {
            wp = new COSArray();
            wp.add(new COSFloat(1.0f));
            wp.add(new COSFloat(1.0f));
            wp.add(new COSFloat(1.0f));
        }
        return new PDTristimulus(wp);
    }
    
    public final PDTristimulus getBlackPoint() {
        COSArray bp = (COSArray)this.dictionary.getDictionaryObject(COSName.BLACK_POINT);
        if (bp == null) {
            bp = new COSArray();
            bp.add(new COSFloat(0.0f));
            bp.add(new COSFloat(0.0f));
            bp.add(new COSFloat(0.0f));
        }
        return new PDTristimulus(bp);
    }
    
    public void setWhitePoint(final PDTristimulus whitepoint) {
        final COSBase wpArray = whitepoint.getCOSObject();
        if (wpArray != null) {
            this.dictionary.setItem(COSName.WHITE_POINT, wpArray);
        }
        this.fillWhitepointCache(whitepoint);
    }
    
    public void setBlackPoint(final PDTristimulus blackpoint) {
        COSBase bpArray = null;
        if (blackpoint != null) {
            bpArray = blackpoint.getCOSObject();
        }
        this.dictionary.setItem(COSName.BLACK_POINT, bpArray);
    }
    
    static {
        CIEXYZ = ColorSpace.getInstance(1001);
    }
}
