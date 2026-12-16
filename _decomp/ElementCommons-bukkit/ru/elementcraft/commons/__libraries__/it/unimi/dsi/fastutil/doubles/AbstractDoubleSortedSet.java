// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.util.Iterator;

public abstract class AbstractDoubleSortedSet extends AbstractDoubleSet implements DoubleSortedSet
{
    protected AbstractDoubleSortedSet() {
    }
    
    @Override
    public abstract DoubleBidirectionalIterator iterator();
}
