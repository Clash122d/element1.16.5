// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

public final class FontMappers
{
    private static FontMapper instance;
    
    private FontMappers() {
    }
    
    public static FontMapper instance() {
        if (FontMappers.instance == null) {
            FontMappers.instance = DefaultFontMapper.INSTANCE;
        }
        return FontMappers.instance;
    }
    
    public static synchronized void set(final FontMapper fontMapper) {
        FontMappers.instance = fontMapper;
    }
    
    private static class DefaultFontMapper
    {
        private static final FontMapper INSTANCE;
        
        static {
            INSTANCE = new FontMapperImpl();
        }
    }
}
