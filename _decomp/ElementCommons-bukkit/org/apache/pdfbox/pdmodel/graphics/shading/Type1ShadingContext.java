// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import java.awt.image.WritableRaster;
import java.awt.image.Raster;
import java.io.IOException;
import java.awt.geom.NoninvertibleTransformException;
import org.apache.pdfbox.util.Matrix;
import java.awt.image.ColorModel;
import java.awt.geom.AffineTransform;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import java.awt.PaintContext;

class Type1ShadingContext extends ShadingContext implements PaintContext
{
    private static final Log LOG;
    private PDShadingType1 type1ShadingType;
    private AffineTransform rat;
    private final float[] domain;
    
    Type1ShadingContext(final PDShadingType1 shading, final ColorModel colorModel, final AffineTransform xform, final Matrix matrix) throws IOException {
        super(shading, colorModel, xform, matrix);
        this.type1ShadingType = shading;
        if (shading.getDomain() != null) {
            this.domain = shading.getDomain().toFloatArray();
        }
        else {
            this.domain = new float[] { 0.0f, 1.0f, 0.0f, 1.0f };
        }
        try {
            (this.rat = shading.getMatrix().createAffineTransform().createInverse()).concatenate(matrix.createAffineTransform().createInverse());
            this.rat.concatenate(xform.createInverse());
        }
        catch (final NoninvertibleTransformException ex) {
            Type1ShadingContext.LOG.error(ex.getMessage() + ", matrix: " + matrix, ex);
            this.rat = new AffineTransform();
        }
    }
    
    @Override
    public void dispose() {
        super.dispose();
        this.type1ShadingType = null;
    }
    
    @Override
    public ColorModel getColorModel() {
        return super.getColorModel();
    }
    
    @Override
    public Raster getRaster(final int x, final int y, final int w, final int h) {
        final WritableRaster raster = this.getColorModel().createCompatibleWritableRaster(w, h);
        final int[] data = new int[w * h * 4];
        for (int j = 0; j < h; ++j) {
            for (int i = 0; i < w; ++i) {
                final int index = (j * w + i) * 4;
                boolean useBackground = false;
                float[] values = { (float)(x + i), (float)(y + j) };
                this.rat.transform(values, 0, values, 0, 1);
                if (values[0] < this.domain[0] || values[0] > this.domain[1] || values[1] < this.domain[2] || values[1] > this.domain[3]) {
                    if (this.getBackground() == null) {
                        continue;
                    }
                    useBackground = true;
                }
                if (useBackground) {
                    values = this.getBackground();
                }
                else {
                    try {
                        values = this.type1ShadingType.evalFunction(values);
                    }
                    catch (final IOException e) {
                        Type1ShadingContext.LOG.error("error while processing a function", e);
                    }
                }
                final PDColorSpace shadingColorSpace = this.getShadingColorSpace();
                if (shadingColorSpace != null) {
                    try {
                        values = shadingColorSpace.toRGB(values);
                    }
                    catch (final IOException e2) {
                        Type1ShadingContext.LOG.error("error processing color space", e2);
                    }
                }
                data[index] = (int)(values[0] * 255.0f);
                data[index + 1] = (int)(values[1] * 255.0f);
                data[index + 2] = (int)(values[2] * 255.0f);
                data[index + 3] = 255;
            }
        }
        raster.setPixels(0, 0, w, h, data);
        return raster;
    }
    
    public float[] getDomain() {
        return this.domain;
    }
    
    static {
        LOG = LogFactory.getLog(Type1ShadingContext.class);
    }
}
