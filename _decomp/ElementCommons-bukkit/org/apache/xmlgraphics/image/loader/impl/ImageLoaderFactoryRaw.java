// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import org.apache.xmlgraphics.image.loader.spi.ImageLoader;
import org.apache.xmlgraphics.image.loader.ImageFlavor;

public class ImageLoaderFactoryRaw extends AbstractImageLoaderFactory
{
    public static final String MIME_EMF = "image/x-emf";
    private static final String[] MIMES;
    private static final ImageFlavor[][] FLAVORS;
    
    public static String getMimeForRawFlavor(final ImageFlavor flavor) {
        for (int i = 0, ci = ImageLoaderFactoryRaw.FLAVORS.length; i < ci; ++i) {
            for (int j = 0, cj = ImageLoaderFactoryRaw.FLAVORS[i].length; j < cj; ++j) {
                if (ImageLoaderFactoryRaw.FLAVORS[i][j].equals(flavor)) {
                    return ImageLoaderFactoryRaw.MIMES[i];
                }
            }
        }
        throw new IllegalArgumentException("ImageFlavor is not a \"raw\" flavor: " + flavor);
    }
    
    @Override
    public String[] getSupportedMIMETypes() {
        return ImageLoaderFactoryRaw.MIMES;
    }
    
    @Override
    public ImageFlavor[] getSupportedFlavors(final String mime) {
        for (int i = 0, c = ImageLoaderFactoryRaw.MIMES.length; i < c; ++i) {
            if (ImageLoaderFactoryRaw.MIMES[i].equals(mime)) {
                return ImageLoaderFactoryRaw.FLAVORS[i];
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + mime);
    }
    
    @Override
    public ImageLoader newImageLoader(final ImageFlavor targetFlavor) {
        if (targetFlavor.equals(ImageFlavor.RAW_JPEG)) {
            return new ImageLoaderRawJPEG();
        }
        if (targetFlavor.equals(ImageFlavor.RAW_PNG)) {
            return new ImageLoaderRawPNG();
        }
        return new ImageLoaderRaw(targetFlavor);
    }
    
    @Override
    public boolean isAvailable() {
        return true;
    }
    
    static {
        MIMES = new String[] { "image/png", "image/jpeg", "image/tiff", "image/x-emf" };
        FLAVORS = new ImageFlavor[][] { { ImageFlavor.RAW_PNG }, { ImageFlavor.RAW_JPEG }, { ImageFlavor.RAW_TIFF }, { ImageFlavor.RAW_EMF } };
    }
}
