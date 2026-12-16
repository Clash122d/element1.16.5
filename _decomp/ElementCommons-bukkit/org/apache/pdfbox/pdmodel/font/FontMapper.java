// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import org.apache.fontbox.FontBoxFont;
import org.apache.fontbox.ttf.TrueTypeFont;

public interface FontMapper
{
    FontMapping<TrueTypeFont> getTrueTypeFont(final String p0, final PDFontDescriptor p1);
    
    FontMapping<FontBoxFont> getFontBoxFont(final String p0, final PDFontDescriptor p1);
    
    CIDFontMapping getCIDFont(final String p0, final PDFontDescriptor p1, final PDCIDSystemInfo p2);
}
