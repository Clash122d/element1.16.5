// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.filter;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.awt.image.DataBuffer;
import java.awt.Graphics;
import javax.imageio.stream.ImageInputStream;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageReader;
import java.awt.image.DataBufferByte;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.io.SequenceInputStream;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.OutputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

final class JBIG2Filter extends Filter
{
    private static final Log LOG;
    private static boolean levigoLogged;
    
    private static synchronized void logLevigoDonated() {
        if (!JBIG2Filter.levigoLogged) {
            JBIG2Filter.LOG.info("The Levigo JBIG2 plugin has been donated to the Apache Foundation");
            JBIG2Filter.LOG.info("and an improved version is available for download at https://pdfbox.apache.org/download.cgi");
            JBIG2Filter.levigoLogged = true;
        }
    }
    
    @Override
    public DecodeResult decode(final InputStream encoded, final OutputStream decoded, final COSDictionary parameters, final int index, final DecodeOptions options) throws IOException {
        final ImageReader reader = Filter.findImageReader("JBIG2", "jbig2-imageio is not installed");
        if (reader.getClass().getName().contains("levigo")) {
            logLevigoDonated();
        }
        final int bits = parameters.getInt(COSName.BITS_PER_COMPONENT, 1);
        final COSDictionary params = this.getDecodeParams(parameters, index);
        final ImageReadParam irp = reader.getDefaultReadParam();
        irp.setSourceSubsampling(options.getSubsamplingX(), options.getSubsamplingY(), options.getSubsamplingOffsetX(), options.getSubsamplingOffsetY());
        irp.setSourceRegion(options.getSourceRegion());
        options.setFilterSubsampled(true);
        COSStream globals = null;
        if (params != null) {
            globals = (COSStream)params.getDictionaryObject(COSName.JBIG2_GLOBALS);
        }
        ImageInputStream iis = null;
        try {
            if (globals != null) {
                iis = ImageIO.createImageInputStream(new SequenceInputStream(globals.createInputStream(), encoded));
                reader.setInput(iis);
            }
            else {
                iis = ImageIO.createImageInputStream(encoded);
                reader.setInput(iis);
            }
            BufferedImage image;
            try {
                image = reader.read(0, irp);
            }
            catch (final Exception e) {
                throw new IOException("Could not read JBIG2 image", e);
            }
            if (image.getColorModel().getPixelSize() != bits) {
                if (bits != 1) {
                    JBIG2Filter.LOG.warn("Attempting to handle a JBIG2 with more than 1-bit depth");
                }
                final BufferedImage packedImage = new BufferedImage(image.getWidth(), image.getHeight(), 12);
                final Graphics graphics = packedImage.getGraphics();
                graphics.drawImage(image, 0, 0, null);
                graphics.dispose();
                image = packedImage;
            }
            final DataBuffer dBuf = image.getData().getDataBuffer();
            if (dBuf.getDataType() != 0) {
                throw new IOException("Unexpected image buffer type");
            }
            decoded.write(((DataBufferByte)dBuf).getData());
        }
        finally {
            if (iis != null) {
                iis.close();
            }
            reader.dispose();
        }
        return new DecodeResult(parameters);
    }
    
    @Override
    public DecodeResult decode(final InputStream encoded, final OutputStream decoded, final COSDictionary parameters, final int index) throws IOException {
        return this.decode(encoded, decoded, parameters, index, DecodeOptions.DEFAULT);
    }
    
    @Override
    protected void encode(final InputStream input, final OutputStream encoded, final COSDictionary parameters) throws IOException {
        throw new UnsupportedOperationException("JBIG2 encoding not implemented");
    }
    
    static {
        LOG = LogFactory.getLog(JBIG2Filter.class);
        JBIG2Filter.levigoLogged = false;
    }
}
