// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.util.Matrix;
import java.awt.Paint;

public abstract class ShadingPaint<T extends PDShading> implements Paint
{
    protected final T shading;
    protected final Matrix matrix;
    
    ShadingPaint(final T shading, final Matrix matrix) {
        this.shading = shading;
        this.matrix = matrix;
    }
    
    public T getShading() {
        return this.shading;
    }
    
    public Matrix getMatrix() {
        return this.matrix;
    }
}
