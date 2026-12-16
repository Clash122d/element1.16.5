// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.struc;

public class Bag
{
    protected Object[] data;
    protected int size;
    
    public Bag() {
        this.data = null;
        this.size = 0;
        this.data = new Object[2];
    }
    
    public Bag(final int initialCapacity) {
        this.data = null;
        this.size = 0;
        this.data = new Object[initialCapacity];
    }
    
    public Bag(final Object[] data, final int size) {
        this.data = null;
        this.size = 0;
        if (data == null) {
            throw new IllegalArgumentException("data array cannot be null.");
        }
        if (size < 0 || size > data.length) {
            throw new IllegalArgumentException("required: (size >= 0 && size <= data.length) but: (size = " + size + ", data.length = " + data.length + ")");
        }
        this.data = data;
        this.size = size;
    }
    
    public void add(final Object o) {
        this.insert(o, this.size);
    }
    
    public int size() {
        return this.size;
    }
    
    public void setSize(final int s) {
        if (s < 0 || s > this.data.length) {
            throw new IllegalArgumentException("required: (size >= 0 && size <= data.length) but: (size = " + this.size + ", data.length = " + this.data.length + ")");
        }
        this.size = s;
    }
    
    public void insert(final Object o, final int index) {
        if (index < 0 || index > this.size) {
            throw new IllegalArgumentException("required: (index >= 0 && index <= size) but: (index = " + index + ", size = " + this.size + ")");
        }
        this.ensureCapacity(this.size + 1);
        for (int i = this.size; i > index; --i) {
            this.data[i] = this.data[i - 1];
        }
        this.data[index] = o;
        ++this.size;
    }
    
    public void ensureCapacity(final int capacity) {
        if (capacity > this.data.length) {
            int x = 2 * this.data.length;
            if (x < capacity) {
                x = capacity;
            }
            final Object[] arr = new Object[x];
            for (int i = 0; i < this.size; ++i) {
                arr[i] = this.data[i];
            }
            this.data = arr;
        }
    }
    
    public int getCapacity() {
        return this.data.length;
    }
    
    private int find(final Object o, int i, final boolean forward) {
        if (i < 0 || i >= this.size) {
            return -1;
        }
        if (forward) {
            if (o == null) {
                while (i < this.size) {
                    if (this.data[i] == null) {
                        return i;
                    }
                    ++i;
                }
            }
            else {
                while (i < this.size) {
                    if (o.equals(this.data[i])) {
                        return i;
                    }
                    ++i;
                }
            }
        }
        else if (o == null) {
            while (i >= 0) {
                if (this.data[i] == null) {
                    return i;
                }
                --i;
            }
        }
        else {
            while (i >= 0) {
                if (o.equals(this.data[i])) {
                    return i;
                }
                --i;
            }
        }
        return -1;
    }
    
    public int remove(final Object o) {
        final int i = this.find(o, 0, true);
        if (i >= 0) {
            this.remove(i);
        }
        return i;
    }
    
    public Object remove(final int index) {
        if (index < 0 || index >= this.size) {
            throw new IllegalArgumentException("required: (index >= 0 && index < size) but: (index = " + index + ", size = " + this.size + ")");
        }
        final Object o = this.data[index];
        for (int i = index + 1; i < this.size; ++i) {
            this.data[i - 1] = this.data[i];
        }
        this.data[--this.size] = null;
        return o;
    }
    
    public Object get(final int index) {
        if (index < 0 || index >= this.size) {
            throw new IllegalArgumentException("required: (index >= 0 && index < size) but: (index = " + index + ", size = " + this.size + ")");
        }
        return this.data[index];
    }
    
    public Object set(final Object o, final int index) {
        if (index < 0 || index >= this.size) {
            throw new IllegalArgumentException("required: (index >= 0 && index < size) but: (index = " + index + ", size = " + this.size + ")");
        }
        final Object old = this.data[index];
        this.data[index] = o;
        return old;
    }
    
    public boolean contains(final Object o) {
        return this.find(o, 0, true) >= 0;
    }
    
    public boolean isEmpty() {
        return this.size == 0;
    }
    
    public void trimArray() {
        if (this.size < this.data.length) {
            final Object[] arr = new Object[this.size];
            for (int i = 0; i < this.size; ++i) {
                arr[i] = this.data[i];
            }
            this.data = arr;
        }
    }
    
    public int indexOf(final Object o) {
        return this.find(o, 0, true);
    }
    
    public int indexOf(final Object o, final int startIndex) {
        return this.find(o, startIndex, true);
    }
    
    public int lastIndexOf(final Object o) {
        return this.find(o, this.size - 1, false);
    }
    
    public int lastIndexOf(final Object o, final int startIndex) {
        return this.find(o, startIndex, false);
    }
}
