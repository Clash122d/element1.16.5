// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.util.Iterator;
import java.io.InputStream;
import java.io.IOException;
import java.io.File;

public class TTFParser
{
    private boolean isEmbedded;
    private boolean parseOnDemandOnly;
    
    public TTFParser() {
        this(false);
    }
    
    public TTFParser(final boolean isEmbedded) {
        this(isEmbedded, false);
    }
    
    public TTFParser(final boolean isEmbedded, final boolean parseOnDemand) {
        this.isEmbedded = false;
        this.parseOnDemandOnly = false;
        this.isEmbedded = isEmbedded;
        this.parseOnDemandOnly = parseOnDemand;
    }
    
    public TrueTypeFont parse(final String ttfFile) throws IOException {
        return this.parse(new File(ttfFile));
    }
    
    public TrueTypeFont parse(final File ttfFile) throws IOException {
        final RAFDataStream raf = new RAFDataStream(ttfFile, "r");
        try {
            return this.parse(raf);
        }
        catch (final IOException ex) {
            raf.close();
            throw ex;
        }
    }
    
    public TrueTypeFont parse(final InputStream inputStream) throws IOException {
        return this.parse(new MemoryTTFDataStream(inputStream));
    }
    
    public TrueTypeFont parseEmbedded(final InputStream inputStream) throws IOException {
        this.isEmbedded = true;
        return this.parse(new MemoryTTFDataStream(inputStream));
    }
    
    TrueTypeFont parse(final TTFDataStream raf) throws IOException {
        final TrueTypeFont font = this.newFont(raf);
        font.setVersion(raf.read32Fixed());
        final int numberOfTables = raf.readUnsignedShort();
        final int searchRange = raf.readUnsignedShort();
        final int entrySelector = raf.readUnsignedShort();
        final int rangeShift = raf.readUnsignedShort();
        for (int i = 0; i < numberOfTables; ++i) {
            final TTFTable table = this.readTableDirectory(font, raf);
            if (table != null) {
                font.addTable(table);
            }
        }
        if (!this.parseOnDemandOnly) {
            this.parseTables(font);
        }
        return font;
    }
    
    TrueTypeFont newFont(final TTFDataStream raf) {
        return new TrueTypeFont(raf);
    }
    
    private void parseTables(final TrueTypeFont font) throws IOException {
        for (final TTFTable table : font.getTables()) {
            if (!table.getInitialized()) {
                font.readTable(table);
            }
        }
        final boolean isPostScript = this.allowCFF() && font.tables.containsKey("CFF ");
        final HeaderTable head = font.getHeader();
        if (head == null) {
            throw new IOException("head is mandatory");
        }
        final HorizontalHeaderTable hh = font.getHorizontalHeader();
        if (hh == null) {
            throw new IOException("hhead is mandatory");
        }
        final MaximumProfileTable maxp = font.getMaximumProfile();
        if (maxp == null) {
            throw new IOException("maxp is mandatory");
        }
        final PostScriptTable post = font.getPostScript();
        if (post == null && !this.isEmbedded) {
            throw new IOException("post is mandatory");
        }
        if (!isPostScript) {
            final IndexToLocationTable loc = font.getIndexToLocation();
            if (loc == null) {
                throw new IOException("loca is mandatory");
            }
            if (font.getGlyph() == null) {
                throw new IOException("glyf is mandatory");
            }
        }
        if (font.getNaming() == null && !this.isEmbedded) {
            throw new IOException("name is mandatory");
        }
        if (font.getHorizontalMetrics() == null) {
            throw new IOException("hmtx is mandatory");
        }
        if (!this.isEmbedded && font.getCmap() == null) {
            throw new IOException("cmap is mandatory");
        }
    }
    
    protected boolean allowCFF() {
        return false;
    }
    
    private TTFTable readTableDirectory(final TrueTypeFont font, final TTFDataStream raf) throws IOException {
        final String tag = raf.readString(4);
        TTFTable table;
        if (tag.equals("cmap")) {
            table = new CmapTable(font);
        }
        else if (tag.equals("glyf")) {
            table = new GlyphTable(font);
        }
        else if (tag.equals("head")) {
            table = new HeaderTable(font);
        }
        else if (tag.equals("hhea")) {
            table = new HorizontalHeaderTable(font);
        }
        else if (tag.equals("hmtx")) {
            table = new HorizontalMetricsTable(font);
        }
        else if (tag.equals("loca")) {
            table = new IndexToLocationTable(font);
        }
        else if (tag.equals("maxp")) {
            table = new MaximumProfileTable(font);
        }
        else if (tag.equals("name")) {
            table = new NamingTable(font);
        }
        else if (tag.equals("OS/2")) {
            table = new OS2WindowsMetricsTable(font);
        }
        else if (tag.equals("post")) {
            table = new PostScriptTable(font);
        }
        else if (tag.equals("DSIG")) {
            table = new DigitalSignatureTable(font);
        }
        else if (tag.equals("kern")) {
            table = new KerningTable(font);
        }
        else if (tag.equals("vhea")) {
            table = new VerticalHeaderTable(font);
        }
        else if (tag.equals("vmtx")) {
            table = new VerticalMetricsTable(font);
        }
        else if (tag.equals("VORG")) {
            table = new VerticalOriginTable(font);
        }
        else if (tag.equals("GSUB")) {
            table = new GlyphSubstitutionTable(font);
        }
        else {
            table = this.readTable(font, tag);
        }
        table.setTag(tag);
        table.setCheckSum(raf.readUnsignedInt());
        table.setOffset(raf.readUnsignedInt());
        table.setLength(raf.readUnsignedInt());
        if (table.getLength() == 0L && !tag.equals("glyf")) {
            return null;
        }
        return table;
    }
    
    protected TTFTable readTable(final TrueTypeFont font, final String tag) {
        return new TTFTable(font);
    }
}
