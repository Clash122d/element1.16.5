// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import java.util.concurrent.ConcurrentHashMap;
import org.apache.fontbox.FontBoxFont;
import java.lang.ref.SoftReference;
import java.util.Map;

public final class FontCache
{
    private final Map<FontInfo, SoftReference<FontBoxFont>> cache;
    
    public FontCache() {
        this.cache = new ConcurrentHashMap<FontInfo, SoftReference<FontBoxFont>>();
    }
    
    public void addFont(final FontInfo info, final FontBoxFont font) {
        this.cache.put(info, new SoftReference<FontBoxFont>(font));
    }
    
    public FontBoxFont getFont(final FontInfo info) {
        final SoftReference<FontBoxFont> reference = this.cache.get(info);
        return (reference != null) ? reference.get() : null;
    }
}
