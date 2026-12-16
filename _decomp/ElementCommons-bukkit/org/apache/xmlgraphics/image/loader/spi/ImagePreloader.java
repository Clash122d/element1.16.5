// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.spi;

import java.io.IOException;
import org.apache.xmlgraphics.image.loader.ImageException;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.ImageContext;
import javax.xml.transform.Source;

public interface ImagePreloader
{
    public static final int DEFAULT_PRIORITY = 1000;
    
    ImageInfo preloadImage(final String p0, final Source p1, final ImageContext p2) throws ImageException, IOException;
    
    int getPriority();
}
