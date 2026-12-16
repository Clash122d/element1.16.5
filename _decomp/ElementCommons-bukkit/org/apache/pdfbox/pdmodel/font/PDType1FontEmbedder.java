// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.pdmodel.font.encoding.GlyphList;
import org.apache.fontbox.afm.FontMetrics;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.fontbox.encoding.BuiltInEncoding;
import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import java.util.ArrayList;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.font.encoding.Type1Encoding;
import org.apache.fontbox.pfb.PfbParser;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import java.io.InputStream;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.fontbox.type1.Type1Font;
import org.apache.pdfbox.pdmodel.font.encoding.Encoding;

class PDType1FontEmbedder
{
    private final Encoding fontEncoding;
    private final Type1Font type1;
    
    PDType1FontEmbedder(final PDDocument doc, final COSDictionary dict, final InputStream pfbStream, final Encoding encoding) throws IOException {
        dict.setItem(COSName.SUBTYPE, COSName.TYPE1);
        final byte[] pfbBytes = IOUtils.toByteArray(pfbStream);
        final PfbParser pfbParser = new PfbParser(pfbBytes);
        this.type1 = Type1Font.createWithPFB(pfbBytes);
        if (encoding == null) {
            this.fontEncoding = Type1Encoding.fromFontBox(this.type1.getEncoding());
        }
        else {
            this.fontEncoding = encoding;
        }
        final PDFontDescriptor fd = buildFontDescriptor(this.type1);
        final PDStream fontStream = new PDStream(doc, pfbParser.getInputStream(), COSName.FLATE_DECODE);
        fontStream.getCOSObject().setInt("Length", pfbParser.size());
        for (int i = 0; i < pfbParser.getLengths().length; ++i) {
            fontStream.getCOSObject().setInt("Length" + (i + 1), pfbParser.getLengths()[i]);
        }
        fd.setFontFile(fontStream);
        dict.setItem(COSName.FONT_DESC, fd);
        dict.setName(COSName.BASE_FONT, this.type1.getName());
        final List<Integer> widths = new ArrayList<Integer>(256);
        for (int code = 0; code <= 255; ++code) {
            final String name = this.fontEncoding.getName(code);
            final int width = Math.round(this.type1.getWidth(name));
            widths.add(width);
        }
        dict.setInt(COSName.FIRST_CHAR, 0);
        dict.setInt(COSName.LAST_CHAR, 255);
        dict.setItem(COSName.WIDTHS, COSArrayList.converterToCOSArray(widths));
        dict.setItem(COSName.ENCODING, encoding);
    }
    
    static PDFontDescriptor buildFontDescriptor(final Type1Font type1) {
        final boolean isSymbolic = type1.getEncoding() instanceof BuiltInEncoding;
        final PDFontDescriptor fd = new PDFontDescriptor();
        fd.setFontName(type1.getName());
        fd.setFontFamily(type1.getFamilyName());
        fd.setNonSymbolic(!isSymbolic);
        fd.setSymbolic(isSymbolic);
        fd.setFontBoundingBox(new PDRectangle(type1.getFontBBox()));
        fd.setItalicAngle(type1.getItalicAngle());
        fd.setAscent(type1.getFontBBox().getUpperRightY());
        fd.setDescent(type1.getFontBBox().getLowerLeftY());
        fd.setCapHeight(type1.getBlueValues().get(2).floatValue());
        fd.setStemV(0.0f);
        return fd;
    }
    
    static PDFontDescriptor buildFontDescriptor(final FontMetrics metrics) {
        final boolean isSymbolic = metrics.getEncodingScheme().equals("FontSpecific");
        final PDFontDescriptor fd = new PDFontDescriptor();
        fd.setFontName(metrics.getFontName());
        fd.setFontFamily(metrics.getFamilyName());
        fd.setNonSymbolic(!isSymbolic);
        fd.setSymbolic(isSymbolic);
        fd.setFontBoundingBox(new PDRectangle(metrics.getFontBBox()));
        fd.setItalicAngle(metrics.getItalicAngle());
        fd.setAscent(metrics.getAscender());
        fd.setDescent(metrics.getDescender());
        fd.setCapHeight(metrics.getCapHeight());
        fd.setXHeight(metrics.getXHeight());
        fd.setAverageWidth(metrics.getAverageCharacterWidth());
        fd.setCharacterSet(metrics.getCharacterSet());
        fd.setStemV(0.0f);
        return fd;
    }
    
    public Encoding getFontEncoding() {
        return this.fontEncoding;
    }
    
    public GlyphList getGlyphList() {
        return GlyphList.getAdobeGlyphList();
    }
    
    public Type1Font getType1Font() {
        return this.type1;
    }
}
