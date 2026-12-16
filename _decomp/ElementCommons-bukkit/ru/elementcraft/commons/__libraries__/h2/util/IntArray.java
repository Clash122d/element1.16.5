// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.Arrays;

public class IntArray
{
    private int[] data;
    private int size;
    private int hash;
    
    public IntArray() {
        this(10);
    }
    
    public IntArray(final int n) {
        this.data = new int[n];
    }
    
    public IntArray(final int[] data) {
        this.data = data;
        this.size = data.length;
    }
    
    public void add(final int n) {
        if (this.size >= this.data.length) {
            this.ensureCapacity(this.size + this.size);
        }
        this.data[this.size++] = n;
    }
    
    public int get(final int i) {
        if (i >= this.size) {
            throw new ArrayIndexOutOfBoundsException("i=" + i + " size=" + this.size);
        }
        return this.data[i];
    }
    
    public void remove(final int i) {
        if (i >= this.size) {
            throw new ArrayIndexOutOfBoundsException("i=" + i + " size=" + this.size);
        }
        System.arraycopy(this.data, i + 1, this.data, i, this.size - i - 1);
        --this.size;
    }
    
    public void ensureCapacity(int max) {
        max = Math.max(4, max);
        if (max >= this.data.length) {
            this.data = Arrays.copyOf(this.data, max);
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof IntArray)) {
            return false;
        }
        final IntArray intArray = (IntArray)o;
        if (this.hashCode() != intArray.hashCode() || this.size != intArray.size) {
            return false;
        }
        for (int i = 0; i < this.size; ++i) {
            if (this.data[i] != intArray.data[i]) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int hashCode() {
        if (this.hash != 0) {
            return this.hash;
        }
        int hash = this.size + 1;
        for (int i = 0; i < this.size; ++i) {
            hash = hash * 31 + this.data[i];
        }
        return this.hash = hash;
    }
    
    public int size() {
        return this.size;
    }
    
    public void toArray(final int[] array) {
        System.arraycopy(this.data, 0, array, 0, this.size);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < this.size; ++i) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(this.data[i]);
        }
        return sb.append('}').toString();
    }
    
    public void removeRange(final int i, final int j) {
        if (i > j || j > this.size) {
            throw new ArrayIndexOutOfBoundsException("from=" + i + " to=" + j + " size=" + this.size);
        }
        System.arraycopy(this.data, j, this.data, i, this.size - j);
        this.size -= j - i;
    }
}
