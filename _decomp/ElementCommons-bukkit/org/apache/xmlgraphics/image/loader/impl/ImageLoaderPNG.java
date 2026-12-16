// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import org.apache.xmlgraphics.image.loader.ImageFlavor;
import java.io.IOException;
import org.apache.xmlgraphics.image.loader.ImageException;
import java.awt.image.RenderedImage;
import org.apache.xmlgraphics.image.codec.util.SeekableStream;
import javax.imageio.stream.ImageInputStream;
import javax.xml.transform.Source;
import java.awt.Color;
import java.io.InputStream;
import org.apache.xmlgraphics.image.codec.png.PNGImageDecoder;
import org.apache.xmlgraphics.image.codec.png.PNGDecodeParam;
import org.apache.xmlgraphics.image.codec.util.ImageInputStreamSeekableStreamAdapter;
import org.apache.xmlgraphics.image.loader.util.ImageUtil;
import org.apache.xmlgraphics.image.loader.Image;
import org.apache.xmlgraphics.image.loader.ImageSessionContext;
import java.util.Map;
import org.apache.xmlgraphics.image.loader.ImageInfo;

public class ImageLoaderPNG extends AbstractImageLoader
{
    @Override
    public Image loadImage(final ImageInfo info, final Map hints, final ImageSessionContext session) throws ImageException, IOException {
        final Source src = session.needSource(info.getOriginalURI());
        final ImageInputStream imgStream = ImageUtil.needImageInputStream(src);
        final SeekableStream seekStream = new ImageInputStreamSeekableStreamAdapter(imgStream);
        final PNGImageDecoder decoder = new PNGImageDecoder((InputStream)seekStream, new PNGDecodeParam());
        final RenderedImage image = decoder.decodeAsRenderedImage();
        return new ImageRendered(info, image, null);
    }
    
    @Override
    public ImageFlavor getTargetFlavor() {
        return ImageFlavor.RENDERED_IMAGE;
    }
    
    @Override
    public int getUsagePenalty() {
        return 1000;
    }
}
