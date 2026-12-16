// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import org.apache.xmlgraphics.image.loader.spi.ImageLoader;
import org.apache.xmlgraphics.image.loader.ImageFlavor;

public class ImageLoaderFactoryEPS extends AbstractImageLoaderFactory
{
    private static final String[] MIMES;
    private static final ImageFlavor[] FLAVORS;
    
    @Override
    public String[] getSupportedMIMETypes() {
        return ImageLoaderFactoryEPS.MIMES;
    }
    
    @Override
    public ImageFlavor[] getSupportedFlavors(final String mime) {
        if ("application/postscript".equals(mime)) {
            return ImageLoaderFactoryEPS.FLAVORS;
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + mime);
    }
    
    @Override
    public ImageLoader newImageLoader(final ImageFlavor targetFlavor) {
        return new ImageLoaderEPS();
    }
    
    @Override
    public boolean isAvailable() {
        return true;
    }
    
    static {
        MIMES = new String[] { "application/postscript" };
        FLAVORS = new ImageFlavor[] { ImageFlavor.RAW_EPS };
    }
}
