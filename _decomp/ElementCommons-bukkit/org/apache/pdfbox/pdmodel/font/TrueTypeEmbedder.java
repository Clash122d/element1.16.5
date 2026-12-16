// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import java.util.Map;
import java.util.List;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import org.apache.fontbox.ttf.TTFSubsetter;
import java.util.ArrayList;
import java.awt.geom.GeneralPath;
import org.apache.fontbox.ttf.HorizontalHeaderTable;
import org.apache.fontbox.ttf.HeaderTable;
import org.apache.fontbox.ttf.PostScriptTable;
import org.apache.fontbox.ttf.OS2WindowsMetricsTable;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import org.apache.fontbox.ttf.TTFParser;
import java.io.InputStream;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import java.util.HashSet;
import org.apache.pdfbox.cos.COSDictionary;
import java.util.Set;
import org.apache.fontbox.ttf.CmapLookup;
import org.apache.fontbox.ttf.CmapSubtable;
import org.apache.fontbox.ttf.TrueTypeFont;
import org.apache.pdfbox.pdmodel.PDDocument;

abstract class TrueTypeEmbedder implements Subsetter
{
    private static final int ITALIC = 1;
    private static final int OBLIQUE = 512;
    private static final String BASE25 = "BCDEFGHIJKLMNOPQRSTUVWXYZ";
    private final PDDocument document;
    protected TrueTypeFont ttf;
    protected PDFontDescriptor fontDescriptor;
    @Deprecated
    protected final CmapSubtable cmap;
    protected final CmapLookup cmapLookup;
    private final Set<Integer> subsetCodePoints;
    private final boolean embedSubset;
    
    TrueTypeEmbedder(final PDDocument document, final COSDictionary dict, final TrueTypeFont ttf, final boolean embedSubset) throws IOException {
        this.subsetCodePoints = new HashSet<Integer>();
        this.document = document;
        this.embedSubset = embedSubset;
        this.ttf = ttf;
        this.fontDescriptor = this.createFontDescriptor(ttf);
        if (!this.isEmbeddingPermitted(ttf)) {
            throw new IOException("This font does not permit embedding");
        }
        if (!embedSubset) {
            InputStream is = ttf.getOriginalData();
            final byte[] b = new byte[4];
            is.mark(b.length);
            if (is.read(b) == b.length && new String(b).equals("ttcf")) {
                is.close();
                throw new IOException("Full embedding of TrueType font collections not supported");
            }
            if (is.markSupported()) {
                is.reset();
            }
            else {
                is.close();
                is = ttf.getOriginalData();
            }
            final PDStream stream = new PDStream(document, is, COSName.FLATE_DECODE);
            stream.getCOSObject().setLong(COSName.LENGTH1, ttf.getOriginalDataSize());
            this.fontDescriptor.setFontFile2(stream);
        }
        dict.setName(COSName.BASE_FONT, ttf.getName());
        this.cmap = ttf.getUnicodeCmap();
        this.cmapLookup = ttf.getUnicodeCmapLookup();
    }
    
    public void buildFontFile2(final InputStream ttfStream) throws IOException {
        final PDStream stream = new PDStream(this.document, ttfStream, COSName.FLATE_DECODE);
        InputStream input = null;
        try {
            input = stream.createInputStream();
            this.ttf = new TTFParser().parseEmbedded(input);
            if (!this.isEmbeddingPermitted(this.ttf)) {
                throw new IOException("This font does not permit embedding");
            }
            if (this.fontDescriptor == null) {
                this.fontDescriptor = this.createFontDescriptor(this.ttf);
            }
        }
        finally {
            IOUtils.closeQuietly(input);
        }
        stream.getCOSObject().setLong(COSName.LENGTH1, this.ttf.getOriginalDataSize());
        this.fontDescriptor.setFontFile2(stream);
    }
    
    private boolean isEmbeddingPermitted(final TrueTypeFont ttf) throws IOException {
        if (ttf.getOS2Windows() != null) {
            final int fsType = ttf.getOS2Windows().getFsType();
            if ((fsType & 0x2) == 0x2) {
                return false;
            }
            if ((fsType & 0x200) == 0x200) {
                return false;
            }
        }
        return true;
    }
    
    private boolean isSubsettingPermitted(final TrueTypeFont ttf) throws IOException {
        if (ttf.getOS2Windows() != null) {
            final int fsType = ttf.getOS2Windows().getFsType();
            if ((fsType & 0x100) == 0x100) {
                return false;
            }
        }
        return true;
    }
    
