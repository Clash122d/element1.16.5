// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.form;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.ResourceCache;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.PDStream;

public class PDTransparencyGroup extends PDFormXObject
{
    public PDTransparencyGroup(final PDStream stream) {
        super(stream);
    }
    
    public PDTransparencyGroup(final COSStream stream, final ResourceCache cache) {
        super(stream, cache);
    }
    
    public PDTransparencyGroup(final PDDocument document) {
        super(document);
    }
}
