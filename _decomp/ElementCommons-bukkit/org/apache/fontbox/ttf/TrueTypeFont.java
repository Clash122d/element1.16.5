// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.util.Arrays;
import org.apache.fontbox.util.BoundingBox;
import java.awt.geom.GeneralPath;
import java.util.Collections;
import java.io.InputStream;
import java.util.Collection;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.io.Closeable;
import org.apache.fontbox.FontBoxFont;

public class TrueTypeFont implements FontBoxFont, Closeable
{
    private float version;
    private int numberOfGlyphs;
    private int unitsPerEm;
    protected Map<String, TTFTable> tables;
    private final TTFDataStream data;
    private Map<String, Integer> postScriptNames;
    private final List<String> enabledGsubFeatures;
    
    TrueTypeFont(final TTFDataStream fontData) {
        this.numberOfGlyphs = -1;
        this.unitsPerEm = -1;
        this.tables = new HashMap<String, TTFTable>();
        this.enabledGsubFeatures = new ArrayList<String>();
        this.data = fontData;
    }
    
    @Override
    public void close() throws IOException {
        this.data.close();
    }
    
    @Override
    protected void finalize() throws Throwable {
        super.finalize();
        this.close();
    }
    
    public float getVersion() {
        return this.version;
    }
    
    void setVersion(final float versionValue) {
        this.version = versionValue;
    }
    
    void addTable(final TTFTable table) {
        this.tables.put(table.getTag(), table);
    }
    
    public Collection<TTFTable> getTables() {
        return this.tables.values();
    }
    
    public Map<String, TTFTable> getTableMap() {
        return this.tables;
    }
    
    public synchronized byte[] getTableBytes(final TTFTable table) throws IOException {
        final long currentPosition = this.data.getCurrentPosition();
        this.data.seek(table.getOffset());
        final byte[] bytes = this.data.read((int)table.getLength());
        this.data.seek(currentPosition);
        return bytes;
    }
    
    protected synchronized TTFTable getTable(final String tag) throws IOException {
        final TTFTable ttfTable = this.tables.get(tag);
        if (ttfTable != null && !ttfTable.getInitialized()) {
            this.readTable(ttfTable);
        }
        return ttfTable;
    }
    
    public NamingTable getNaming() throws IOException {
        return (NamingTable)this.getTable("name");
    }
    
    public PostScriptTable getPostScript() throws IOException {
        return (PostScriptTable)this.getTable("post");
    }
    
    public OS2WindowsMetricsTable getOS2Windows() throws IOException {
        return (OS2WindowsMetricsTable)this.getTable("OS/2");
    }
    
    public MaximumProfileTable getMaximumProfile() throws IOException {
        return (MaximumProfileTable)this.getTable("maxp");
    }
    
    public HeaderTable getHeader() throws IOException {
        return (HeaderTable)this.getTable("head");
    }
    
    public HorizontalHeaderTable getHorizontalHeader() throws IOException {
        return (HorizontalHeaderTable)this.getTable("hhea");
    }
    
    public HorizontalMetricsTable getHorizontalMetrics() throws IOException {
        return (HorizontalMetricsTable)this.getTable("hmtx");
    }
    
    public IndexToLocationTable getIndexToLocation() throws IOException {
        return (IndexToLocationTable)this.getTable("loca");
    }
    
    public GlyphTable getGlyph() throws IOException {
        return (GlyphTable)this.getTable("glyf");
    }
    
    public CmapTable getCmap() throws IOException {
        return (CmapTable)this.getTable("cmap");
    }
    
    public VerticalHeaderTable getVerticalHeader() throws IOException {
        return (VerticalHeaderTable)this.getTable("vhea");
    }
    
    public VerticalMetricsTable getVerticalMetrics() throws IOException {
        return (VerticalMetricsTable)this.getTable("vmtx");
    }
    
    public VerticalOriginTable getVerticalOrigin() throws IOException {
        return (VerticalOriginTable)this.getTable("VORG");
    }
    
