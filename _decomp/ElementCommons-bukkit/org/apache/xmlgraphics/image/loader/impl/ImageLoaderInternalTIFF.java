// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import org.apache.xmlgraphics.image.codec.util.SeekableStream;
import javax.imageio.stream.ImageInputStream;
import javax.xml.transform.Source;
import org.apache.xmlgraphics.image.loader.ImageException;
import java.awt.Color;
import java.awt.image.RenderedImage;
import org.apache.xmlgraphics.image.codec.tiff.TIFFDecodeParam;
import org.apache.xmlgraphics.image.codec.tiff.TIFFImage;
import org.apache.xmlgraphics.image.codec.util.ImageInputStreamSeekableStreamAdapter;
import org.apache.xmlgraphics.image.loader.util.ImageUtil;
import org.apache.xmlgraphics.image.loader.Image;
import org.apache.xmlgraphics.image.loader.ImageSessionContext;
import java.util.Map;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.ImageFlavor;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class ImageLoaderInternalTIFF extends AbstractImageLoader
{
    protected static final Log log;
    
    @Override
    public ImageFlavor getTargetFlavor() {
        return ImageFlavor.RENDERED_IMAGE;
    }
    
    @Override
    public Image loadImage(final ImageInfo info, final Map hints, final ImageSessionContext session) throws ImageException, IOException {
        final Source src = session.needSource(info.getOriginalURI());
        final ImageInputStream imgStream = ImageUtil.needImageInputStream(src);
        final SeekableStream seekStream = new ImageInputStreamSeekableStreamAdapter(imgStream);
        try {
            final TIFFImage img = new TIFFImage(seekStream, null, 0);
            return new ImageRendered(info, img, null);
        }
        catch (final RuntimeException e) {
            throw new ImageException("Could not load image with internal TIFF codec", e);
        }
    }
    
    @Override
    public int getUsagePenalty() {
        return 1000;
    }
    
    static {
        log = LogFactory.getLog(ImageLoaderInternalTIFF.class);
    }
}
