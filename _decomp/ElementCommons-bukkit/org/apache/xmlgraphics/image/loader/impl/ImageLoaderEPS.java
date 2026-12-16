// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import java.io.IOException;
import org.apache.xmlgraphics.image.loader.ImageException;
import java.io.InputStream;
import javax.xml.transform.Source;
import org.apache.xmlgraphics.util.io.SubInputStream;
import org.apache.xmlgraphics.io.XmlSourceUtil;
import org.apache.xmlgraphics.image.loader.Image;
import org.apache.xmlgraphics.image.loader.ImageSessionContext;
import java.util.Map;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.ImageFlavor;

public class ImageLoaderEPS extends AbstractImageLoader
{
    @Override
    public ImageFlavor getTargetFlavor() {
        return ImageFlavor.RAW_EPS;
    }
    
    @Override
    public Image loadImage(final ImageInfo info, final Map hints, final ImageSessionContext session) throws ImageException, IOException {
        if (!"application/postscript".equals(info.getMimeType())) {
            throw new IllegalArgumentException("ImageInfo must be from a image with MIME type: application/postscript");
        }
        final Source src = session.needSource(info.getOriginalURI());
        InputStream in = XmlSourceUtil.needInputStream(src);
        XmlSourceUtil.removeStreams(src);
        final PreloaderEPS.EPSBinaryFileHeader binaryHeader = info.getCustomObjects().get(PreloaderEPS.EPS_BINARY_HEADER);
        if (binaryHeader != null) {
            in.skip(binaryHeader.getPSStart());
            in = new SubInputStream(in, binaryHeader.getPSLength(), true);
        }
        final ImageRawEPS epsImage = new ImageRawEPS(info, in);
        return epsImage;
    }
}
