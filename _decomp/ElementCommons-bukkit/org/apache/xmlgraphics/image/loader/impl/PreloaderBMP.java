// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import org.apache.xmlgraphics.util.UnitConv;
import java.nio.ByteOrder;
import org.apache.xmlgraphics.image.loader.ImageSize;
import org.apache.xmlgraphics.image.loader.ImageException;
import java.io.IOException;
import javax.imageio.stream.ImageInputStream;
import org.apache.xmlgraphics.image.loader.util.ImageUtil;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.ImageContext;
import javax.xml.transform.Source;

public class PreloaderBMP extends AbstractImagePreloader
{
    protected static final int BMP_SIG_LENGTH = 2;
    private static final int WIDTH_OFFSET = 18;
    
    @Override
    public ImageInfo preloadImage(final String uri, final Source src, final ImageContext context) throws IOException, ImageException {
        if (!ImageUtil.hasImageInputStream(src)) {
            return null;
        }
        final ImageInputStream in = ImageUtil.needImageInputStream(src);
        final byte[] header = this.getHeader(in, 2);
        final boolean supported = header[0] == 66 && header[1] == 77;
        if (supported) {
            final ImageInfo info = new ImageInfo(uri, "image/bmp");
            info.setSize(this.determineSize(in, context));
            return info;
        }
        return null;
    }
    
    private ImageSize determineSize(final ImageInputStream in, final ImageContext context) throws IOException, ImageException {
        in.mark();
        final ByteOrder oldByteOrder = in.getByteOrder();
        try {
            final ImageSize size = new ImageSize();
            in.setByteOrder(ByteOrder.LITTLE_ENDIAN);
            in.skipBytes(18);
            final int width = in.readInt();
            final int height = in.readInt();
            size.setSizeInPixels(width, height);
            in.skipBytes(12);
            final int xRes = in.readInt();
            double xResDPI = UnitConv.in2mm(xRes / 1000.0);
            if (xResDPI == 0.0) {
                xResDPI = context.getSourceResolution();
            }
            final int yRes = in.readInt();
            double yResDPI = UnitConv.in2mm(yRes / 1000.0);
            if (yResDPI == 0.0) {
                yResDPI = context.getSourceResolution();
            }
            size.setResolution(xResDPI, yResDPI);
            size.calcSizeFromPixels();
            return size;
        }
        finally {
            in.setByteOrder(oldByteOrder);
            in.reset();
        }
    }
}
