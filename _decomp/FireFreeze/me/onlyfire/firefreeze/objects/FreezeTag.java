// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.objects;

import lombok.Generated;

public class FreezeTag
{
    private String prefix;
    private String suffix;
    private String firstPrefix;
    private String firstSuffix;
    
    @Generated
    public FreezeTag(final String prefix, final String suffix, final String firstPrefix, final String firstSuffix) {
        this.prefix = prefix;
        this.suffix = suffix;
        this.firstPrefix = firstPrefix;
        this.firstSuffix = firstSuffix;
    }
    
    @Generated
    public String getPrefix() {
        return this.prefix;
    }
    
    @Generated
    public String getSuffix() {
        return this.suffix;
    }
    
    @Generated
    public String getFirstPrefix() {
        return this.firstPrefix;
    }
    
    @Generated
    public String getFirstSuffix() {
        return this.firstSuffix;
    }
}
