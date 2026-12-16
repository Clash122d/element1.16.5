// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.ext.awt.image.codec.imageio;

import java.io.OutputStream;
import org.apache.batik.ext.awt.image.spi.ImageWriter;
import org.apache.batik.transcoder.TranscodingHints;
import java.io.IOException;
import org.apache.batik.transcoder.TranscoderException;
import java.awt.image.RenderedImage;
import org.apache.batik.ext.awt.image.spi.ImageWriterParams;
import org.apache.batik.ext.awt.image.spi.ImageWriterRegistry;
import org.apache.batik.ext.awt.image.rendered.IndexImage;
import org.apache.batik.transcoder.TranscoderOutput;
import java.awt.image.BufferedImage;
import org.apache.batik.transcoder.image.PNGTranscoder;

public class PNGTranscoderImageIOWriteAdapter implements PNGTranscoder.WriteAdapter
{
    @Override
    public void writeImage(final PNGTranscoder transcoder, BufferedImage img, final TranscoderOutput output) throws TranscoderException {
        final TranscodingHints hints = transcoder.getTranscodingHints();
        int n = -1;
        if (hints.containsKey(PNGTranscoder.KEY_INDEXED)) {
            n = (int)hints.get(PNGTranscoder.KEY_INDEXED);
            if (n == 1 || n == 2 || n == 4 || n == 8) {
                img = IndexImage.getIndexedImage(img, 1 << n);
            }
        }
        final ImageWriter writer = ImageWriterRegistry.getInstance().getWriterFor("image/png");
        final ImageWriterParams params = new ImageWriterParams();
        final float PixSzMM = transcoder.getUserAgent().getPixelUnitToMillimeter();
        final int PixSzInch = (int)(25.4 / PixSzMM + 0.5);
        params.setResolution(PixSzInch);
        try {
            final OutputStream ostream = output.getOutputStream();
            writer.writeImage(img, ostream, params);
            ostream.flush();
        }
        catch (final IOException ex) {
            throw new TranscoderException(ex);
        }
    }
}
