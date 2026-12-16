// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.metadata;

import javax.annotation.Nonnull;
import java.util.function.Supplier;

public final class Empty
{
    private static final Empty INSTANCE;
    private static final Supplier<Empty> SUPPLIER;
    
    @Nonnull
    public static Empty instance() {
        return Empty.INSTANCE;
    }
    
    @Nonnull
    public static Supplier<Empty> supplier() {
        return Empty.SUPPLIER;
    }
    
    private Empty() {
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj == this;
    }
    
    @Override
    public String toString() {
        return "Empty";
    }
    
    static {
        INSTANCE = new Empty();
        SUPPLIER = (() -> Empty.INSTANCE);
    }
}
