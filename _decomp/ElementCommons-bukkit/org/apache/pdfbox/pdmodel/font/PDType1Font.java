// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.List;
import java.awt.geom.GeneralPath;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.encoding.StandardEncoding;
import org.apache.fontbox.EncodedFont;
import org.apache.pdfbox.pdmodel.font.encoding.Type1Encoding;
import java.awt.geom.Point2D;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.fontbox.type1.DamagedFontException;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSDictionary;
import java.util.HashMap;
import org.apache.pdfbox.pdmodel.font.encoding.Encoding;
import java.io.InputStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.pdfbox.pdmodel.font.encoding.WinAnsiEncoding;
import org.apache.pdfbox.pdmodel.font.encoding.SymbolEncoding;
import org.apache.pdfbox.pdmodel.font.encoding.ZapfDingbatsEncoding;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.fontbox.util.BoundingBox;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.util.Matrix;
import org.apache.fontbox.FontBoxFont;
import org.apache.fontbox.type1.Type1Font;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDType1Font extends PDSimpleFont
{
    private static final Log LOG;
    private static final Map<String, String> ALT_NAMES;
    private static final int PFB_START_MARKER = 128;
    public static final PDType1Font TIMES_ROMAN;
    public static final PDType1Font TIMES_BOLD;
    public static final PDType1Font TIMES_ITALIC;
    public static final PDType1Font TIMES_BOLD_ITALIC;
    public static final PDType1Font HELVETICA;
    public static final PDType1Font HELVETICA_BOLD;
    public static final PDType1Font HELVETICA_OBLIQUE;
    public static final PDType1Font HELVETICA_BOLD_OBLIQUE;
    public static final PDType1Font COURIER;
    public static final PDType1Font COURIER_BOLD;
    public static final PDType1Font COURIER_OBLIQUE;
    public static final PDType1Font COURIER_BOLD_OBLIQUE;
    public static final PDType1Font SYMBOL;
    public static final PDType1Font ZAPF_DINGBATS;
    private final Type1Font type1font;
    private final FontBoxFont genericFont;
    private final boolean isEmbedded;
    private final boolean isDamaged;
    private Matrix fontMatrix;
    private final AffineTransform fontMatrixTransform;
    private BoundingBox fontBBox;
    private final Map<Integer, byte[]> codeToBytesMap;
    
    private PDType1Font(final String baseFont) {
        super(baseFont);
        this.dict.setItem(COSName.SUBTYPE, COSName.TYPE1);
        this.dict.setName(COSName.BASE_FONT, baseFont);
        if ("ZapfDingbats".equals(baseFont)) {
            this.encoding = ZapfDingbatsEncoding.INSTANCE;
        }
        else if ("Symbol".equals(baseFont)) {
            this.encoding = SymbolEncoding.INSTANCE;
        }
        else {
            this.encoding = WinAnsiEncoding.INSTANCE;
            this.dict.setItem(COSName.ENCODING, COSName.WIN_ANSI_ENCODING);
        }
        this.codeToBytesMap = new ConcurrentHashMap<Integer, byte[]>();
        this.type1font = null;
        final FontMapping<FontBoxFont> mapping = FontMappers.instance().getFontBoxFont(this.getBaseFont(), this.getFontDescriptor());
        this.genericFont = mapping.getFont();
        if (mapping.isFallback()) {
            String fontName;
            try {
                fontName = this.genericFont.getName();
            }
            catch (final IOException e) {
                fontName = "?";
            }
            PDType1Font.LOG.warn("Using fallback font " + fontName + " for base font " + this.getBaseFont());
        }
        this.isEmbedded = false;
        this.isDamaged = false;
        this.fontMatrixTransform = new AffineTransform();
    }
    
    public PDType1Font(final PDDocument doc, final InputStream pfbIn) throws IOException {
        this(doc, pfbIn, null);
    }
    
    public PDType1Font(final PDDocument doc, final InputStream pfbIn, final Encoding encoding) throws IOException {
        final PDType1FontEmbedder embedder = new PDType1FontEmbedder(doc, this.dict, pfbIn, encoding);
        this.encoding = ((encoding == null) ? embedder.getFontEncoding() : encoding);
        this.glyphList = embedder.getGlyphList();
        this.type1font = embedder.getType1Font();
        this.genericFont = embedder.getType1Font();
        this.isEmbedded = true;
        this.isDamaged = false;
        this.fontMatrixTransform = new AffineTransform();
        this.codeToBytesMap = new HashMap<Integer, byte[]>();
    }
    
    public PDType1Font(final COSDictionary fontDictionary) throws IOException {
        super(fontDictionary);
        this.codeToBytesMap = new HashMap<Integer, byte[]>();
        final PDFontDescriptor fd = this.getFontDescriptor();
        Type1Font t1 = null;
        boolean fontIsDamaged = false;
        if (fd != null) {
            final PDStream fontFile3 = fd.getFontFile3();
            if (fontFile3 != null) {
                throw new IllegalArgumentException("Use PDType1CFont for FontFile3");
            }
            final PDStream fontFile4 = fd.getFontFile();
            if (fontFile4 != null) {
                try {
                    final COSStream stream = fontFile4.getCOSObject();
                    int length1 = stream.getInt(COSName.LENGTH1);
                    int length2 = stream.getInt(COSName.LENGTH2);
                    final byte[] bytes = fontFile4.toByteArray();
                    if (bytes.length == 0) {
                        throw new IOException("Font data unavailable");
                    }
                    length1 = this.repairLength1(bytes, length1);
                    length2 = this.repairLength2(bytes, length1, length2);
                    if (bytes.length > 0 && (bytes[0] & 0xFF) == 0x80) {
                        t1 = Type1Font.createWithPFB(bytes);
                    }
                    else {
                        if (length1 < 0 || length1 > length1 + length2) {
                            throw new IOException("Invalid length data, actual length: " + bytes.length + ", /Length1: " + length1 + ", /Length2: " + length2);
                        }
                        final byte[] segment1 = Arrays.copyOfRange(bytes, 0, length1);
                        final byte[] segment2 = Arrays.copyOfRange(bytes, length1, length1 + length2);
                        if (length1 > 0 && length2 > 0) {
                            t1 = Type1Font.createWithSegments(segment1, segment2);
                        }
                    }
                }
                catch (final DamagedFontException e) {
                    PDType1Font.LOG.warn("Can't read damaged embedded Type1 font " + fd.getFontName());
                    fontIsDamaged = true;
                }
                catch (final IOException e2) {
                    PDType1Font.LOG.error("Can't read the embedded Type1 font " + fd.getFontName(), e2);
                    fontIsDamaged = true;
                }
            }
        }
        this.isEmbedded = (t1 != null);
        this.isDamaged = fontIsDamaged;
        this.type1font = t1;
        if (this.type1font != null) {
            this.genericFont = this.type1font;
        }
        else {
            final FontMapping<FontBoxFont> mapping = FontMappers.instance().getFontBoxFont(this.getBaseFont(), fd);
            this.genericFont = mapping.getFont();
            if (mapping.isFallback()) {
                PDType1Font.LOG.warn("Using fallback font " + this.genericFont.getName() + " for " + this.getBaseFont());
            }
        }
        this.readEncoding();
        (this.fontMatrixTransform = this.getFontMatrix().createAffineTransform()).scale(1000.0, 1000.0);
    }
    
    private int repairLength1(final byte[] bytes, final int length1) {
        int offset = Math.max(0, length1 - 4);
        if (offset <= 0 || offset > bytes.length - 4) {
            offset = bytes.length - 4;
        }
        offset = findBinaryOffsetAfterExec(bytes, offset);
        if (offset == 0 && length1 > 0) {
            offset = findBinaryOffsetAfterExec(bytes, bytes.length - 4);
        }
        if (length1 - offset != 0 && offset > 0) {
            if (PDType1Font.LOG.isWarnEnabled()) {
                PDType1Font.LOG.warn("Ignored invalid Length1 " + length1 + " for Type 1 font " + this.getName());
            }
            return offset;
        }
        return length1;
    }
    
    private static int findBinaryOffsetAfterExec(final byte[] bytes, final int startOffset) {
        int offset;
        for (offset = startOffset; offset > 0; --offset) {
            if (bytes[offset + 0] == 101 && bytes[offset + 1] == 120 && bytes[offset + 2] == 101 && bytes[offset + 3] == 99) {
                for (offset += 4; offset < bytes.length && (bytes[offset] == 13 || bytes[offset] == 10 || bytes[offset] == 32 || bytes[offset] == 9); ++offset) {}
                break;
            }
        }
        return offset;
    }
    
    private int repairLength2(final byte[] bytes, final int length1, final int length2) {
        if (length2 < 0 || length2 > bytes.length - length1) {
            PDType1Font.LOG.warn("Ignored invalid Length2 " + length2 + " for Type 1 font " + this.getName());
            return bytes.length - length1;
        }
        return length2;
    }
    
    public final String getBaseFont() {
        return this.dict.getNameAsString(COSName.BASE_FONT);
    }
    
    @Override
    public float getHeight(final int code) throws IOException {
        final String name = this.codeToName(code);
        if (this.getStandard14AFM() != null) {
            final String afmName = this.getEncoding().getName(code);
            return this.getStandard14AFM().getCharacterHeight(afmName);
        }
        return (float)this.genericFont.getPath(name).getBounds().getHeight();
    }
    
    @Override
    protected byte[] encode(final int unicode) throws IOException {
        byte[] bytes = this.codeToBytesMap.get(unicode);
        if (bytes != null) {
            return bytes;
        }
        final String name = this.getGlyphList().codePointToName(unicode);
        if (this.isStandard14()) {
            if (!this.encoding.contains(name)) {
                throw new IllegalArgumentException(String.format("U+%04X ('%s') is not available in this font %s encoding: %s", unicode, name, this.getName(), this.encoding.getEncodingName()));
            }
            if (".notdef".equals(name)) {
                throw new IllegalArgumentException(String.format("No glyph for U+%04X in font %s", unicode, this.getName()));
            }
        }
        else {
            if (!this.encoding.contains(name)) {
                throw new IllegalArgumentException(String.format("U+%04X ('%s') is not available in this font %s (generic: %s) encoding: %s", unicode, name, this.getName(), this.genericFont.getName(), this.encoding.getEncodingName()));
            }
            final String nameInFont = this.getNameInFont(name);
            if (nameInFont.equals(".notdef") || !this.genericFont.hasGlyph(nameInFont)) {
                throw new IllegalArgumentException(String.format("No glyph for U+%04X in font %s (generic: %s)", unicode, this.getName(), this.genericFont.getName()));
            }
        }
        final Map<String, Integer> inverted = this.encoding.getNameToCodeMap();
        final int code = inverted.get(name);
        bytes = new byte[] { (byte)code };
        this.codeToBytesMap.put(unicode, bytes);
        return bytes;
    }
    
    @Override
    public float getWidthFromFont(final int code) throws IOException {
        final String name = this.codeToName(code);
        if (!this.isEmbedded && ".notdef".equals(name)) {
            return 250.0f;
        }
        final float width = this.genericFont.getWidth(name);
        final Point2D p = new Point2D.Float(width, 0.0f);
        this.fontMatrixTransform.transform(p, p);
        return (float)p.getX();
    }
    
    @Override
    public boolean isEmbedded() {
        return this.isEmbedded;
    }
    
    @Override
    public float getAverageFontWidth() {
        if (this.getStandard14AFM() != null) {
            return this.getStandard14AFM().getAverageCharacterWidth();
        }
        return super.getAverageFontWidth();
    }
    
    @Override
    public int readCode(final InputStream in) throws IOException {
        return in.read();
    }
    
    @Override
    protected Encoding readEncodingFromFont() throws IOException {
        if (!this.isEmbedded() && this.getStandard14AFM() != null) {
            return new Type1Encoding(this.getStandard14AFM());
        }
        if (this.genericFont instanceof EncodedFont) {
            return Type1Encoding.fromFontBox(((EncodedFont)this.genericFont).getEncoding());
        }
        return StandardEncoding.INSTANCE;
    }
    
    public Type1Font getType1Font() {
        return this.type1font;
    }
    
    @Override
    public FontBoxFont getFontBoxFont() {
        return this.genericFont;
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
            if (bbox != null && (bbox.getLowerLeftX() != 0.0f || bbox.getLowerLeftY() != 0.0f || bbox.getUpperRightX() != 0.0f || bbox.getUpperRightY() != 0.0f)) {
                return new BoundingBox(bbox.getLowerLeftX(), bbox.getLowerLeftY(), bbox.getUpperRightX(), bbox.getUpperRightY());
            }
        }
        return this.genericFont.getFontBBox();
    }
    
    public String codeToName(final int code) throws IOException {
        final String name = this.getEncoding().getName(code);
        return this.getNameInFont(name);
    }
    
    private String getNameInFont(final String name) throws IOException {
        if (this.isEmbedded() || this.genericFont.hasGlyph(name)) {
            return name;
        }
        final String altName = PDType1Font.ALT_NAMES.get(name);
        if (altName != null && !name.equals(".notdef") && this.genericFont.hasGlyph(altName)) {
            return altName;
        }
        final String unicodes = this.getGlyphList().toUnicode(name);
        if (unicodes != null && unicodes.length() == 1) {
            String uniName = UniUtil.getUniNameOfCodePoint(unicodes.codePointAt(0));
            if (this.genericFont.hasGlyph(uniName)) {
                return uniName;
            }
            if ("SymbolMT".equals(this.genericFont.getName())) {
                final Integer code = SymbolEncoding.INSTANCE.getNameToCodeMap().get(name);
                if (code != null) {
                    uniName = UniUtil.getUniNameOfCodePoint(code + 61440);
                    if (this.genericFont.hasGlyph(uniName)) {
                        return uniName;
                    }
                }
            }
        }
        return ".notdef";
    }
    
    @Override
    public GeneralPath getPath(final String name) throws IOException {
        if (name.equals(".notdef") && !this.isEmbedded) {
            return new GeneralPath();
        }
        return this.genericFont.getPath(this.getNameInFont(name));
    }
    
    @Override
    public boolean hasGlyph(final String name) throws IOException {
        return this.genericFont.hasGlyph(this.getNameInFont(name));
    }
    
    @Override
    public final Matrix getFontMatrix() {
        if (this.fontMatrix == null) {
            List<Number> numbers = null;
            try {
                numbers = this.genericFont.getFontMatrix();
            }
            catch (final IOException e) {
                this.fontMatrix = PDType1Font.DEFAULT_FONT_MATRIX;
            }
            if (numbers == null || numbers.size() != 6) {
                return super.getFontMatrix();
            }
            this.fontMatrix = new Matrix(numbers.get(0).floatValue(), numbers.get(1).floatValue(), numbers.get(2).floatValue(), numbers.get(3).floatValue(), numbers.get(4).floatValue(), numbers.get(5).floatValue());
        }
        return this.fontMatrix;
    }
    
    @Override
    public boolean isDamaged() {
        return this.isDamaged;
    }
    
    static {
        LOG = LogFactory.getLog(PDType1Font.class);
        (ALT_NAMES = new HashMap<String, String>()).put("ff", "f_f");
        PDType1Font.ALT_NAMES.put("ffi", "f_f_i");
        PDType1Font.ALT_NAMES.put("ffl", "f_f_l");
        PDType1Font.ALT_NAMES.put("fi", "f_i");
        PDType1Font.ALT_NAMES.put("fl", "f_l");
        PDType1Font.ALT_NAMES.put("st", "s_t");
        PDType1Font.ALT_NAMES.put("IJ", "I_J");
        PDType1Font.ALT_NAMES.put("ij", "i_j");
        PDType1Font.ALT_NAMES.put("ellipsis", "elipsis");
        TIMES_ROMAN = new PDType1Font("Times-Roman");
        TIMES_BOLD = new PDType1Font("Times-Bold");
        TIMES_ITALIC = new PDType1Font("Times-Italic");
        TIMES_BOLD_ITALIC = new PDType1Font("Times-BoldItalic");
        HELVETICA = new PDType1Font("Helvetica");
        HELVETICA_BOLD = new PDType1Font("Helvetica-Bold");
        HELVETICA_OBLIQUE = new PDType1Font("Helvetica-Oblique");
        HELVETICA_BOLD_OBLIQUE = new PDType1Font("Helvetica-BoldOblique");
        COURIER = new PDType1Font("Courier");
        COURIER_BOLD = new PDType1Font("Courier-Bold");
        COURIER_OBLIQUE = new PDType1Font("Courier-Oblique");
        COURIER_BOLD_OBLIQUE = new PDType1Font("Courier-BoldOblique");
        SYMBOL = new PDType1Font("Symbol");
        ZAPF_DINGBATS = new PDType1Font("ZapfDingbats");
    }
}
