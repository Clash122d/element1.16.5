// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import org.w3c.dom.Element;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class FDFAnnotationSquiggly extends FDFAnnotationTextMarkup
{
    public static final String SUBTYPE = "Squiggly";
    
    public FDFAnnotationSquiggly() {
        this.annot.setName(COSName.SUBTYPE, "Squiggly");
    }
    
    public FDFAnnotationSquiggly(final COSDictionary a) {
        super(a);
    }
    
    public FDFAnnotationSquiggly(final Element element) throws IOException {
        super(element);
        this.annot.setName(COSName.SUBTYPE, "Squiggly");
    }
}
