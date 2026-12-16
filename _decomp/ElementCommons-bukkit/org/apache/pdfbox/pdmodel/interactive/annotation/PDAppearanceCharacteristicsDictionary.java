// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceCMYK;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDAppearanceCharacteristicsDictionary implements COSObjectable
{
    private final COSDictionary dictionary;
    
    public PDAppearanceCharacteristicsDictionary(final COSDictionary dict) {
        this.dictionary = dict;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public int getRotation() {
        return this.getCOSObject().getInt(COSName.R, 0);
    }
    
    public void setRotation(final int rotation) {
        this.getCOSObject().setInt(COSName.R, rotation);
    }
    
    public PDColor getBorderColour() {
        return this.getColor(COSName.BC);
    }
    
    public void setBorderColour(final PDColor c) {
        this.getCOSObject().setItem(COSName.BC, c.toCOSArray());
    }
    
    public PDColor getBackground() {
        return this.getColor(COSName.BG);
    }
    
    public void setBackground(final PDColor c) {
        this.getCOSObject().setItem(COSName.BG, c.toCOSArray());
    }
    
    public String getNormalCaption() {
        return this.getCOSObject().getString(COSName.CA);
    }
    
    public void setNormalCaption(final String caption) {
        this.getCOSObject().setString(COSName.CA, caption);
    }
    
    public String getRolloverCaption() {
        return this.getCOSObject().getString(COSName.RC);
    }
    
    public void setRolloverCaption(final String caption) {
        this.getCOSObject().setString(COSName.RC, caption);
    }
    
    public String getAlternateCaption() {
        return this.getCOSObject().getString(COSName.AC);
    }
    
    public void setAlternateCaption(final String caption) {
        this.getCOSObject().setString(COSName.AC, caption);
    }
    
    public PDFormXObject getNormalIcon() {
        final COSBase i = this.getCOSObject().getDictionaryObject(COSName.I);
        if (i instanceof COSStream) {
            return new PDFormXObject((COSStream)i);
        }
        return null;
    }
    
    public PDFormXObject getRolloverIcon() {
        final COSBase i = this.getCOSObject().getDictionaryObject(COSName.RI);
        if (i instanceof COSStream) {
            return new PDFormXObject((COSStream)i);
        }
        return null;
    }
    
    public PDFormXObject getAlternateIcon() {
        final COSBase i = this.getCOSObject().getDictionaryObject(COSName.IX);
        if (i instanceof COSStream) {
            return new PDFormXObject((COSStream)i);
        }
        return null;
    }
    
    private PDColor getColor(final COSName itemName) {
        final COSBase c = this.getCOSObject().getItem(itemName);
        if (c instanceof COSArray) {
            PDColorSpace colorSpace = null;
            switch (((COSArray)c).size()) {
                case 1: {
                    colorSpace = PDDeviceGray.INSTANCE;
                    break;
                }
                case 3: {
                    colorSpace = PDDeviceRGB.INSTANCE;
                    break;
                }
                case 4: {
                    colorSpace = PDDeviceCMYK.INSTANCE;
                    break;
                }
                default: {
                    return null;
                }
            }
            return new PDColor((COSArray)c, colorSpace);
        }
        return null;
    }
}
