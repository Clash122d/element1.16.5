// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.pagenavigation;

import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDDictionaryWrapper;

public final class PDTransition extends PDDictionaryWrapper
{
    public PDTransition() {
        this(PDTransitionStyle.R);
    }
    
    public PDTransition(final PDTransitionStyle style) {
        this.getCOSObject().setName(COSName.TYPE, COSName.TRANS.getName());
        this.getCOSObject().setName(COSName.S, style.name());
    }
    
    public PDTransition(final COSDictionary dictionary) {
        super(dictionary);
    }
    
    public String getStyle() {
        return this.getCOSObject().getNameAsString(COSName.S, PDTransitionStyle.R.name());
    }
    
    public String getDimension() {
        return this.getCOSObject().getNameAsString(COSName.DM, PDTransitionDimension.H.name());
    }
    
    public void setDimension(final PDTransitionDimension dimension) {
        this.getCOSObject().setName(COSName.DM, dimension.name());
    }
    
    public String getMotion() {
        return this.getCOSObject().getNameAsString(COSName.M, PDTransitionMotion.I.name());
    }
    
    public void setMotion(final PDTransitionMotion motion) {
        this.getCOSObject().setName(COSName.M, motion.name());
    }
    
    public COSBase getDirection() {
        final COSBase item = this.getCOSObject().getItem(COSName.DI);
        if (item == null) {
            return COSInteger.ZERO;
        }
        return item;
    }
    
    public void setDirection(final PDTransitionDirection direction) {
        this.getCOSObject().setItem(COSName.DI, direction.getCOSBase());
    }
    
    public float getDuration() {
        return this.getCOSObject().getFloat(COSName.D, 1.0f);
    }
    
    public void setDuration(final float duration) {
        this.getCOSObject().setItem(COSName.D, new COSFloat(duration));
    }
    
    public float getFlyScale() {
        return this.getCOSObject().getFloat(COSName.SS, 1.0f);
    }
    
    public void setFlyScale(final float scale) {
        this.getCOSObject().setItem(COSName.SS, new COSFloat(scale));
    }
    
    public boolean isFlyAreaOpaque() {
        return this.getCOSObject().getBoolean(COSName.B, false);
    }
    
    public void setFlyAreaOpaque(final boolean opaque) {
        this.getCOSObject().setItem(COSName.B, COSBoolean.getBoolean(opaque));
    }
}
