// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.ext.awt.image.codec.util;

import java.io.IOException;
import java.awt.image.RenderedImage;
import java.awt.image.ColorModel;
import java.awt.image.Raster;
import java.io.OutputStream;

public abstract class ImageEncoderImpl implements ImageEncoder
{
    protected OutputStream output;
    protected ImageEncodeParam param;
    
    public ImageEncoderImpl(final OutputStream output, final ImageEncodeParam param) {
        this.output = output;
        this.param = param;
    }
    
    @Override
    public ImageEncodeParam getParam() {
        return this.param;
    }
    
    @Override
    public void setParam(final ImageEncodeParam param) {
        this.param = param;
    }
    
    @Override
    public OutputStream getOutputStream() {
        return this.output;
    }
    
    @Override
    public void encode(final Raster ras, final ColorModel cm) throws IOException {
        final RenderedImage im = new SingleTileRenderedImage(ras, cm);
        this.encode(im);
    }
    
    @Override
    public abstract void encode(final RenderedImage p0) throws IOException;
}
