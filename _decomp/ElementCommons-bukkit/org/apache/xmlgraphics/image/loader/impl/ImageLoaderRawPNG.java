// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import org.apache.xmlgraphics.image.loader.ImageException;
import org.apache.xmlgraphics.image.codec.util.SeekableStream;
import javax.imageio.stream.ImageInputStream;
import javax.xml.transform.Source;
import java.io.InputStream;
import org.apache.xmlgraphics.image.codec.util.ImageInputStreamSeekableStreamAdapter;
import org.apache.xmlgraphics.io.XmlSourceUtil;
import org.apache.xmlgraphics.image.loader.util.ImageUtil;
import org.apache.xmlgraphics.image.loader.Image;
import org.apache.xmlgraphics.image.loader.ImageSessionContext;
import java.util.Map;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.ImageFlavor;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class ImageLoaderRawPNG extends AbstractImageLoader
{
    protected static final Log log;
    
    @Override
    public ImageFlavor getTargetFlavor() {
        return ImageFlavor.RAW_PNG;
    }
    
    @Override
    public Image loadImage(final ImageInfo info, final Map hints, final ImageSessionContext session) throws ImageException, IOException {
        if (!"image/png".equals(info.getMimeType())) {
            throw new IllegalArgumentException("ImageInfo must be from a image with MIME type: image/png");
        }
        final Source src = session.needSource(info.getOriginalURI());
        final ImageInputStream in = ImageUtil.needImageInputStream(src);
        XmlSourceUtil.removeStreams(src);
        final SeekableStream seekStream = new ImageInputStreamSeekableStreamAdapter(in);
        final PNGFile im = new PNGFile(seekStream, info.getOriginalURI());
        final ImageRawPNG irpng = im.getImageRawPNG(info);
        return irpng;
    }
    
    @Override
    public int getUsagePenalty() {
        return 1000;
    }
    
    static {
        log = LogFactory.getLog(ImageLoaderRawPNG.class);
    }
}
