// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fixup;

import org.apache.pdfbox.pdmodel.PDDocument;

public abstract class AbstractFixup implements PDDocumentFixup
{
    protected PDDocument document;
    
    protected AbstractFixup(final PDDocument document) {
        this.document = document;
    }
}
