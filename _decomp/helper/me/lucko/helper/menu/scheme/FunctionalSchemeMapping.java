// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.menu.scheme;

import javax.annotation.Nullable;
import java.util.Objects;
import javax.annotation.Nonnull;
import com.google.common.collect.Range;
import me.lucko.helper.menu.Item;
import java.util.function.IntFunction;

public final class FunctionalSchemeMapping implements SchemeMapping
{
    private final IntFunction<Item> function;
    private final Range<Integer> validRange;
    
    @Nonnull
    public static SchemeMapping of(@Nonnull final IntFunction<Item> function, @Nonnull final Range<Integer> validRange) {
        return new FunctionalSchemeMapping(function, validRange);
    }
    
    private FunctionalSchemeMapping(@Nonnull final IntFunction<Item> function, @Nonnull final Range<Integer> validRange) {
        this.function = Objects.requireNonNull(function, "function");
        this.validRange = Objects.requireNonNull(validRange, "validRange");
    }
    
    @Nullable
    @Override
    public Item getNullable(final int key) {
        if (!this.hasMappingFor(key)) {
            return null;
        }
        return this.function.apply(key);
    }
    
    @Override
    public boolean hasMappingFor(final int key) {
        return this.validRange.contains((Comparable)key);
    }
    
    @Nonnull
    @Override
    public SchemeMapping copy() {
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final FunctionalSchemeMapping that = (FunctionalSchemeMapping)o;
        return this.function.equals(that.function) && this.validRange.equals((Object)that.validRange);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.function, this.validRange);
    }
}
