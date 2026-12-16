// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

import java.util.ArrayList;
import java.util.List;

class Circle<T>
{
    private final List<T> data;
    private int currentPos;
    
    public Circle(final int size) {
        this.data = new ArrayList<T>(size);
    }
    
    public void add(final T t) {
        this.data.add(t);
    }
    
    public T get(int pos) {
        pos %= this.data.size();
        return this.data.get(pos);
    }
    
    public int getNumElements() {
        return this.data.size();
    }
    
    public void reset() {
        this.currentPos = 0;
    }
    
    public T getNext() {
        final T ret = this.data.get(this.currentPos++);
        this.currentPos %= this.data.size();
        return ret;
    }
}
