// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import java.awt.Color;
import java.awt.PaintContext;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.Rectangle;
import java.awt.image.ColorModel;
import org.apache.pdfbox.util.Matrix;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class AxialShadingPaint extends ShadingPaint<PDShadingType2>
{
    private static final Log LOG;
    
    AxialShadingPaint(final PDShadingType2 shadingType2, final Matrix matrix) {
        super(shadingType2, matrix);
    }
    
    @Override
    public int getTransparency() {
        return 0;
    }
    
    @Override
    public PaintContext createContext(final ColorModel cm, final Rectangle deviceBounds, final Rectangle2D userBounds, final AffineTransform xform, final RenderingHints hints) {
        try {
            return new AxialShadingContext((PDShadingType2)this.shading, cm, xform, this.matrix, deviceBounds);
        }
        catch (final IOException e) {
            AxialShadingPaint.LOG.error("An error occurred while painting", e);
            return new Color(0, 0, 0, 0).createContext(cm, deviceBounds, userBounds, xform, hints);
        }
    }
    
    static {
        LOG = LogFactory.getLog(AxialShadingPaint.class);
    }
}
