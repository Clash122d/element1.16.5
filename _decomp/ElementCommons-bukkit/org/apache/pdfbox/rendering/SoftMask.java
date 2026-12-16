// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.rendering;

import java.awt.image.WritableRaster;
import java.awt.image.Raster;
import java.awt.PaintContext;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.Rectangle;
import java.io.IOException;
import java.awt.Color;
import org.apache.pdfbox.pdmodel.common.function.PDFunctionTypeIdentity;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.Paint;

class SoftMask implements Paint
{
    private static final ColorModel ARGB_COLOR_MODEL;
    private final Paint paint;
    private final BufferedImage mask;
    private final Rectangle2D bboxDevice;
    private int bc;
    private final PDFunction transferFunction;
    
    SoftMask(final Paint paint, final BufferedImage mask, final Rectangle2D bboxDevice, final PDColor backdropColor, final PDFunction transferFunction) {
        this.bc = 0;
        this.paint = paint;
        this.mask = mask;
        this.bboxDevice = bboxDevice;
        if (transferFunction instanceof PDFunctionTypeIdentity) {
            this.transferFunction = null;
        }
        else {
            this.transferFunction = transferFunction;
        }
        if (backdropColor != null) {
            try {
                final Color color = new Color(backdropColor.toRGB());
                this.bc = (299 * color.getRed() + 587 * color.getGreen() + 114 * color.getBlue()) / 1000;
            }
            catch (final IOException ex) {}
        }
    }
    
    @Override
    public PaintContext createContext(final ColorModel cm, final Rectangle deviceBounds, final Rectangle2D userBounds, final AffineTransform xform, final RenderingHints hints) {
        final PaintContext ctx = this.paint.createContext(cm, deviceBounds, userBounds, xform, hints);
        return new SoftPaintContext(ctx);
    }
    
    @Override
    public int getTransparency() {
        return 3;
    }
    
    static {
        ARGB_COLOR_MODEL = new BufferedImage(1, 1, 2).getColorModel();
    }
    
    private class SoftPaintContext implements PaintContext
    {
        private final PaintContext context;
        
        SoftPaintContext(final PaintContext context) {
            this.context = context;
        }
        
        @Override
        public ColorModel getColorModel() {
            return SoftMask.ARGB_COLOR_MODEL;
        }
        
        @Override
        public Raster getRaster(int x1, int y1, final int w, final int h) {
            final Raster raster = this.context.getRaster(x1, y1, w, h);
            final ColorModel rasterCM = this.context.getColorModel();
            float[] input = null;
            Float[] map = null;
            if (SoftMask.this.transferFunction != null) {
                map = new Float[256];
                input = new float[] { 0.0f };
            }
            final WritableRaster output = this.getColorModel().createCompatibleWritableRaster(w, h);
            x1 -= (int)SoftMask.this.bboxDevice.getX();
            y1 -= (int)SoftMask.this.bboxDevice.getY();
            final int[] gray = new int[4];
            Object pixelInput = null;
            final int[] pixelOutput = new int[4];
            for (int y2 = 0; y2 < h; ++y2) {
                for (int x2 = 0; x2 < w; ++x2) {
                    pixelInput = raster.getDataElements(x2, y2, pixelInput);
                    pixelOutput[0] = rasterCM.getRed(pixelInput);
                    pixelOutput[1] = rasterCM.getGreen(pixelInput);
                    pixelOutput[2] = rasterCM.getBlue(pixelInput);
                    pixelOutput[3] = rasterCM.getAlpha(pixelInput);
                    gray[0] = 0;
                    if (x1 + x2 >= 0 && y1 + y2 >= 0 && x1 + x2 < SoftMask.this.mask.getWidth() && y1 + y2 < SoftMask.this.mask.getHeight()) {
                        SoftMask.this.mask.getRaster().getPixel(x1 + x2, y1 + y2, gray);
                        final int g = gray[0];
                        if (SoftMask.this.transferFunction != null) {
                            try {
                                if (map[g] != null) {
                                    pixelOutput[3] = Math.round(pixelOutput[3] * map[g]);
                                }
                                else {
                                    input[0] = g / 255.0f;
                                    final float f = SoftMask.this.transferFunction.eval(input)[0];
                                    map[g] = f;
                                    pixelOutput[3] = Math.round(pixelOutput[3] * f);
                                }
                            }
                            catch (final IOException ex) {
                                pixelOutput[3] = Math.round(pixelOutput[3] * (SoftMask.this.bc / 255.0f));
                            }
                        }
                        else {
                            pixelOutput[3] = Math.round(pixelOutput[3] * (g / 255.0f));
                        }
                    }
                    else {
                        pixelOutput[3] = Math.round(pixelOutput[3] * (SoftMask.this.bc / 255.0f));
                    }
                    output.setPixel(x2, y2, pixelOutput);
                }
            }
            return output;
        }
        
        @Override
        public void dispose() {
        }
    }
}
