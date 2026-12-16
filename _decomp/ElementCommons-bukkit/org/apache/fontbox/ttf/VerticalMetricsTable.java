// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.io.IOException;

public class VerticalMetricsTable extends TTFTable
{
    public static final String TAG = "vmtx";
    private int[] advanceHeight;
    private short[] topSideBearing;
    private short[] additionalTopSideBearing;
    private int numVMetrics;
    
    VerticalMetricsTable(final TrueTypeFont font) {
        super(font);
    }
    
    @Override
    void read(final TrueTypeFont ttf, final TTFDataStream data) throws IOException {
        final VerticalHeaderTable vHeader = ttf.getVerticalHeader();
        if (vHeader == null) {
            throw new IOException("Could not get vhea table");
        }
        this.numVMetrics = vHeader.getNumberOfVMetrics();
        final int numGlyphs = ttf.getNumberOfGlyphs();
        int bytesRead = 0;
        this.advanceHeight = new int[this.numVMetrics];
        this.topSideBearing = new short[this.numVMetrics];
        for (int i = 0; i < this.numVMetrics; ++i) {
            this.advanceHeight[i] = data.readUnsignedShort();
            this.topSideBearing[i] = data.readSignedShort();
            bytesRead += 4;
        }
        if (bytesRead < this.getLength()) {
            int numberNonVertical = numGlyphs - this.numVMetrics;
            if (numberNonVertical < 0) {
                numberNonVertical = numGlyphs;
            }
            this.additionalTopSideBearing = new short[numberNonVertical];
            for (int j = 0; j < numberNonVertical; ++j) {
                if (bytesRead < this.getLength()) {
                    this.additionalTopSideBearing[j] = data.readSignedShort();
                    bytesRead += 2;
                }
            }
        }
        this.initialized = true;
    }
    
    public int getTopSideBearing(final int gid) {
        if (gid < this.numVMetrics) {
            return this.topSideBearing[gid];
        }
        return this.additionalTopSideBearing[gid - this.numVMetrics];
    }
    
    public int getAdvanceHeight(final int gid) {
        if (gid < this.numVMetrics) {
            return this.advanceHeight[gid];
        }
        return this.advanceHeight[this.advanceHeight.length - 1];
    }
}
