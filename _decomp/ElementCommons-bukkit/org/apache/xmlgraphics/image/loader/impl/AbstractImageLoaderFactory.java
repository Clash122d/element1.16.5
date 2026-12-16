// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import org.apache.xmlgraphics.image.loader.spi.ImageLoader;
import org.apache.xmlgraphics.image.loader.ImageFlavor;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.spi.ImageLoaderFactory;

public abstract class AbstractImageLoaderFactory implements ImageLoaderFactory
{
    @Override
    public boolean isSupported(final ImageInfo imageInfo) {
        return true;
    }
    
    @Override
    @Deprecated
    public int getUsagePenalty(final String mime, final ImageFlavor flavor) {
        final ImageLoader loader = this.newImageLoader(flavor);
        return loader.getUsagePenalty();
    }
}
