// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.enums;

import lombok.Generated;

public enum EntryType
{
    FREEZE("Freeze"), 
    UNFREEZE("Unfreeze"), 
    QUIT("Quit"), 
    FORCED("Forced");
    
    private String s;
    
    public String toName() {
        return this.s;
    }
    
    @Generated
    private EntryType(final String s) {
        this.s = s;
    }
}
