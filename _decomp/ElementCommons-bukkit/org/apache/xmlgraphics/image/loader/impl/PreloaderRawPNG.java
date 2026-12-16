// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import java.io.IOException;
import org.apache.xmlgraphics.image.loader.ImageException;
import javax.imageio.stream.ImageInputStream;
import org.apache.xmlgraphics.image.codec.png.PNGImageDecoder;
import org.apache.xmlgraphics.image.loader.ImageSize;
import java.nio.ByteBuffer;
import org.apache.xmlgraphics.image.loader.util.ImageUtil;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.ImageContext;
import javax.xml.transform.Source;

public class PreloaderRawPNG extends AbstractImagePreloader
{
    @Override
    public ImageInfo preloadImage(final String uri, final Source src, final ImageContext context) throws ImageException, IOException {
        if (!ImageUtil.hasImageInputStream(src)) {
            return null;
        }
        final ImageInputStream in = ImageUtil.needImageInputStream(src);
        final long bb = ByteBuffer.wrap(this.getHeader(in, 8)).getLong();
        if (bb != -8552249625308161526L) {
            return null;
        }
        in.mark();
        final ImageSize size = new ImageSize();
        size.setResolution(context.getSourceResolution());
        try {
            PNGImageDecoder.readPNGHeader(in, size);
        }
        finally {
            in.reset();
        }
        final ImageInfo info = new ImageInfo(uri, "image/png");
        info.setSize(size);
        return info;
    }
    
    @Override
    public int getPriority() {
        return 2000;
    }
}
