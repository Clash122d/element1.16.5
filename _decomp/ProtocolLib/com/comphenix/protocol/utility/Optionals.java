// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.utility;

import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.Optional;

public final class Optionals
{
    public static <T> Optional<T> or(final Optional<T> primary, final Supplier<Optional<T>> secondary) {
        return primary.isPresent() ? primary : secondary.get();
    }
    
    public static <T> boolean TestIfPresent(final Optional<T> optional, final Predicate<T> predicate) {
        return optional.isPresent() && predicate.test(optional.get());
    }
    
    public static <T> boolean Equals(final Optional<T> optional, final Class<?> contents) {
        return optional.isPresent() && contents.equals(optional.get());
    }
}
