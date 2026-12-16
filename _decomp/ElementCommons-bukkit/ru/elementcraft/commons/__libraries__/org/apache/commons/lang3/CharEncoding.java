// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3;

import java.nio.charset.StandardCharsets;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.Charset;

@Deprecated
public class CharEncoding
{
    public static final String ISO_8859_1;
    public static final String US_ASCII;
    public static final String UTF_16;
    public static final String UTF_16BE;
    public static final String UTF_16LE;
    public static final String UTF_8;
    
    @Deprecated
    public static boolean isSupported(final String name) {
        if (name == null) {
            return false;
        }
        try {
            return Charset.isSupported(name);
        }
        catch (final IllegalCharsetNameException ex) {
            return false;
        }
    }
    
    @Deprecated
    public CharEncoding() {
    }
    
    static {
        ISO_8859_1 = StandardCharsets.ISO_8859_1.name();
        US_ASCII = StandardCharsets.US_ASCII.name();
        UTF_16 = StandardCharsets.UTF_16.name();
        UTF_16BE = StandardCharsets.UTF_16BE.name();
        UTF_16LE = StandardCharsets.UTF_16LE.name();
        UTF_8 = StandardCharsets.UTF_8.name();
    }
}
