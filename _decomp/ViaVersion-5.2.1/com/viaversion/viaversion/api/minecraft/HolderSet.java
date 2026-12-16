// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft;

import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;

public interface HolderSet
{
    default HolderSet of(final String tagKey) {
        return new HolderSetImpl.Tag(tagKey);
    }
    
    default HolderSet of(final int[] ids) {
        return new HolderSetImpl.Ids(ids);
    }
    
    String tagKey();
    
    boolean hasTagKey();
    
    int[] ids();
    
    boolean hasIds();
    
    HolderSet rewrite(final Int2IntFunction p0);
}
