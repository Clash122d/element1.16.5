// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public final class CompletedEmpty
{
    private static final CompletableFuture THE;
    
    private CompletedEmpty() {
    }
    
    public static <T> CompletableFuture<Optional<T>> the() {
        return CompletedEmpty.THE;
    }
    
    static {
        THE = CompletableFuture.completedFuture(Optional.empty());
    }
}
