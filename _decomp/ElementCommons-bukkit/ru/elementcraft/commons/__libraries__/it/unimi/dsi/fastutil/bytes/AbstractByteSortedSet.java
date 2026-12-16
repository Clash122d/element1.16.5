// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import java.util.Iterator;

public abstract class AbstractByteSortedSet extends AbstractByteSet implements ByteSortedSet
{
    protected AbstractByteSortedSet() {
    }
    
    @Override
    public abstract ByteBidirectionalIterator iterator();
}
