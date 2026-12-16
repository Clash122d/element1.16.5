// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.ext.awt.image.codec.png;

import java.awt.image.ColorModel;
import org.apache.batik.ext.awt.image.rendered.CachableRed;
import java.io.IOException;
import org.apache.batik.ext.awt.image.spi.ImageTagRegistry;
import org.apache.batik.ext.awt.image.renderable.RedRable;
import java.awt.image.RenderedImage;
import java.util.Hashtable;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import org.apache.batik.ext.awt.image.rendered.FormatRed;
import org.apache.batik.ext.awt.image.GraphicsUtil;
import org.apache.batik.ext.awt.image.rendered.Any2sRGBRed;
import java.awt.geom.Rectangle2D;
import org.apache.batik.ext.awt.image.renderable.DeferRable;
import org.apache.batik.ext.awt.image.renderable.Filter;
import org.apache.batik.util.ParsedURL;
import java.io.InputStream;
import org.apache.batik.ext.awt.image.spi.MagicNumberRegistryEntry;

public class PNGRegistryEntry extends MagicNumberRegistryEntry
{
    static final byte[] signature;
    
    public PNGRegistryEntry() {
        super("PNG", "png", "image/png", 0, PNGRegistryEntry.signature);
    }
    
    @Override
    public Filter handleStream(final InputStream inIS, final ParsedURL origURL, final boolean needRawData) {
        final DeferRable dr = new DeferRable();
        final InputStream is = inIS;
        final boolean raw = needRawData;
        String errCode;
        Object[] errParam;
        if (origURL != null) {
            errCode = "url.format.unreadable";
            errParam = new Object[] { "PNG", origURL };
        }
        else {
            errCode = "stream.format.unreadable";
            errParam = new Object[] { "PNG" };
        }
        final Thread t = new Thread() {
            @Override
            public void run() {
                Filter filt;
                try {
                    final PNGDecodeParam param = new PNGDecodeParam();
                    param.setExpandPalette(true);
                    if (raw) {
                        param.setPerformGammaCorrection(false);
                    }
                    else {
                        param.setPerformGammaCorrection(true);
                        param.setDisplayExponent(2.2f);
                    }
                    CachableRed cr = new PNGRed(is, param);
                    dr.setBounds(new Rectangle2D.Double(0.0, 0.0, cr.getWidth(), cr.getHeight()));
                    cr = new Any2sRGBRed(cr);
                    cr = new FormatRed(cr, GraphicsUtil.sRGB_Unpre);
                    final WritableRaster wr = (WritableRaster)cr.getData();
                    final ColorModel cm = cr.getColorModel();
                    final BufferedImage image = new BufferedImage(cm, wr, cm.isAlphaPremultiplied(), null);
                    cr = GraphicsUtil.wrap(image);
                    filt = new RedRable(cr);
                }
                catch (final IOException ioe) {
                    filt = ImageTagRegistry.getBrokenLinkImage(PNGRegistryEntry.this, errCode, errParam);
                }
                catch (final ThreadDeath td) {
                    filt = ImageTagRegistry.getBrokenLinkImage(PNGRegistryEntry.this, errCode, errParam);
                    dr.setSource(filt);
                    throw td;
                }
                catch (final Throwable t) {
                    filt = ImageTagRegistry.getBrokenLinkImage(PNGRegistryEntry.this, errCode, errParam);
                }
                dr.setSource(filt);
            }
        };
        t.start();
        return dr;
    }
    
    static {
        signature = new byte[] { -119, 80, 78, 71, 13, 10, 26, 10 };
    }
}
