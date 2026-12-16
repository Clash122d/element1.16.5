// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import java.util.Iterator;

public abstract class AbstractShortSortedSet extends AbstractShortSet implements ShortSortedSet
{
    protected AbstractShortSortedSet() {
    }
    
    @Override
    public abstract ShortBidirectionalIterator iterator();
}
