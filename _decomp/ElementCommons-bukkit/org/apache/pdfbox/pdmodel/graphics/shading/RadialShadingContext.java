// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import java.awt.image.WritableRaster;
import java.awt.image.Raster;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import java.awt.geom.NoninvertibleTransformException;
import org.apache.pdfbox.cos.COSBoolean;
import java.awt.Rectangle;
import org.apache.pdfbox.util.Matrix;
import java.awt.image.ColorModel;
import java.awt.geom.AffineTransform;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import java.awt.PaintContext;

public class RadialShadingContext extends ShadingContext implements PaintContext
{
    private static final Log LOG;
    private PDShadingType3 radialShadingType;
    private final float[] coords;
    private final float[] domain;
    private final boolean[] extend;
    private final double x1x0;
    private final double y1y0;
    private final double r1r0;
    private final double r0pow2;
    private final float d1d0;
    private final double denom;
    private final int factor;
    private final int[] colorTable;
    private AffineTransform rat;
    
    public RadialShadingContext(final PDShadingType3 shading, final ColorModel colorModel, final AffineTransform xform, final Matrix matrix, final Rectangle deviceBounds) throws IOException {
        super(shading, colorModel, xform, matrix);
        this.radialShadingType = shading;
        this.coords = shading.getCoords().toFloatArray();
        if (this.radialShadingType.getDomain() != null) {
            this.domain = shading.getDomain().toFloatArray();
        }
        else {
            this.domain = new float[] { 0.0f, 1.0f };
        }
        final COSArray extendValues = shading.getExtend();
        if (extendValues != null) {
            (this.extend = new boolean[2])[0] = ((COSBoolean)extendValues.getObject(0)).getValue();
            this.extend[1] = ((COSBoolean)extendValues.getObject(1)).getValue();
        }
        else {
            this.extend = new boolean[] { false, false };
        }
        this.x1x0 = this.coords[3] - this.coords[0];
        this.y1y0 = this.coords[4] - this.coords[1];
        this.r1r0 = this.coords[5] - this.coords[2];
        this.r0pow2 = Math.pow(this.coords[2], 2.0);
        this.denom = Math.pow(this.x1x0, 2.0) + Math.pow(this.y1y0, 2.0) - Math.pow(this.r1r0, 2.0);
        this.d1d0 = this.domain[1] - this.domain[0];
        try {
            (this.rat = matrix.createAffineTransform().createInverse()).concatenate(xform.createInverse());
        }
        catch (final NoninvertibleTransformException ex) {
            RadialShadingContext.LOG.error(ex.getMessage() + ", matrix: " + matrix, ex);
            this.rat = new AffineTransform();
        }
        final AffineTransform shadingToDevice = (AffineTransform)xform.clone();
        shadingToDevice.concatenate(matrix.createAffineTransform());
        final double dist = Math.sqrt(Math.pow(deviceBounds.getMaxX() - deviceBounds.getMinX(), 2.0) + Math.pow(deviceBounds.getMaxY() - deviceBounds.getMinY(), 2.0));
        this.factor = (int)Math.ceil(dist);
        this.colorTable = this.calcColorTable();
    }
    
    private int[] calcColorTable() throws IOException {
        final int[] map = new int[this.factor + 1];
        if (this.factor == 0 || this.d1d0 == 0.0f) {
            final float[] values = this.radialShadingType.evalFunction(this.domain[0]);
            map[0] = this.convertToRGB(values);
        }
        else {
            for (int i = 0; i <= this.factor; ++i) {
                final float t = this.domain[0] + this.d1d0 * i / this.factor;
                final float[] values2 = this.radialShadingType.evalFunction(t);
                map[i] = this.convertToRGB(values2);
            }
        }
        return map;
    }
    
    @Override
    public void dispose() {
        super.dispose();
        this.radialShadingType = null;
    }
    
    @Override
    public ColorModel getColorModel() {
        return super.getColorModel();
    }
    
