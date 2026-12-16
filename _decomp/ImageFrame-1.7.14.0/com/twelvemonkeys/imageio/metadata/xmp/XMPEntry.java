// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.xmp;

import java.util.Map;
import java.util.Set;
import java.util.List;
import com.twelvemonkeys.imageio.metadata.AbstractEntry;

final class XMPEntry extends AbstractEntry
{
    private final String fieldName;
    
    public XMPEntry(final String s, final Object o) {
        this(s, null, o);
    }
    
    public XMPEntry(final String s, final String fieldName, final Object o) {
        super(s, o);
        this.fieldName = fieldName;
    }
    
    @Override
    protected String getNativeIdentifier() {
        final String s = (String)this.getIdentifier();
        final String str = (this.fieldName != null && s.endsWith(this.fieldName)) ? XMP.DEFAULT_NS_MAPPING.get(s.substring(0, s.length() - this.fieldName.length())) : null;
        return (str != null) ? (str + ":" + this.fieldName) : s;
    }
    
    @Override
    public String getFieldName() {
        return (this.fieldName != null) ? this.fieldName : XMP.DEFAULT_NS_MAPPING.get(this.getIdentifier());
    }
    
    @Override
    public String getTypeName() {
        final Object value = this.getValue();
        if (value instanceof List) {
            return "List";
        }
        if (value instanceof Set) {
            return "Set";
        }
        if (value instanceof Map) {
            return "Map";
        }
        return super.getTypeName();
    }
    
    @Override
    public String toString() {
        final String typeName = this.getTypeName();
        return String.format("%s: %s%s", this.getNativeIdentifier(), this.getValueAsString(), (typeName != null) ? (" (" + typeName + ")") : "");
    }
}
