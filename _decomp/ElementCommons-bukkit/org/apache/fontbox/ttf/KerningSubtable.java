// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.util.Arrays;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class KerningSubtable
{
    private static final Log LOG;
    private static final int COVERAGE_HORIZONTAL = 1;
    private static final int COVERAGE_MINIMUMS = 2;
    private static final int COVERAGE_CROSS_STREAM = 4;
    private static final int COVERAGE_FORMAT = 65280;
    private static final int COVERAGE_HORIZONTAL_SHIFT = 0;
    private static final int COVERAGE_MINIMUMS_SHIFT = 1;
    private static final int COVERAGE_CROSS_STREAM_SHIFT = 2;
    private static final int COVERAGE_FORMAT_SHIFT = 8;
    private boolean horizontal;
    private boolean minimums;
    private boolean crossStream;
    private PairData pairs;
    
    KerningSubtable() {
    }
    
    void read(final TTFDataStream data, final int version) throws IOException {
        if (version == 0) {
            this.readSubtable0(data);
        }
        else {
            if (version != 1) {
                throw new IllegalStateException();
            }
            this.readSubtable1(data);
        }
    }
    
    public boolean isHorizontalKerning() {
        return this.isHorizontalKerning(false);
    }
    
    public boolean isHorizontalKerning(final boolean cross) {
        if (!this.horizontal) {
            return false;
        }
        if (this.minimums) {
            return false;
        }
        if (cross) {
            return this.crossStream;
        }
        return !this.crossStream;
    }
    
    public int[] getKerning(final int[] glyphs) {
        int[] kerning = null;
        if (this.pairs != null) {
            final int ng = glyphs.length;
            kerning = new int[ng];
            for (int i = 0; i < ng; ++i) {
                final int l = glyphs[i];
                int r = -1;
                for (int k = i + 1; k < ng; ++k) {
                    final int g = glyphs[k];
                    if (g >= 0) {
                        r = g;
                        break;
                    }
                }
                kerning[i] = this.getKerning(l, r);
            }
        }
        else {
            KerningSubtable.LOG.warn("No kerning subtable data available due to an unsupported kerning subtable version");
        }
        return kerning;
    }
    
    public int getKerning(final int l, final int r) {
        if (this.pairs == null) {
            KerningSubtable.LOG.warn("No kerning subtable data available due to an unsupported kerning subtable version");
            return 0;
        }
        return this.pairs.getKerning(l, r);
    }
    
    private void readSubtable0(final TTFDataStream data) throws IOException {
        final int version = data.readUnsignedShort();
        if (version != 0) {
            KerningSubtable.LOG.info("Unsupported kerning sub-table version: " + version);
            return;
        }
        final int length = data.readUnsignedShort();
        if (length < 6) {
            throw new IOException("Kerning sub-table too short, got " + length + " bytes, expect 6 or more.");
        }
        final int coverage = data.readUnsignedShort();
        if (isBitsSet(coverage, 1, 0)) {
            this.horizontal = true;
        }
        if (isBitsSet(coverage, 2, 1)) {
            this.minimums = true;
        }
        if (isBitsSet(coverage, 4, 2)) {
            this.crossStream = true;
        }
        final int format = getBits(coverage, 65280, 8);
        if (format == 0) {
            this.readSubtable0Format0(data);
        }
        else if (format == 2) {
            this.readSubtable0Format2(data);
        }
        else {
            KerningSubtable.LOG.debug("Skipped kerning subtable due to an unsupported kerning subtable version: " + format);
        }
    }
    
    private void readSubtable0Format0(final TTFDataStream data) throws IOException {
        (this.pairs = new PairData0Format0()).read(data);
    }
    
    private void readSubtable0Format2(final TTFDataStream data) {
        KerningSubtable.LOG.info("Kerning subtable format 2 not yet supported.");
    }
    
    private void readSubtable1(final TTFDataStream data) {
        KerningSubtable.LOG.info("Kerning subtable format 1 not yet supported.");
    }
    
    private static boolean isBitsSet(final int bits, final int mask, final int shift) {
        return getBits(bits, mask, shift) != 0;
    }
    
    private static int getBits(final int bits, final int mask, final int shift) {
        return (bits & mask) >> shift;
    }
    
    static {
        LOG = LogFactory.getLog(KerningSubtable.class);
    }
    
    private static class PairData0Format0 implements Comparator<int[]>, PairData
    {
        private int searchRange;
        private int[][] pairs;
        
        @Override
        public void read(final TTFDataStream data) throws IOException {
            final int numPairs = data.readUnsignedShort();
            this.searchRange = data.readUnsignedShort() / 6;
            final int entrySelector = data.readUnsignedShort();
            final int rangeShift = data.readUnsignedShort();
            this.pairs = new int[numPairs][3];
            for (int i = 0; i < numPairs; ++i) {
                final int left = data.readUnsignedShort();
                final int right = data.readUnsignedShort();
                final int value = data.readSignedShort();
                this.pairs[i][0] = left;
                this.pairs[i][1] = right;
                this.pairs[i][2] = value;
            }
        }
        
        @Override
        public int getKerning(final int l, final int r) {
            final int[] key = { l, r, 0 };
            final int index = Arrays.binarySearch(this.pairs, key, this);
            if (index >= 0) {
                return this.pairs[index][2];
            }
            return 0;
        }
        
        @Override
        public int compare(final int[] p1, final int[] p2) {
            assert p1 != null;
            assert p1.length >= 2;
            assert p2 != null;
            assert p2.length >= 2;
            final int l1 = p1[0];
            final int l2 = p2[0];
            if (l1 < l2) {
                return -1;
            }
            if (l1 > l2) {
                return 1;
            }
            final int r1 = p1[1];
            final int r2 = p2[1];
            if (r1 < r2) {
                return -1;
            }
            if (r1 > r2) {
                return 1;
            }
            return 0;
        }
    }
    
    private interface PairData
    {
        void read(final TTFDataStream p0) throws IOException;
        
        int getKerning(final int p0, final int p1);
    }
}
