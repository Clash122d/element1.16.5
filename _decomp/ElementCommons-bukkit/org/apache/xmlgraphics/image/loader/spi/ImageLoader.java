// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.spi;

import org.apache.xmlgraphics.image.loader.ImageFlavor;
import java.io.IOException;
import org.apache.xmlgraphics.image.loader.ImageException;
import org.apache.xmlgraphics.image.loader.Image;
import org.apache.xmlgraphics.image.loader.ImageSessionContext;
import java.util.Map;
import org.apache.xmlgraphics.image.loader.ImageInfo;

public interface ImageLoader
{
    public static final int NO_LOADING_PENALTY = 0;
    public static final int MEDIUM_LOADING_PENALTY = 10;
    
    Image loadImage(final ImageInfo p0, final Map p1, final ImageSessionContext p2) throws ImageException, IOException;
    
    Image loadImage(final ImageInfo p0, final ImageSessionContext p1) throws ImageException, IOException;
    
    ImageFlavor getTargetFlavor();
    
    int getUsagePenalty();
}
