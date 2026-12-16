// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.geom.Point2D;
import java.io.IOException;
import java.awt.Rectangle;
import org.apache.pdfbox.util.Matrix;
import java.awt.geom.AffineTransform;
import java.awt.image.ColorModel;

class Type7ShadingContext extends PatchMeshesShadingContext
{
    Type7ShadingContext(final PDShadingType7 shading, final ColorModel colorModel, final AffineTransform xform, final Matrix matrix, final Rectangle deviceBounds) throws IOException {
        super(shading, colorModel, xform, matrix, deviceBounds, 16);
    }
    
    protected Patch generatePatch(final Point2D[] points, final float[][] color) {
        return new TensorPatch(points, color);
    }
}
