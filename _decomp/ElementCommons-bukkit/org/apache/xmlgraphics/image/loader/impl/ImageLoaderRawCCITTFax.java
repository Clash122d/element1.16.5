// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import java.io.FilterInputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import java.io.InputStream;
import org.apache.xmlgraphics.image.codec.tiff.TIFFField;
import org.apache.xmlgraphics.image.codec.util.SeekableStream;
import javax.imageio.stream.ImageInputStream;
import javax.xml.transform.Source;
import org.apache.xmlgraphics.util.io.SubInputStream;
import org.apache.xmlgraphics.io.XmlSourceUtil;
import org.apache.xmlgraphics.image.loader.ImageException;
import org.apache.xmlgraphics.image.codec.tiff.TIFFDirectory;
import org.apache.xmlgraphics.image.loader.util.SeekableStreamAdapter;
import org.apache.xmlgraphics.image.loader.util.ImageUtil;
import org.apache.xmlgraphics.image.loader.Image;
import org.apache.xmlgraphics.image.loader.ImageSessionContext;
import java.util.Map;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.ImageFlavor;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class ImageLoaderRawCCITTFax extends AbstractImageLoader implements JPEGConstants
{
    private static final int COMPRESSION_CCITT_1D = 2;
    private static final int COMPRESSION_FAX_GROUP3 = 3;
    private static final int COMPRESSION_FAX_GROUP4 = 4;
    protected static final Log log;
    
    @Override
    public ImageFlavor getTargetFlavor() {
        return ImageFlavor.RAW_CCITTFAX;
    }
    
    @Override
    public Image loadImage(final ImageInfo info, final Map hints, final ImageSessionContext session) throws ImageException, IOException {
        if (!"image/tiff".equals(info.getMimeType())) {
            throw new IllegalArgumentException("ImageInfo must be from a image with MIME type: image/tiff");
        }
        int fillOrder = 1;
        int compression = 1;
        final Source src = session.needSource(info.getOriginalURI());
        final ImageInputStream in = ImageUtil.needImageInputStream(src);
        in.mark();
        long stripOffset;
        long stripLength;
        try {
            final SeekableStream seekable = new SeekableStreamAdapter(in);
            final TIFFDirectory dir = new TIFFDirectory(seekable, 0);
            TIFFField fld = dir.getField(259);
            if (fld != null) {
                compression = fld.getAsInt(0);
                switch (compression) {
                    case 2:
                    case 4: {
                        break;
                    }
                    case 3: {
                        compression = 2;
                        fld = dir.getField(292);
                        if (fld != null) {
                            final long t4Options = fld.getAsLong(0);
                            if ((t4Options & 0x1L) != 0x0L) {
                                compression = 3;
                            }
                            break;
                        }
                        break;
                    }
                    default: {
                        ImageLoaderRawCCITTFax.log.debug("Unsupported compression " + compression);
                        throw new ImageException("ImageLoader doesn't support TIFF compression: " + compression);
                    }
                }
            }
            fld = dir.getField(266);
            if (fld != null) {
                fillOrder = fld.getAsInt(0);
            }
            fld = dir.getField(278);
            int stripCount;
            if (fld == null) {
                stripCount = 1;
            }
            else {
                stripCount = (int)(info.getSize().getHeightPx() / fld.getAsLong(0));
            }
            if (stripCount > 1) {
                ImageLoaderRawCCITTFax.log.debug("More than one strip found in TIFF image.");
                throw new ImageException("ImageLoader doesn't support multiple strips");
            }
            stripOffset = dir.getField(273).getAsLong(0);
            stripLength = dir.getField(279).getAsLong(0);
        }
        finally {
            in.reset();
        }
        in.seek(stripOffset);
        InputStream subin = new SubInputStream(XmlSourceUtil.needInputStream(src), stripLength, true);
        if (fillOrder == 2) {
            subin = new FillOrderChangeInputStream(subin);
        }
        final ImageRawCCITTFax rawImage = new ImageRawCCITTFax(info, subin, compression);
        XmlSourceUtil.removeStreams(src);
        return rawImage;
    }
    
    static {
        log = LogFactory.getLog(ImageLoaderRawCCITTFax.class);
    }
    
    private static class FillOrderChangeInputStream extends FilterInputStream
    {
        private static final byte[] FLIP_TABLE;
        
        protected FillOrderChangeInputStream(final InputStream in) {
            super(in);
        }
        
        @Override
        public int read(final byte[] b, final int off, final int len) throws IOException {
            final int result = super.read(b, off, len);
            if (result > 0) {
                for (int endpos = off + result, i = off; i < endpos; ++i) {
                    b[i] = FillOrderChangeInputStream.FLIP_TABLE[b[i] & 0xFF];
                }
            }
            return result;
        }
        
        @Override
        public int read() throws IOException {
            final int b = super.read();
            if (b < 0) {
                return b;
            }
            return FillOrderChangeInputStream.FLIP_TABLE[b] & 0xFF;
        }
        
        static {
            FLIP_TABLE = new byte[] { 0, -128, 64, -64, 32, -96, 96, -32, 16, -112, 80, -48, 48, -80, 112, -16, 8, -120, 72, -56, 40, -88, 104, -24, 24, -104, 88, -40, 56, -72, 120, -8, 4, -124, 68, -60, 36, -92, 100, -28, 20, -108, 84, -44, 52, -76, 116, -12, 12, -116, 76, -52, 44, -84, 108, -20, 28, -100, 92, -36, 60, -68, 124, -4, 2, -126, 66, -62, 34, -94, 98, -30, 18, -110, 82, -46, 50, -78, 114, -14, 10, -118, 74, -54, 42, -86, 106, -22, 26, -102, 90, -38, 58, -70, 122, -6, 6, -122, 70, -58, 38, -90, 102, -26, 22, -106, 86, -42, 54, -74, 118, -10, 14, -114, 78, -50, 46, -82, 110, -18, 30, -98, 94, -34, 62, -66, 126, -2, 1, -127, 65, -63, 33, -95, 97, -31, 17, -111, 81, -47, 49, -79, 113, -15, 9, -119, 73, -55, 41, -87, 105, -23, 25, -103, 89, -39, 57, -71, 121, -7, 5, -123, 69, -59, 37, -91, 101, -27, 21, -107, 85, -43, 53, -75, 117, -11, 13, -115, 77, -51, 45, -83, 109, -19, 29, -99, 93, -35, 61, -67, 125, -3, 3, -125, 67, -61, 35, -93, 99, -29, 19, -109, 83, -45, 51, -77, 115, -13, 11, -117, 75, -53, 43, -85, 107, -21, 27, -101, 91, -37, 59, -69, 123, -5, 7, -121, 71, -57, 39, -89, 103, -25, 23, -105, 87, -41, 55, -73, 119, -9, 15, -113, 79, -49, 47, -81, 111, -17, 31, -97, 95, -33, 63, -65, 127, -1 };
        }
    }
}
