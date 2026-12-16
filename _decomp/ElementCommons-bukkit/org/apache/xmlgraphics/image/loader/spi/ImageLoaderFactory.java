// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.spi;

import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.ImageFlavor;

public interface ImageLoaderFactory
{
    String[] getSupportedMIMETypes();
    
    ImageFlavor[] getSupportedFlavors(final String p0);
    
    boolean isSupported(final ImageInfo p0);
    
    ImageLoader newImageLoader(final ImageFlavor p0);
    
    @Deprecated
    int getUsagePenalty(final String p0, final ImageFlavor p1);
    
    boolean isAvailable();
}
