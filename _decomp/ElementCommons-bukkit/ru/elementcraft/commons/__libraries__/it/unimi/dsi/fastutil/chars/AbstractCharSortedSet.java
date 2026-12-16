// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.util.Iterator;

public abstract class AbstractCharSortedSet extends AbstractCharSet implements CharSortedSet
{
    protected AbstractCharSortedSet() {
    }
    
    @Override
    public abstract CharBidirectionalIterator iterator();
}
