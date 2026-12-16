// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import org.w3c.dom.Element;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class FDFAnnotationFileAttachment extends FDFAnnotation
{
    public static final String SUBTYPE = "FileAttachment";
    
    public FDFAnnotationFileAttachment() {
        this.annot.setName(COSName.SUBTYPE, "FileAttachment");
    }
    
    public FDFAnnotationFileAttachment(final COSDictionary a) {
        super(a);
    }
    
    public FDFAnnotationFileAttachment(final Element element) throws IOException {
        super(element);
        this.annot.setName(COSName.SUBTYPE, "FileAttachment");
    }
}
