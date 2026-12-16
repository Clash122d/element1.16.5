// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import org.apache.xmlgraphics.image.loader.spi.ImageLoader;
import org.apache.xmlgraphics.image.loader.ImageFlavor;

public class ImageLoaderFactoryInternalTIFF extends AbstractImageLoaderFactory
{
    private static final String[] MIMES;
    private static final ImageFlavor[] FLAVORS;
    
    @Override
    public String[] getSupportedMIMETypes() {
        return ImageLoaderFactoryInternalTIFF.MIMES;
    }
    
    @Override
    public ImageFlavor[] getSupportedFlavors(final String mime) {
        if ("image/tiff".equals(mime)) {
            return ImageLoaderFactoryInternalTIFF.FLAVORS;
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + mime);
    }
    
    @Override
    public ImageLoader newImageLoader(final ImageFlavor targetFlavor) {
        return new ImageLoaderInternalTIFF();
    }
    
    @Override
    public boolean isAvailable() {
        return true;
    }
    
    static {
        MIMES = new String[] { "image/tiff" };
        FLAVORS = new ImageFlavor[] { ImageFlavor.RENDERED_IMAGE };
    }
}
