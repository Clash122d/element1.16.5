// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.data;

import java.util.Objects;
import io.netty.buffer.ByteBuf;
import com.google.common.base.Preconditions;

final class FilledStructuredData<T> implements StructuredData<T>
{
    private final StructuredDataKey<T> key;
    private T value;
    private int id;
    
    FilledStructuredData(final StructuredDataKey<T> key, final T value, final int id) {
        Preconditions.checkNotNull((Object)key);
        this.key = key;
        this.value = value;
        this.id = id;
    }
    
    @Override
    public void setValue(final T value) {
        this.value = value;
    }
    
    @Override
    public void write(final ByteBuf buffer) {
        this.key.type().write(buffer, this.value);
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
        return this.value;
    }
    
    @Override
    public boolean isEmpty() {
        return false;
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
        final FilledStructuredData<?> that = (FilledStructuredData<?>)o;
        return this.id == that.id && this.key.equals(that.key) && Objects.equals(this.value, that.value);
    }
    
    @Override
    public int hashCode() {
        int result = this.key.hashCode();
        result = 31 * result + ((this.value != null) ? this.value.hashCode() : 0);
        result = 31 * result + this.id;
        return result;
    }
    
    @Override
    public String toString() {
        return "FilledStructuredData{key=" + this.key + ", value=" + this.value + ", id=" + this.id;
    }
}
