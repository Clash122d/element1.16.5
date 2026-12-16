// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xslf.util;

import java.io.IOException;
import java.awt.image.RenderedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.awt.RenderingHints;
import java.lang.ref.WeakReference;
import org.apache.poi.sl.draw.Drawable;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import org.apache.poi.util.Internal;

@Internal
public class BitmapFormat implements OutputFormat
{
    private final String format;
    private BufferedImage img;
    private Graphics2D graphics;
    
    public BitmapFormat(final String format) {
        this.format = format;
    }
    
    @Override
    public Graphics2D addSlide(final double width, final double height) {
        final String format = this.format;
        int type = 0;
        switch (format) {
            case "png":
            case "gif": {
                type = 2;
                break;
            }
            default: {
                type = 1;
                break;
            }
        }
        this.img = new BufferedImage((int)width, (int)height, type);
        (this.graphics = this.img.createGraphics()).setRenderingHint(Drawable.BUFFERED_IMAGE, new WeakReference(this.img));
        return this.graphics;
    }
    
    @Override
    public void writeSlide(final MFProxy proxy, final File outFile) throws IOException {
        if (!"null".equals(this.format)) {
            ImageIO.write(this.img, this.format, outFile);
        }
    }
    
    @Override
    public void close() throws IOException {
        if (this.graphics != null) {
            this.graphics.dispose();
            this.img.flush();
        }
    }
}
