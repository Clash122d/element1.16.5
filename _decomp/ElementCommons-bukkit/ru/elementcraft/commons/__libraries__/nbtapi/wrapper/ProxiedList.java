// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.wrapper;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBTCompoundList;

class ProxiedList<E extends NBTProxy> implements ProxyList<E>
{
    private final ReadWriteNBTCompoundList nbt;
    private final Class<E> proxy;
    
    public ProxiedList(final ReadWriteNBTCompoundList nbt, final Class<E> proxyClass) {
        this.nbt = nbt;
        this.proxy = proxyClass;
    }
    
    @Override
    public E get(final int index) {
        final ReadWriteNBT tag = this.nbt.get(index);
        return new ProxyBuilder<E>(tag, this.proxy).build();
    }
    
    @Override
    public int size() {
        return this.nbt.size();
    }
    
    @Override
    public void remove(final int index) {
        this.nbt.remove(index);
    }
    
    @Override
    public Iterator<E> iterator() {
        return new Itr();
    }
    
    @Override
    public E addCompound() {
        final ReadWriteNBT tag = this.nbt.addCompound();
        return new ProxyBuilder<E>(tag, this.proxy).build();
    }
    
    @Override
    public boolean isEmpty() {
        return this.nbt.isEmpty();
    }
    
    private class Itr implements Iterator<E>
    {
        int cursor;
        int lastRet;
        
        private Itr() {
            this.cursor = 0;
            this.lastRet = -1;
        }
        
        @Override
        public boolean hasNext() {
            return this.cursor != ProxiedList.this.size();
        }
        
        @Override
        public E next() {
            try {
                final int i = this.cursor;
                final E next = ProxiedList.this.get(i);
                this.lastRet = i;
                this.cursor = i + 1;
                return next;
            }
            catch (final IndexOutOfBoundsException e) {
                throw new NoSuchElementException();
            }
        }
        
        @Override
        public void remove() {
            if (this.lastRet < 0) {
                throw new IllegalStateException();
            }
            try {
                ProxiedList.this.remove(this.lastRet);
                if (this.lastRet < this.cursor) {
                    --this.cursor;
                }
                this.lastRet = -1;
            }
            catch (final IndexOutOfBoundsException e) {
                throw new ConcurrentModificationException();
            }
        }
    }
}
