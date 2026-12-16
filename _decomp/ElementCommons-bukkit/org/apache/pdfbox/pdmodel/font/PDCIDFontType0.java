// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.awt.geom.Point2D;
import java.awt.geom.GeneralPath;
import org.apache.fontbox.cff.Type2CharString;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.fontbox.cff.CFFType1Font;
import org.apache.fontbox.ttf.OpenTypeFont;
import java.io.IOException;
import org.apache.fontbox.cff.CFFFont;
import org.apache.fontbox.cff.CFFParser;
import java.util.HashMap;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.fontbox.util.BoundingBox;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.util.Matrix;
import java.util.Map;
import org.apache.fontbox.FontBoxFont;
import org.apache.fontbox.cff.CFFCIDFont;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDCIDFontType0 extends PDCIDFont
{
    private static final Log LOG;
    private final CFFCIDFont cidFont;
    private final FontBoxFont t1Font;
    private final Map<Integer, Float> glyphHeights;
    private final boolean isEmbedded;
    private final boolean isDamaged;
    private Float avgWidth;
    private Matrix fontMatrix;
    private final AffineTransform fontMatrixTransform;
    private BoundingBox fontBBox;
    private int[] cid2gid;
    
    public PDCIDFontType0(final COSDictionary fontDictionary, final PDType0Font parent) throws IOException {
        super(fontDictionary, parent);
        this.glyphHeights = new HashMap<Integer, Float>();
        this.avgWidth = null;
        this.cid2gid = null;
        final PDFontDescriptor fd = this.getFontDescriptor();
        byte[] bytes = null;
        if (fd != null) {
            final PDStream ff3Stream = fd.getFontFile3();
            if (ff3Stream != null) {
                bytes = ff3Stream.toByteArray();
            }
        }
        boolean fontIsDamaged = false;
        CFFFont cffFont = null;
        if (bytes != null && bytes.length > 0 && (bytes[0] & 0xFF) == 0x25) {
            PDCIDFontType0.LOG.warn("Found PFB but expected embedded CFF font " + fd.getFontName());
            fontIsDamaged = true;
        }
        else if (bytes != null) {
            final CFFParser cffParser = new CFFParser();
            try {
                cffFont = cffParser.parse(bytes, new FF3ByteSource()).get(0);
            }
            catch (final IOException e) {
                PDCIDFontType0.LOG.error("Can't read the embedded CFF font " + fd.getFontName(), e);
                fontIsDamaged = true;
            }
        }
        if (cffFont != null) {
            if (cffFont instanceof CFFCIDFont) {
                this.cidFont = (CFFCIDFont)cffFont;
                this.t1Font = null;
            }
            else {
                this.cidFont = null;
                this.t1Font = cffFont;
            }
            this.cid2gid = this.readCIDToGIDMap();
            this.isEmbedded = true;
            this.isDamaged = false;
        }
        else {
            final CIDFontMapping mapping = FontMappers.instance().getCIDFont(this.getBaseFont(), this.getFontDescriptor(), this.getCIDSystemInfo());
            FontBoxFont font;
            if (mapping.isCIDFont()) {
                cffFont = mapping.getFont().getCFF().getFont();
                if (cffFont instanceof CFFCIDFont) {
                    this.cidFont = (CFFCIDFont)cffFont;
                    this.t1Font = null;
                    font = this.cidFont;
                }
                else {
                    final CFFType1Font f = (CFFType1Font)cffFont;
                    this.cidFont = null;
                    this.t1Font = f;
                    font = f;
                }
            }
            else {
                this.cidFont = null;
                this.t1Font = mapping.getTrueTypeFont();
                font = this.t1Font;
            }
            if (mapping.isFallback()) {
                PDCIDFontType0.LOG.warn("Using fallback " + font.getName() + " for CID-keyed font " + this.getBaseFont());
            }
            this.isEmbedded = false;
            this.isDamaged = fontIsDamaged;
        }
        (this.fontMatrixTransform = this.getFontMatrix().createAffineTransform()).scale(1000.0, 1000.0);
    }
    
    @Override
    public final Matrix getFontMatrix() {
        if (this.fontMatrix == null) {
            List<Number> numbers;
            if (this.cidFont != null) {
                numbers = this.cidFont.getFontMatrix();
            }
            else {
                try {
                    numbers = this.t1Font.getFontMatrix();
                }
                catch (final IOException e) {
                    return new Matrix(0.001f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
                }
            }
            if (numbers != null && numbers.size() == 6) {
                this.fontMatrix = new Matrix(numbers.get(0).floatValue(), numbers.get(1).floatValue(), numbers.get(2).floatValue(), numbers.get(3).floatValue(), numbers.get(4).floatValue(), numbers.get(5).floatValue());
            }
            else {
                this.fontMatrix = new Matrix(0.001f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
            }
        }
        return this.fontMatrix;
    }
    
    @Override
    public BoundingBox getBoundingBox() {
        if (this.fontBBox == null) {
            this.fontBBox = this.generateBoundingBox();
        }
        return this.fontBBox;
    }
    
    private BoundingBox generateBoundingBox() {
        if (this.getFontDescriptor() != null) {
            final PDRectangle bbox = this.getFontDescriptor().getFontBoundingBox();
            if (bbox.getLowerLeftX() != 0.0f || bbox.getLowerLeftY() != 0.0f || bbox.getUpperRightX() != 0.0f || bbox.getUpperRightY() != 0.0f) {
                return new BoundingBox(bbox.getLowerLeftX(), bbox.getLowerLeftY(), bbox.getUpperRightX(), bbox.getUpperRightY());
            }
        }
        if (this.cidFont != null) {
            return this.cidFont.getFontBBox();
        }
        try {
            return this.t1Font.getFontBBox();
        }
        catch (final IOException e) {
            return new BoundingBox();
        }
    }
    
    public CFFFont getCFFFont() {
        if (this.cidFont != null) {
            return this.cidFont;
        }
        if (this.t1Font instanceof CFFType1Font) {
            return (CFFType1Font)this.t1Font;
        }
        return null;
    }
    
    public FontBoxFont getFontBoxFont() {
        if (this.cidFont != null) {
            return this.cidFont;
        }
        return this.t1Font;
    }
    
    public Type2CharString getType2CharString(final int cid) throws IOException {
        if (this.cidFont != null) {
            return this.cidFont.getType2CharString(cid);
        }
        if (this.t1Font instanceof CFFType1Font) {
            return ((CFFType1Font)this.t1Font).getType2CharString(cid);
        }
        return null;
    }
    
    private String getGlyphName(final int code) throws IOException {
        final String unicodes = this.parent.toUnicode(code);
        if (unicodes == null) {
            return ".notdef";
        }
        return UniUtil.getUniNameOfCodePoint(unicodes.codePointAt(0));
    }
    
    @Override
    public GeneralPath getPath(final int code) throws IOException {
        int cid = this.codeToCID(code);
        if (this.cid2gid != null && this.isEmbedded) {
            cid = this.cid2gid[cid];
        }
        final Type2CharString charstring = this.getType2CharString(cid);
        if (charstring != null) {
            return charstring.getPath();
        }
        if (this.isEmbedded && this.t1Font instanceof CFFType1Font) {
            return ((CFFType1Font)this.t1Font).getType2CharString(cid).getPath();
        }
        return this.t1Font.getPath(this.getGlyphName(code));
    }
    
    @Override
    public boolean hasGlyph(final int code) throws IOException {
        final int cid = this.codeToCID(code);
        final Type2CharString charstring = this.getType2CharString(cid);
        if (charstring != null) {
            return charstring.getGID() != 0;
        }
        if (this.isEmbedded && this.t1Font instanceof CFFType1Font) {
            return ((CFFType1Font)this.t1Font).getType2CharString(cid).getGID() != 0;
        }
        return this.t1Font.hasGlyph(this.getGlyphName(code));
    }
    
    @Override
    public int codeToCID(final int code) {
        return this.parent.getCMap().toCID(code);
    }
    
    @Override
    public int codeToGID(final int code) {
        final int cid = this.codeToCID(code);
        if (this.cidFont != null) {
            return this.cidFont.getCharset().getGIDForCID(cid);
        }
        return cid;
    }
    
    public byte[] encode(final int unicode) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public float getWidthFromFont(final int code) throws IOException {
        final int cid = this.codeToCID(code);
        float width;
        if (this.cidFont != null) {
            width = (float)this.getType2CharString(cid).getWidth();
        }
        else if (this.isEmbedded && this.t1Font instanceof CFFType1Font) {
            width = (float)((CFFType1Font)this.t1Font).getType2CharString(cid).getWidth();
        }
        else {
            width = this.t1Font.getWidth(this.getGlyphName(code));
        }
        final Point2D p = new Point2D.Float(width, 0.0f);
        this.fontMatrixTransform.transform(p, p);
        return (float)p.getX();
    }
    
    @Override
    public boolean isEmbedded() {
        return this.isEmbedded;
    }
    
    @Override
    public boolean isDamaged() {
        return this.isDamaged;
    }
    
    @Override
    public float getHeight(final int code) throws IOException {
        final int cid = this.codeToCID(code);
        float height;
        if (!this.glyphHeights.containsKey(cid)) {
            height = (float)this.getType2CharString(cid).getBounds().getHeight();
            this.glyphHeights.put(cid, height);
        }
        else {
            height = this.glyphHeights.get(cid);
        }
        return height;
    }
    
    @Override
    public float getAverageFontWidth() {
        if (this.avgWidth == null) {
            this.avgWidth = this.getAverageCharacterWidth();
        }
        return this.avgWidth;
    }
    
    private float getAverageCharacterWidth() {
        return 500.0f;
    }
    
    static {
        LOG = LogFactory.getLog(PDCIDFontType0.class);
    }
    
    private class FF3ByteSource implements CFFParser.ByteSource
    {
        @Override
        public byte[] getBytes() throws IOException {
            return PDCIDFontType0.this.getFontDescriptor().getFontFile3().toByteArray();
        }
    }
}
