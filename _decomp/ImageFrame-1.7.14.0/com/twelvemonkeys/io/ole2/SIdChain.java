// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io.ole2;

import java.util.NoSuchElementException;

final class SIdChain
{
    int[] chain;
    int size;
    int next;
    
    public SIdChain() {
        this.size = 0;
        this.next = 0;
        this.chain = new int[16];
    }
    
    void addSID(final int n) {
        this.ensureCapacity();
        this.chain[this.size++] = n;
    }
    
    private void ensureCapacity() {
        if (this.chain.length == this.size) {
            final int[] chain = new int[this.size << 1];
            System.arraycopy(this.chain, 0, chain, 0, this.size);
            this.chain = chain;
        }
    }
    
    public int[] getChain() {
        final int[] array = new int[this.size];
        System.arraycopy(this.chain, 0, array, 0, this.size);
        return array;
    }
    
    public void reset() {
        this.next = 0;
    }
    
    public boolean hasNext() {
        return this.next < this.size;
    }
    
    public int next() {
        if (this.next >= this.size) {
            throw new NoSuchElementException("No element");
        }
        return this.chain[this.next++];
    }
    
    public int get(final int n) {
        return this.chain[n];
    }
    
    public int length() {
        return this.size;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder(this.size * 5);
        sb.append('[');
        for (int i = 0; i < this.size; ++i) {
            if (i != 0) {
                sb.append(',');
            }
            sb.append(this.chain[i]);
        }
        sb.append(']');
        return sb.toString();
    }
}
