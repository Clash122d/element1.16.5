// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import org.apache.xmlgraphics.image.loader.ImageFlavor;
import java.awt.color.ICC_ColorSpace;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import java.awt.color.ICC_Profile;
import java.awt.color.ColorSpace;
import java.awt.Color;
import java.awt.image.RenderedImage;

public class ImageRendered extends AbstractImage
{
    private final RenderedImage red;
    private final Color transparentColor;
    private final ColorSpace colorSpace;
    private final ICC_Profile iccProfile;
    
    public ImageRendered(final ImageInfo info, final RenderedImage red, final Color transparentColor) {
        super(info);
        this.red = red;
        this.transparentColor = transparentColor;
        this.colorSpace = red.getColorModel().getColorSpace();
        if (this.colorSpace instanceof ICC_ColorSpace) {
            final ICC_ColorSpace icccs = (ICC_ColorSpace)this.colorSpace;
            this.iccProfile = icccs.getProfile();
        }
        else {
            this.iccProfile = null;
        }
    }
    
    @Override
    public ImageFlavor getFlavor() {
        return ImageFlavor.RENDERED_IMAGE;
    }
    
    @Override
    public boolean isCacheable() {
        return true;
    }
    
    public RenderedImage getRenderedImage() {
        return this.red;
    }
    
    @Override
    public ColorSpace getColorSpace() {
        return this.colorSpace;
    }
    
    @Override
    public ICC_Profile getICCProfile() {
        return this.iccProfile;
    }
    
    public Color getTransparentColor() {
        return this.transparentColor;
    }
}
