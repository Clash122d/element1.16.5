// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.ext.awt.image.codec.util;

import java.awt.image.RenderedImage;
import java.awt.image.Raster;
import java.io.IOException;
import java.io.InputStream;

public abstract class ImageDecoderImpl implements ImageDecoder
{
    protected SeekableStream input;
    protected ImageDecodeParam param;
    
    public ImageDecoderImpl(final SeekableStream input, final ImageDecodeParam param) {
        this.input = input;
        this.param = param;
    }
    
    public ImageDecoderImpl(final InputStream input, final ImageDecodeParam param) {
        this.input = new ForwardSeekableStream(input);
        this.param = param;
    }
    
    @Override
    public ImageDecodeParam getParam() {
        return this.param;
    }
    
    @Override
    public void setParam(final ImageDecodeParam param) {
        this.param = param;
    }
    
    @Override
    public SeekableStream getInputStream() {
        return this.input;
    }
    
    @Override
    public int getNumPages() throws IOException {
        return 1;
    }
    
    @Override
    public Raster decodeAsRaster() throws IOException {
        return this.decodeAsRaster(0);
    }
    
    @Override
    public Raster decodeAsRaster(final int page) throws IOException {
        final RenderedImage im = this.decodeAsRenderedImage(page);
        return im.getData();
    }
    
    @Override
    public RenderedImage decodeAsRenderedImage() throws IOException {
        return this.decodeAsRenderedImage(0);
    }
    
    @Override
    public abstract RenderedImage decodeAsRenderedImage(final int p0) throws IOException;
}
