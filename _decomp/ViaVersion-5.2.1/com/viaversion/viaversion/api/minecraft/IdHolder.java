// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft;

import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;
import com.google.common.base.Preconditions;

record IdHolder<T>(int id) implements Holder<T> {
    IdHolder {
        Preconditions.checkArgument(id >= 0, (Object)"id cannot be negative");
    }
    
    @Override
    public boolean isDirect() {
        return false;
    }
    
    @Override
    public boolean hasId() {
        return true;
    }
    
    @Override
    public T value() {
        throw new IllegalArgumentException("Holder is not direct");
    }
    
    @Override
    public Holder<T> updateId(final Int2IntFunction rewriteFunction) {
        final int rewrittenId = rewriteFunction.applyAsInt(this.id);
        if (rewrittenId == this.id) {
            return this;
        }
        if (rewrittenId == -1) {
            throw new IllegalArgumentException("Received invalid id in updateId");
        }
        return Holder.of(rewrittenId);
    }
}
