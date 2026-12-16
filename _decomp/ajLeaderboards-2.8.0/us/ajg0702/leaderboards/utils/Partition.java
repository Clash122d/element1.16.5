// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.utils;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.AbstractList;

public final class Partition<T> extends AbstractList<List<T>>
{
    private final List<T> list;
    private final int chunkSize;
    
    public Partition(final List<T> list, final int chunkSize) {
        this.list = new ArrayList<T>((Collection<? extends T>)list);
        this.chunkSize = chunkSize;
    }
    
    public static <T> Partition<T> ofSize(final List<T> list, final int chunkSize) {
        return new Partition<T>(list, chunkSize);
    }
    
    @Override
    public List<T> get(final int index) {
        final int start = index * this.chunkSize;
        final int end = Math.min(start + this.chunkSize, this.list.size());
        if (start > end) {
            throw new IndexOutOfBoundsException("Index " + index + " is out of the list range <0," + (this.size() - 1));
        }
        return new ArrayList<T>((Collection<? extends T>)this.list.subList(start, end));
    }
    
    @Override
    public int size() {
        return (int)Math.ceil(this.list.size() / (double)this.chunkSize);
    }
    
    public int getChunkSize() {
        return this.chunkSize;
    }
}
