// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.ext.awt.image.codec.imageio;

import java.awt.image.SampleModel;
import java.io.OutputStream;
import org.apache.batik.ext.awt.image.spi.ImageWriter;
import org.apache.batik.transcoder.TranscodingHints;
import java.io.IOException;
import org.apache.batik.transcoder.TranscoderException;
import org.apache.batik.ext.awt.image.rendered.FormatRed;
import java.awt.image.RenderedImage;
import org.apache.batik.ext.awt.image.GraphicsUtil;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.image.SinglePixelPackedSampleModel;
import org.apache.batik.ext.awt.image.spi.ImageWriterParams;
import org.apache.batik.ext.awt.image.spi.ImageWriterRegistry;
import org.apache.batik.transcoder.TranscoderOutput;
import java.awt.image.BufferedImage;
import org.apache.batik.transcoder.image.TIFFTranscoder;

public class TIFFTranscoderImageIOWriteAdapter implements TIFFTranscoder.WriteAdapter
{
    @Override
    public void writeImage(final TIFFTranscoder transcoder, final BufferedImage img, final TranscoderOutput output) throws TranscoderException {
        final TranscodingHints hints = transcoder.getTranscodingHints();
        final ImageWriter writer = ImageWriterRegistry.getInstance().getWriterFor("image/tiff");
        final ImageWriterParams params = new ImageWriterParams();
        final float PixSzMM = transcoder.getUserAgent().getPixelUnitToMillimeter();
        final int PixSzInch = (int)(25.4 / PixSzMM + 0.5);
        params.setResolution(PixSzInch);
        if (hints.containsKey(TIFFTranscoder.KEY_COMPRESSION_METHOD)) {
            final String method = (String)hints.get(TIFFTranscoder.KEY_COMPRESSION_METHOD);
            if ("packbits".equals(method)) {
                params.setCompressionMethod("PackBits");
            }
            else if ("deflate".equals(method)) {
                params.setCompressionMethod("Deflate");
            }
            else if ("lzw".equals(method)) {
                params.setCompressionMethod("LZW");
            }
            else if ("jpeg".equals(method)) {
                params.setCompressionMethod("JPEG");
            }
        }
        try {
            final OutputStream ostream = output.getOutputStream();
            final int w = img.getWidth();
            final int h = img.getHeight();
            final SinglePixelPackedSampleModel sppsm = (SinglePixelPackedSampleModel)img.getSampleModel();
            final int bands = sppsm.getNumBands();
            final int[] off = new int[bands];
            for (int i = 0; i < bands; ++i) {
                off[i] = i;
            }
            final SampleModel sm = new PixelInterleavedSampleModel(0, w, h, bands, w * bands, off);
            final RenderedImage rimg = new FormatRed(GraphicsUtil.wrap(img), sm);
            writer.writeImage(rimg, ostream, params);
            ostream.flush();
        }
        catch (final IOException ex) {
            throw new TranscoderException(ex);
        }
    }
}
