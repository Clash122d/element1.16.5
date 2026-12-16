// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.awt.geom.GeneralPath;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.util.Vector;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import java.util.HashSet;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.InputStream;
import java.io.IOException;
import org.apache.fontbox.ttf.TTFParser;
import java.io.File;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.fontbox.ttf.TrueTypeFont;
import java.util.Set;
import org.apache.fontbox.cmap.CMap;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDType0Font extends PDFont implements PDVectorFont
{
    private static final Log LOG;
    private final PDCIDFont descendantFont;
    private CMap cMap;
    private CMap cMapUCS2;
    private boolean isCMapPredefined;
    private boolean isDescendantCJK;
    private PDCIDFontType2Embedder embedder;
    private final Set<Integer> noUnicode;
    private TrueTypeFont ttf;
    
    public static PDType0Font load(final PDDocument doc, final File file) throws IOException {
        return new PDType0Font(doc, new TTFParser().parse(file), true, true, false);
    }
    
    public static PDType0Font load(final PDDocument doc, final InputStream input) throws IOException {
        return load(doc, input, true);
    }
    
    public static PDType0Font load(final PDDocument doc, final InputStream input, final boolean embedSubset) throws IOException {
        return new PDType0Font(doc, new TTFParser().parse(input), embedSubset, true, false);
    }
    
    public static PDType0Font load(final PDDocument doc, final TrueTypeFont ttf, final boolean embedSubset) throws IOException {
        return new PDType0Font(doc, ttf, embedSubset, false, false);
    }
    
    public static PDType0Font loadVertical(final PDDocument doc, final File file) throws IOException {
        return new PDType0Font(doc, new TTFParser().parse(file), true, true, true);
    }
    
    public static PDType0Font loadVertical(final PDDocument doc, final InputStream input) throws IOException {
        return new PDType0Font(doc, new TTFParser().parse(input), true, true, true);
    }
    
    public static PDType0Font loadVertical(final PDDocument doc, final InputStream input, final boolean embedSubset) throws IOException {
        return new PDType0Font(doc, new TTFParser().parse(input), embedSubset, true, true);
    }
    
    public static PDType0Font loadVertical(final PDDocument doc, final TrueTypeFont ttf, final boolean embedSubset) throws IOException {
        return new PDType0Font(doc, ttf, embedSubset, false, true);
    }
    
    public PDType0Font(final COSDictionary fontDictionary) throws IOException {
        super(fontDictionary);
        this.noUnicode = new HashSet<Integer>();
        final COSBase base = this.dict.getDictionaryObject(COSName.DESCENDANT_FONTS);
        if (!(base instanceof COSArray)) {
            throw new IOException("Missing descendant font array");
        }
        final COSArray descendantFonts = (COSArray)base;
        if (descendantFonts.size() == 0) {
            throw new IOException("Descendant font array is empty");
        }
        final COSBase descendantFontDictBase = descendantFonts.getObject(0);
        if (!(descendantFontDictBase instanceof COSDictionary)) {
            throw new IOException("Missing descendant font dictionary");
        }
        this.descendantFont = PDFontFactory.createDescendantFont((COSDictionary)descendantFontDictBase, this);
        this.readEncoding();
        this.fetchCMapUCS2();
    }
    
    private PDType0Font(final PDDocument document, final TrueTypeFont ttf, final boolean embedSubset, final boolean closeTTF, final boolean vertical) throws IOException {
        this.noUnicode = new HashSet<Integer>();
        if (vertical) {
            ttf.enableVerticalSubstitutions();
        }
        this.embedder = new PDCIDFontType2Embedder(document, this.dict, ttf, embedSubset, this, vertical);
        this.descendantFont = this.embedder.getCIDFont();
        this.readEncoding();
        this.fetchCMapUCS2();
        if (closeTTF) {
            if (embedSubset) {
                document.registerTrueTypeFontForClosing(this.ttf = ttf);
            }
            else {
                ttf.close();
            }
        }
    }
    
    @Override
    public void addToSubset(final int codePoint) {
        if (!this.willBeSubset()) {
            throw new IllegalStateException("This font was created with subsetting disabled");
        }
        this.embedder.addToSubset(codePoint);
    }
    
    @Override
    public void subset() throws IOException {
        if (!this.willBeSubset()) {
            throw new IllegalStateException("This font was created with subsetting disabled");
        }
        this.embedder.subset();
        if (this.ttf != null) {
            this.ttf.close();
            this.ttf = null;
        }
    }
    
    @Override
    public boolean willBeSubset() {
        return this.embedder != null && this.embedder.needsSubset();
    }
    
    private void readEncoding() throws IOException {
        final COSBase encoding = this.dict.getDictionaryObject(COSName.ENCODING);
        if (encoding instanceof COSName) {
            final COSName encodingName = (COSName)encoding;
            this.cMap = CMapManager.getPredefinedCMap(encodingName.getName());
            if (this.cMap == null) {
                throw new IOException("Missing required CMap");
            }
            this.isCMapPredefined = true;
        }
        else if (encoding != null) {
            this.cMap = this.readCMap(encoding);
            if (this.cMap == null) {
                throw new IOException("Missing required CMap");
            }
            if (!this.cMap.hasCIDMappings()) {
                PDType0Font.LOG.warn("Invalid Encoding CMap in font " + this.getName());
            }
        }
        final PDCIDSystemInfo ros = this.descendantFont.getCIDSystemInfo();
        if (ros != null) {
            this.isDescendantCJK = ("Adobe".equals(ros.getRegistry()) && ("GB1".equals(ros.getOrdering()) || "CNS1".equals(ros.getOrdering()) || "Japan1".equals(ros.getOrdering()) || "Korea1".equals(ros.getOrdering())));
        }
    }
    
    private void fetchCMapUCS2() throws IOException {
        final COSName name = this.dict.getCOSName(COSName.ENCODING);
        if ((this.isCMapPredefined && name != COSName.IDENTITY_H && name != COSName.IDENTITY_V) || this.isDescendantCJK) {
            String strName = null;
            if (this.isDescendantCJK) {
                strName = this.descendantFont.getCIDSystemInfo().getRegistry() + "-" + this.descendantFont.getCIDSystemInfo().getOrdering() + "-" + this.descendantFont.getCIDSystemInfo().getSupplement();
            }
            else if (name != null) {
                strName = name.getName();
            }
            if (strName != null) {
                try {
                    final CMap prdCMap = CMapManager.getPredefinedCMap(strName);
                    final String ucs2Name = prdCMap.getRegistry() + "-" + prdCMap.getOrdering() + "-UCS2";
                    this.cMapUCS2 = CMapManager.getPredefinedCMap(ucs2Name);
                }
                catch (final IOException ex) {
                    PDType0Font.LOG.warn("Could not get " + strName + " UC2 map for font " + this.getName(), ex);
                }
            }
        }
    }
    
    public String getBaseFont() {
        return this.dict.getNameAsString(COSName.BASE_FONT);
    }
    
    public PDCIDFont getDescendantFont() {
        return this.descendantFont;
    }
    
    public CMap getCMap() {
        return this.cMap;
    }
    
    public CMap getCMapUCS2() {
        return this.cMapUCS2;
    }
    
    @Override
    public PDFontDescriptor getFontDescriptor() {
        return this.descendantFont.getFontDescriptor();
    }
    
    @Override
    public Matrix getFontMatrix() {
        return this.descendantFont.getFontMatrix();
    }
    
    @Override
    public boolean isVertical() {
        return this.cMap.getWMode() == 1;
    }
    
    @Override
    public float getHeight(final int code) throws IOException {
        return this.descendantFont.getHeight(code);
    }
    
    @Override
    protected byte[] encode(final int unicode) throws IOException {
        return this.descendantFont.encode(unicode);
    }
    
    @Override
    public boolean hasExplicitWidth(final int code) throws IOException {
        return this.descendantFont.hasExplicitWidth(code);
    }
    
    @Override
    public float getAverageFontWidth() {
        return this.descendantFont.getAverageFontWidth();
    }
    
    @Override
    public Vector getPositionVector(final int code) {
        return this.descendantFont.getPositionVector(code).scale(-0.001f);
    }
    
    @Override
    public Vector getDisplacement(final int code) throws IOException {
        if (this.isVertical()) {
            return new Vector(0.0f, this.descendantFont.getVerticalDisplacementVectorY(code) / 1000.0f);
        }
        return super.getDisplacement(code);
    }
    
    @Override
    public float getWidth(final int code) throws IOException {
        return this.descendantFont.getWidth(code);
    }
    
    @Override
    protected float getStandard14Width(final int code) {
        throw new UnsupportedOperationException("not supported");
    }
    
    @Override
    public float getWidthFromFont(final int code) throws IOException {
        return this.descendantFont.getWidthFromFont(code);
    }
    
    @Override
    public boolean isEmbedded() {
        return this.descendantFont.isEmbedded();
    }
    
    @Override
    public String toUnicode(final int code) throws IOException {
        final String unicode = super.toUnicode(code);
        if (unicode != null) {
            return unicode;
        }
        if ((this.isCMapPredefined || this.isDescendantCJK) && this.cMapUCS2 != null) {
            final int cid = this.codeToCID(code);
            return this.cMapUCS2.toUnicode(cid);
        }
        if (PDType0Font.LOG.isWarnEnabled() && !this.noUnicode.contains(code)) {
            final String cid2 = "CID+" + this.codeToCID(code);
            PDType0Font.LOG.warn("No Unicode mapping for " + cid2 + " (" + code + ") in font " + this.getName());
            this.noUnicode.add(code);
        }
        return null;
    }
    
    @Override
    public String getName() {
        return this.getBaseFont();
    }
    
    @Override
    public BoundingBox getBoundingBox() throws IOException {
        return this.descendantFont.getBoundingBox();
    }
    
    @Override
    public int readCode(final InputStream in) throws IOException {
        return this.cMap.readCode(in);
    }
    
    public int codeToCID(final int code) {
        return this.descendantFont.codeToCID(code);
    }
    
    public int codeToGID(final int code) throws IOException {
        return this.descendantFont.codeToGID(code);
    }
    
    @Override
    public boolean isStandard14() {
        return false;
    }
    
    @Override
    public boolean isDamaged() {
        return this.descendantFont.isDamaged();
    }
    
    @Override
    public String toString() {
        String descendant = null;
        if (this.getDescendantFont() != null) {
            descendant = this.getDescendantFont().getClass().getSimpleName();
        }
        return this.getClass().getSimpleName() + "/" + descendant + ", PostScript name: " + this.getBaseFont();
    }
    
    @Override
    public GeneralPath getPath(final int code) throws IOException {
        return this.descendantFont.getPath(code);
    }
    
    @Override
    public boolean hasGlyph(final int code) throws IOException {
        return this.descendantFont.hasGlyph(code);
    }
    
    static {
        LOG = LogFactory.getLog(PDType0Font.class);
    }
}
