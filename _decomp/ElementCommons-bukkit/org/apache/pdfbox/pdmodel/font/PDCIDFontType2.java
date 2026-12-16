// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.fontbox.ttf.GlyphData;
import org.apache.fontbox.cff.Type2CharString;
import java.awt.geom.GeneralPath;
import org.apache.fontbox.cmap.CMap;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.fontbox.ttf.OpenTypeFont;
import org.apache.pdfbox.pdmodel.common.PDStream;
import java.io.InputStream;
import org.apache.fontbox.ttf.OTFParser;
import java.util.HashSet;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import java.util.Set;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.util.Matrix;
import org.apache.fontbox.ttf.CmapLookup;
import org.apache.fontbox.ttf.TrueTypeFont;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDCIDFontType2 extends PDCIDFont
{
    private static final Log LOG;
    private final TrueTypeFont ttf;
    private final int[] cid2gid;
    private final boolean isEmbedded;
    private final boolean isDamaged;
    private final CmapLookup cmap;
    private Matrix fontMatrix;
    private BoundingBox fontBBox;
    private final Set<Integer> noMapping;
    
    public PDCIDFontType2(final COSDictionary fontDictionary, final PDType0Font parent) throws IOException {
        this(fontDictionary, parent, null);
    }
    
    public PDCIDFontType2(final COSDictionary fontDictionary, final PDType0Font parent, final TrueTypeFont trueTypeFont) throws IOException {
        super(fontDictionary, parent);
        this.noMapping = new HashSet<Integer>();
        final PDFontDescriptor fd = this.getFontDescriptor();
        if (trueTypeFont != null) {
            this.ttf = trueTypeFont;
            this.isEmbedded = true;
            this.isDamaged = false;
        }
        else {
            boolean fontIsDamaged = false;
            TrueTypeFont ttfFont = null;
            PDStream stream = null;
            if (fd != null) {
                stream = fd.getFontFile2();
                if (stream == null) {
                    stream = fd.getFontFile3();
                }
                if (stream == null) {
                    stream = fd.getFontFile();
                }
            }
            if (stream != null) {
                try {
                    final OTFParser otfParser = new OTFParser(true);
                    final OpenTypeFont otf = (OpenTypeFont)(ttfFont = otfParser.parse(stream.createInputStream()));
                    if (otf.isPostScript()) {
                        fontIsDamaged = true;
                        PDCIDFontType2.LOG.warn("Found CFF/OTF but expected embedded TTF font " + fd.getFontName());
                    }
                }
                catch (final IOException e) {
                    fontIsDamaged = true;
                    PDCIDFontType2.LOG.warn("Could not read embedded OTF for font " + this.getBaseFont(), e);
                }
            }
            this.isEmbedded = (ttfFont != null);
            this.isDamaged = fontIsDamaged;
            if (ttfFont == null) {
                ttfFont = this.findFontOrSubstitute();
            }
            this.ttf = ttfFont;
        }
        this.cmap = this.ttf.getUnicodeCmapLookup(false);
        this.cid2gid = this.readCIDToGIDMap();
    }
    
    private TrueTypeFont findFontOrSubstitute() throws IOException {
        final CIDFontMapping mapping = FontMappers.instance().getCIDFont(this.getBaseFont(), this.getFontDescriptor(), this.getCIDSystemInfo());
        TrueTypeFont ttfFont;
        if (mapping.isCIDFont()) {
            ttfFont = ((FontMapping<TrueTypeFont>)mapping).getFont();
        }
        else {
            ttfFont = (TrueTypeFont)mapping.getTrueTypeFont();
        }
        if (mapping.isFallback()) {
            PDCIDFontType2.LOG.warn("Using fallback font " + ttfFont.getName() + " for CID-keyed TrueType font " + this.getBaseFont());
        }
        return ttfFont;
    }
    
    @Override
    public Matrix getFontMatrix() {
        if (this.fontMatrix == null) {
            this.fontMatrix = new Matrix(0.001f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
        }
        return this.fontMatrix;
    }
    
    @Override
    public BoundingBox getBoundingBox() throws IOException {
        if (this.fontBBox == null) {
            this.fontBBox = this.generateBoundingBox();
        }
        return this.fontBBox;
    }
    
    private BoundingBox generateBoundingBox() throws IOException {
        if (this.getFontDescriptor() != null) {
            final PDRectangle bbox = this.getFontDescriptor().getFontBoundingBox();
            if (bbox != null && (Float.compare(bbox.getLowerLeftX(), 0.0f) != 0 || Float.compare(bbox.getLowerLeftY(), 0.0f) != 0 || Float.compare(bbox.getUpperRightX(), 0.0f) != 0 || Float.compare(bbox.getUpperRightY(), 0.0f) != 0)) {
                return new BoundingBox(bbox.getLowerLeftX(), bbox.getLowerLeftY(), bbox.getUpperRightX(), bbox.getUpperRightY());
            }
        }
        return this.ttf.getFontBBox();
    }
    
    @Override
    public int codeToCID(final int code) {
        final CMap cMap = this.parent.getCMap();
        if (!cMap.hasCIDMappings() && cMap.hasUnicodeMappings()) {
            final String unicode = cMap.toUnicode(code);
            if (unicode != null) {
                return unicode.codePointAt(0);
            }
        }
        return cMap.toCID(code);
    }
    
    @Override
    public int codeToGID(final int code) throws IOException {
        if (!this.isEmbedded) {
            if (this.cid2gid != null && !this.isDamaged) {
                PDCIDFontType2.LOG.warn("Using non-embedded GIDs in font " + this.getName());
                final int cid = this.codeToCID(code);
                if (cid < this.cid2gid.length) {
                    return this.cid2gid[cid];
                }
                return 0;
            }
            else {
                final String unicode = this.parent.toUnicode(code);
                if (unicode == null) {
                    if (!this.noMapping.contains(code)) {
                        this.noMapping.add(code);
                        PDCIDFontType2.LOG.warn("Failed to find a character mapping for " + code + " in " + this.getName());
                    }
                    return this.codeToCID(code);
                }
                if (unicode.length() > 1) {
                    PDCIDFontType2.LOG.warn("Trying to map multi-byte character using 'cmap', result will be poor");
                }
                return this.cmap.getGlyphId(unicode.codePointAt(0));
            }
        }
        else {
            final int cid = this.codeToCID(code);
            if (this.cid2gid != null) {
                if (cid < this.cid2gid.length) {
                    return this.cid2gid[cid];
                }
                return 0;
            }
            else {
                if (cid < this.ttf.getNumberOfGlyphs()) {
                    return cid;
                }
                return 0;
            }
        }
    }
    
    @Override
    public float getHeight(final int code) throws IOException {
        return (float)((this.ttf.getHorizontalHeader().getAscender() + -this.ttf.getHorizontalHeader().getDescender()) / this.ttf.getUnitsPerEm());
    }
    
    @Override
    public float getWidthFromFont(final int code) throws IOException {
        final int gid = this.codeToGID(code);
        int width = this.ttf.getAdvanceWidth(gid);
        final int unitsPerEM = this.ttf.getUnitsPerEm();
        if (unitsPerEM != 1000) {
            width *= (int)(1000.0f / unitsPerEM);
        }
        return (float)width;
    }
    
    public byte[] encode(final int unicode) {
        int cid = -1;
        if (this.isEmbedded) {
            if (this.parent.getCMap().getName().startsWith("Identity-")) {
                if (this.cmap != null) {
                    cid = this.cmap.getGlyphId(unicode);
                }
            }
            else if (this.parent.getCMapUCS2() != null) {
                cid = this.parent.getCMapUCS2().toCID(unicode);
            }
            if (cid == -1) {
                cid = 0;
            }
        }
        else {
            cid = this.cmap.getGlyphId(unicode);
        }
        if (cid == 0) {
            throw new IllegalArgumentException(String.format("No glyph for U+%04X (%c) in font %s", unicode, (char)unicode, this.getName()));
        }
        return new byte[] { (byte)(cid >> 8 & 0xFF), (byte)(cid & 0xFF) };
    }
    
    @Override
    public boolean isEmbedded() {
        return this.isEmbedded;
    }
    
    @Override
    public boolean isDamaged() {
        return this.isDamaged;
    }
    
    public TrueTypeFont getTrueTypeFont() {
        return this.ttf;
    }
    
    @Override
    public GeneralPath getPath(final int code) throws IOException {
        if (this.ttf instanceof OpenTypeFont && ((OpenTypeFont)this.ttf).isPostScript()) {
            final int cid = this.codeToGID(code);
            final Type2CharString charstring = ((OpenTypeFont)this.ttf).getCFF().getFont().getType2CharString(cid);
            return charstring.getPath();
        }
        final int gid = this.codeToGID(code);
        final GlyphData glyph = this.ttf.getGlyph().getGlyph(gid);
        if (glyph != null) {
            return glyph.getPath();
        }
        return new GeneralPath();
    }
    
    @Override
    public boolean hasGlyph(final int code) throws IOException {
        return this.codeToGID(code) != 0;
    }
    
    static {
        LOG = LogFactory.getLog(PDCIDFontType2.class);
    }
}
