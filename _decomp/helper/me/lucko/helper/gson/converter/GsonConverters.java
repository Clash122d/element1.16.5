// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.gson.converter;

import javax.annotation.Nonnull;

public class GsonConverters
{
    @Nonnull
    public static final GsonConverter IMMUTABLE;
    @Nonnull
    public static final GsonConverter MUTABLE;
    
    private GsonConverters() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
    
    static {
        IMMUTABLE = ImmutableGsonConverter.INSTANCE;
        MUTABLE = MutableGsonConverter.INSTANCE;
    }
}
