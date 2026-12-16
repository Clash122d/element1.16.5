// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.cff;

import java.util.Locale;
import java.util.List;
import org.apache.fontbox.type1.Type1CharStringReader;

public class CIDKeyedType2CharString extends Type2CharString
{
    private final int cid;
    
    public CIDKeyedType2CharString(final Type1CharStringReader font, final String fontName, final int cid, final int gid, final List<Object> sequence, final int defaultWidthX, final int nomWidthX) {
        super(font, fontName, String.format(Locale.US, "%04x", cid), gid, sequence, defaultWidthX, nomWidthX);
        this.cid = cid;
    }
    
    public int getCID() {
        return this.cid;
    }
}
