// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.xmlgraphics.image.codec.tiff.TIFFField;
import org.apache.xmlgraphics.image.codec.util.SeekableStream;
import org.apache.xmlgraphics.util.UnitConv;
import org.apache.xmlgraphics.image.loader.ImageSize;
import org.apache.xmlgraphics.image.loader.SubImageNotFoundException;
import java.text.MessageFormat;
import org.apache.xmlgraphics.image.codec.tiff.TIFFDirectory;
import org.apache.xmlgraphics.image.loader.util.SeekableStreamAdapter;
import org.apache.xmlgraphics.image.loader.ImageException;
import java.io.IOException;
import javax.imageio.stream.ImageInputStream;
import org.apache.xmlgraphics.image.loader.util.ImageUtil;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.ImageContext;
import javax.xml.transform.Source;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PreloaderTIFF extends AbstractImagePreloader
{
    private static Log log;
    private static final int TIFF_SIG_LENGTH = 8;
    
    @Override
    public ImageInfo preloadImage(final String uri, final Source src, final ImageContext context) throws IOException, ImageException {
        if (!ImageUtil.hasImageInputStream(src)) {
            return null;
        }
        final ImageInputStream in = ImageUtil.needImageInputStream(src);
        final byte[] header = this.getHeader(in, 8);
        boolean supported = false;
        if (header[0] == 73 && header[1] == 73 && header[2] == 42 && header[3] == 0) {
            supported = true;
        }
        if (header[0] == 77 && header[1] == 77 && header[2] == 0 && header[3] == 42) {
            supported = true;
        }
        if (supported) {
            final ImageInfo info = this.createImageInfo(uri, in, context);
            return info;
        }
        return null;
    }
    
    private ImageInfo createImageInfo(final String uri, final ImageInputStream in, final ImageContext context) throws IOException, ImageException {
        ImageInfo info = null;
        in.mark();
        try {
            final int pageIndex = ImageUtil.needPageIndexFromURI(uri);
            final SeekableStream seekable = new SeekableStreamAdapter(in);
            TIFFDirectory dir;
            try {
                dir = new TIFFDirectory(seekable, pageIndex);
            }
            catch (final IllegalArgumentException iae) {
                final String errorMessage = MessageFormat.format("Subimage {0} does not exist.", pageIndex);
                throw new SubImageNotFoundException(errorMessage);
            }
            final int width = (int)dir.getFieldAsLong(256);
            final int height = (int)dir.getFieldAsLong(257);
            final ImageSize size = new ImageSize();
            size.setSizeInPixels(width, height);
            int unit = 2;
            if (dir.isTagPresent(296)) {
                unit = (int)dir.getFieldAsLong(296);
            }
            if (unit == 2 || unit == 3) {
                final TIFFField fldx = dir.getField(282);
                final TIFFField fldy = dir.getField(283);
                float yRes;
                float xRes;
                if (fldx == null || fldy == null) {
                    unit = 2;
                    xRes = (yRes = context.getSourceResolution());
                }
                else {
                    xRes = fldx.getAsFloat(0);
                    yRes = fldy.getAsFloat(0);
                }
                if (xRes == 0.0f || yRes == 0.0f) {
                    size.setResolution(context.getSourceResolution());
                }
                else if (unit == 2) {
                    size.setResolution(xRes, yRes);
                }
                else {
                    size.setResolution(UnitConv.in2mm(xRes) / 10.0, UnitConv.in2mm(yRes) / 10.0);
                }
            }
            else {
                size.setResolution(context.getSourceResolution());
            }
            size.calcSizeFromPixels();
            if (PreloaderTIFF.log.isTraceEnabled()) {
                PreloaderTIFF.log.trace("TIFF image detected: " + size);
            }
            info = new ImageInfo(uri, "image/tiff");
            info.setSize(size);
            TIFFField fld = dir.getField(259);
            if (fld != null) {
                final int compression = fld.getAsInt(0);
                if (PreloaderTIFF.log.isTraceEnabled()) {
                    PreloaderTIFF.log.trace("TIFF compression: " + compression);
                }
                info.getCustomObjects().put("TIFF_COMPRESSION", compression);
            }
            fld = dir.getField(322);
            if (fld != null) {
                if (PreloaderTIFF.log.isTraceEnabled()) {
                    PreloaderTIFF.log.trace("TIFF is tiled");
                }
                info.getCustomObjects().put("TIFF_TILED", Boolean.TRUE);
            }
            fld = dir.getField(278);
            int stripCount;
            if (fld == null) {
                stripCount = 1;
            }
            else {
                stripCount = (int)Math.ceil(size.getHeightPx() / (double)fld.getAsLong(0));
            }
            if (PreloaderTIFF.log.isTraceEnabled()) {
                PreloaderTIFF.log.trace("TIFF has " + stripCount + " strips.");
            }
            info.getCustomObjects().put("TIFF_STRIP_COUNT", stripCount);
            try {
                new TIFFDirectory(seekable, pageIndex + 1);
                info.getCustomObjects().put(ImageInfo.HAS_MORE_IMAGES, Boolean.TRUE);
                if (PreloaderTIFF.log.isTraceEnabled()) {
                    PreloaderTIFF.log.trace("TIFF is multi-page.");
                }
            }
            catch (final IllegalArgumentException iae2) {
                info.getCustomObjects().put(ImageInfo.HAS_MORE_IMAGES, Boolean.FALSE);
            }
        }
        finally {
            in.reset();
        }
        return info;
    }
    
    static {
        PreloaderTIFF.log = LogFactory.getLog(PreloaderTIFF.class);
    }
}
