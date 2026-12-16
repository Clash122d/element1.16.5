// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.ext.awt.image.codec.imageio;

import java.awt.image.ColorModel;
import org.apache.batik.ext.awt.image.rendered.CachableRed;
import javax.imageio.stream.ImageInputStream;
import java.util.Iterator;
import java.io.IOException;
import org.apache.batik.ext.awt.image.spi.ImageTagRegistry;
import org.apache.batik.ext.awt.image.renderable.RedRable;
import java.util.Hashtable;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import org.apache.batik.ext.awt.image.rendered.FormatRed;
import org.apache.batik.ext.awt.image.rendered.Any2sRGBRed;
import java.awt.image.RenderedImage;
import org.apache.batik.ext.awt.image.GraphicsUtil;
import java.awt.geom.Rectangle2D;
import javax.imageio.ImageReader;
import javax.imageio.ImageIO;
import org.apache.batik.ext.awt.image.renderable.DeferRable;
import org.apache.batik.ext.awt.image.renderable.Filter;
import org.apache.batik.util.ParsedURL;
import java.io.InputStream;
import org.apache.batik.ext.awt.image.spi.MagicNumberRegistryEntry;

public abstract class AbstractImageIORegistryEntry extends MagicNumberRegistryEntry
{
    public AbstractImageIORegistryEntry(final String name, final String[] exts, final String[] mimeTypes, final MagicNumber[] magicNumbers) {
        super(name, 1100.0f, exts, mimeTypes, magicNumbers);
    }
    
    public AbstractImageIORegistryEntry(final String name, final String ext, final String mimeType, final int offset, final byte[] magicNumber) {
        super(name, 1100.0f, ext, mimeType, offset, magicNumber);
    }
    
    @Override
    public Filter handleStream(final InputStream inIS, final ParsedURL origURL, final boolean needRawData) {
        final DeferRable dr = new DeferRable();
        final InputStream is = inIS;
        String errCode;
        Object[] errParam;
        if (origURL != null) {
            errCode = "url.format.unreadable";
            errParam = new Object[] { this.getFormatName(), origURL };
        }
        else {
            errCode = "stream.format.unreadable";
            errParam = new Object[] { this.getFormatName() };
        }
        final Thread t = new Thread() {
            @Override
            public void run() {
                Filter filt;
                try {
                    final Iterator<ImageReader> iter = ImageIO.getImageReadersByMIMEType(AbstractImageIORegistryEntry.this.getMimeTypes().get(0).toString());
                    if (!iter.hasNext()) {
                        throw new UnsupportedOperationException("No image reader for " + AbstractImageIORegistryEntry.this.getFormatName() + " available!");
                    }
                    final ImageReader reader = iter.next();
                    final ImageInputStream imageIn = ImageIO.createImageInputStream(is);
                    reader.setInput(imageIn, true);
                    final int imageIndex = 0;
                    dr.setBounds(new Rectangle2D.Double(0.0, 0.0, reader.getWidth(imageIndex), reader.getHeight(imageIndex)));
                    final BufferedImage bi = reader.read(imageIndex);
                    CachableRed cr = GraphicsUtil.wrap(bi);
                    cr = new Any2sRGBRed(cr);
                    cr = new FormatRed(cr, GraphicsUtil.sRGB_Unpre);
                    final WritableRaster wr = (WritableRaster)cr.getData();
                    final ColorModel cm = cr.getColorModel();
                    final BufferedImage image = new BufferedImage(cm, wr, cm.isAlphaPremultiplied(), null);
                    cr = GraphicsUtil.wrap(image);
                    filt = new RedRable(cr);
                }
                catch (final IOException ioe) {
                    filt = ImageTagRegistry.getBrokenLinkImage(AbstractImageIORegistryEntry.this, errCode, errParam);
                }
                catch (final ThreadDeath td) {
                    filt = ImageTagRegistry.getBrokenLinkImage(AbstractImageIORegistryEntry.this, errCode, errParam);
                    dr.setSource(filt);
                    throw td;
                }
                catch (final Throwable t) {
                    filt = ImageTagRegistry.getBrokenLinkImage(AbstractImageIORegistryEntry.this, errCode, errParam);
                }
                dr.setSource(filt);
            }
        };
        t.start();
        return dr;
    }
}
