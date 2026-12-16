// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

public abstract class Filterable<T>
{
    private final T raw;
    private final T filtered;
    
    protected Filterable(final T raw, final T filtered) {
        this.raw = raw;
        this.filtered = filtered;
    }
    
    public T raw() {
        return this.raw;
    }
    
    public boolean isFiltered() {
        return this.filtered != null;
    }
    
    public T filtered() {
        return this.filtered;
    }
    
    public T get() {
        return (this.filtered != null) ? this.filtered : this.raw;
    }
    
    public abstract static class FilterableType<T, F extends Filterable<T>> extends Type<F>
    {
        private final Type<T> elementType;
        private final Type<T> optionalElementType;
        
        protected FilterableType(final Type<T> elementType, final Type<T> optionalElementType, final Class<F> outputClass) {
            super(outputClass);
            this.elementType = elementType;
            this.optionalElementType = optionalElementType;
        }
        
        @Override
        public F read(final ByteBuf buffer) {
            final T raw = this.elementType.read(buffer);
            final T filtered = this.optionalElementType.read(buffer);
            return this.create(raw, filtered);
        }
        
        @Override
        public void write(final ByteBuf buffer, final F value) {
            this.elementType.write(buffer, value.raw());
            this.optionalElementType.write(buffer, value.filtered());
        }
        
        protected abstract F create(final T p0, final T p1);
    }
}
