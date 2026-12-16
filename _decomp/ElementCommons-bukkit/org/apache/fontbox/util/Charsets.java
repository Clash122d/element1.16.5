// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.util;

import java.nio.charset.Charset;

public final class Charsets
{
    public static final Charset ISO_8859_1;
    public static final Charset UTF_16;
    public static final Charset UTF_16BE;
    public static final Charset US_ASCII;
    public static final Charset ISO_10646;
    
    private Charsets() {
    }
    
    static {
        ISO_8859_1 = Charset.forName("ISO-8859-1");
        UTF_16 = Charset.forName("UTF-16");
        UTF_16BE = Charset.forName("UTF-16BE");
        US_ASCII = Charset.forName("US-ASCII");
        ISO_10646 = Charset.forName("ISO-10646-UCS-2");
    }
}
