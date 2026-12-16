// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import org.w3c.dom.Element;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class FDFAnnotationSound extends FDFAnnotation
{
    public static final String SUBTYPE = "Sound";
    
    public FDFAnnotationSound() {
        this.annot.setName(COSName.SUBTYPE, "Sound");
    }
    
    public FDFAnnotationSound(final COSDictionary a) {
        super(a);
    }
    
    public FDFAnnotationSound(final Element element) throws IOException {
        super(element);
        this.annot.setName(COSName.SUBTYPE, "Sound");
    }
}
