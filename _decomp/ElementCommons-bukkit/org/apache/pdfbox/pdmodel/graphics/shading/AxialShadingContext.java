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

public class AxialShadingContext extends ShadingContext implements PaintContext
{
    private static final Log LOG;
    private PDShadingType2 axialShadingType;
    private final float[] coords;
    private final float[] domain;
    private final boolean[] extend;
    private final double x1x0;
    private final double y1y0;
    private final float d1d0;
    private final double denom;
    private final int factor;
    private final int[] colorTable;
    private AffineTransform rat;
    
    public AxialShadingContext(final PDShadingType2 shading, final ColorModel colorModel, final AffineTransform xform, final Matrix matrix, final Rectangle deviceBounds) throws IOException {
        super(shading, colorModel, xform, matrix);
        this.axialShadingType = shading;
        this.coords = shading.getCoords().toFloatArray();
        if (shading.getDomain() != null) {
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
        this.x1x0 = this.coords[2] - this.coords[0];
        this.y1y0 = this.coords[3] - this.coords[1];
        this.d1d0 = this.domain[1] - this.domain[0];
        this.denom = Math.pow(this.x1x0, 2.0) + Math.pow(this.y1y0, 2.0);
        try {
            (this.rat = matrix.createAffineTransform().createInverse()).concatenate(xform.createInverse());
        }
        catch (final NoninvertibleTransformException ex) {
            AxialShadingContext.LOG.error(ex.getMessage() + ", matrix: " + matrix, ex);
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
            final float[] values = this.axialShadingType.evalFunction(this.domain[0]);
            map[0] = this.convertToRGB(values);
        }
        else {
            for (int i = 0; i <= this.factor; ++i) {
                final float t = this.domain[0] + this.d1d0 * i / this.factor;
                final float[] values2 = this.axialShadingType.evalFunction(t);
                map[i] = this.convertToRGB(values2);
            }
        }
        return map;
    }
    
    @Override
    public void dispose() {
        super.dispose();
        this.axialShadingType = null;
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
                boolean useBackground = false;
                final float[] values = { (float)(x + i), (float)(y + j) };
                this.rat.transform(values, 0, values, 0, 1);
                double inputValue = this.x1x0 * (values[0] - this.coords[0]) + this.y1y0 * (values[1] - this.coords[1]);
                if (this.denom == 0.0) {
                    if (this.getBackground() == null) {
                        continue;
                    }
                    useBackground = true;
                }
                else {
                    inputValue /= this.denom;
                }
                if (inputValue < 0.0) {
                    if (this.extend[0]) {
                        inputValue = this.domain[0];
                    }
                    else {
                        if (this.getBackground() == null) {
                            continue;
                        }
                        useBackground = true;
                    }
                }
                else if (inputValue > 1.0) {
                    if (this.extend[1]) {
                        inputValue = this.domain[1];
                    }
                    else {
                        if (this.getBackground() == null) {
                            continue;
                        }
                        useBackground = true;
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
        return this.axialShadingType.getFunction();
    }
    
    static {
        LOG = LogFactory.getLog(AxialShadingContext.class);
    }
}
