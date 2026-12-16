// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import java.util.Iterator;
import org.apache.pdfbox.pdmodel.font.encoding.MacOSRomanEncoding;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.fontbox.ttf.CmapTable;
import org.apache.fontbox.FontBoxFont;
import java.awt.geom.GeneralPath;
import org.apache.fontbox.ttf.GlyphData;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.encoding.GlyphList;
import org.apache.fontbox.ttf.PostScriptTable;
import org.apache.pdfbox.pdmodel.font.encoding.BuiltInEncoding;
import java.util.HashMap;
import org.apache.pdfbox.pdmodel.font.encoding.StandardEncoding;
import org.apache.pdfbox.pdmodel.font.encoding.Type1Encoding;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.encoding.WinAnsiEncoding;
import java.io.InputStream;
import java.io.IOException;
import org.apache.fontbox.ttf.TTFParser;
import org.apache.pdfbox.pdmodel.font.encoding.Encoding;
import java.io.File;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.fontbox.util.BoundingBox;
import org.apache.fontbox.ttf.TrueTypeFont;
import org.apache.fontbox.ttf.CmapSubtable;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDTrueTypeFont extends PDSimpleFont implements PDVectorFont
{
    private static final Log LOG;
    private static final int START_RANGE_F000 = 61440;
    private static final int START_RANGE_F100 = 61696;
    private static final int START_RANGE_F200 = 61952;
    private static final Map<String, Integer> INVERTED_MACOS_ROMAN;
    private CmapSubtable cmapWinUnicode;
    private CmapSubtable cmapWinSymbol;
    private CmapSubtable cmapMacRoman;
    private boolean cmapInitialized;
    private Map<Integer, Integer> gidToCode;
    private final TrueTypeFont ttf;
    private final boolean isEmbedded;
    private final boolean isDamaged;
    private BoundingBox fontBBox;
    
    public static PDTrueTypeFont load(final PDDocument doc, final File file, final Encoding encoding) throws IOException {
        return new PDTrueTypeFont(doc, new TTFParser().parse(file), encoding, true);
    }
    
    public static PDTrueTypeFont load(final PDDocument doc, final InputStream input, final Encoding encoding) throws IOException {
        return new PDTrueTypeFont(doc, new TTFParser().parse(input), encoding, true);
    }
    
    public static PDTrueTypeFont load(final PDDocument doc, final TrueTypeFont ttf, final Encoding encoding) throws IOException {
        return new PDTrueTypeFont(doc, ttf, encoding, false);
    }
    
    @Deprecated
    public static PDTrueTypeFont loadTTF(final PDDocument doc, final File file) throws IOException {
        return new PDTrueTypeFont(doc, new TTFParser().parse(file), WinAnsiEncoding.INSTANCE, true);
    }
    
    @Deprecated
    public static PDTrueTypeFont loadTTF(final PDDocument doc, final InputStream input) throws IOException {
        return new PDTrueTypeFont(doc, new TTFParser().parse(input), WinAnsiEncoding.INSTANCE, true);
    }
    
    public PDTrueTypeFont(final COSDictionary fontDictionary) throws IOException {
        super(fontDictionary);
        this.cmapWinUnicode = null;
        this.cmapWinSymbol = null;
        this.cmapMacRoman = null;
        this.cmapInitialized = false;
        TrueTypeFont ttfFont = null;
        boolean fontIsDamaged = false;
        if (this.getFontDescriptor() != null) {
            final PDFontDescriptor fd = super.getFontDescriptor();
            final PDStream ff2Stream = fd.getFontFile2();
            if (ff2Stream != null) {
                try {
                    final TTFParser ttfParser = new TTFParser(true);
                    ttfFont = ttfParser.parse(ff2Stream.createInputStream());
                }
                catch (final IOException e) {
                    PDTrueTypeFont.LOG.warn("Could not read embedded TTF for font " + this.getBaseFont(), e);
                    fontIsDamaged = true;
                }
            }
        }
        this.isEmbedded = (ttfFont != null);
        this.isDamaged = fontIsDamaged;
        if (ttfFont == null) {
            final FontMapping<TrueTypeFont> mapping = FontMappers.instance().getTrueTypeFont(this.getBaseFont(), this.getFontDescriptor());
            ttfFont = mapping.getFont();
            if (mapping.isFallback()) {
                PDTrueTypeFont.LOG.warn("Using fallback font '" + ttfFont + "' for '" + this.getBaseFont() + "'");
            }
        }
        this.ttf = ttfFont;
        this.readEncoding();
    }
    
    public final String getBaseFont() {
        return this.dict.getNameAsString(COSName.BASE_FONT);
    }
    
    @Override
    protected Encoding readEncodingFromFont() throws IOException {
        if (!this.isEmbedded() && this.getStandard14AFM() != null) {
            return new Type1Encoding(this.getStandard14AFM());
        }
        if (this.getSymbolicFlag() != null && !this.getSymbolicFlag()) {
            return StandardEncoding.INSTANCE;
        }
        final String standard14Name = Standard14Fonts.getMappedFontName(this.getName());
        if (this.isStandard14() && !standard14Name.equals("Symbol") && !standard14Name.equals("ZapfDingbats")) {
            return StandardEncoding.INSTANCE;
        }
        final PostScriptTable post = this.ttf.getPostScript();
        final Map<Integer, String> codeToName = new HashMap<Integer, String>();
        for (int code = 0; code <= 256; ++code) {
            final int gid = this.codeToGID(code);
            if (gid > 0) {
                String name = null;
                if (post != null) {
                    name = post.getName(gid);
                }
                if (name == null) {
                    name = Integer.toString(gid);
                }
                codeToName.put(code, name);
            }
        }
        return new BuiltInEncoding(codeToName);
    }
    
    private PDTrueTypeFont(final PDDocument document, final TrueTypeFont ttf, final Encoding encoding, final boolean closeTTF) throws IOException {
        this.cmapWinUnicode = null;
        this.cmapWinSymbol = null;
        this.cmapMacRoman = null;
        this.cmapInitialized = false;
        final PDTrueTypeFontEmbedder embedder = new PDTrueTypeFontEmbedder(document, this.dict, ttf, encoding);
        this.encoding = encoding;
        this.ttf = ttf;
        this.setFontDescriptor(embedder.getFontDescriptor());
        this.isEmbedded = true;
        this.isDamaged = false;
        this.glyphList = GlyphList.getAdobeGlyphList();
        if (closeTTF) {
            ttf.close();
        }
    }
    
    @Override
    public int readCode(final InputStream in) throws IOException {
        return in.read();
    }
    
    @Override
    public String getName() {
        return this.getBaseFont();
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
            if (bbox != null) {
                return new BoundingBox(bbox.getLowerLeftX(), bbox.getLowerLeftY(), bbox.getUpperRightX(), bbox.getUpperRightY());
            }
        }
        return this.ttf.getFontBBox();
    }
    
    @Override
    public boolean isDamaged() {
        return this.isDamaged;
    }
    
    public TrueTypeFont getTrueTypeFont() {
        return this.ttf;
    }
    
    @Override
    public float getWidthFromFont(final int code) throws IOException {
        final int gid = this.codeToGID(code);
        float width = (float)this.ttf.getAdvanceWidth(gid);
        final float unitsPerEM = (float)this.ttf.getUnitsPerEm();
        if (unitsPerEM != 1000.0f) {
            width *= 1000.0f / unitsPerEM;
        }
        return width;
    }
    
    @Override
    public float getHeight(final int code) throws IOException {
        final int gid = this.codeToGID(code);
        final GlyphData glyph = this.ttf.getGlyph().getGlyph(gid);
        if (glyph != null) {
            return glyph.getBoundingBox().getHeight();
        }
        return 0.0f;
    }
    
    @Override
    protected byte[] encode(final int unicode) throws IOException {
        if (this.encoding != null) {
            if (!this.encoding.contains(this.getGlyphList().codePointToName(unicode))) {
                throw new IllegalArgumentException(String.format("U+%04X is not available in this font's encoding: %s", unicode, this.encoding.getEncodingName()));
            }
            final String name = this.getGlyphList().codePointToName(unicode);
            final Map<String, Integer> inverted = this.encoding.getNameToCodeMap();
            if (!this.ttf.hasGlyph(name)) {
                final String uniName = UniUtil.getUniNameOfCodePoint(unicode);
                if (!this.ttf.hasGlyph(uniName)) {
                    throw new IllegalArgumentException(String.format("No glyph for U+%04X in font %s", unicode, this.getName()));
                }
            }
            final int code = inverted.get(name);
            return new byte[] { (byte)code };
        }
        else {
            final String name = this.getGlyphList().codePointToName(unicode);
            if (!this.ttf.hasGlyph(name)) {
                throw new IllegalArgumentException(String.format("No glyph for U+%04X in font %s", unicode, this.getName()));
            }
            final int gid = this.ttf.nameToGID(name);
            final Integer code2 = this.getGIDToCode().get(gid);
            if (code2 == null) {
                throw new IllegalArgumentException(String.format("U+%04X is not available in this font's Encoding", unicode));
            }
            return new byte[] { (byte)(int)code2 };
        }
    }
    
    protected Map<Integer, Integer> getGIDToCode() throws IOException {
        if (this.gidToCode != null) {
            return this.gidToCode;
        }
        this.gidToCode = new HashMap<Integer, Integer>();
        for (int code = 0; code <= 255; ++code) {
            final int gid = this.codeToGID(code);
            if (!this.gidToCode.containsKey(gid)) {
                this.gidToCode.put(gid, code);
            }
        }
        return this.gidToCode;
    }
    
    @Override
    public boolean isEmbedded() {
        return this.isEmbedded;
    }
    
    @Override
    public GeneralPath getPath(final int code) throws IOException {
        final int gid = this.codeToGID(code);
        final GlyphData glyph = this.ttf.getGlyph().getGlyph(gid);
        if (glyph == null) {
            return new GeneralPath();
        }
        return glyph.getPath();
    }
    
    @Override
    public GeneralPath getPath(final String name) throws IOException {
        int gid = this.ttf.nameToGID(name);
        if (gid == 0) {
            try {
                gid = Integer.parseInt(name);
                if (gid > this.ttf.getNumberOfGlyphs()) {
                    gid = 0;
                }
            }
            catch (final NumberFormatException e) {
                gid = 0;
            }
        }
        if (gid == 0) {
            return new GeneralPath();
        }
        final GlyphData glyph = this.ttf.getGlyph().getGlyph(gid);
        if (glyph != null) {
            return glyph.getPath();
        }
        return new GeneralPath();
    }
    
    @Override
    public boolean hasGlyph(final String name) throws IOException {
        final int gid = this.ttf.nameToGID(name);
        return gid != 0;
    }
    
    @Override
    public FontBoxFont getFontBoxFont() {
        return this.ttf;
    }
    
    @Override
    public boolean hasGlyph(final int code) throws IOException {
        return this.codeToGID(code) != 0;
    }
    
    public int codeToGID(final int code) throws IOException {
        this.extractCmapTable();
        int gid = 0;
        if (!this.isSymbolic()) {
            final String name = this.encoding.getName(code);
            if (".notdef".equals(name)) {
                return 0;
            }
            if (this.cmapWinUnicode != null) {
                final String unicode = GlyphList.getAdobeGlyphList().toUnicode(name);
                if (unicode != null) {
                    final int uni = unicode.codePointAt(0);
                    gid = this.cmapWinUnicode.getGlyphId(uni);
                }
            }
            if (gid == 0 && this.cmapMacRoman != null) {
                final Integer macCode = PDTrueTypeFont.INVERTED_MACOS_ROMAN.get(name);
                if (macCode != null) {
                    gid = this.cmapMacRoman.getGlyphId(macCode);
                }
            }
            if (gid == 0) {
                gid = this.ttf.nameToGID(name);
            }
        }
        else {
            if (this.cmapWinSymbol != null) {
                gid = this.cmapWinSymbol.getGlyphId(code);
                if (code >= 0 && code <= 255) {
                    if (gid == 0) {
                        gid = this.cmapWinSymbol.getGlyphId(code + 61440);
                    }
                    if (gid == 0) {
                        gid = this.cmapWinSymbol.getGlyphId(code + 61696);
                    }
                    if (gid == 0) {
                        gid = this.cmapWinSymbol.getGlyphId(code + 61952);
                    }
                }
            }
            if (gid == 0 && this.cmapMacRoman != null) {
                gid = this.cmapMacRoman.getGlyphId(code);
            }
            if (gid == 0 && this.cmapWinUnicode != null) {
                gid = this.cmapWinUnicode.getGlyphId(code);
            }
            if (gid == 0 && this.cmapWinUnicode != null && this.encoding != null) {
                final String name = this.encoding.getName(code);
                if (".notdef".equals(name)) {
                    return 0;
                }
                final String unicode = GlyphList.getAdobeGlyphList().toUnicode(name);
                if (unicode != null) {
                    final int uni = unicode.codePointAt(0);
                    gid = this.cmapWinUnicode.getGlyphId(uni);
                }
            }
        }
        return gid;
    }
    
    private void extractCmapTable() throws IOException {
        if (this.cmapInitialized) {
            return;
        }
        final CmapTable cmapTable = this.ttf.getCmap();
        if (cmapTable != null) {
            final CmapSubtable[] cmaps2;
            final CmapSubtable[] cmaps = cmaps2 = cmapTable.getCmaps();
            for (final CmapSubtable cmap : cmaps2) {
                if (3 == cmap.getPlatformId()) {
                    if (1 == cmap.getPlatformEncodingId()) {
                        this.cmapWinUnicode = cmap;
                    }
                    else if (0 == cmap.getPlatformEncodingId()) {
                        this.cmapWinSymbol = cmap;
                    }
                }
                else if (1 == cmap.getPlatformId() && 0 == cmap.getPlatformEncodingId()) {
                    this.cmapMacRoman = cmap;
                }
                else if (0 == cmap.getPlatformId() && 0 == cmap.getPlatformEncodingId()) {
                    this.cmapWinUnicode = cmap;
                }
            }
        }
        this.cmapInitialized = true;
    }
    
    static {
        LOG = LogFactory.getLog(PDTrueTypeFont.class);
        INVERTED_MACOS_ROMAN = new HashMap<String, Integer>(250);
        final Map<Integer, String> codeToName = MacOSRomanEncoding.INSTANCE.getCodeToNameMap();
        for (final Map.Entry<Integer, String> entry : codeToName.entrySet()) {
            if (!PDTrueTypeFont.INVERTED_MACOS_ROMAN.containsKey(entry.getValue())) {
                PDTrueTypeFont.INVERTED_MACOS_ROMAN.put(entry.getValue(), entry.getKey());
            }
        }
    }
}
