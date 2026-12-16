// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.collection;

import java.util.Iterator;
import com.sk89q.worldedit.math.BlockVector3;

interface PositionList
{
    default PositionList create(final boolean extendedYLimit) {
        if (extendedYLimit) {
            return new VectorPositionList();
        }
        return new LongPositionList();
    }
    
    BlockVector3 get(final int index);
    
    void add(final BlockVector3 vector);
    
    int size();
    
    void clear();
    
    Iterator<BlockVector3> iterator();
    
    Iterator<BlockVector3> reverseIterator();
}
