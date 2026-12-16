// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import org.apache.xmlgraphics.image.loader.ImageFlavor;
import java.io.InputStream;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import java.awt.color.ICC_Profile;
import java.awt.color.ColorSpace;

public class ImageRawJPEG extends ImageRawStream
{
    private int sofType;
    private ColorSpace colorSpace;
    private ICC_Profile iccProfile;
    private boolean invertImage;
    
    public ImageRawJPEG(final ImageInfo info, final InputStream in, final int sofType, final ColorSpace colorSpace, final ICC_Profile iccProfile, final boolean invertImage) {
        super(info, ImageFlavor.RAW_JPEG, in);
        this.sofType = sofType;
        this.colorSpace = colorSpace;
        this.iccProfile = iccProfile;
        this.invertImage = invertImage;
    }
    
    public int getSOFType() {
        return this.sofType;
    }
    
    @Override
    public ICC_Profile getICCProfile() {
        return this.iccProfile;
    }
    
    public boolean isInverted() {
        return this.invertImage;
    }
    
    @Override
    public ColorSpace getColorSpace() {
        return this.colorSpace;
    }
}
