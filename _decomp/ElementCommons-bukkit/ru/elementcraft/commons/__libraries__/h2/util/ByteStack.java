// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.Arrays;
import java.util.NoSuchElementException;

public final class ByteStack
{
    private static final int MAX_ARRAY_SIZE = 2147483639;
    private int size;
    private byte[] array;
    
    public ByteStack() {
        this.array = Utils.EMPTY_BYTES;
    }
    
    public void push(final byte b) {
        final int size = this.size;
        final int length = this.array.length;
        if (size >= length) {
            this.grow(length);
        }
        this.array[size] = b;
        this.size = size + 1;
    }
    
    public byte pop() {
        final int size = this.size - 1;
        if (size < 0) {
            throw new NoSuchElementException();
        }
        this.size = size;
        return this.array[size];
    }
    
    public int poll(final int n) {
        final int size = this.size - 1;
        if (size < 0) {
            return n;
        }
        this.size = size;
        return this.array[size];
    }
    
    public int peek(final int n) {
        final int n2 = this.size - 1;
        if (n2 < 0) {
            return n;
        }
        return this.array[n2];
    }
    
    public boolean isEmpty() {
        return this.size == 0;
    }
    
    public int size() {
        return this.size;
    }
    
    private void grow(int newLength) {
        if (newLength == 0) {
            newLength = 16;
        }
        else {
            if (newLength >= 2147483639) {
                throw new OutOfMemoryError();
            }
            if ((newLength <<= 1) < 0) {
                newLength = 2147483639;
            }
        }
        this.array = Arrays.copyOf(this.array, newLength);
    }
}
