// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.AbstractList;

final class ImmutableArrayList<T> extends AbstractList<T>
{
    private final T[] array;
    
    ImmutableArrayList(final T[] array) {
        this.array = array;
    }
    
    @Override
    public T get(final int index) {
        return this.array[index];
    }
    
    @Override
    public int size() {
        return this.array.length;
    }
}
