// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.encoding;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public abstract class Encoding
{
    protected Map<Integer, String> codeToName;
    protected Map<String, Integer> nameToCode;
    
    public Encoding() {
        this.codeToName = new HashMap<Integer, String>(250);
        this.nameToCode = new HashMap<String, Integer>(250);
    }
    
    protected void addCharacterEncoding(final int code, final String name) {
        this.codeToName.put(code, name);
        this.nameToCode.put(name, code);
    }
    
    public Integer getCode(final String name) {
        return this.nameToCode.get(name);
    }
    
    public String getName(final int code) {
        final String name = this.codeToName.get(code);
        if (name != null) {
            return name;
        }
        return ".notdef";
    }
    
    public Map<Integer, String> getCodeToNameMap() {
        return Collections.unmodifiableMap((Map<? extends Integer, ? extends String>)this.codeToName);
    }
}
