// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import java.io.IOException;
import org.apache.xmlgraphics.image.loader.ImageException;
import javax.xml.transform.Source;
import org.apache.xmlgraphics.io.XmlSourceUtil;
import org.apache.xmlgraphics.image.loader.Image;
import org.apache.xmlgraphics.image.loader.ImageSessionContext;
import java.util.Map;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.ImageFlavor;

public class ImageLoaderRaw extends AbstractImageLoader
{
    private String mime;
    private ImageFlavor targetFlavor;
    
    public ImageLoaderRaw(final ImageFlavor targetFlavor) {
        this.targetFlavor = targetFlavor;
        this.mime = ImageLoaderFactoryRaw.getMimeForRawFlavor(targetFlavor);
    }
    
    @Override
    public ImageFlavor getTargetFlavor() {
        return this.targetFlavor;
    }
    
    @Override
    public Image loadImage(final ImageInfo info, final Map hints, final ImageSessionContext session) throws ImageException, IOException {
        if (!this.mime.equals(info.getMimeType())) {
            throw new IllegalArgumentException("ImageInfo must be from a image with MIME type: " + this.mime);
        }
        final Source src = session.needSource(info.getOriginalURI());
        final ImageRawStream rawImage = new ImageRawStream(info, this.getTargetFlavor(), XmlSourceUtil.needInputStream(src));
        return rawImage;
    }
}
