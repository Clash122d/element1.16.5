// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import java.util.Iterator;
import javax.imageio.ImageReader;
import javax.imageio.ImageIO;
import org.apache.xmlgraphics.image.loader.ImageSize;
import java.io.IOException;
import javax.imageio.stream.ImageInputStream;
import org.apache.xmlgraphics.image.loader.util.ImageUtil;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.ImageContext;
import javax.xml.transform.Source;

public class PreloaderGIF extends AbstractImagePreloader
{
    private static final int GIF_SIG_LENGTH = 10;
    
    @Override
    public ImageInfo preloadImage(final String uri, final Source src, final ImageContext context) throws IOException {
        if (!ImageUtil.hasImageInputStream(src)) {
            return null;
        }
        final ImageInputStream in = ImageUtil.needImageInputStream(src);
        final byte[] header = this.getHeader(in, 10);
        final boolean supported = header[0] == 71 && header[1] == 73 && header[2] == 70 && header[3] == 56 && (header[4] == 55 || header[4] == 57) && header[5] == 97;
        if (supported) {
            final ImageInfo info = new ImageInfo(uri, "image/gif");
            info.setSize(this.determineSize(header, context, in));
            return info;
        }
        return null;
    }
    
    private ImageSize determineSize(final byte[] header, final ImageContext context, final ImageInputStream in) throws IOException {
        final int[] dim = this.extractImageMetadata(in);
        final ImageSize size = new ImageSize(dim[0], dim[1], context.getSourceResolution());
        size.calcSizeFromPixels();
        return size;
    }
    
    private int[] extractImageMetadata(final ImageInputStream in) throws IOException {
        final long startPos = in.getStreamPosition();
        final Iterator readers = ImageIO.getImageReadersByFormatName("gif");
        final ImageReader reader = readers.next();
        reader.setInput(in, true);
        final int width = reader.getWidth(0);
        final int height = reader.getHeight(0);
        final int[] dim = { width, height };
        in.seek(startPos);
        return dim;
    }
}
