// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.awt.geom.GeneralPath;
import java.io.IOException;

public class OpenTypeFont extends TrueTypeFont
{
    private boolean isPostScript;
    
    OpenTypeFont(final TTFDataStream fontData) {
        super(fontData);
    }
    
    @Override
    void setVersion(final float versionValue) {
        this.isPostScript = (Float.floatToIntBits(versionValue) == 1184802985);
        super.setVersion(versionValue);
    }
    
    public CFFTable getCFF() throws IOException {
        if (!this.isPostScript) {
            throw new UnsupportedOperationException("TTF fonts do not have a CFF table");
        }
        return (CFFTable)this.getTable("CFF ");
    }
    
    @Override
    public GlyphTable getGlyph() throws IOException {
        if (this.isPostScript) {
            throw new UnsupportedOperationException("OTF fonts do not have a glyf table");
        }
        return super.getGlyph();
    }
    
    @Override
    public GeneralPath getPath(final String name) throws IOException {
        final int gid = this.nameToGID(name);
        return this.getCFF().getFont().getType2CharString(gid).getPath();
    }
    
    public boolean isPostScript() {
        return this.tables.containsKey("CFF ");
    }
    
    public boolean hasLayoutTables() {
        return this.tables.containsKey("BASE") || this.tables.containsKey("GDEF") || this.tables.containsKey("GPOS") || this.tables.containsKey("GSUB") || this.tables.containsKey("JSTF");
    }
}