    public KerningTable getKerning() throws IOException {
        return (KerningTable)this.getTable("kern");
    }
    
    public GlyphSubstitutionTable getGsub() throws IOException {
        return (GlyphSubstitutionTable)this.getTable("GSUB");
    }
    
    public InputStream getOriginalData() throws IOException {
        return this.data.getOriginalData();
    }
    
    public long getOriginalDataSize() {
        return this.data.getOriginalDataSize();
    }
    
    void readTable(final TTFTable table) throws IOException {
        synchronized (this.data) {
            final long currentPosition = this.data.getCurrentPosition();
            this.data.seek(table.getOffset());
            table.read(this, this.data);
            this.data.seek(currentPosition);
        }
    }
    
    public int getNumberOfGlyphs() throws IOException {
        if (this.numberOfGlyphs == -1) {
            final MaximumProfileTable maximumProfile = this.getMaximumProfile();
            if (maximumProfile != null) {
                this.numberOfGlyphs = maximumProfile.getNumGlyphs();
            }
            else {
                this.numberOfGlyphs = 0;
            }
        }
        return this.numberOfGlyphs;
    }
    
    public int getUnitsPerEm() throws IOException {
        if (this.unitsPerEm == -1) {
            final HeaderTable header = this.getHeader();
            if (header != null) {
                this.unitsPerEm = header.getUnitsPerEm();
            }
            else {
                this.unitsPerEm = 0;
            }
        }
        return this.unitsPerEm;
    }
    
    public int getAdvanceWidth(final int gid) throws IOException {
        final HorizontalMetricsTable hmtx = this.getHorizontalMetrics();
        if (hmtx != null) {
            return hmtx.getAdvanceWidth(gid);
        }
        return 250;
    }
    
    public int getAdvanceHeight(final int gid) throws IOException {
        final VerticalMetricsTable vmtx = this.getVerticalMetrics();
        if (vmtx != null) {
            return vmtx.getAdvanceHeight(gid);
        }
        return 250;
    }
    
    @Override
    public String getName() throws IOException {
        if (this.getNaming() != null) {
            return this.getNaming().getPostScriptName();
        }
        return null;
    }
    
    private synchronized void readPostScriptNames() throws IOException {
        if (this.postScriptNames == null && this.getPostScript() != null) {
            final String[] names = this.getPostScript().getGlyphNames();
            if (names != null) {
                this.postScriptNames = new HashMap<String, Integer>(names.length);
                for (int i = 0; i < names.length; ++i) {
                    this.postScriptNames.put(names[i], i);
                }
            }
            else {
                this.postScriptNames = new HashMap<String, Integer>();
            }
        }
    }
    
    @Deprecated
    public CmapSubtable getUnicodeCmap() throws IOException {
        return this.getUnicodeCmap(true);
    }
    
    @Deprecated
    public CmapSubtable getUnicodeCmap(final boolean isStrict) throws IOException {
        return this.getUnicodeCmapImpl(isStrict);
    }
    
    public CmapLookup getUnicodeCmapLookup() throws IOException {
        return this.getUnicodeCmapLookup(true);
    }
    
    public CmapLookup getUnicodeCmapLookup(final boolean isStrict) throws IOException {
        final CmapSubtable cmap = this.getUnicodeCmapImpl(isStrict);
        if (!this.enabledGsubFeatures.isEmpty()) {
            final GlyphSubstitutionTable table = this.getGsub();
            if (table != null) {
                return new SubstitutingCmapLookup(cmap, table, Collections.unmodifiableList((List<? extends String>)this.enabledGsubFeatures));
            }
        }
        return cmap;
    }
    
