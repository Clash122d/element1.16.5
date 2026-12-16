// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public final class ApproximationBounds<T>
{
    private final T lower;
    private final T upper;
    
    public ApproximationBounds(final T lower, final T upper) {
        this.lower = lower;
        this.upper = upper;
    }
    
    public final T getLower() {
        return this.lower;
    }
    
    public final T getUpper() {
        return this.upper;
    }
    
    public final T component1() {
        return this.lower;
    }
    
    public final T component2() {
        return this.upper;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ApproximationBounds(lower=" + this.lower + ", upper=" + this.upper + ')';
    }
    
    @Override
    public int hashCode() {
        int result = (this.lower == null) ? 0 : this.lower.hashCode();
        result = result * 31 + ((this.upper == null) ? 0 : this.upper.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApproximationBounds)) {
            return false;
        }
        final ApproximationBounds approximationBounds = (ApproximationBounds)other;
        return Intrinsics.areEqual(this.lower, approximationBounds.lower) && Intrinsics.areEqual(this.upper, approximationBounds.upper);
    }
}
