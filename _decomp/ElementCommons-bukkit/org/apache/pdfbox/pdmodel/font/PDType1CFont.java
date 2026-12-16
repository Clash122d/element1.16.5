// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.awt.geom.Point2D;
import java.util.List;
import java.io.InputStream;
import org.apache.pdfbox.pdmodel.font.encoding.StandardEncoding;
import org.apache.fontbox.EncodedFont;
import org.apache.pdfbox.pdmodel.font.encoding.Type1Encoding;
import org.apache.pdfbox.pdmodel.font.encoding.Encoding;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.awt.geom.GeneralPath;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDStream;
import java.io.IOException;
import org.apache.fontbox.cff.CFFParser;
import java.util.HashMap;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.fontbox.util.BoundingBox;
import org.apache.fontbox.FontBoxFont;
import org.apache.fontbox.cff.CFFType1Font;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.util.Matrix;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDType1CFont extends PDSimpleFont
{
    private static final Log LOG;
    private final Map<String, Float> glyphHeights;
    private Float avgWidth;
    private Matrix fontMatrix;
    private final AffineTransform fontMatrixTransform;
    private final CFFType1Font cffFont;
    private final FontBoxFont genericFont;
    private final boolean isEmbedded;
    private final boolean isDamaged;
    private BoundingBox fontBBox;
    
    public PDType1CFont(final COSDictionary fontDictionary) throws IOException {
        super(fontDictionary);
        this.glyphHeights = new HashMap<String, Float>();
        this.avgWidth = null;
        final PDFontDescriptor fd = this.getFontDescriptor();
        byte[] bytes = null;
        if (fd != null) {
            final PDStream ff3Stream = fd.getFontFile3();
            if (ff3Stream != null) {
                bytes = ff3Stream.toByteArray();
                if (bytes.length == 0) {
                    PDType1CFont.LOG.error("Invalid data for embedded Type1C font " + this.getName());
                    bytes = null;
                }
            }
        }
        boolean fontIsDamaged = false;
        CFFType1Font cffEmbedded = null;
        try {
            if (bytes != null) {
                final CFFParser cffParser = new CFFParser();
                cffEmbedded = cffParser.parse(bytes, new FF3ByteSource()).get(0);
            }
        }
        catch (final IOException e) {
            PDType1CFont.LOG.error("Can't read the embedded Type1C font " + this.getName(), e);
            fontIsDamaged = true;
        }
        this.isDamaged = fontIsDamaged;
        this.cffFont = cffEmbedded;
        if (this.cffFont != null) {
            this.genericFont = this.cffFont;
            this.isEmbedded = true;
        }
        else {
            final FontMapping<FontBoxFont> mapping = FontMappers.instance().getFontBoxFont(this.getBaseFont(), fd);
            this.genericFont = mapping.getFont();
            if (mapping.isFallback()) {
                PDType1CFont.LOG.warn("Using fallback font " + this.genericFont.getName() + " for " + this.getBaseFont());
            }
            this.isEmbedded = false;
        }
        this.readEncoding();
        (this.fontMatrixTransform = this.getFontMatrix().createAffineTransform()).scale(1000.0, 1000.0);
    }
    
    @Override
    public FontBoxFont getFontBoxFont() {
        return this.genericFont;
    }
    
    public final String getBaseFont() {
        return this.dict.getNameAsString(COSName.BASE_FONT);
    }
    
    @Override
    public GeneralPath getPath(final String name) throws IOException {
        if (name.equals(".notdef") && !this.isEmbedded() && !this.isStandard14()) {
            return new GeneralPath();
        }
        return "nbspace".equals(name) ? this.genericFont.getPath("space") : this.genericFont.getPath(name);
    }
    
    @Override
    public boolean hasGlyph(final String name) throws IOException {
        return this.genericFont.hasGlyph(name);
    }
    
    @Override
    public final String getName() {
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
    
    public String codeToName(final int code) {
        return this.getEncoding().getName(code);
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
    
    @Override
    public int readCode(final InputStream in) throws IOException {
        return in.read();
    }
    
    @Override
    public final Matrix getFontMatrix() {
        if (this.fontMatrix == null) {
            List<Number> numbers = null;
            try {
                numbers = this.genericFont.getFontMatrix();
            }
            catch (final IOException e) {
                this.fontMatrix = PDType1CFont.DEFAULT_FONT_MATRIX;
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
    
    @Override
    public float getWidthFromFont(final int code) throws IOException {
        String name = this.codeToName(code);
        name = this.getNameInFont(name);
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
    public float getHeight(final int code) throws IOException {
        final String name = this.codeToName(code);
        float height;
        if (!this.glyphHeights.containsKey(name)) {
            if (this.cffFont == null) {
                PDType1CFont.LOG.warn("No embedded CFF font, returning 0");
                return 0.0f;
            }
            height = (float)this.cffFont.getType1CharString(name).getBounds().getHeight();
            this.glyphHeights.put(name, height);
        }
        else {
            height = this.glyphHeights.get(name);
        }
        return height;
    }
    
    @Override
    protected byte[] encode(final int unicode) throws IOException {
        final String name = this.getGlyphList().codePointToName(unicode);
        if (!this.encoding.contains(name)) {
            throw new IllegalArgumentException(String.format("U+%04X ('%s') is not available in this font's encoding: %s", unicode, name, this.encoding.getEncodingName()));
        }
        final String nameInFont = this.getNameInFont(name);
        final Map<String, Integer> inverted = this.encoding.getNameToCodeMap();
        if (nameInFont.equals(".notdef") || !this.genericFont.hasGlyph(nameInFont)) {
            throw new IllegalArgumentException(String.format("No glyph for U+%04X in font %s", unicode, this.getName()));
        }
        final int code = inverted.get(name);
        return new byte[] { (byte)code };
    }
    
    @Override
    public float getStringWidth(final String string) throws IOException {
        if (this.cffFont == null) {
            PDType1CFont.LOG.warn("No embedded CFF font, returning 0");
            return 0.0f;
        }
        float width = 0.0f;
        for (int i = 0; i < string.length(); ++i) {
            final int codePoint = string.codePointAt(i);
            final String name = this.getGlyphList().codePointToName(codePoint);
            width += this.cffFont.getType1CharString(name).getWidth();
        }
        return width;
    }
    
    @Override
    public float getAverageFontWidth() {
        if (this.avgWidth == null) {
            this.avgWidth = this.getAverageCharacterWidth();
        }
        return this.avgWidth;
    }
    
    public CFFType1Font getCFFType1Font() {
        return this.cffFont;
    }
    
    private float getAverageCharacterWidth() {
        return 500.0f;
    }
    
    private String getNameInFont(final String name) throws IOException {
        if (this.isEmbedded() || this.genericFont.hasGlyph(name)) {
            return name;
        }
        final String unicodes = this.getGlyphList().toUnicode(name);
        if (unicodes != null && unicodes.length() == 1) {
            final String uniName = UniUtil.getUniNameOfCodePoint(unicodes.codePointAt(0));
            if (this.genericFont.hasGlyph(uniName)) {
                return uniName;
            }
        }
        return ".notdef";
    }
    
    static {
        LOG = LogFactory.getLog(PDType1CFont.class);
    }
    
    private class FF3ByteSource implements CFFParser.ByteSource
    {
        @Override
        public byte[] getBytes() throws IOException {
            return PDType1CFont.this.getFontDescriptor().getFontFile3().toByteArray();
        }
    }
}
