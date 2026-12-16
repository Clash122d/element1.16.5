// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import java.awt.Color;
import java.awt.color.ColorSpace;
import org.apache.xmlgraphics.image.loader.ImageFlavor;
import java.io.InputStream;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import java.awt.color.ICC_Profile;
import java.awt.image.ColorModel;

public class ImageRawPNG extends ImageRawStream
{
    private ColorModel cm;
    private ICC_Profile iccProfile;
    private int bitDepth;
    private boolean isTransparent;
    private int grayTransparentAlpha;
    private int redTransparentAlpha;
    private int greenTransparentAlpha;
    private int blueTransparentAlpha;
    private int renderingIntent;
    
    public ImageRawPNG(final ImageInfo info, final InputStream in, final ColorModel colorModel, final int bitDepth, final ICC_Profile iccProfile) {
        super(info, ImageFlavor.RAW_PNG, in);
        this.renderingIntent = -1;
        this.iccProfile = iccProfile;
        this.cm = colorModel;
        this.bitDepth = bitDepth;
    }
    
    public int getBitDepth() {
        return this.bitDepth;
    }
    
    @Override
    public ICC_Profile getICCProfile() {
        return this.iccProfile;
    }
    
    public ColorModel getColorModel() {
        return this.cm;
    }
    
    @Override
    public ColorSpace getColorSpace() {
        return this.cm.getColorSpace();
    }
    
    protected void setGrayTransparentAlpha(final int gray) {
        this.isTransparent = true;
        this.grayTransparentAlpha = gray;
    }
    
    protected void setRGBTransparentAlpha(final int red, final int green, final int blue) {
        this.isTransparent = true;
        this.redTransparentAlpha = red;
        this.greenTransparentAlpha = green;
        this.blueTransparentAlpha = blue;
    }
    
    protected void setTransparent() {
        this.isTransparent = true;
    }
    
    public boolean isTransparent() {
        return this.isTransparent;
    }
    
    public Color getTransparentColor() {
        Color color = null;
        if (!this.isTransparent) {
            return color;
        }
        if (this.cm.getNumColorComponents() == 3) {
            color = new Color(this.redTransparentAlpha, this.greenTransparentAlpha, this.blueTransparentAlpha);
        }
        else {
            color = new Color(this.grayTransparentAlpha, 0, 0);
        }
        return color;
    }
    
    public void setRenderingIntent(final int intent) {
        this.renderingIntent = intent;
    }
    
    public int getRenderingIntent() {
        return this.renderingIntent;
    }
}
