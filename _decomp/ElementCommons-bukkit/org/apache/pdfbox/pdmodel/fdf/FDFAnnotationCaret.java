// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.io.IOException;
import org.w3c.dom.Element;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class FDFAnnotationCaret extends FDFAnnotation
{
    public static final String SUBTYPE = "Caret";
    
    public FDFAnnotationCaret() {
        this.annot.setName(COSName.SUBTYPE, "Caret");
    }
    
    public FDFAnnotationCaret(final COSDictionary a) {
        super(a);
    }
    
    public FDFAnnotationCaret(final Element element) throws IOException {
        super(element);
        this.annot.setName(COSName.SUBTYPE, "Caret");
        this.initFringe(element);
        final String symbol = element.getAttribute("symbol");
        if (symbol != null && !symbol.isEmpty()) {
            this.setSymbol(element.getAttribute("symbol"));
        }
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
    
    public final void setSymbol(final String symbol) {
        String newSymbol = "None";
        if ("paragraph".equals(symbol)) {
            newSymbol = "P";
        }
        this.annot.setString(COSName.SY, newSymbol);
    }
    
    public String getSymbol() {
        return this.annot.getString(COSName.SY);
    }
}
