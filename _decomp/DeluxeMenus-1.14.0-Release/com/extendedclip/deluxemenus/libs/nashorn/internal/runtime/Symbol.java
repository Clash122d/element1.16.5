// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

import com.extendedclip.deluxemenus.libs.nashorn.internal.objects.NativeSymbol;
import java.io.Serializable;

public final class Symbol implements Serializable
{
    private final String name;
    private static final long serialVersionUID = -2988436597549486913L;
    
    public Symbol(final String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return "Symbol(" + this.name;
    }
    
    public final String getName() {
        return this.name;
    }
    
    private Object writeReplace() {
        return (NativeSymbol.keyFor(null, this) == this.name) ? new GlobalSymbol(this.name) : this;
    }
    
    private static class GlobalSymbol implements Serializable
    {
        private static final long serialVersionUID = 1L;
        private final String name;
        
        GlobalSymbol(final String name) {
            this.name = name;
        }
        
        private Object readResolve() {
            return NativeSymbol._for(null, this.name);
        }
    }
}
