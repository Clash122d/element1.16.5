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

class Type5ShadingPaint extends ShadingPaint<PDShadingType5>
{
    private static final Log LOG;
    
    Type5ShadingPaint(final PDShadingType5 shading, final Matrix matrix) {
        super(shading, matrix);
    }
    
    @Override
    public int getTransparency() {
        return 0;
    }
    
    @Override
    public PaintContext createContext(final ColorModel cm, final Rectangle deviceBounds, final Rectangle2D userBounds, final AffineTransform xform, final RenderingHints hints) {
        try {
            return new Type5ShadingContext((PDShadingType5)this.shading, cm, xform, this.matrix, deviceBounds);
        }
        catch (final IOException e) {
            Type5ShadingPaint.LOG.error("An error occurred while painting", e);
            return new Color(0, 0, 0, 0).createContext(cm, deviceBounds, userBounds, xform, hints);
        }
    }
    
    static {
        LOG = LogFactory.getLog(Type5ShadingPaint.class);
    }
}
