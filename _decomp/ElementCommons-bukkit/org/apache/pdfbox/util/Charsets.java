// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.util;

import java.nio.charset.Charset;

public final class Charsets
{
    public static final Charset US_ASCII;
    public static final Charset UTF_16BE;
    public static final Charset UTF_16LE;
    public static final Charset ISO_8859_1;
    public static final Charset WINDOWS_1252;
    public static final Charset UTF_8;
    
    private Charsets() {
    }
    
    static {
        US_ASCII = Charset.forName("US-ASCII");
        UTF_16BE = Charset.forName("UTF-16BE");
        UTF_16LE = Charset.forName("UTF-16LE");
        ISO_8859_1 = Charset.forName("ISO-8859-1");
        WINDOWS_1252 = Charset.forName("Windows-1252");
        UTF_8 = Charset.forName("UTF-8");
    }
}
