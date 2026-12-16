// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font.encoding;

import org.apache.pdfbox.cos.COSBase;

public class MacOSRomanEncoding extends MacRomanEncoding
{
    private static final int CHAR_CODE = 0;
    private static final int CHAR_NAME = 1;
    private static final Object[][] MAC_OS_ROMAN_ENCODING_TABLE;
    public static final MacOSRomanEncoding INSTANCE;
    
    public MacOSRomanEncoding() {
        for (final Object[] encodingEntry : MacOSRomanEncoding.MAC_OS_ROMAN_ENCODING_TABLE) {
            this.add((int)encodingEntry[0], encodingEntry[1].toString());
        }
    }
    
    @Override
    public COSBase getCOSObject() {
        return null;
    }
    
    static {
        MAC_OS_ROMAN_ENCODING_TABLE = new Object[][] { { 255, "notequal" }, { 260, "infinity" }, { 262, "lessequal" }, { 263, "greaterequal" }, { 266, "partialdiff" }, { 267, "summation" }, { 270, "product" }, { 271, "pi" }, { 272, "integral" }, { 275, "Omega" }, { 303, "radical" }, { 305, "approxequal" }, { 306, "Delta" }, { 327, "lozenge" }, { 333, "Euro" }, { 360, "apple" } };
        INSTANCE = new MacOSRomanEncoding();
    }
}
