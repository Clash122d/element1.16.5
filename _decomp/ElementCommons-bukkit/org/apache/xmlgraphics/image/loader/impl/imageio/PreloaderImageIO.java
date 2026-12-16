// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl.imageio;

import javax.imageio.metadata.IIOMetadata;
import java.util.Iterator;
import javax.imageio.stream.ImageInputStream;
import org.apache.xmlgraphics.image.loader.ImageException;
import java.io.IOException;
import org.apache.xmlgraphics.image.loader.ImageSize;
import javax.imageio.ImageReader;
import javax.imageio.ImageIO;
import org.apache.xmlgraphics.image.loader.util.ImageUtil;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.ImageContext;
import javax.xml.transform.Source;
import org.apache.xmlgraphics.image.loader.impl.AbstractImagePreloader;

public class PreloaderImageIO extends AbstractImagePreloader
{
    @Override
    public ImageInfo preloadImage(final String uri, final Source src, final ImageContext context) throws IOException, ImageException {
        if (!ImageUtil.hasImageInputStream(src)) {
            return null;
        }
        final ImageInputStream in = ImageUtil.needImageInputStream(src);
        final Iterator iter = ImageIO.getImageReaders(in);
        if (!iter.hasNext()) {
            return null;
        }
        IOException firstIOException = null;
        IIOMetadata iiometa = null;
        ImageSize size = null;
        String mime = null;
        while (iter.hasNext()) {
            in.mark();
            final ImageReader reader = iter.next();
            try {
                reader.setInput(ImageUtil.ignoreFlushing(in), true, false);
                final int imageIndex = 0;
                iiometa = reader.getImageMetadata(0);
                size = new ImageSize();
                size.setSizeInPixels(reader.getWidth(0), reader.getHeight(0));
                mime = reader.getOriginatingProvider().getMIMETypes()[0];
                break;
            }
            catch (final IOException ioe) {
                if (firstIOException != null) {
                    continue;
                }
                firstIOException = ioe;
            }
            finally {
                reader.dispose();
                in.reset();
            }
        }
        if (iiometa == null) {
            if (firstIOException == null) {
                throw new ImageException("Could not extract image metadata");
            }
            throw new ImageException("I/O error while extracting image metadata" + ((firstIOException.getMessage() != null) ? (": " + firstIOException.getMessage()) : ""), firstIOException);
        }
        else {
            size.setResolution(context.getSourceResolution());
            ImageIOUtil.extractResolution(iiometa, size);
            if (size.getWidthPx() <= 0 || size.getHeightPx() <= 0) {
                return null;
            }
            if (size.getWidthMpt() == 0) {
                size.calcSizeFromPixels();
            }
            final ImageInfo info = new ImageInfo(uri, mime);
            info.getCustomObjects().put(ImageIOUtil.IMAGEIO_METADATA, iiometa);
            info.setSize(size);
            return info;
        }
    }
    
    @Override
    public int getPriority() {
        return 2000;
    }
}
