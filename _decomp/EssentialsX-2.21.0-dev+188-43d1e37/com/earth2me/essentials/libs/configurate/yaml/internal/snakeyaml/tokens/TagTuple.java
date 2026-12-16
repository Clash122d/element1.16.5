// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.tokens;

public final class TagTuple
{
    private final String handle;
    private final String suffix;
    
    public TagTuple(final String handle, final String suffix) {
        if (suffix == null) {
            throw new NullPointerException("Suffix must be provided.");
        }
        this.handle = handle;
        this.suffix = suffix;
    }
    
    public String getHandle() {
        return this.handle;
    }
    
    public String getSuffix() {
        return this.suffix;
    }
}
