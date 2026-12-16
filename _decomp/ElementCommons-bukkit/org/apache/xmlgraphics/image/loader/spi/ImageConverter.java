// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.spi;

import org.apache.xmlgraphics.image.loader.ImageFlavor;
import java.io.IOException;
import org.apache.xmlgraphics.image.loader.ImageException;
import java.util.Map;
import org.apache.xmlgraphics.image.loader.Image;

public interface ImageConverter
{
    public static final int NO_CONVERSION_PENALTY = 0;
    public static final int MINIMAL_CONVERSION_PENALTY = 1;
    public static final int MEDIUM_CONVERSION_PENALTY = 10;
    
    Image convert(final Image p0, final Map p1) throws ImageException, IOException;
    
    ImageFlavor getTargetFlavor();
    
    ImageFlavor getSourceFlavor();
    
    int getConversionPenalty();
}
