// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker;

import java.util.Objects;

class JavaSuperAdapter
{
    private final Object adapter;
    
    JavaSuperAdapter(final Object adapter) {
        this.adapter = Objects.requireNonNull(adapter);
    }
    
    public Object getAdapter() {
        return this.adapter;
    }
}
