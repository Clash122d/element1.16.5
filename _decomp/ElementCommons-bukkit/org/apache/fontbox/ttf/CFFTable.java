// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.io.IOException;
import org.apache.fontbox.cff.CFFParser;
import org.apache.fontbox.cff.CFFFont;

public class CFFTable extends TTFTable
{
    public static final String TAG = "CFF ";
    private CFFFont cffFont;
    
    CFFTable(final TrueTypeFont font) {
        super(font);
    }
    
    @Override
    void read(final TrueTypeFont ttf, final TTFDataStream data) throws IOException {
        final byte[] bytes = data.read((int)this.getLength());
        final CFFParser parser = new CFFParser();
        this.cffFont = parser.parse(bytes, new CFFBytesource(this.font)).get(0);
        this.initialized = true;
    }
    
    public CFFFont getFont() {
        return this.cffFont;
    }
    
    private static class CFFBytesource implements CFFParser.ByteSource
    {
        private final TrueTypeFont ttf;
        
        CFFBytesource(final TrueTypeFont ttf) {
            this.ttf = ttf;
        }
        
        @Override
        public byte[] getBytes() throws IOException {
            return this.ttf.getTableBytes(this.ttf.getTableMap().get("CFF "));
        }
    }
}
