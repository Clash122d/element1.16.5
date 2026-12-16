// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.io.IOException;
import java.awt.Color;
import org.w3c.dom.Element;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class FDFAnnotationSquare extends FDFAnnotation
{
    public static final String SUBTYPE = "Square";
    
    public FDFAnnotationSquare() {
        this.annot.setName(COSName.SUBTYPE, "Square");
    }
    
    public FDFAnnotationSquare(final COSDictionary a) {
        super(a);
    }
    
    public FDFAnnotationSquare(final Element element) throws IOException {
        super(element);
        this.annot.setName(COSName.SUBTYPE, "Square");
        final String color = element.getAttribute("interior-color");
        if (color != null && color.length() == 7 && color.charAt(0) == '#') {
            final int colorValue = Integer.parseInt(color.substring(1, 7), 16);
            this.setInteriorColor(new Color(colorValue));
        }
        this.initFringe(element);
    }
    
    private void initFringe(final Element element) throws IOException {
        final String fringe = element.getAttribute("fringe");
        if (fringe != null && !fringe.isEmpty()) {
            final String[] fringeValues = fringe.split(",");
            if (fringeValues.length != 4) {
                throw new IOException("Error: wrong amount of numbers in attribute 'fringe'");
            }
            final PDRectangle rect = new PDRectangle();
            rect.setLowerLeftX(Float.parseFloat(fringeValues[0]));
            rect.setLowerLeftY(Float.parseFloat(fringeValues[1]));
            rect.setUpperRightX(Float.parseFloat(fringeValues[2]));
            rect.setUpperRightY(Float.parseFloat(fringeValues[3]));
            this.setFringe(rect);
        }
    }
    
    public final void setInteriorColor(final Color color) {
        COSArray array = null;
        if (color != null) {
            final float[] colors = color.getRGBColorComponents(null);
            array = new COSArray();
            array.setFloatArray(colors);
        }
        this.annot.setItem(COSName.IC, array);
    }
    
    public Color getInteriorColor() {
        Color retval = null;
        final COSArray array = (COSArray)this.annot.getDictionaryObject(COSName.IC);
        if (array != null) {
            final float[] rgb = array.toFloatArray();
            if (rgb.length >= 3) {
                retval = new Color(rgb[0], rgb[1], rgb[2]);
            }
        }
        return retval;
    }
    
    public final void setFringe(final PDRectangle fringe) {
        this.annot.setItem(COSName.RD, fringe);
    }
    
    public PDRectangle getFringe() {
        final COSArray rd = (COSArray)this.annot.getDictionaryObject(COSName.RD);
        if (rd != null) {
            return new PDRectangle(rd);
        }
        return null;
    }
}
