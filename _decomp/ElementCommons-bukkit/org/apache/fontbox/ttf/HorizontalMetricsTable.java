// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.io.IOException;

public class HorizontalMetricsTable extends TTFTable
{
    public static final String TAG = "hmtx";
    private int[] advanceWidth;
    private short[] leftSideBearing;
    private short[] nonHorizontalLeftSideBearing;
    private int numHMetrics;
    
    HorizontalMetricsTable(final TrueTypeFont font) {
        super(font);
    }
    
    @Override
    void read(final TrueTypeFont ttf, final TTFDataStream data) throws IOException {
        final HorizontalHeaderTable hHeader = ttf.getHorizontalHeader();
        if (hHeader == null) {
            throw new IOException("Could not get hhea table");
        }
        this.numHMetrics = hHeader.getNumberOfHMetrics();
        final int numGlyphs = ttf.getNumberOfGlyphs();
        int bytesRead = 0;
        this.advanceWidth = new int[this.numHMetrics];
        this.leftSideBearing = new short[this.numHMetrics];
        for (int i = 0; i < this.numHMetrics; ++i) {
            this.advanceWidth[i] = data.readUnsignedShort();
            this.leftSideBearing[i] = data.readSignedShort();
            bytesRead += 4;
        }
        int numberNonHorizontal = numGlyphs - this.numHMetrics;
        if (numberNonHorizontal < 0) {
            numberNonHorizontal = numGlyphs;
        }
        this.nonHorizontalLeftSideBearing = new short[numberNonHorizontal];
        if (bytesRead < this.getLength()) {
            for (int j = 0; j < numberNonHorizontal; ++j) {
                if (bytesRead < this.getLength()) {
                    this.nonHorizontalLeftSideBearing[j] = data.readSignedShort();
                    bytesRead += 2;
                }
            }
        }
        this.initialized = true;
    }
    
    public int getAdvanceWidth(final int gid) {
        if (gid < this.numHMetrics) {
            return this.advanceWidth[gid];
        }
        return this.advanceWidth[this.advanceWidth.length - 1];
    }
    
    public int getLeftSideBearing(final int gid) {
        if (gid < this.numHMetrics) {
            return this.leftSideBearing[gid];
        }
        return this.nonHorizontalLeftSideBearing[gid - this.numHMetrics];
    }
}
