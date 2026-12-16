// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import com.google.common.base.Preconditions;

@Deprecated(forRemoval = true)
public class NamedTag
{
    private final String name;
    private final Tag tag;
    
    public NamedTag(final String name, final Tag tag) {
        Preconditions.checkNotNull((Object)name);
        Preconditions.checkNotNull((Object)tag);
        this.name = name;
        this.tag = tag;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Tag getTag() {
        return this.tag;
    }
}
