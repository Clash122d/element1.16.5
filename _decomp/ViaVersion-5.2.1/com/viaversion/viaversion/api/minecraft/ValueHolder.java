// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft;

import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;

record ValueHolder<T>(T value) implements Holder<T> {
    @Override
    public boolean isDirect() {
        return true;
    }
    
    @Override
    public boolean hasId() {
        return false;
    }
    
    @Override
    public int id() {
        return -1;
    }
    
    @Override
    public Holder<T> updateId(final Int2IntFunction rewriteFunction) {
        return this;
    }
}
