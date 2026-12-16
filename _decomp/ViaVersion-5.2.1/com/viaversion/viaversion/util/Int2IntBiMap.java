// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap;

public interface Int2IntBiMap extends Int2IntMap
{
    Int2IntBiMap inverse();
    
    int put(final int p0, final int p1);
}
