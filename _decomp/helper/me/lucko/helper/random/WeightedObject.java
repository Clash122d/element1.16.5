// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.random;

import java.util.Objects;
import com.google.common.base.Preconditions;
import javax.annotation.Nonnull;

public final class WeightedObject<T> implements Weighted
{
    private final T object;
    private final double weight;
    
    @Nonnull
    public static <T> WeightedObject<T> of(@Nonnull final T object, final double weight) {
        return new WeightedObject<T>(object, weight);
    }
    
    private WeightedObject(final T object, final double weight) {
        Preconditions.checkArgument(weight >= 0.0, (Object)"weight cannot be negative");
        this.object = Objects.requireNonNull(object, "object");
        this.weight = weight;
    }
    
    @Nonnull
    public T get() {
        return this.object;
    }
    
    @Override
    public double getWeight() {
        return this.weight;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof WeightedObject)) {
            return false;
        }
        final WeightedObject other = (WeightedObject)o;
        return this.object.equals(other.object) && Double.compare(this.getWeight(), other.getWeight()) == 0;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.object.hashCode();
        result = result * 59 + (int)(Double.doubleToLongBits(this.getWeight()) >>> 32 ^ Double.doubleToLongBits(this.getWeight()));
        return result;
    }
    
    @Override
    public String toString() {
        return "WeightedObject(object=" + this.object + ", weight=" + this.getWeight() + ")";
    }
}
