// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import org.w3c.dom.Element;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class FDFAnnotationHighlight extends FDFAnnotationTextMarkup
{
    public static final String SUBTYPE = "Highlight";
    
    public FDFAnnotationHighlight() {
        this.annot.setName(COSName.SUBTYPE, "Highlight");
    }
    
    public FDFAnnotationHighlight(final COSDictionary a) {
        super(a);
    }
    
    public FDFAnnotationHighlight(final Element element) throws IOException {
        super(element);
        this.annot.setName(COSName.SUBTYPE, "Highlight");
    }
}
