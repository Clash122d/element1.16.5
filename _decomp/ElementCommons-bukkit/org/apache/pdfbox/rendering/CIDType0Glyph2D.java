// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.rendering;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import java.util.HashMap;
import org.apache.pdfbox.pdmodel.font.PDCIDFontType0;
import java.awt.geom.GeneralPath;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

final class CIDType0Glyph2D implements Glyph2D
{
    private static final Log LOG;
    private final Map<Integer, GeneralPath> cache;
    private final PDCIDFontType0 font;
    private final String fontName;
    
    CIDType0Glyph2D(final PDCIDFontType0 font) {
        this.cache = new HashMap<Integer, GeneralPath>();
        this.font = font;
        this.fontName = font.getBaseFont();
    }
    
    @Override
    public GeneralPath getPathForCharacterCode(final int code) {
        GeneralPath path = this.cache.get(code);
        if (path == null) {
            try {
                if (!this.font.hasGlyph(code)) {
                    final int cid = this.font.getParent().codeToCID(code);
                    final String cidHex = String.format("%04x", cid);
                    CIDType0Glyph2D.LOG.warn("No glyph for " + code + " (CID " + cidHex + ") in font " + this.fontName);
                }
                path = this.font.getPath(code);
                this.cache.put(code, path);
                return path;
            }
            catch (final IOException e) {
                CIDType0Glyph2D.LOG.error("Glyph rendering failed", e);
                path = new GeneralPath();
            }
        }
        return path;
    }
    
    @Override
    public void dispose() {
        this.cache.clear();
    }
    
    static {
        LOG = LogFactory.getLog(CIDType0Glyph2D.class);
    }
}
