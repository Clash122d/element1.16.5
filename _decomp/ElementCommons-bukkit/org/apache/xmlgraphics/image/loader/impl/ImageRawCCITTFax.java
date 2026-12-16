// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import java.awt.color.ColorSpace;
import org.apache.xmlgraphics.image.loader.ImageFlavor;
import java.io.InputStream;
import org.apache.xmlgraphics.image.loader.ImageInfo;

public class ImageRawCCITTFax extends ImageRawStream
{
    private int compression;
    
    public ImageRawCCITTFax(final ImageInfo info, final InputStream in, final int compression) {
        super(info, ImageFlavor.RAW_CCITTFAX, in);
        this.compression = compression;
    }
    
    @Override
    public ColorSpace getColorSpace() {
        return ColorSpace.getInstance(1003);
    }
    
    public int getCompression() {
        return this.compression;
    }
}
