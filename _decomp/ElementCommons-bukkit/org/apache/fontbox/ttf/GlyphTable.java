// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.io.IOException;

public class GlyphTable extends TTFTable
{
    public static final String TAG = "glyf";
    private GlyphData[] glyphs;
    private TTFDataStream data;
    private IndexToLocationTable loca;
    private int numGlyphs;
    private int cached;
    private static final int MAX_CACHE_SIZE = 5000;
    private static final int MAX_CACHED_GLYPHS = 100;
    
    GlyphTable(final TrueTypeFont font) {
        super(font);
        this.cached = 0;
    }
    
    @Override
    void read(final TrueTypeFont ttf, final TTFDataStream data) throws IOException {
        this.loca = ttf.getIndexToLocation();
        this.numGlyphs = ttf.getNumberOfGlyphs();
        if (this.numGlyphs < 5000) {
            this.glyphs = new GlyphData[this.numGlyphs];
        }
        this.data = data;
        this.initialized = true;
    }
    
    public GlyphData[] getGlyphs() throws IOException {
        synchronized (this.data) {
            final long[] offsets = this.loca.getOffsets();
            final long endOfGlyphs = offsets[this.numGlyphs];
            final long offset = this.getOffset();
            if (this.glyphs == null) {
                this.glyphs = new GlyphData[this.numGlyphs];
            }
            for (int gid = 0; gid < this.numGlyphs && (endOfGlyphs == 0L || endOfGlyphs != offsets[gid]); ++gid) {
                if (offsets[gid + 1] > offsets[gid]) {
                    if (this.glyphs[gid] == null) {
                        this.data.seek(offset + offsets[gid]);
                        if (this.glyphs[gid] == null) {
                            ++this.cached;
                        }
                        this.glyphs[gid] = this.getGlyphData(gid);
                    }
                }
            }
            this.initialized = true;
            return this.glyphs;
        }
    }
    
    public void setGlyphs(final GlyphData[] glyphsValue) {
        this.glyphs = glyphsValue;
    }
    
    public GlyphData getGlyph(final int gid) throws IOException {
        if (gid < 0 || gid >= this.numGlyphs) {
            return null;
        }
        if (this.glyphs != null && this.glyphs[gid] != null) {
            return this.glyphs[gid];
        }
        synchronized (this.data) {
            final long[] offsets = this.loca.getOffsets();
            if (offsets[gid] == offsets[gid + 1]) {
                return null;
            }
            final long currentPosition = this.data.getCurrentPosition();
            this.data.seek(this.getOffset() + offsets[gid]);
            final GlyphData glyph = this.getGlyphData(gid);
            this.data.seek(currentPosition);
            if (this.glyphs != null && this.glyphs[gid] == null && this.cached < 100) {
                this.glyphs[gid] = glyph;
                ++this.cached;
            }
            return glyph;
        }
    }
    
    private GlyphData getGlyphData(final int gid) throws IOException {
        final GlyphData glyph = new GlyphData();
        final HorizontalMetricsTable hmt = this.font.getHorizontalMetrics();
        final int leftSideBearing = (hmt == null) ? 0 : hmt.getLeftSideBearing(gid);
        glyph.initData(this, this.data, leftSideBearing);
        if (glyph.getDescription().isComposite()) {
            glyph.getDescription().resolve();
        }
        return glyph;
    }
}
