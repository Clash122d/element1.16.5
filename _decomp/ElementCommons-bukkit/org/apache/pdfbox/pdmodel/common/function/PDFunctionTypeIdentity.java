// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.common.function;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;

public class PDFunctionTypeIdentity extends PDFunction
{
    public PDFunctionTypeIdentity(final COSBase function) {
        super(null);
    }
    
    @Override
    public int getFunctionType() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public float[] eval(final float[] input) throws IOException {
        return input;
    }
    
    @Override
    public String toString() {
        return "FunctionTypeIdentity";
    }
}
