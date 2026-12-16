// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import org.w3c.dom.Element;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class FDFAnnotationUnderline extends FDFAnnotationTextMarkup
{
    public static final String SUBTYPE = "Underline";
    
    public FDFAnnotationUnderline() {
        this.annot.setName(COSName.SUBTYPE, "Underline");
    }
    
    public FDFAnnotationUnderline(final COSDictionary a) {
        super(a);
    }
    
    public FDFAnnotationUnderline(final Element element) throws IOException {
        super(element);
        this.annot.setName(COSName.SUBTYPE, "Underline");
    }
}
