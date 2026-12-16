// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public abstract class CacheObject implements Comparable<CacheObject>
{
    public CacheObject cachePrevious;
    public CacheObject cacheNext;
    public CacheObject cacheChained;
    private int pos;
    private boolean changed;
    
    public abstract boolean canRemove();
    
    public abstract int getMemory();
    
    public void setPos(final int pos) {
        if (this.cachePrevious != null || this.cacheNext != null || this.cacheChained != null) {
            throw DbException.getInternalError("setPos too late");
        }
        this.pos = pos;
    }
    
    public int getPos() {
        return this.pos;
    }
    
    public boolean isChanged() {
        return this.changed;
    }
    
    public void setChanged(final boolean changed) {
        this.changed = changed;
    }
    
    @Override
    public int compareTo(final CacheObject cacheObject) {
        return Integer.compare(this.getPos(), cacheObject.getPos());
    }
    
    public boolean isStream() {
        return false;
    }
}
