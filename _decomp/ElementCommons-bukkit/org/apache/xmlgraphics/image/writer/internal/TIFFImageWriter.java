// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.writer.internal;

import org.apache.xmlgraphics.image.writer.MultiImageWriter;
import org.apache.xmlgraphics.image.codec.tiff.TIFFField;
import org.apache.xmlgraphics.image.writer.ResolutionUnit;
import org.apache.xmlgraphics.image.codec.tiff.CompressionValue;
import org.apache.xmlgraphics.image.codec.tiff.TIFFEncodeParam;
import org.apache.xmlgraphics.image.codec.util.ImageEncodeParam;
import org.apache.xmlgraphics.image.codec.tiff.TIFFImageEncoder;
import java.io.IOException;
import org.apache.xmlgraphics.image.writer.ImageWriterParams;
import java.io.OutputStream;
import java.awt.image.RenderedImage;
import org.apache.xmlgraphics.image.writer.AbstractImageWriter;

public class TIFFImageWriter extends AbstractImageWriter
{
    @Override
    public void writeImage(final RenderedImage image, final OutputStream out) throws IOException {
        this.writeImage(image, out, null);
    }
    
    @Override
    public void writeImage(final RenderedImage image, final OutputStream out, final ImageWriterParams params) throws IOException {
        final TIFFEncodeParam encodeParams = this.createTIFFEncodeParams(params);
        final TIFFImageEncoder encoder = new TIFFImageEncoder(out, encodeParams);
        encoder.encode(image);
    }
    
    private TIFFEncodeParam createTIFFEncodeParams(final ImageWriterParams params) {
        final TIFFEncodeParam encodeParams = new TIFFEncodeParam();
        if (params == null) {
            encodeParams.setCompression(CompressionValue.NONE);
        }
        else {
            encodeParams.setCompression(CompressionValue.getValue(params.getCompressionMethod()));
            if (params.getResolution() != null) {
                int numPixX;
                int numPixY;
                int denom;
                if (ResolutionUnit.INCH == params.getResolutionUnit()) {
                    numPixX = params.getXResolution();
                    numPixY = params.getYResolution();
                    denom = 1;
                }
                else {
                    final float pixXSzMM = 25.4f / params.getXResolution();
                    final float pixYSzMM = 25.4f / params.getYResolution();
                    numPixX = (int)(100000.0f / pixXSzMM + 0.5);
                    numPixY = (int)(100000.0f / pixYSzMM + 0.5);
                    denom = 10000;
                }
                final long[] xRational = { numPixX, denom };
                final long[] yRational = { numPixY, denom };
                final TIFFField[] fields = { new TIFFField(296, 3, 1, new char[] { (char)params.getResolutionUnit().getValue() }), new TIFFField(282, 5, 1, new long[][] { xRational }), new TIFFField(283, 5, 1, new long[][] { yRational }) };
                encodeParams.setExtraFields(fields);
            }
        }
        return encodeParams;
    }
    
    @Override
    public String getMIMEType() {
        return "image/tiff";
    }
    
    @Override
    public MultiImageWriter createMultiImageWriter(final OutputStream out) throws IOException {
        return new TIFFMultiImageWriter(out);
    }
    
    @Override
    public boolean supportsMultiImageWriter() {
        return true;
    }
    
    private class TIFFMultiImageWriter implements MultiImageWriter
    {
        private OutputStream out;
        private TIFFEncodeParam encodeParams;
        private TIFFImageEncoder encoder;
        private Object context;
        
        public TIFFMultiImageWriter(final OutputStream out) throws IOException {
            this.out = out;
        }
        
        @Override
        public void writeImage(final RenderedImage image, final ImageWriterParams params) throws IOException {
            if (this.encoder == null) {
                this.encodeParams = TIFFImageWriter.this.createTIFFEncodeParams(params);
                this.encoder = new TIFFImageEncoder(this.out, this.encodeParams);
            }
            this.context = this.encoder.encodeMultiple(this.context, image);
        }
        
        @Override
        public void close() throws IOException {
            if (this.encoder != null) {
                this.encoder.finishMultiple(this.context);
            }
            this.encoder = null;
            this.encodeParams = null;
            this.out.flush();
        }
    }
}
