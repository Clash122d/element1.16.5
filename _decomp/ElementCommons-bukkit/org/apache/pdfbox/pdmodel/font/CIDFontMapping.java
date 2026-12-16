// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import org.apache.fontbox.FontBoxFont;
import org.apache.fontbox.ttf.OpenTypeFont;

public final class CIDFontMapping extends FontMapping<OpenTypeFont>
{
    private final FontBoxFont ttf;
    
    public CIDFontMapping(final OpenTypeFont font, final FontBoxFont fontBoxFont, final boolean isFallback) {
        super(font, isFallback);
        this.ttf = fontBoxFont;
    }
    
    public FontBoxFont getTrueTypeFont() {
        return this.ttf;
    }
    
    public boolean isCIDFont() {
        return this.getFont() != null;
    }
}
