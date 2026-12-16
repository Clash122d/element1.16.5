// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class KerningTable extends TTFTable
{
    private static final Log LOG;
    public static final String TAG = "kern";
    private KerningSubtable[] subtables;
    
    KerningTable(final TrueTypeFont font) {
        super(font);
    }
    
    @Override
    void read(final TrueTypeFont ttf, final TTFDataStream data) throws IOException {
        int version = data.readUnsignedShort();
        if (version != 0) {
            version = (version << 16 | data.readUnsignedShort());
        }
        int numSubtables = 0;
        if (version == 0) {
            numSubtables = data.readUnsignedShort();
        }
        else if (version == 1) {
            numSubtables = (int)data.readUnsignedInt();
        }
        else {
            KerningTable.LOG.debug("Skipped kerning table due to an unsupported kerning table version: " + version);
        }
        if (numSubtables > 0) {
            this.subtables = new KerningSubtable[numSubtables];
            for (int i = 0; i < numSubtables; ++i) {
                final KerningSubtable subtable = new KerningSubtable();
                subtable.read(data, version);
                this.subtables[i] = subtable;
            }
        }
        this.initialized = true;
    }
    
    public KerningSubtable getHorizontalKerningSubtable() {
        return this.getHorizontalKerningSubtable(false);
    }
    
    public KerningSubtable getHorizontalKerningSubtable(final boolean cross) {
        if (this.subtables != null) {
            for (final KerningSubtable s : this.subtables) {
                if (s.isHorizontalKerning(cross)) {
                    return s;
                }
            }
        }
        return null;
    }
    
    static {
        LOG = LogFactory.getLog(KerningTable.class);
    }
}
