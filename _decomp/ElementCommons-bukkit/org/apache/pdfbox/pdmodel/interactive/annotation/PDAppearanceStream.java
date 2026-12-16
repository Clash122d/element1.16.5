// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;

public class PDAppearanceStream extends PDFormXObject
{
    public PDAppearanceStream(final COSStream stream) {
        super(stream);
    }
    
    public PDAppearanceStream(final PDDocument document) {
        super(document);
    }
}
