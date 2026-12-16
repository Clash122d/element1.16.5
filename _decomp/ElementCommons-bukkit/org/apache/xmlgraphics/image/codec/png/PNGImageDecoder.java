// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.codec.png;

import org.apache.xmlgraphics.image.codec.util.SeekableStream;
import org.apache.xmlgraphics.image.codec.util.ImageInputStreamSeekableStreamAdapter;
import org.apache.xmlgraphics.image.loader.ImageSize;
import javax.imageio.stream.ImageInputStream;
import java.io.IOException;
import org.apache.xmlgraphics.image.codec.util.PropertyUtil;
import java.awt.image.RenderedImage;
import org.apache.xmlgraphics.image.codec.util.ImageDecodeParam;
import java.io.InputStream;
import org.apache.xmlgraphics.image.codec.util.ImageDecoderImpl;

public class PNGImageDecoder extends ImageDecoderImpl
{
    public PNGImageDecoder(final InputStream input, final PNGDecodeParam param) {
        super(input, param);
    }
    
    @Override
    public RenderedImage decodeAsRenderedImage(final int page) throws IOException {
        if (page != 0) {
            throw new IOException(PropertyUtil.getString("PNGImageDecoder19"));
        }
        return new PNGImage(this.input, (PNGDecodeParam)this.param);
    }
    
    public static void readPNGHeader(final ImageInputStream inputStream, final ImageSize size) throws IOException {
        final SeekableStream seekStream = new ImageInputStreamSeekableStreamAdapter(inputStream) {
            @Override
            public void close() throws IOException {
            }
        };
        final PNGImage pngImage = new PNGImage(seekStream);
        size.setSizeInPixels(pngImage.getWidth(), pngImage.getHeight());
        double dpiHorz = size.getDpiHorizontal();
        double dpiVert = size.getDpiVertical();
        if (pngImage.unitSpecifier == 1) {
            if (pngImage.xPixelsPerUnit != 0) {
                dpiHorz = pngImage.xPixelsPerUnit * 0.0254;
            }
            if (pngImage.yPixelsPerUnit != 0) {
                dpiVert = pngImage.yPixelsPerUnit * 0.0254;
            }
        }
        size.setResolution(dpiHorz, dpiVert);
        size.calcSizeFromPixels();
    }
}
