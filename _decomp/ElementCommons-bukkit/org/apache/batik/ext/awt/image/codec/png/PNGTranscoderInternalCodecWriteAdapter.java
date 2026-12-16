// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.ext.awt.image.codec.png;

import java.io.OutputStream;
import org.apache.batik.transcoder.TranscodingHints;
import java.io.IOException;
import org.apache.batik.transcoder.TranscoderException;
import java.awt.image.RenderedImage;
import org.apache.batik.ext.awt.image.rendered.IndexImage;
import org.apache.batik.transcoder.TranscoderOutput;
import java.awt.image.BufferedImage;
import org.apache.batik.transcoder.image.PNGTranscoder;

public class PNGTranscoderInternalCodecWriteAdapter implements PNGTranscoder.WriteAdapter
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
        final PNGEncodeParam params = PNGEncodeParam.getDefaultEncodeParam(img);
        if (params instanceof PNGEncodeParam.RGB) {
            ((PNGEncodeParam.RGB)params).setBackgroundRGB(new int[] { 255, 255, 255 });
        }
        if (hints.containsKey(PNGTranscoder.KEY_GAMMA)) {
            final float gamma = (float)hints.get(PNGTranscoder.KEY_GAMMA);
            if (gamma > 0.0f) {
                params.setGamma(gamma);
            }
            params.setChromaticity(PNGTranscoder.DEFAULT_CHROMA);
        }
        else {
            params.setSRGBIntent(0);
        }
        final float PixSzMM = transcoder.getUserAgent().getPixelUnitToMillimeter();
        final int numPix = (int)(1000.0f / PixSzMM + 0.5);
        params.setPhysicalDimension(numPix, numPix, 1);
        try {
            final OutputStream ostream = output.getOutputStream();
            final PNGImageEncoder pngEncoder = new PNGImageEncoder(ostream, params);
            pngEncoder.encode(img);
            ostream.flush();
        }
        catch (final IOException ex) {
            throw new TranscoderException(ex);
        }
    }
}
