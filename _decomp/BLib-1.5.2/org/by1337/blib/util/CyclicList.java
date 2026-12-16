// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util;

import java.util.Collection;
import java.util.List;
import java.util.LinkedList;

public class CyclicList<T> extends LinkedList<T>
{
    public int current;
    
    public CyclicList() {
        this.current = 0;
    }
    
    public T getNext() {
        if (this.isEmpty()) {
            throw new IllegalStateException("List is empty");
        }
        this.current = (this.current + 1) % this.size();
        return this.get(this.current);
    }
    
    public T getPrevious() {
        if (this.isEmpty()) {
            throw new IllegalStateException("List is empty");
        }
        this.current = (this.current - 1 + this.size()) % this.size();
        return this.get(this.current);
    }
    
    public T getCurrent() {
        if (this.isEmpty()) {
            throw new IllegalStateException("List is empty");
        }
        return this.get(this.current);
    }
    
    public List<T> getAll() {
        return new LinkedList<T>((Collection<? extends T>)this);
    }
}
