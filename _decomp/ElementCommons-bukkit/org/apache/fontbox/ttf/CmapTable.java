// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.io.IOException;

public class CmapTable extends TTFTable
{
    public static final String TAG = "cmap";
    public static final int PLATFORM_UNICODE = 0;
    public static final int PLATFORM_MACINTOSH = 1;
    public static final int PLATFORM_WINDOWS = 3;
    public static final int ENCODING_MAC_ROMAN = 0;
    public static final int ENCODING_WIN_SYMBOL = 0;
    public static final int ENCODING_WIN_UNICODE_BMP = 1;
    public static final int ENCODING_WIN_SHIFT_JIS = 2;
    public static final int ENCODING_WIN_BIG5 = 3;
    public static final int ENCODING_WIN_PRC = 4;
    public static final int ENCODING_WIN_WANSUNG = 5;
    public static final int ENCODING_WIN_JOHAB = 6;
    public static final int ENCODING_WIN_UNICODE_FULL = 10;
    public static final int ENCODING_UNICODE_1_0 = 0;
    public static final int ENCODING_UNICODE_1_1 = 1;
    public static final int ENCODING_UNICODE_2_0_BMP = 3;
    public static final int ENCODING_UNICODE_2_0_FULL = 4;
    private CmapSubtable[] cmaps;
    
    CmapTable(final TrueTypeFont font) {
        super(font);
    }
    
    @Override
    void read(final TrueTypeFont ttf, final TTFDataStream data) throws IOException {
        final int version = data.readUnsignedShort();
        final int numberOfTables = data.readUnsignedShort();
        this.cmaps = new CmapSubtable[numberOfTables];
        for (int i = 0; i < numberOfTables; ++i) {
            final CmapSubtable cmap = new CmapSubtable();
            cmap.initData(data);
            this.cmaps[i] = cmap;
        }
        for (int i = 0; i < numberOfTables; ++i) {
            this.cmaps[i].initSubtable(this, ttf.getNumberOfGlyphs(), data);
        }
        this.initialized = true;
    }
    
    public CmapSubtable[] getCmaps() {
        return this.cmaps;
    }
    
    public void setCmaps(final CmapSubtable[] cmapsValue) {
        this.cmaps = cmapsValue;
    }
    
    public CmapSubtable getSubtable(final int platformId, final int platformEncodingId) {
        for (final CmapSubtable cmap : this.cmaps) {
            if (cmap.getPlatformId() == platformId && cmap.getPlatformEncodingId() == platformEncodingId) {
                return cmap;
            }
        }
        return null;
    }
}
