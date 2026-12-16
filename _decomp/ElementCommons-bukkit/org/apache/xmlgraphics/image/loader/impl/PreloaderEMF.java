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

public class PreloaderEMF extends AbstractImagePreloader
{
    protected static final int EMF_SIG_LENGTH = 88;
    private static final int SIGNATURE_OFFSET = 40;
    private static final int WIDTH_OFFSET = 32;
    private static final int HEIGHT_OFFSET = 36;
    private static final int HRES_PIXEL_OFFSET = 72;
    private static final int VRES_PIXEL_OFFSET = 76;
    private static final int HRES_MM_OFFSET = 80;
    private static final int VRES_MM_OFFSET = 84;
    
    @Override
    public ImageInfo preloadImage(final String uri, final Source src, final ImageContext context) throws IOException, ImageException {
        if (!ImageUtil.hasImageInputStream(src)) {
            return null;
        }
        final ImageInputStream in = ImageUtil.needImageInputStream(src);
        final byte[] header = this.getHeader(in, 88);
        final boolean supported = header[40] == 32 && header[41] == 69 && header[42] == 77 && header[43] == 70;
        if (supported) {
            final ImageInfo info = new ImageInfo(uri, "image/emf");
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
            in.skipBytes(32);
            int width = (int)in.readUnsignedInt();
            int height = (int)in.readUnsignedInt();
            in.skipBytes(32);
            final long hresPixel = in.readUnsignedInt();
            final long vresPixel = in.readUnsignedInt();
            final long hresMM = in.readUnsignedInt();
            final long vresMM = in.readUnsignedInt();
            final double resHorz = hresPixel / UnitConv.mm2in((double)hresMM);
            final double resVert = vresPixel / UnitConv.mm2in((double)vresMM);
            size.setResolution(resHorz, resVert);
            width = (int)Math.round(UnitConv.mm2mpt(width / 100.0f));
            height = (int)Math.round(UnitConv.mm2mpt(height / 100.0f));
            size.setSizeInMillipoints(width, height);
            size.calcPixelsFromSize();
            return size;
        }
        finally {
            in.setByteOrder(oldByteOrder);
            in.reset();
        }
    }
}
