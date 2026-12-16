// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.fontbox.FontBoxFont;
import java.awt.geom.GeneralPath;
import java.util.Map;
import java.util.Iterator;
import org.apache.pdfbox.pdmodel.font.encoding.StandardEncoding;
import org.apache.pdfbox.pdmodel.font.encoding.MacRomanEncoding;
import org.apache.pdfbox.pdmodel.font.encoding.WinAnsiEncoding;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.font.encoding.DictionaryEncoding;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import java.util.HashSet;
import java.util.Set;
import org.apache.pdfbox.pdmodel.font.encoding.GlyphList;
import org.apache.pdfbox.pdmodel.font.encoding.Encoding;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public abstract class PDSimpleFont extends PDFont
{
    private static final Log LOG;
    protected Encoding encoding;
    protected GlyphList glyphList;
    private Boolean isSymbolic;
    private final Set<Integer> noUnicode;
    
    PDSimpleFont() {
        this.noUnicode = new HashSet<Integer>();
    }
    
    PDSimpleFont(final String baseFont) {
        super(baseFont);
        this.noUnicode = new HashSet<Integer>();
        this.assignGlyphList(baseFont);
    }
    
    PDSimpleFont(final COSDictionary fontDictionary) throws IOException {
        super(fontDictionary);
        this.noUnicode = new HashSet<Integer>();
    }
    
    protected void readEncoding() throws IOException {
        final COSBase encodingBase = this.dict.getDictionaryObject(COSName.ENCODING);
        if (encodingBase instanceof COSName) {
            final COSName encodingName = (COSName)encodingBase;
            this.encoding = Encoding.getInstance(encodingName);
            if (this.encoding == null) {
                PDSimpleFont.LOG.warn("Unknown encoding: " + encodingName.getName());
                this.encoding = this.readEncodingFromFont();
            }
        }
        else if (encodingBase instanceof COSDictionary) {
            final COSDictionary encodingDict = (COSDictionary)encodingBase;
            Encoding builtIn = null;
            Boolean symbolic = this.getSymbolicFlag();
            final COSName baseEncoding = encodingDict.getCOSName(COSName.BASE_ENCODING);
            final boolean hasValidBaseEncoding = baseEncoding != null && Encoding.getInstance(baseEncoding) != null;
            if (!hasValidBaseEncoding && Boolean.TRUE.equals(symbolic)) {
                builtIn = this.readEncodingFromFont();
            }
            if (symbolic == null) {
                symbolic = false;
            }
            this.encoding = new DictionaryEncoding(encodingDict, !symbolic, builtIn);
        }
        else if (encodingBase == null) {
            this.encoding = this.readEncodingFromFont();
        }
        final String standard14Name = Standard14Fonts.getMappedFontName(this.getName());
        this.assignGlyphList(standard14Name);
    }
    
    protected abstract Encoding readEncodingFromFont() throws IOException;
    
    public Encoding getEncoding() {
        return this.encoding;
    }
    
    public GlyphList getGlyphList() {
        return this.glyphList;
    }
    
    public final boolean isSymbolic() {
        if (this.isSymbolic == null) {
            final Boolean result = this.isFontSymbolic();
            if (result != null) {
                this.isSymbolic = result;
            }
            else {
                this.isSymbolic = true;
            }
        }
        return this.isSymbolic;
    }
    
    protected Boolean isFontSymbolic() {
        final Boolean result = this.getSymbolicFlag();
        if (result != null) {
            return result;
        }
        if (this.isStandard14()) {
            final String mappedName = Standard14Fonts.getMappedFontName(this.getName());
            return mappedName.equals("Symbol") || mappedName.equals("ZapfDingbats");
        }
        if (this.encoding == null) {
            if (!(this instanceof PDTrueTypeFont)) {
                throw new IllegalStateException("PDFBox bug: encoding should not be null!");
            }
            return true;
        }
        else {
            if (this.encoding instanceof WinAnsiEncoding || this.encoding instanceof MacRomanEncoding || this.encoding instanceof StandardEncoding) {
                return false;
            }
            if (this.encoding instanceof DictionaryEncoding) {
                for (final String name : ((DictionaryEncoding)this.encoding).getDifferences().values()) {
                    if (".notdef".equals(name)) {
                        continue;
                    }
                    if (!WinAnsiEncoding.INSTANCE.contains(name) || !MacRomanEncoding.INSTANCE.contains(name) || !StandardEncoding.INSTANCE.contains(name)) {
                        return true;
                    }
                }
                return false;
            }
            return null;
        }
    }
    
    protected final Boolean getSymbolicFlag() {
        if (this.getFontDescriptor() != null) {
            return this.getFontDescriptor().isSymbolic();
        }
        return null;
    }
    
    @Override
    public String toUnicode(final int code) throws IOException {
        return this.toUnicode(code, GlyphList.getAdobeGlyphList());
    }
    
    @Override
    public String toUnicode(final int code, final GlyphList customGlyphList) throws IOException {
        GlyphList unicodeGlyphList;
        if (this.glyphList == GlyphList.getAdobeGlyphList()) {
            unicodeGlyphList = customGlyphList;
        }
        else {
            unicodeGlyphList = this.glyphList;
        }
        String unicode = super.toUnicode(code);
        if (unicode != null) {
            return unicode;
        }
        String name = null;
        if (this.encoding != null) {
            name = this.encoding.getName(code);
            unicode = unicodeGlyphList.toUnicode(name);
            if (unicode != null) {
                return unicode;
            }
        }
        if (PDSimpleFont.LOG.isWarnEnabled() && !this.noUnicode.contains(code)) {
            this.noUnicode.add(code);
            if (name != null) {
                PDSimpleFont.LOG.warn("No Unicode mapping for " + name + " (" + code + ") in font " + this.getName());
            }
            else {
                PDSimpleFont.LOG.warn("No Unicode mapping for character code " + code + " in font " + this.getName());
            }
        }
        return null;
    }
    
    @Override
    public boolean isVertical() {
        return false;
    }
    
    @Override
    protected final float getStandard14Width(final int code) {
        if (this.getStandard14AFM() == null) {
            throw new IllegalStateException("No AFM");
        }
        String nameInAFM = this.getEncoding().getName(code);
        if ("nbspace".equals(nameInAFM)) {
            nameInAFM = "space";
        }
        if (".notdef".equals(nameInAFM)) {
            return 250.0f;
        }
        return this.getStandard14AFM().getCharacterWidth(nameInAFM);
    }
    
    @Override
    public boolean isStandard14() {
        if (this.getEncoding() instanceof DictionaryEncoding) {
            final DictionaryEncoding dictionary = (DictionaryEncoding)this.getEncoding();
            if (dictionary.getDifferences().size() > 0) {
                final Encoding baseEncoding = dictionary.getBaseEncoding();
                for (final Map.Entry<Integer, String> entry : dictionary.getDifferences().entrySet()) {
                    if (!entry.getValue().equals(baseEncoding.getName(entry.getKey()))) {
                        return false;
                    }
                }
            }
        }
        return super.isStandard14();
    }
    
    public abstract GeneralPath getPath(final String p0) throws IOException;
    
    public abstract boolean hasGlyph(final String p0) throws IOException;
    
    public abstract FontBoxFont getFontBoxFont();
    
    @Override
    public void addToSubset(final int codePoint) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void subset() throws IOException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean willBeSubset() {
        return false;
    }
    
    @Override
    public boolean hasExplicitWidth(final int code) throws IOException {
        if (this.dict.containsKey(COSName.WIDTHS)) {
            final int firstChar = this.dict.getInt(COSName.FIRST_CHAR, -1);
            if (code >= firstChar && code - firstChar < this.getWidths().size()) {
                return true;
            }
        }
        return false;
    }
    
    private void assignGlyphList(final String baseFont) {
        if ("ZapfDingbats".equals(baseFont)) {
            this.glyphList = GlyphList.getZapfDingbats();
        }
        else {
            this.glyphList = GlyphList.getAdobeGlyphList();
        }
    }
    
    static {
        LOG = LogFactory.getLog(PDSimpleFont.class);
    }
}
