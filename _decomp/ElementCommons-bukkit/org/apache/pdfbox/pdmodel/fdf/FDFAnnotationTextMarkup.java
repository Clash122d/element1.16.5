// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSArray;
import java.io.IOException;
import org.w3c.dom.Element;
import org.apache.pdfbox.cos.COSDictionary;

public abstract class FDFAnnotationTextMarkup extends FDFAnnotation
{
    public FDFAnnotationTextMarkup() {
    }
    
    public FDFAnnotationTextMarkup(final COSDictionary a) {
        super(a);
    }
    
    public FDFAnnotationTextMarkup(final Element element) throws IOException {
        super(element);
        final String coords = element.getAttribute("coords");
        if (coords == null || coords.isEmpty()) {
            throw new IOException("Error: missing attribute 'coords'");
        }
        final String[] coordsValues = coords.split(",");
        if (coordsValues.length < 8) {
            throw new IOException("Error: too little numbers in attribute 'coords'");
        }
        final float[] values = new float[coordsValues.length];
        for (int i = 0; i < coordsValues.length; ++i) {
            values[i] = Float.parseFloat(coordsValues[i]);
        }
        this.setCoords(values);
    }
    
    public void setCoords(final float[] coords) {
        final COSArray newQuadPoints = new COSArray();
        newQuadPoints.setFloatArray(coords);
        this.annot.setItem(COSName.QUADPOINTS, newQuadPoints);
    }
    
    public float[] getCoords() {
        final COSArray quadPoints = (COSArray)this.annot.getItem(COSName.QUADPOINTS);
        if (quadPoints != null) {
            return quadPoints.toFloatArray();
        }
        return null;
    }
}
