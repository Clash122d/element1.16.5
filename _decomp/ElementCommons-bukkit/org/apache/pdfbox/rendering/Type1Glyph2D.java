// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.rendering;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Locale;
import java.io.IOException;
import java.util.HashMap;
import org.apache.pdfbox.pdmodel.font.PDSimpleFont;
import java.awt.geom.GeneralPath;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

final class Type1Glyph2D implements Glyph2D
{
    private static final Log LOG;
    private final Map<Integer, GeneralPath> cache;
    private final PDSimpleFont font;
    
    Type1Glyph2D(final PDSimpleFont font) {
        this.cache = new HashMap<Integer, GeneralPath>();
        this.font = font;
    }
    
    @Override
    public GeneralPath getPathForCharacterCode(final int code) {
        GeneralPath path = this.cache.get(code);
        if (path == null) {
            try {
                String name = this.font.getEncoding().getName(code);
                if (!this.font.hasGlyph(name)) {
                    Type1Glyph2D.LOG.warn("No glyph for code " + code + " (" + name + ") in font " + this.font.getName());
                    if (code == 10 && this.font.isStandard14()) {
                        path = new GeneralPath();
                        this.cache.put(code, path);
                        return path;
                    }
                    final String unicodes = this.font.getGlyphList().toUnicode(name);
                    if (unicodes != null && unicodes.length() == 1) {
                        final String uniName = getUniNameOfCodePoint(unicodes.codePointAt(0));
                        if (this.font.hasGlyph(uniName)) {
                            name = uniName;
                        }
                    }
                }
                path = this.font.getPath(name);
                if (path == null) {
                    path = this.font.getPath(".notdef");
                }
                this.cache.put(code, path);
                return path;
            }
            catch (final IOException e) {
                Type1Glyph2D.LOG.error("Glyph rendering failed", e);
                path = new GeneralPath();
            }
        }
        return path;
    }
    
    @Override
    public void dispose() {
        this.cache.clear();
    }
    
    private static String getUniNameOfCodePoint(final int codePoint) {
        final String hex = Integer.toString(codePoint, 16).toUpperCase(Locale.US);
        switch (hex.length()) {
            case 1: {
                return "uni000" + hex;
            }
            case 2: {
                return "uni00" + hex;
            }
            case 3: {
                return "uni0" + hex;
            }
            default: {
                return "uni" + hex;
            }
        }
    }
    
    static {
        LOG = LogFactory.getLog(Type1Glyph2D.class);
    }
}
