// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt;

public enum NBTToStringStyle
{
    COMPACT, 
    BEAUTIFIER, 
    JSON_STYLE_COMPACT, 
    JSON_STYLE_BEAUTIFIER;
    
    public boolean isCompact() {
        return this == NBTToStringStyle.COMPACT || this == NBTToStringStyle.JSON_STYLE_COMPACT;
    }
    
    public boolean isJson() {
        return this == NBTToStringStyle.JSON_STYLE_COMPACT || this == NBTToStringStyle.JSON_STYLE_BEAUTIFIER;
    }
}
