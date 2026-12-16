// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.ext.awt.image.codec.png;

import java.io.IOException;
import org.apache.batik.ext.awt.image.codec.util.PropertyUtil;
import java.awt.image.RenderedImage;
import org.apache.batik.ext.awt.image.codec.util.ImageDecodeParam;
import java.io.InputStream;
import org.apache.batik.ext.awt.image.codec.util.ImageDecoderImpl;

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
}
