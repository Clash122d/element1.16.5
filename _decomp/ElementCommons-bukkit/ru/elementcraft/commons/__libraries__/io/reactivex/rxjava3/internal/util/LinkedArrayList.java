// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

import java.util.List;
import java.util.ArrayList;

public class LinkedArrayList
{
    final int capacityHint;
    Object[] head;
    Object[] tail;
    volatile int size;
    int indexInTail;
    
    public LinkedArrayList(final int capacityHint) {
        this.capacityHint = capacityHint;
    }
    
    public void add(final Object o) {
        if (this.size == 0) {
            this.head = new Object[this.capacityHint + 1];
            this.tail = this.head;
            this.head[0] = o;
            this.indexInTail = 1;
            this.size = 1;
        }
        else if (this.indexInTail == this.capacityHint) {
            final Object[] t = new Object[this.capacityHint + 1];
            t[0] = o;
            this.tail[this.capacityHint] = t;
            this.tail = t;
            this.indexInTail = 1;
            ++this.size;
        }
        else {
            this.tail[this.indexInTail] = o;
            ++this.indexInTail;
            ++this.size;
        }
    }
    
    public Object[] head() {
        return this.head;
    }
    
    public int size() {
        return this.size;
    }
    
    @Override
    public String toString() {
        final int cap = this.capacityHint;
        final int s = this.size;
        final List<Object> list = new ArrayList<Object>(s + 1);
        Object[] h = this.head();
        int j = 0;
        int k = 0;
        while (j < s) {
            list.add(h[k]);
            ++j;
            if (++k == cap) {
                k = 0;
                h = (Object[])h[cap];
            }
        }
        return list.toString();
    }
}
