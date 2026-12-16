// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

import java.util.Iterator;
import java.util.Collection;
import java.util.Map;
import java.io.Serializable;
import java.util.Set;
import java.util.AbstractSet;

public class LinkedSet<E> extends AbstractSet<E> implements Set<E>, Cloneable, Serializable
{
    private static final Object DUMMY;
    private final Map<E, Object> map;
    
    public LinkedSet() {
        this.map = new LinkedMap<E, Object>();
    }
    
    public LinkedSet(final Collection<E> collection) {
        this();
        this.addAll((Collection<? extends E>)collection);
    }
    
    @Override
    public boolean addAll(final Collection<? extends E> collection) {
        boolean b = false;
        final Iterator<? extends E> iterator = collection.iterator();
        while (iterator.hasNext()) {
            if (this.add(iterator.next()) && !b) {
                b = true;
            }
        }
        return b;
    }
    
    @Override
    public boolean add(final E e) {
        return this.map.put(e, LinkedSet.DUMMY) == null;
    }
    
    @Override
    public int size() {
        return this.map.size();
    }
    
    @Override
    public Iterator<E> iterator() {
        return this.map.keySet().iterator();
    }
    
    static {
        DUMMY = new Object();
    }
}
