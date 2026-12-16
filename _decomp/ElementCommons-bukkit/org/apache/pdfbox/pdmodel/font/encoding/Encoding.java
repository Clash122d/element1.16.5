// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font.encoding;

import java.util.Collection;
import java.util.HashSet;
import java.util.Collections;
import org.apache.pdfbox.cos.COSName;
import java.util.HashMap;
import java.util.Set;
import java.util.Map;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public abstract class Encoding implements COSObjectable
{
    protected final Map<Integer, String> codeToName;
    protected final Map<String, Integer> inverted;
    private Set<String> names;
    
    public Encoding() {
        this.codeToName = new HashMap<Integer, String>(250);
        this.inverted = new HashMap<String, Integer>(250);
    }
    
    public static Encoding getInstance(final COSName name) {
        if (COSName.STANDARD_ENCODING.equals(name)) {
            return StandardEncoding.INSTANCE;
        }
        if (COSName.WIN_ANSI_ENCODING.equals(name)) {
            return WinAnsiEncoding.INSTANCE;
        }
        if (COSName.MAC_ROMAN_ENCODING.equals(name)) {
            return MacRomanEncoding.INSTANCE;
        }
        if (COSName.MAC_EXPERT_ENCODING.equals(name)) {
            return MacExpertEncoding.INSTANCE;
        }
        return null;
    }
    
    public Map<Integer, String> getCodeToNameMap() {
        return Collections.unmodifiableMap((Map<? extends Integer, ? extends String>)this.codeToName);
    }
    
    public Map<String, Integer> getNameToCodeMap() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends Integer>)this.inverted);
    }
    
    protected void add(final int code, final String name) {
        this.codeToName.put(code, name);
        if (!this.inverted.containsKey(name)) {
            this.inverted.put(name, code);
        }
    }
    
    protected void overwrite(final int code, final String name) {
        final String oldName = this.codeToName.get(code);
        if (oldName != null) {
            final Integer oldCode = this.inverted.get(oldName);
            if (oldCode != null && oldCode == code) {
                this.inverted.remove(oldName);
            }
        }
        this.inverted.put(name, code);
        this.codeToName.put(code, name);
    }
    
    public boolean contains(final String name) {
        if (this.names == null) {
            synchronized (this) {
                final Set<String> tmpSet = new HashSet<String>(this.codeToName.values());
                this.names = tmpSet;
            }
        }
        return this.names.contains(name);
    }
    
    public boolean contains(final int code) {
        return this.codeToName.containsKey(code);
    }
    
    public String getName(final int code) {
        final String name = this.codeToName.get(code);
        if (name != null) {
            return name;
        }
        return ".notdef";
    }
    
    public abstract String getEncodingName();
}
