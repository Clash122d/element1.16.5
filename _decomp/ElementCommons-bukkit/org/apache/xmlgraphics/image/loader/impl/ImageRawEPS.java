// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import java.awt.geom.Rectangle2D;
import java.io.InputStream;
import org.apache.xmlgraphics.image.loader.ImageFlavor;
import org.apache.xmlgraphics.image.loader.ImageInfo;

public class ImageRawEPS extends ImageRawStream
{
    public ImageRawEPS(final ImageInfo info, final InputStreamFactory streamFactory) {
        super(info, ImageFlavor.RAW_EPS, streamFactory);
    }
    
    public ImageRawEPS(final ImageInfo info, final InputStream in) {
        super(info, ImageFlavor.RAW_EPS, in);
    }
    
    public Rectangle2D getBoundingBox() {
        final Rectangle2D bbox = this.getInfo().getCustomObjects().get(PreloaderEPS.EPS_BOUNDING_BOX);
        return bbox;
    }
}
