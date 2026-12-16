// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderStyleDictionary;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;

class AnnotationBorder
{
    float[] dashArray;
    boolean underline;
    float width;
    
    AnnotationBorder() {
        this.dashArray = null;
        this.underline = false;
        this.width = 0.0f;
    }
    
    static AnnotationBorder getAnnotationBorder(final PDAnnotation annotation, final PDBorderStyleDictionary borderStyle) {
        final AnnotationBorder ab = new AnnotationBorder();
        if (borderStyle == null) {
            final COSArray border = annotation.getBorder();
            if (border.size() >= 3 && border.getObject(2) instanceof COSNumber) {
                ab.width = ((COSNumber)border.getObject(2)).floatValue();
            }
            if (border.size() > 3) {
                final COSBase base3 = border.getObject(3);
                if (base3 instanceof COSArray) {
                    ab.dashArray = ((COSArray)base3).toFloatArray();
                }
            }
        }
        else {
            ab.width = borderStyle.getWidth();
            if (borderStyle.getStyle().equals("D")) {
                ab.dashArray = borderStyle.getDashStyle().getDashArray();
            }
            if (borderStyle.getStyle().equals("U")) {
                ab.underline = true;
            }
        }
        if (ab.dashArray != null) {
            boolean allZero = true;
            for (final float f : ab.dashArray) {
                if (Float.compare(f, 0.0f) != 0) {
                    allZero = false;
                    break;
                }
            }
            if (allZero) {
                ab.dashArray = null;
            }
        }
        return ab;
    }
}
