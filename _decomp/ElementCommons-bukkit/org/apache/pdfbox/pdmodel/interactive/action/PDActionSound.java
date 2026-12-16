// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public class PDActionSound extends PDAction
{
    public static final String SUB_TYPE = "Sound";
    
    public PDActionSound() {
        this.setSubType("Sound");
    }
    
    public PDActionSound(final COSDictionary a) {
        super(a);
    }
    
    @Deprecated
    public String getS() {
        return this.action.getNameAsString(COSName.S);
    }
    
    @Deprecated
    public void setS(final String s) {
        this.action.setName(COSName.S, s);
    }
    
    public void setSound(final COSStream sound) {
        this.action.setItem(COSName.SOUND, sound);
    }
    
    public COSStream getSound() {
        final COSBase base = this.action.getDictionaryObject(COSName.SOUND);
        if (base instanceof COSStream) {
            return (COSStream)base;
        }
        return null;
    }
    
    public void setVolume(final float volume) {
        if (volume < -1.0f || volume > 1.0f) {
            throw new IllegalArgumentException("volume outside of the range \u22121.0 to 1.0");
        }
        this.action.setFloat(COSName.VOLUME, volume);
    }
    
    public float getVolume() {
        final COSBase base = this.action.getDictionaryObject(COSName.VOLUME);
        if (base instanceof COSNumber) {
            float volume = ((COSNumber)base).floatValue();
            if (volume < -1.0f || volume > 1.0f) {
                volume = 1.0f;
            }
            return volume;
        }
        return 1.0f;
    }
    
    public void setSynchronous(final boolean synchronous) {
        this.action.setBoolean(COSName.SYNCHRONOUS, synchronous);
    }
    
    public boolean getSynchronous() {
        final COSBase base = this.action.getDictionaryObject(COSName.SYNCHRONOUS);
        return base instanceof COSBoolean && ((COSBoolean)base).getValue();
    }
    
    public void setRepeat(final boolean repeat) {
        this.action.setBoolean(COSName.REPEAT, repeat);
    }
    
    public boolean getRepeat() {
        final COSBase base = this.action.getDictionaryObject(COSName.REPEAT);
        return base instanceof COSBoolean && ((COSBoolean)base).getValue();
    }
    
    public void setMix(final boolean mix) {
        this.action.setBoolean(COSName.MIX, mix);
    }
    
    public boolean getMix() {
        final COSBase base = this.action.getDictionaryObject(COSName.MIX);
        return base instanceof COSBoolean && ((COSBoolean)base).getValue();
    }
}
