// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.spi.ImageLoader;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.xmlgraphics.image.loader.ImageFlavor;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class ImageLoaderFactoryRawCCITTFax extends AbstractImageLoaderFactory
{
    private transient Log log;
    private static final String[] MIMES;
    private static final ImageFlavor[][] FLAVORS;
    
    public ImageLoaderFactoryRawCCITTFax() {
        this.log = LogFactory.getLog(ImageLoaderFactoryRawCCITTFax.class);
    }
    
    public static String getMimeForRawFlavor(final ImageFlavor flavor) {
        for (int i = 0, ci = ImageLoaderFactoryRawCCITTFax.FLAVORS.length; i < ci; ++i) {
            for (int j = 0, cj = ImageLoaderFactoryRawCCITTFax.FLAVORS[i].length; j < cj; ++j) {
                if (ImageLoaderFactoryRawCCITTFax.FLAVORS[i][j].equals(flavor)) {
                    return ImageLoaderFactoryRawCCITTFax.MIMES[i];
                }
            }
        }
        throw new IllegalArgumentException("ImageFlavor is not a \"raw\" flavor: " + flavor);
    }
    
    @Override
    public String[] getSupportedMIMETypes() {
        return ImageLoaderFactoryRawCCITTFax.MIMES;
    }
    
    @Override
    public ImageFlavor[] getSupportedFlavors(final String mime) {
        for (int i = 0, c = ImageLoaderFactoryRawCCITTFax.MIMES.length; i < c; ++i) {
            if (ImageLoaderFactoryRawCCITTFax.MIMES[i].equals(mime)) {
                return ImageLoaderFactoryRawCCITTFax.FLAVORS[i];
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + mime);
    }
    
    @Override
    public ImageLoader newImageLoader(final ImageFlavor targetFlavor) {
        if (targetFlavor.equals(ImageFlavor.RAW_CCITTFAX)) {
            return new ImageLoaderRawCCITTFax();
        }
        throw new IllegalArgumentException("Unsupported image flavor: " + targetFlavor);
    }
    
    @Override
    public boolean isAvailable() {
        return true;
    }
    
    @Override
    public boolean isSupported(final ImageInfo imageInfo) {
        final Boolean tiled = imageInfo.getCustomObjects().get("TIFF_TILED");
        if (Boolean.TRUE.equals(tiled)) {
            this.log.trace("Raw CCITT loading not supported for tiled TIFF image");
            return false;
        }
        final Integer compression = imageInfo.getCustomObjects().get("TIFF_COMPRESSION");
        if (compression == null) {
            return false;
        }
        switch (compression) {
            case 2:
            case 3:
            case 4: {
                final Integer stripCount = imageInfo.getCustomObjects().get("TIFF_STRIP_COUNT");
                final boolean supported = stripCount != null && stripCount == 1;
                if (!supported) {
                    this.log.trace("Raw CCITT loading not supported for multi-strip TIFF image");
                }
                return supported;
            }
            default: {
                return false;
            }
        }
    }
    
    static {
        MIMES = new String[] { "image/tiff" };
        FLAVORS = new ImageFlavor[][] { { ImageFlavor.RAW_CCITTFAX } };
    }
}