    @Override
    public Raster getRaster(final int x, final int y, final int w, final int h) {
        final WritableRaster raster = this.getColorModel().createCompatibleWritableRaster(w, h);
        float inputValue = -1.0f;
        final int[] data = new int[w * h * 4];
        for (int j = 0; j < h; ++j) {
            for (int i = 0; i < w; ++i) {
                final float[] values = { (float)(x + i), (float)(y + j) };
                this.rat.transform(values, 0, values, 0, 1);
                boolean useBackground = false;
                final float[] inputValues = this.calculateInputValues(values[0], values[1]);
                if (Float.isNaN(inputValues[0]) && Float.isNaN(inputValues[1])) {
                    if (this.getBackground() == null) {
                        continue;
                    }
                    useBackground = true;
                }
                else {
                    if (inputValues[0] >= 0.0f && inputValues[0] <= 1.0f) {
                        if (inputValues[1] >= 0.0f && inputValues[1] <= 1.0f) {
                            inputValue = Math.max(inputValues[0], inputValues[1]);
                        }
                        else {
                            inputValue = inputValues[0];
                        }
                    }
                    else if (inputValues[1] >= 0.0f && inputValues[1] <= 1.0f) {
                        inputValue = inputValues[1];
                    }
                    else if (this.extend[0] && this.extend[1]) {
                        inputValue = Math.max(inputValues[0], inputValues[1]);
                    }
                    else if (this.extend[0]) {
                        inputValue = inputValues[0];
                    }
                    else if (this.extend[1]) {
                        inputValue = inputValues[1];
                    }
                    else {
                        if (this.getBackground() == null) {
                            continue;
                        }
                        useBackground = true;
                    }
                    if (inputValue > 1.0f) {
                        if (this.extend[1] && this.coords[5] > 0.0f) {
                            inputValue = 1.0f;
                        }
                        else {
                            if (this.getBackground() == null) {
                                continue;
                            }
                            useBackground = true;
                        }
                    }
                    else if (inputValue < 0.0f) {
                        if (this.extend[0] && this.coords[2] > 0.0f) {
                            inputValue = 0.0f;
                        }
                        else {
                            if (this.getBackground() == null) {
                                continue;
                            }
                            useBackground = true;
                        }
                    }
                }
                int value;
                if (useBackground) {
                    value = this.getRgbBackground();
                }
                else {
                    final int key = (int)(inputValue * this.factor);
                    value = this.colorTable[key];
                }
                final int index = (j * w + i) * 4;
                data[index] = (value & 0xFF);
                value >>= 8;
                data[index + 1] = (value & 0xFF);
                value >>= 8;
                data[index + 2] = (value & 0xFF);
                data[index + 3] = 255;
            }
        }
        raster.setPixels(0, 0, w, h, data);
        return raster;
    }
    
    private float[] calculateInputValues(final double x, final double y) {
        final double p = -(x - this.coords[0]) * this.x1x0 - (y - this.coords[1]) * this.y1y0 - this.coords[2] * this.r1r0;
        final double q = Math.pow(x - this.coords[0], 2.0) + Math.pow(y - this.coords[1], 2.0) - this.r0pow2;
        final double root = Math.sqrt(p * p - this.denom * q);
        final float root2 = (float)((-p + root) / this.denom);
        final float root3 = (float)((-p - root) / this.denom);
        if (this.denom < 0.0) {
            return new float[] { root2, root3 };
        }
        return new float[] { root3, root2 };
    }
    
    public float[] getCoords() {
        return this.coords;
    }
    
    public float[] getDomain() {
        return this.domain;
    }
    
    public boolean[] getExtend() {
        return this.extend;
    }
    
    public PDFunction getFunction() throws IOException {
        return this.radialShadingType.getFunction();
    }
    
    static {
        LOG = LogFactory.getLog(RadialShadingContext.class);
    }
}
