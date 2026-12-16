// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class VerticalOriginTable extends TTFTable
{
    public static final String TAG = "VORG";
    private float version;
    private int defaultVertOriginY;
    private Map<Integer, Integer> origins;
    
    VerticalOriginTable(final TrueTypeFont font) {
        super(font);
    }
    
    @Override
    void read(final TrueTypeFont ttf, final TTFDataStream data) throws IOException {
        this.version = data.read32Fixed();
        this.defaultVertOriginY = data.readSignedShort();
        final int numVertOriginYMetrics = data.readUnsignedShort();
        this.origins = new ConcurrentHashMap<Integer, Integer>(numVertOriginYMetrics);
        for (int i = 0; i < numVertOriginYMetrics; ++i) {
            final int g = data.readUnsignedShort();
            final int y = data.readSignedShort();
            this.origins.put(g, y);
        }
        this.initialized = true;
    }
    
    public float getVersion() {
        return this.version;
    }
    
    public int getOriginY(final int gid) {
        if (this.origins.containsKey(gid)) {
            return this.origins.get(gid);
        }
        return this.defaultVertOriginY;
    }
}
