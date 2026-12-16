// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio;

import java.awt.Image;
import java.awt.image.BufferedImage;
import javax.imageio.IIOParam;
import com.twelvemonkeys.imageio.util.IIOUtil;
import java.awt.Rectangle;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.ImageWriteParam;
import java.io.IOException;
import javax.imageio.spi.ImageWriterSpi;
import javax.imageio.stream.ImageOutputStream;
import javax.imageio.ImageWriter;

public abstract class ImageWriterBase extends ImageWriter
{
    protected ImageOutputStream imageOutput;
    
    protected ImageWriterBase(final ImageWriterSpi originatingProvider) {
        super(originatingProvider);
    }
    
    public String getFormatName() throws IOException {
        return this.getOriginatingProvider().getFormatNames()[0];
    }
    
    @Override
    public void setOutput(final Object output) {
        this.resetMembers();
        super.setOutput(output);
        if (output instanceof ImageOutputStream) {
            this.imageOutput = (ImageOutputStream)output;
        }
        else {
            this.imageOutput = null;
        }
    }
    
    protected void assertOutput() {
        if (this.getOutput() == null) {
            throw new IllegalStateException("getOutput() == null");
        }
    }
    
    @Override
    public void dispose() {
        this.resetMembers();
        super.dispose();
    }
    
    @Override
    public void reset() {
        this.resetMembers();
        super.reset();
    }
    
    protected void resetMembers() {
    }
    
    @Override
    public IIOMetadata getDefaultStreamMetadata(final ImageWriteParam imageWriteParam) {
        return null;
    }
    
    @Override
    public IIOMetadata convertStreamMetadata(final IIOMetadata iioMetadata, final ImageWriteParam imageWriteParam) {
        return null;
    }
    
    protected static Rectangle getSourceRegion(final ImageWriteParam imageWriteParam, final int n, final int n2) {
        return IIOUtil.getSourceRegion(imageWriteParam, n, n2);
    }
    
    protected static BufferedImage fakeAOI(final BufferedImage bufferedImage, final ImageWriteParam imageWriteParam) {
        return IIOUtil.fakeAOI(bufferedImage, getSourceRegion(imageWriteParam, bufferedImage.getWidth(), bufferedImage.getHeight()));
    }
    
    protected static Image fakeSubsampling(final Image image, final ImageWriteParam imageWriteParam) {
        return IIOUtil.fakeSubsampling(image, imageWriteParam);
    }
}
