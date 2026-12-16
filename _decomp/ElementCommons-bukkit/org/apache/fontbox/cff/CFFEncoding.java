// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.cff;

import java.util.HashMap;
import java.util.Map;
import org.apache.fontbox.encoding.Encoding;

public abstract class CFFEncoding extends Encoding
{
    private final Map<Integer, String> codeToName;
    
    CFFEncoding() {
        this.codeToName = new HashMap<Integer, String>(250);
    }
    
    @Override
    public String getName(final int code) {
        final String name = this.codeToName.get(code);
        if (name == null) {
            return ".notdef";
        }
        return name;
    }
    
    public void add(final int code, final int sid, final String name) {
        this.codeToName.put(code, name);
        this.addCharacterEncoding(code, name);
    }
    
    protected void add(final int code, final int sid) {
        final String name = CFFStandardString.getName(sid);
        this.codeToName.put(code, name);
        this.addCharacterEncoding(code, name);
    }
}
