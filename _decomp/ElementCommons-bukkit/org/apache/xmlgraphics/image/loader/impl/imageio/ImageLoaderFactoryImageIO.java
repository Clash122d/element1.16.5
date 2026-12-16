// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl.imageio;

import org.apache.xmlgraphics.image.loader.spi.ImageLoader;
import javax.imageio.ImageIO;
import org.apache.xmlgraphics.image.loader.ImageFlavor;
import org.apache.xmlgraphics.image.loader.impl.AbstractImageLoaderFactory;

public class ImageLoaderFactoryImageIO extends AbstractImageLoaderFactory
{
    private static final ImageFlavor[] FLAVORS;
    
    @Override
    public String[] getSupportedMIMETypes() {
        return ImageIO.getReaderMIMETypes();
    }
    
    @Override
    public ImageFlavor[] getSupportedFlavors(final String mime) {
        return ImageLoaderFactoryImageIO.FLAVORS;
    }
    
    @Override
    public ImageLoader newImageLoader(final ImageFlavor targetFlavor) {
        return new ImageLoaderImageIO(targetFlavor);
    }
    
    @Override
    public boolean isAvailable() {
        return this.getSupportedMIMETypes().length > 0;
    }
    
    static {
        FLAVORS = new ImageFlavor[] { ImageFlavor.RENDERED_IMAGE, ImageFlavor.BUFFERED_IMAGE };
    }
}
