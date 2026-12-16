// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import org.apache.fontbox.FontBoxFont;

public class FontMapping<T extends FontBoxFont>
{
    private final T font;
    private final boolean isFallback;
    
    public FontMapping(final T font, final boolean isFallback) {
        this.font = font;
        this.isFallback = isFallback;
    }
    
    public T getFont() {
        return this.font;
    }
    
    public boolean isFallback() {
        return this.isFallback;
    }
}
