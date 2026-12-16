// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSArray;
import java.io.InputStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.util.List;
import org.apache.pdfbox.util.Vector;
import org.apache.fontbox.FontBoxFont;
import org.apache.pdfbox.cos.COSStream;
import java.awt.geom.GeneralPath;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.font.encoding.GlyphList;
import org.apache.pdfbox.pdmodel.font.encoding.DictionaryEncoding;
import org.apache.pdfbox.pdmodel.font.encoding.Encoding;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.ResourceCache;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDResources;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDType3Font extends PDSimpleFont
{
    private static final Log LOG;
    private PDResources resources;
    private COSDictionary charProcs;
    private Matrix fontMatrix;
    private BoundingBox fontBBox;
    private final ResourceCache resourceCache;
    
    public PDType3Font(final COSDictionary fontDictionary) throws IOException {
        this(fontDictionary, null);
    }
    
    public PDType3Font(final COSDictionary fontDictionary, final ResourceCache resourceCache) throws IOException {
        super(fontDictionary);
        this.resourceCache = resourceCache;
        this.readEncoding();
    }
    
    @Override
    public String getName() {
        return this.dict.getNameAsString(COSName.NAME);
    }
    
    @Override
    protected final void readEncoding() throws IOException {
        final COSBase encodingBase = this.dict.getDictionaryObject(COSName.ENCODING);
        if (encodingBase instanceof COSName) {
            final COSName encodingName = (COSName)encodingBase;
            this.encoding = Encoding.getInstance(encodingName);
            if (this.encoding == null) {
                PDType3Font.LOG.warn("Unknown encoding: " + encodingName.getName());
            }
        }
        else if (encodingBase instanceof COSDictionary) {
            this.encoding = new DictionaryEncoding((COSDictionary)encodingBase);
        }
        this.glyphList = GlyphList.getAdobeGlyphList();
    }
    
    @Override
    protected Encoding readEncodingFromFont() throws IOException {
        throw new UnsupportedOperationException("not supported for Type 3 fonts");
    }
    
    @Override
    protected Boolean isFontSymbolic() {
        return false;
    }
    
    @Override
    public GeneralPath getPath(final String name) throws IOException {
        throw new UnsupportedOperationException("not supported for Type 3 fonts");
    }
    
    @Override
    public boolean hasGlyph(final String name) throws IOException {
        final COSBase base = this.getCharProcs().getDictionaryObject(COSName.getPDFName(name));
        return base instanceof COSStream;
    }
    
    @Override
    public FontBoxFont getFontBoxFont() {
        throw new UnsupportedOperationException("not supported for Type 3 fonts");
    }
    
    @Override
    public Vector getDisplacement(final int code) throws IOException {
        return this.getFontMatrix().transform(new Vector(this.getWidth(code), 0.0f));
    }
    
    @Override
    public float getWidth(final int code) throws IOException {
        final int firstChar = this.dict.getInt(COSName.FIRST_CHAR, -1);
        final int lastChar = this.dict.getInt(COSName.LAST_CHAR, -1);
        final List<Float> widths = this.getWidths();
        if (!widths.isEmpty() && code >= firstChar && code <= lastChar) {
            if (code - firstChar >= widths.size()) {
                return 0.0f;
            }
            final Float w = widths.get(code - firstChar);
            return (w == null) ? 0.0f : w;
        }
        else {
            final PDFontDescriptor fd = this.getFontDescriptor();
            if (fd != null) {
                return fd.getMissingWidth();
            }
            return this.getWidthFromFont(code);
        }
    }
    
    @Override
    public float getWidthFromFont(final int code) throws IOException {
        final PDType3CharProc charProc = this.getCharProc(code);
        if (charProc == null || charProc.getContentStream() == null || charProc.getContentStream().getLength() == 0) {
            return 0.0f;
        }
        return charProc.getWidth();
    }
    
    @Override
    public boolean isEmbedded() {
        return true;
    }
    
    @Override
    public float getHeight(final int code) throws IOException {
        final PDFontDescriptor desc = this.getFontDescriptor();
        if (desc != null) {
            final PDRectangle bbox = desc.getFontBoundingBox();
            float retval = 0.0f;
            if (bbox != null) {
                retval = bbox.getHeight() / 2.0f;
            }
            if (retval == 0.0f) {
                retval = desc.getCapHeight();
            }
            if (retval == 0.0f) {
                retval = desc.getAscent();
            }
            if (retval == 0.0f) {
                retval = desc.getXHeight();
                if (retval > 0.0f) {
                    retval -= desc.getDescent();
                }
            }
            return retval;
        }
        return 0.0f;
    }
    
    @Override
    protected byte[] encode(final int unicode) throws IOException {
        throw new UnsupportedOperationException("Not implemented: Type3");
    }
    
    @Override
    public int readCode(final InputStream in) throws IOException {
        return in.read();
    }
    
    @Override
    public Matrix getFontMatrix() {
        if (this.fontMatrix == null) {
            final COSBase base = this.dict.getDictionaryObject(COSName.FONT_MATRIX);
            if (!(base instanceof COSArray)) {
                return super.getFontMatrix();
            }
            this.fontMatrix = new Matrix((COSArray)base);
        }
        return this.fontMatrix;
    }
    
    @Override
    public boolean isDamaged() {
        return false;
    }
    
    @Override
    public boolean isStandard14() {
        return false;
    }
    
    public PDResources getResources() {
        if (this.resources == null) {
            final COSBase base = this.dict.getDictionaryObject(COSName.RESOURCES);
            if (base instanceof COSDictionary) {
                this.resources = new PDResources((COSDictionary)base, this.resourceCache);
            }
        }
        return this.resources;
    }
    
    public PDRectangle getFontBBox() {
        final COSBase base = this.dict.getDictionaryObject(COSName.FONT_BBOX);
        PDRectangle retval = null;
        if (base instanceof COSArray) {
            retval = new PDRectangle((COSArray)base);
        }
        return retval;
    }
    
    @Override
    public BoundingBox getBoundingBox() {
        if (this.fontBBox == null) {
            this.fontBBox = this.generateBoundingBox();
        }
        return this.fontBBox;
    }
    
    private BoundingBox generateBoundingBox() {
        final PDRectangle rect = this.getFontBBox();
        if (rect.getLowerLeftX() == 0.0f && rect.getLowerLeftY() == 0.0f && rect.getUpperRightX() == 0.0f && rect.getUpperRightY() == 0.0f) {
            final COSDictionary cp = this.getCharProcs();
            for (final COSName name : cp.keySet()) {
                final COSBase base = cp.getDictionaryObject(name);
                if (base instanceof COSStream) {
                    final PDType3CharProc charProc = new PDType3CharProc(this, (COSStream)base);
                    try {
                        final PDRectangle glyphBBox = charProc.getGlyphBBox();
                        if (glyphBBox == null) {
                            continue;
                        }
                        rect.setLowerLeftX(Math.min(rect.getLowerLeftX(), glyphBBox.getLowerLeftX()));
                        rect.setLowerLeftY(Math.min(rect.getLowerLeftY(), glyphBBox.getLowerLeftY()));
                        rect.setUpperRightX(Math.max(rect.getUpperRightX(), glyphBBox.getUpperRightX()));
                        rect.setUpperRightY(Math.max(rect.getUpperRightY(), glyphBBox.getUpperRightY()));
                    }
                    catch (final IOException ex) {}
                }
            }
        }
        return new BoundingBox(rect.getLowerLeftX(), rect.getLowerLeftY(), rect.getUpperRightX(), rect.getUpperRightY());
    }
    
    public COSDictionary getCharProcs() {
        if (this.charProcs == null) {
            this.charProcs = this.dict.getCOSDictionary(COSName.CHAR_PROCS);
        }
        return this.charProcs;
    }
    
    public PDType3CharProc getCharProc(final int code) {
        final String name = this.getEncoding().getName(code);
        if (this.getCharProcs() == null) {
            return null;
        }
        final COSStream stream = this.getCharProcs().getCOSStream(COSName.getPDFName(name));
        if (stream != null) {
            return new PDType3CharProc(this, stream);
        }
        return null;
    }
    
    static {
        LOG = LogFactory.getLog(PDType3Font.class);
    }
}
