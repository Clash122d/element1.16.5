// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fixup.processor;

import org.apache.pdfbox.pdmodel.PDDocument;

public abstract class AbstractProcessor implements PDDocumentProcessor
{
    protected PDDocument document;
    
    protected AbstractProcessor(final PDDocument document) {
        this.document = document;
    }
}
