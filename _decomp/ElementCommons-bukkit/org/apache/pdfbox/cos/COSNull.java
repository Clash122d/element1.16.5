// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.cos;

import java.io.OutputStream;
import java.io.IOException;

public final class COSNull extends COSBase
{
    public static final byte[] NULL_BYTES;
    public static final COSNull NULL;
    
    private COSNull() {
    }
    
    @Override
    public Object accept(final ICOSVisitor visitor) throws IOException {
        return visitor.visitFromNull(this);
    }
    
    public void writePDF(final OutputStream output) throws IOException {
        output.write(COSNull.NULL_BYTES);
    }
    
    @Override
    public String toString() {
        return "COSNull{}";
    }
    
    static {
        NULL_BYTES = new byte[] { 110, 117, 108, 108 };
        NULL = new COSNull();
    }
}
