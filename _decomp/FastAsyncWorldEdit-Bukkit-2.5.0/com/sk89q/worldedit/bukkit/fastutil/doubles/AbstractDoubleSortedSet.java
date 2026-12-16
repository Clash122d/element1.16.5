// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.fastutil.doubles;

import java.util.Iterator;

public abstract class AbstractDoubleSortedSet extends AbstractDoubleSet implements DoubleSortedSet
{
    protected AbstractDoubleSortedSet() {
    }
    
    @Override
    public abstract DoubleBidirectionalIterator iterator();
}
