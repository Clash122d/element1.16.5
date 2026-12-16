// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.collection;

import com.sk89q.worldedit.bukkit.fastutil.ints.IntListIterator;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.bukkit.fastutil.ints.IntIterator;
import com.google.common.collect.AbstractIterator;
import java.util.Iterator;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.bukkit.fastutil.ints.IntArrayList;
import com.sk89q.worldedit.bukkit.fastutil.ints.IntList;

class VectorPositionList implements PositionList
{
    private final IntList delegateX;
    private final IntList delegateY;
    private final IntList delegateZ;
    
    VectorPositionList() {
        this.delegateX = new IntArrayList();
        this.delegateY = new IntArrayList();
        this.delegateZ = new IntArrayList();
    }
    
    @Override
    public BlockVector3 get(final int index) {
        return BlockVector3.at(this.delegateX.getInt(index), this.delegateY.getInt(index), this.delegateZ.getInt(index));
    }
    
    @Override
    public void add(final BlockVector3 vector) {
        this.delegateX.add(vector.getX());
        this.delegateY.add(vector.getY());
        this.delegateZ.add(vector.getZ());
    }
    
    @Override
    public int size() {
        return this.delegateX.size();
    }
    
    @Override
    public void clear() {
        this.delegateX.clear();
        this.delegateY.clear();
        this.delegateZ.clear();
    }
    
    @Override
    public Iterator<BlockVector3> iterator() {
        return (Iterator<BlockVector3>)new AbstractIterator<BlockVector3>() {
            private final IntIterator iteratorX = VectorPositionList.this.delegateX.iterator();
            private final IntIterator iteratorY = VectorPositionList.this.delegateY.iterator();
            private final IntIterator iteratorZ = VectorPositionList.this.delegateZ.iterator();
            private final MutableBlockVector3 mutable = new MutableBlockVector3();
            
            protected BlockVector3 computeNext() {
                if (!this.iteratorX.hasNext()) {
                    return (BlockVector3)this.endOfData();
                }
                return this.mutable.setComponents(this.iteratorX.nextInt(), this.iteratorY.nextInt(), this.iteratorZ.nextInt());
            }
        };
    }
    
    @Override
    public Iterator<BlockVector3> reverseIterator() {
        return (Iterator<BlockVector3>)new AbstractIterator<BlockVector3>() {
            private final IntListIterator iteratorX = VectorPositionList.this.delegateX.listIterator(VectorPositionList.this.delegateX.size());
            private final IntListIterator iteratorY = VectorPositionList.this.delegateY.listIterator(VectorPositionList.this.delegateY.size());
            private final IntListIterator iteratorZ = VectorPositionList.this.delegateZ.listIterator(VectorPositionList.this.delegateZ.size());
            private final MutableBlockVector3 mutable = new MutableBlockVector3();
            
            protected BlockVector3 computeNext() {
                if (!this.iteratorX.hasPrevious()) {
                    return (BlockVector3)this.endOfData();
                }
                return this.mutable.setComponents(this.iteratorX.previousInt(), this.iteratorY.previousInt(), this.iteratorZ.previousInt());
            }
        };
    }
}
