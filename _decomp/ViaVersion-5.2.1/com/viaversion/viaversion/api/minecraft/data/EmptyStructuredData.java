// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.data;

import io.netty.buffer.ByteBuf;

final class EmptyStructuredData<T> implements StructuredData<T>
{
    private final StructuredDataKey<T> key;
    private int id;
    
    EmptyStructuredData(final StructuredDataKey<T> key, final int id) {
        this.key = key;
        this.id = id;
    }
    
    @Override
    public void setValue(final T value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void write(final ByteBuf buffer) {
    }
    
    @Override
    public void setId(final int id) {
        this.id = id;
    }
    
    @Override
    public StructuredDataKey<T> key() {
        return this.key;
    }
    
    @Override
    public T value() {
        return null;
    }
    
    @Override
    public boolean isEmpty() {
        return true;
    }
    
    @Override
    public int id() {
        return this.id;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final EmptyStructuredData<?> that = (EmptyStructuredData<?>)o;
        return this.id == that.id && this.key.equals(that.key);
    }
    
    @Override
    public int hashCode() {
        int result = this.key.hashCode();
        result = 31 * result + this.id;
        return result;
    }
    
    @Override
    public String toString() {
        return "EmptyStructuredData{key=" + this.key + ", id=" + this.id;
    }
}