    private CmapSubtable getUnicodeCmapImpl(final boolean isStrict) throws IOException {
        final CmapTable cmapTable = this.getCmap();
        if (cmapTable != null) {
            CmapSubtable cmap = cmapTable.getSubtable(0, 4);
            if (cmap == null) {
                cmap = cmapTable.getSubtable(3, 10);
            }
            if (cmap == null) {
                cmap = cmapTable.getSubtable(0, 3);
            }
            if (cmap == null) {
                cmap = cmapTable.getSubtable(3, 1);
            }
            if (cmap == null) {
                cmap = cmapTable.getSubtable(3, 0);
            }
            if (cmap == null) {
                if (isStrict) {
                    throw new IOException("The TrueType font does not contain a Unicode cmap");
                }
                if (cmapTable.getCmaps().length > 0) {
                    cmap = cmapTable.getCmaps()[0];
                }
            }
            return cmap;
        }
        if (isStrict) {
            throw new IOException("The TrueType font " + this.getName() + " does not contain a 'cmap' table");
        }
        return null;
    }
    
    public int nameToGID(final String name) throws IOException {
        this.readPostScriptNames();
        if (this.postScriptNames != null) {
            final Integer gid = this.postScriptNames.get(name);
            if (gid != null && gid > 0 && gid < this.getMaximumProfile().getNumGlyphs()) {
                return gid;
            }
        }
        final int uni = this.parseUniName(name);
        if (uni > -1) {
            final CmapLookup cmap = this.getUnicodeCmapLookup(false);
            return cmap.getGlyphId(uni);
        }
        return 0;
    }
    
    private int parseUniName(final String name) {
        if (name.startsWith("uni") && name.length() == 7) {
            final int nameLength = name.length();
            final StringBuilder uniStr = new StringBuilder();
            try {
                for (int chPos = 3; chPos + 4 <= nameLength; chPos += 4) {
                    final int codePoint = Integer.parseInt(name.substring(chPos, chPos + 4), 16);
                    if (codePoint <= 55295 || codePoint >= 57344) {
                        uniStr.append((char)codePoint);
                    }
                }
                final String unicode = uniStr.toString();
                if (unicode.length() == 0) {
                    return -1;
                }
                return unicode.codePointAt(0);
            }
            catch (final NumberFormatException e) {
                return -1;
            }
        }
        return -1;
    }
    
    @Override
    public GeneralPath getPath(final String name) throws IOException {
        final int gid = this.nameToGID(name);
        final GlyphData glyph = this.getGlyph().getGlyph(gid);
        if (glyph == null) {
            return new GeneralPath();
        }
        return glyph.getPath();
    }
    
    @Override
    public float getWidth(final String name) throws IOException {
        final Integer gid = this.nameToGID(name);
        return (float)this.getAdvanceWidth(gid);
    }
    
    @Override
    public boolean hasGlyph(final String name) throws IOException {
        return this.nameToGID(name) != 0;
    }
    
    @Override
    public BoundingBox getFontBBox() throws IOException {
        final short xMin = this.getHeader().getXMin();
        final short xMax = this.getHeader().getXMax();
        final short yMin = this.getHeader().getYMin();
        final short yMax = this.getHeader().getYMax();
        final float scale = 1000.0f / this.getUnitsPerEm();
        return new BoundingBox(xMin * scale, yMin * scale, xMax * scale, yMax * scale);
    }
    
    @Override
    public List<Number> getFontMatrix() throws IOException {
        final float scale = 1000.0f / this.getUnitsPerEm();
        return Arrays.asList(0.001f * scale, 0, 0, 0.001f * scale, 0, 0);
    }
    
    public void enableGsubFeature(final String featureTag) {
        this.enabledGsubFeatures.add(featureTag);
    }
    
    public void disableGsubFeature(final String featureTag) {
        this.enabledGsubFeatures.remove(featureTag);
    }
    
    public void enableVerticalSubstitutions() {
        this.enableGsubFeature("vrt2");
        this.enableGsubFeature("vert");
    }
    
    @Override
    public String toString() {
        try {
            if (this.getNaming() != null) {
                return this.getNaming().getPostScriptName();
            }
            return "(null)";
        }
        catch (final IOException e) {
            return "(null - " + e.getMessage() + ")";
        }
    }
}
