// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Collections;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.apache.pdfbox.pdmodel.font.encoding.GlyphList;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSNumber;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import org.apache.pdfbox.util.Vector;
import java.io.InputStream;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.cos.COSStream;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import java.util.Map;
import java.util.List;
import org.apache.fontbox.afm.FontMetrics;
import org.apache.fontbox.cmap.CMap;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.util.Matrix;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public abstract class PDFont implements COSObjectable, PDFontLike
{
    private static final Log LOG;
    protected static final Matrix DEFAULT_FONT_MATRIX;
    protected final COSDictionary dict;
    private final CMap toUnicodeCMap;
    private final FontMetrics afmStandard14;
    private PDFontDescriptor fontDescriptor;
    private List<Float> widths;
    private float avgFontWidth;
    private float fontWidthOfSpace;
    private final Map<Integer, Float> codeToWidthMap;
    
    PDFont() {
        this.fontWidthOfSpace = -1.0f;
        (this.dict = new COSDictionary()).setItem(COSName.TYPE, COSName.FONT);
        this.toUnicodeCMap = null;
        this.fontDescriptor = null;
        this.afmStandard14 = null;
        this.codeToWidthMap = new HashMap<Integer, Float>();
    }
    
    PDFont(final String baseFont) {
        this.fontWidthOfSpace = -1.0f;
        (this.dict = new COSDictionary()).setItem(COSName.TYPE, COSName.FONT);
        this.toUnicodeCMap = null;
        this.afmStandard14 = Standard14Fonts.getAFM(baseFont);
        if (this.afmStandard14 == null) {
            throw new IllegalArgumentException("No AFM for font " + baseFont);
        }
        this.fontDescriptor = PDType1FontEmbedder.buildFontDescriptor(this.afmStandard14);
        this.codeToWidthMap = new ConcurrentHashMap<Integer, Float>();
    }
    
    protected PDFont(final COSDictionary fontDictionary) throws IOException {
        this.fontWidthOfSpace = -1.0f;
        this.dict = fontDictionary;
        this.codeToWidthMap = new HashMap<Integer, Float>();
        this.afmStandard14 = Standard14Fonts.getAFM(this.getName());
        this.fontDescriptor = this.loadFontDescriptor();
        this.toUnicodeCMap = this.loadUnicodeCmap();
    }
    
    private PDFontDescriptor loadFontDescriptor() {
        final COSDictionary fd = this.dict.getCOSDictionary(COSName.FONT_DESC);
        if (fd != null) {
            return new PDFontDescriptor(fd);
        }
        if (this.afmStandard14 != null) {
            return PDType1FontEmbedder.buildFontDescriptor(this.afmStandard14);
        }
        return null;
    }
    
    private CMap loadUnicodeCmap() {
        final COSBase toUnicode = this.dict.getDictionaryObject(COSName.TO_UNICODE);
        if (toUnicode == null) {
            return null;
        }
        CMap cmap = null;
        try {
            cmap = this.readCMap(toUnicode);
            if (cmap != null && !cmap.hasUnicodeMappings()) {
                PDFont.LOG.warn("Invalid ToUnicode CMap in font " + this.getName());
                final String cmapName = (cmap.getName() != null) ? cmap.getName() : "";
                final String ordering = (cmap.getOrdering() != null) ? cmap.getOrdering() : "";
                final COSBase encoding = this.dict.getDictionaryObject(COSName.ENCODING);
                if (cmapName.contains("Identity") || ordering.contains("Identity") || COSName.IDENTITY_H.equals(encoding) || COSName.IDENTITY_V.equals(encoding)) {
                    cmap = CMapManager.getPredefinedCMap(COSName.IDENTITY_H.getName());
                }
            }
        }
        catch (final IOException ex) {
            PDFont.LOG.error("Could not read ToUnicode CMap in font " + this.getName(), ex);
        }
        return cmap;
    }
    
    protected final FontMetrics getStandard14AFM() {
        return this.afmStandard14;
    }
    
    @Override
    public PDFontDescriptor getFontDescriptor() {
        return this.fontDescriptor;
    }
    
    protected final void setFontDescriptor(final PDFontDescriptor fontDescriptor) {
        this.fontDescriptor = fontDescriptor;
    }
    
    protected final CMap readCMap(final COSBase base) throws IOException {
        if (base instanceof COSName) {
            final String name = ((COSName)base).getName();
            return CMapManager.getPredefinedCMap(name);
        }
        if (base instanceof COSStream) {
            InputStream input = null;
            try {
                input = ((COSStream)base).createInputStream();
                return CMapManager.parseCMap(input);
            }
            finally {
                IOUtils.closeQuietly(input);
            }
        }
        throw new IOException("Expected Name or Stream");
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dict;
    }
    
    @Override
    public Vector getPositionVector(final int code) {
        throw new UnsupportedOperationException("Horizontal fonts have no position vector");
    }
    
    public Vector getDisplacement(final int code) throws IOException {
        return new Vector(this.getWidth(code) / 1000.0f, 0.0f);
    }
    
    @Override
    public float getWidth(final int code) throws IOException {
        Float width = this.codeToWidthMap.get(code);
        if (width != null) {
            return width;
        }
        if (this.dict.getDictionaryObject(COSName.WIDTHS) != null || this.dict.containsKey(COSName.MISSING_WIDTH)) {
            final int firstChar = this.dict.getInt(COSName.FIRST_CHAR, -1);
            final int lastChar = this.dict.getInt(COSName.LAST_CHAR, -1);
            final int siz = this.getWidths().size();
            final int idx = code - firstChar;
            if (siz > 0 && code >= firstChar && code <= lastChar && idx < siz) {
                width = this.getWidths().get(idx);
                if (width == null) {
                    width = 0.0f;
                }
                this.codeToWidthMap.put(code, width);
                return width;
            }
            final PDFontDescriptor fd = this.getFontDescriptor();
            if (fd != null) {
                width = fd.getMissingWidth();
                this.codeToWidthMap.put(code, width);
                return width;
            }
        }
        if (this.isStandard14()) {
            width = this.getStandard14Width(code);
            this.codeToWidthMap.put(code, width);
            return width;
        }
        width = this.getWidthFromFont(code);
        this.codeToWidthMap.put(code, width);
        return width;
    }
    
    protected abstract float getStandard14Width(final int p0);
    
    public final byte[] encode(final String text) throws IOException {
        final ByteArrayOutputStream out = new ByteArrayOutputStream();
        int codePoint;
        for (int offset = 0; offset < text.length(); offset += Character.charCount(codePoint)) {
            codePoint = text.codePointAt(offset);
            final byte[] bytes = this.encode(codePoint);
            out.write(bytes);
        }
        return out.toByteArray();
    }
    
    protected abstract byte[] encode(final int p0) throws IOException;
    
    public float getStringWidth(final String text) throws IOException {
        final byte[] bytes = this.encode(text);
        final ByteArrayInputStream in = new ByteArrayInputStream(bytes);
        float width = 0.0f;
        while (in.available() > 0) {
            final int code = this.readCode(in);
            width += this.getWidth(code);
        }
        return width;
    }
    
    @Override
    public float getAverageFontWidth() {
        float average;
        if (this.avgFontWidth != 0.0f) {
            average = this.avgFontWidth;
        }
        else {
            float totalWidth = 0.0f;
            float characterCount = 0.0f;
            final COSArray widths = this.dict.getCOSArray(COSName.WIDTHS);
            if (widths != null) {
                for (int i = 0; i < widths.size(); ++i) {
                    final COSNumber fontWidth = (COSNumber)widths.getObject(i);
                    if (fontWidth.floatValue() > 0.0f) {
                        totalWidth += fontWidth.floatValue();
                        ++characterCount;
                    }
                }
            }
            if (totalWidth > 0.0f) {
                average = totalWidth / characterCount;
            }
            else {
                average = 0.0f;
            }
            this.avgFontWidth = average;
        }
        return average;
    }
    
    public abstract int readCode(final InputStream p0) throws IOException;
    
    public String toUnicode(final int code, final GlyphList customGlyphList) throws IOException {
        return this.toUnicode(code);
    }
    
    public String toUnicode(final int code) throws IOException {
        if (this.toUnicodeCMap == null) {
            return null;
        }
        if (this.toUnicodeCMap.getName() != null && this.toUnicodeCMap.getName().startsWith("Identity-") && (this.dict.getDictionaryObject(COSName.TO_UNICODE) instanceof COSName || !this.toUnicodeCMap.hasUnicodeMappings())) {
            return new String(new char[] { (char)code });
        }
        return this.toUnicodeCMap.toUnicode(code);
    }
    
    public String getType() {
        return this.dict.getNameAsString(COSName.TYPE);
    }
    
    public String getSubType() {
        return this.dict.getNameAsString(COSName.SUBTYPE);
    }
    
    protected final List<Float> getWidths() {
        if (this.widths == null) {
            final COSArray array = this.dict.getCOSArray(COSName.WIDTHS);
            if (array != null) {
                this.widths = COSArrayList.convertFloatCOSArrayToList(array);
            }
            else {
                this.widths = Collections.emptyList();
            }
        }
        return this.widths;
    }
    
    @Override
    public Matrix getFontMatrix() {
        return PDFont.DEFAULT_FONT_MATRIX;
    }
    
    public float getSpaceWidth() {
        if (this.fontWidthOfSpace == -1.0f) {
            final COSBase toUnicode = this.dict.getDictionaryObject(COSName.TO_UNICODE);
            try {
                if (toUnicode != null && this.toUnicodeCMap != null) {
                    final int spaceMapping = this.toUnicodeCMap.getSpaceMapping();
                    if (spaceMapping > -1) {
                        this.fontWidthOfSpace = this.getWidth(spaceMapping);
                    }
                }
                else {
                    this.fontWidthOfSpace = this.getWidth(32);
                }
                if (this.fontWidthOfSpace <= 0.0f) {
                    this.fontWidthOfSpace = this.getWidthFromFont(32);
                }
                if (this.fontWidthOfSpace <= 0.0f) {
                    this.fontWidthOfSpace = this.getAverageFontWidth();
                }
            }
            catch (final Exception e) {
                PDFont.LOG.error("Can't determine the width of the space character, assuming 250", e);
                this.fontWidthOfSpace = 250.0f;
            }
        }
        return this.fontWidthOfSpace;
    }
    
    public abstract boolean isVertical();
    
    public boolean isStandard14() {
        return !this.isEmbedded() && Standard14Fonts.containsName(this.getName());
    }
    
    public abstract void addToSubset(final int p0);
    
    public abstract void subset() throws IOException;
    
    public abstract boolean willBeSubset();
    
    @Override
    public boolean equals(final Object other) {
        return other instanceof PDFont && ((PDFont)other).getCOSObject() == this.getCOSObject();
    }
    
    @Override
    public int hashCode() {
        return this.getCOSObject().hashCode();
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " " + this.getName();
    }
    
    static {
        LOG = LogFactory.getLog(PDFont.class);
        DEFAULT_FONT_MATRIX = new Matrix(0.001f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
    }
}
