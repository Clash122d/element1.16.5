// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator;

import java.util.Iterator;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;

public abstract class OperatorProcessor
{
    protected PDFStreamEngine context;
    
    protected OperatorProcessor() {
    }
    
    protected final PDFStreamEngine getContext() {
        return this.context;
    }
    
    public void setContext(final PDFStreamEngine context) {
        this.context = context;
    }
    
    public abstract void process(final Operator p0, final List<COSBase> p1) throws IOException;
    
    public abstract String getName();
    
    public boolean checkArrayTypesClass(final List<COSBase> operands, final Class<?> clazz) {
        for (final COSBase base : operands) {
            if (!clazz.isInstance(base)) {
                return false;
            }
        }
        return true;
    }
}
