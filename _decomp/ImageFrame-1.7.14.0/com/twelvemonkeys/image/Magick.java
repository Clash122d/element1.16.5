// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

final class Magick
{
    static final boolean DEBUG;
    
    private static boolean useDebug() {
        try {
            return "TRUE".equalsIgnoreCase(System.getProperty("com.twelvemonkeys.image.magick.debug"));
        }
        catch (final Throwable t) {
            return false;
        }
    }
    
    private Magick() {
    }
    
    static {
        DEBUG = useDebug();
    }
}
