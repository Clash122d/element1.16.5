// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.temporary;

import java.util.Objects;
import com.comphenix.protocol.injector.netty.Injector;

public class TemporaryPlayer
{
    protected volatile Injector injector;
    
    public Injector getInjector() {
        return this.injector;
    }
    
    void setInjector(final Injector injector) {
        Objects.requireNonNull(injector, "injector can't be null");
        if (this.injector != null) {
            throw new IllegalStateException("Can't redefine injector for temporary player");
        }
        this.injector = injector;
    }
}
