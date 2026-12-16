// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.rendering;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.awt.geom.AffineTransform;
import org.apache.fontbox.ttf.HeaderTable;
import java.util.HashMap;
import org.apache.pdfbox.pdmodel.font.PDCIDFontType2;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.font.PDTrueTypeFont;
import java.awt.geom.GeneralPath;
import java.util.Map;
import org.apache.pdfbox.pdmodel.font.PDVectorFont;
import org.apache.fontbox.ttf.TrueTypeFont;
import org.apache.pdfbox.pdmodel.font.PDFont;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

final class TTFGlyph2D implements Glyph2D
{
    private static final Log LOG;
    private final PDFont font;
    private final TrueTypeFont ttf;
    private PDVectorFont vectorFont;
    private float scale;
    private boolean hasScaling;
    private final Map<Integer, GeneralPath> glyphs;
    private final boolean isCIDFont;
    
    TTFGlyph2D(final PDTrueTypeFont ttfFont) throws IOException {
        this(ttfFont.getTrueTypeFont(), ttfFont, false);
        this.vectorFont = ttfFont;
    }
    
    TTFGlyph2D(final PDType0Font type0Font) throws IOException {
        this(((PDCIDFontType2)type0Font.getDescendantFont()).getTrueTypeFont(), type0Font, true);
        this.vectorFont = type0Font;
    }
    
    private TTFGlyph2D(final TrueTypeFont ttf, final PDFont font, final boolean isCIDFont) throws IOException {
        this.scale = 1.0f;
        this.glyphs = new HashMap<Integer, GeneralPath>();
        this.font = font;
        this.ttf = ttf;
        this.isCIDFont = isCIDFont;
        final HeaderTable header = this.ttf.getHeader();
        if (header != null && header.getUnitsPerEm() != 1000) {
            this.scale = 1000.0f / header.getUnitsPerEm();
            this.hasScaling = true;
        }
    }
    
    @Override
    public GeneralPath getPathForCharacterCode(final int code) throws IOException {
        final int gid = this.getGIDForCharacterCode(code);
        return this.getPathForGID(gid, code);
    }
    
    private int getGIDForCharacterCode(final int code) throws IOException {
        if (this.isCIDFont) {
            return ((PDType0Font)this.font).codeToGID(code);
        }
        return ((PDTrueTypeFont)this.font).codeToGID(code);
    }
    
    public GeneralPath getPathForGID(final int gid, final int code) throws IOException {
        if (gid == 0 && !this.isCIDFont && code == 10 && this.font.isStandard14()) {
            TTFGlyph2D.LOG.warn("No glyph for code " + code + " in font " + this.font.getName());
            return new GeneralPath();
        }
        GeneralPath glyphPath = this.glyphs.get(gid);
        if (glyphPath == null) {
            if (gid == 0 || gid >= this.ttf.getMaximumProfile().getNumGlyphs()) {
                if (this.isCIDFont) {
                    final int cid = ((PDType0Font)this.font).codeToCID(code);
                    final String cidHex = String.format("%04x", cid);
                    TTFGlyph2D.LOG.warn("No glyph for code " + code + " (CID " + cidHex + ") in font " + this.font.getName());
                }
                else {
                    TTFGlyph2D.LOG.warn("No glyph for " + code + " in font " + this.font.getName());
                }
            }
            GeneralPath glyph = this.vectorFont.getPath(code);
            if (gid == 0 && !this.font.isEmbedded() && !this.font.isStandard14()) {
                glyph = null;
            }
            if (glyph == null) {
                glyphPath = new GeneralPath();
                this.glyphs.put(gid, glyphPath);
            }
            else {
                glyphPath = glyph;
                if (this.hasScaling) {
                    final AffineTransform atScale = AffineTransform.getScaleInstance(this.scale, this.scale);
                    glyphPath.transform(atScale);
                }
                this.glyphs.put(gid, glyphPath);
            }
        }
        return (GeneralPath)glyphPath.clone();
    }
    
    @Override
    public void dispose() {
        this.glyphs.clear();
    }
    
    static {
        LOG = LogFactory.getLog(TTFGlyph2D.class);
    }
}
