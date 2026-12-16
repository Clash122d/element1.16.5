// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.fastutil.longs;

import java.util.Iterator;

public abstract class AbstractLongSortedSet extends AbstractLongSet implements LongSortedSet
{
    protected AbstractLongSortedSet() {
    }
    
    @Override
    public abstract LongBidirectionalIterator iterator();
}
