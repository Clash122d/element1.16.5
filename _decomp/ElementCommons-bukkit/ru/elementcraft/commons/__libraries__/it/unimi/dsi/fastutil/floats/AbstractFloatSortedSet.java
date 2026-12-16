// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import java.util.Iterator;

public abstract class AbstractFloatSortedSet extends AbstractFloatSet implements FloatSortedSet
{
    protected AbstractFloatSortedSet() {
    }
    
    @Override
    public abstract FloatBidirectionalIterator iterator();
}
