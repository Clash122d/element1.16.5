// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers.collection;

import com.google.common.base.Function;

public abstract class AbstractConverted<VInner, VOuter>
{
    private final Function<VOuter, VInner> innerConverter;
    private final Function<VInner, VOuter> outerConverter;
    
    public AbstractConverted() {
        this.innerConverter = (Function<VOuter, VInner>)this::toInner;
        this.outerConverter = (Function<VInner, VOuter>)this::toOuter;
    }
    
    protected abstract VOuter toOuter(final VInner p0);
    
    protected abstract VInner toInner(final VOuter p0);
    
    protected Function<VOuter, VInner> getInnerConverter() {
        return this.innerConverter;
    }
    
    protected Function<VInner, VOuter> getOuterConverter() {
        return this.outerConverter;
    }
}