    private PDFontDescriptor createFontDescriptor(final TrueTypeFont ttf) throws IOException {
        final PDFontDescriptor fd = new PDFontDescriptor();
        fd.setFontName(ttf.getName());
        final OS2WindowsMetricsTable os2 = ttf.getOS2Windows();
        if (os2 == null) {
            throw new IOException("os2 table is missing in font " + ttf.getName());
        }
        final PostScriptTable post = ttf.getPostScript();
        if (post == null) {
            throw new IOException("post table is missing in font " + ttf.getName());
        }
        fd.setFixedPitch(post.getIsFixedPitch() > 0L || ttf.getHorizontalHeader().getNumberOfHMetrics() == 1);
        final int fsSelection = os2.getFsSelection();
        fd.setItalic((fsSelection & 0x201) != 0x0);
        switch (os2.getFamilyClass()) {
            case 1:
            case 3:
            case 4:
            case 5:
            case 7: {
                fd.setSerif(true);
                break;
            }
            case 10: {
                fd.setScript(true);
                break;
            }
        }
        fd.setFontWeight((float)os2.getWeightClass());
        fd.setSymbolic(true);
        fd.setNonSymbolic(false);
        fd.setItalicAngle(post.getItalicAngle());
        final HeaderTable header = ttf.getHeader();
        final PDRectangle rect = new PDRectangle();
        final float scaling = 1000.0f / header.getUnitsPerEm();
        rect.setLowerLeftX(header.getXMin() * scaling);
        rect.setLowerLeftY(header.getYMin() * scaling);
        rect.setUpperRightX(header.getXMax() * scaling);
        rect.setUpperRightY(header.getYMax() * scaling);
        fd.setFontBoundingBox(rect);
        final HorizontalHeaderTable hHeader = ttf.getHorizontalHeader();
        fd.setAscent(hHeader.getAscender() * scaling);
        fd.setDescent(hHeader.getDescender() * scaling);
        if (os2.getVersion() >= 1.2) {
            fd.setCapHeight(os2.getCapHeight() * scaling);
            fd.setXHeight(os2.getHeight() * scaling);
        }
        else {
            final GeneralPath capHPath = ttf.getPath("H");
            if (capHPath != null) {
                fd.setCapHeight(Math.round(capHPath.getBounds2D().getMaxY()) * scaling);
            }
            else {
                fd.setCapHeight((os2.getTypoAscender() + os2.getTypoDescender()) * scaling);
            }
            final GeneralPath xPath = ttf.getPath("x");
            if (xPath != null) {
                fd.setXHeight(Math.round(xPath.getBounds2D().getMaxY()) * scaling);
            }
            else {
                fd.setXHeight(os2.getTypoAscender() / 2.0f * scaling);
            }
        }
        fd.setStemV(fd.getFontBoundingBox().getWidth() * 0.13f);
        return fd;
    }
    
    @Deprecated
    public TrueTypeFont getTrueTypeFont() {
        return this.ttf;
    }
    
    public PDFontDescriptor getFontDescriptor() {
        return this.fontDescriptor;
    }
    
    @Override
    public void addToSubset(final int codePoint) {
        this.subsetCodePoints.add(codePoint);
    }
    
    @Override
    public void subset() throws IOException {
        if (!this.isSubsettingPermitted(this.ttf)) {
            throw new IOException("This font does not permit subsetting");
        }
        if (!this.embedSubset) {
            throw new IllegalStateException("Subsetting is disabled");
        }
        final List<String> tables = new ArrayList<String>();
        tables.add("head");
        tables.add("hhea");
        tables.add("loca");
        tables.add("maxp");
        tables.add("cvt ");
        tables.add("prep");
        tables.add("glyf");
        tables.add("hmtx");
        tables.add("fpgm");
        tables.add("gasp");
        final TTFSubsetter subsetter = new TTFSubsetter(this.ttf, tables);
        subsetter.addAll(this.subsetCodePoints);
        final Map<Integer, Integer> gidToCid = subsetter.getGIDMap();
        final String tag = this.getTag(gidToCid);
        subsetter.setPrefix(tag);
        final ByteArrayOutputStream out = new ByteArrayOutputStream();
        subsetter.writeToStream(out);
        this.buildSubset(new ByteArrayInputStream(out.toByteArray()), tag, gidToCid);
        this.ttf.close();
    }
    
    public boolean needsSubset() {
        return this.embedSubset;
    }
    
    protected abstract void buildSubset(final InputStream p0, final String p1, final Map<Integer, Integer> p2) throws IOException;
    
    public String getTag(final Map<Integer, Integer> gidToCid) {
        long num = gidToCid.hashCode();
        final StringBuilder sb = new StringBuilder();
        do {
            final long div = num / 25L;
            final int mod = (int)(num % 25L);
            sb.append("BCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(mod));
            num = div;
        } while (num != 0L && sb.length() < 6);
        while (sb.length() < 6) {
            sb.insert(0, 'A');
        }
        sb.append('+');
        return sb.toString();
    }
}
