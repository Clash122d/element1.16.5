// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import java.util.Arrays;

public class PDPanose
{
    private final byte[] bytes;
    
    public PDPanose(final byte[] bytes) {
        this.bytes = bytes;
    }
    
    public int getFamilyClass() {
        return this.bytes[0] << 8 | this.bytes[1];
    }
    
    public PDPanoseClassification getPanose() {
        final byte[] panose = Arrays.copyOfRange(this.bytes, 2, 12);
        return new PDPanoseClassification(panose);
    }
}
