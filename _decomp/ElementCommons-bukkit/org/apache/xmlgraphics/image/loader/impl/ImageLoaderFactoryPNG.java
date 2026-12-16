// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import org.apache.xmlgraphics.image.loader.spi.ImageLoader;
import org.apache.xmlgraphics.image.loader.ImageFlavor;

public class ImageLoaderFactoryPNG extends AbstractImageLoaderFactory
{
    private static final String[] MIMES;
    private static final ImageFlavor[] FLAVORS;
    
    @Override
    public String[] getSupportedMIMETypes() {
        return ImageLoaderFactoryPNG.MIMES;
    }
    
    @Override
    public ImageFlavor[] getSupportedFlavors(final String mime) {
        if ("image/png".equals(mime)) {
            return ImageLoaderFactoryPNG.FLAVORS;
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + mime);
    }
    
    @Override
    public ImageLoader newImageLoader(final ImageFlavor targetFlavor) {
        return new ImageLoaderPNG();
    }
    
    @Override
    public boolean isAvailable() {
        return true;
    }
    
    static {
        MIMES = new String[] { "image/png" };
        FLAVORS = new ImageFlavor[] { ImageFlavor.RENDERED_IMAGE };
    }
}
