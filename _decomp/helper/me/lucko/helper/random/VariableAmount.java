// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.random;

import com.flowpowered.math.GenericMath;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Random;
import javax.annotation.Nonnull;

@FunctionalInterface
public interface VariableAmount
{
    @Nonnull
    default VariableAmount fixed(final double value) {
        return new Fixed(value);
    }
    
    @Nonnull
    default VariableAmount range(final double min, final double max) {
        return new BaseAndAddition(min, fixed(max - min));
    }
    
    @Nonnull
    default VariableAmount baseWithVariance(final double base, final double variance) {
        return new BaseAndVariance(base, fixed(variance));
    }
    
    @Nonnull
    default VariableAmount baseWithVariance(final double base, @Nonnull final VariableAmount variance) {
        return new BaseAndVariance(base, variance);
    }
    
    @Nonnull
    default VariableAmount baseWithRandomAddition(final double base, final double addition) {
        return new BaseAndAddition(base, fixed(addition));
    }
    
    @Nonnull
    default VariableAmount baseWithRandomAddition(final double base, @Nonnull final VariableAmount addition) {
        return new BaseAndAddition(base, addition);
    }
    
    @Nonnull
    default VariableAmount baseWithOptionalVariance(final double base, final double variance, final double chance) {
        return new OptionalAmount(base, chance, baseWithVariance(base, variance));
    }
    
    @Nonnull
    default VariableAmount baseWithOptionalVariance(final double base, @Nonnull final VariableAmount variance, final double chance) {
        return new OptionalAmount(base, chance, baseWithVariance(base, variance));
    }
    
    @Nonnull
    default VariableAmount baseWithOptionalAddition(final double base, final double addition, final double chance) {
        return new OptionalAmount(base, chance, baseWithRandomAddition(base, addition));
    }
    
    @Nonnull
    default VariableAmount baseWithOptionalAddition(final double base, @Nonnull final VariableAmount addition, final double chance) {
        return new OptionalAmount(base, chance, baseWithRandomAddition(base, addition));
    }
    
    double getAmount(@Nonnull final Random p0);
    
    default double getAmount() {
        return this.getAmount(ThreadLocalRandom.current());
    }
    
    default int getFlooredAmount(@Nonnull final Random random) {
        return GenericMath.floor(this.getAmount(random));
    }
    
    default int getFlooredAmount() {
        return GenericMath.floor(this.getAmount());
    }
    
    public static final class Fixed implements VariableAmount
    {
        private final double amount;
        
        private Fixed(final double amount) {
            this.amount = amount;
        }
        
        @Override
        public double getAmount(@Nonnull final Random random) {
            return this.amount;
        }
        
        @Override
        public String toString() {
            return "VariableAmount.Fixed(amount=" + this.getAmount() + ")";
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof Fixed)) {
                return false;
            }
            final Fixed other = (Fixed)o;
            return Double.compare(this.amount, other.amount) == 0;
        }
        
        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * 59 + (int)(Double.doubleToLongBits(this.amount) >>> 32 ^ Double.doubleToLongBits(this.amount));
            return result;
        }
    }
    
    public static final class BaseAndVariance implements VariableAmount
    {
        private final double base;
        private final VariableAmount variance;
        
        private BaseAndVariance(final double base, @Nonnull final VariableAmount variance) {
            this.base = base;
            this.variance = variance;
        }
        
        @Override
        public double getAmount(@Nonnull final Random random) {
            final double var = this.variance.getAmount(random);
            return this.base + random.nextDouble() * var * 2.0 - var;
        }
        
        @Override
        public String toString() {
            return "VariableAmount.BaseAndVariance(base=" + this.base + ", variance=" + this.variance + ")";
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof BaseAndVariance)) {
                return false;
            }
            final BaseAndVariance other = (BaseAndVariance)o;
            return Double.compare(this.base, other.base) == 0 && this.variance.equals(other.variance);
        }
        
        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * 59 + (int)(Double.doubleToLongBits(this.base) >>> 32 ^ Double.doubleToLongBits(this.base));
            result = result * 59 + this.variance.hashCode();
            return result;
        }
    }
    
    public static final class BaseAndAddition implements VariableAmount
    {
        private final double base;
        private final VariableAmount addition;
        
        private BaseAndAddition(final double base, final VariableAmount addition) {
            this.base = base;
            this.addition = addition;
        }
        
        @Override
        public double getAmount(@Nonnull final Random random) {
            return this.base + random.nextDouble() * this.addition.getAmount(random);
        }
        
        @Override
        public String toString() {
            return "VariableAmount.BaseAndAddition(base=" + this.base + ", addition=" + this.addition + ")";
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof BaseAndAddition)) {
                return false;
            }
            final BaseAndAddition other = (BaseAndAddition)o;
            return Double.compare(this.base, other.base) == 0 && this.addition.equals(other.addition);
        }
        
        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * 59 + (int)(Double.doubleToLongBits(this.base) >>> 32 ^ Double.doubleToLongBits(this.base));
            result = result * 59 + this.addition.hashCode();
            return result;
        }
    }
    
    public static final class OptionalAmount implements VariableAmount
    {
        private final double base;
        private final double chance;
        private final VariableAmount inner;
        
        OptionalAmount(final double base, final double chance, final VariableAmount inner) {
            this.base = base;
            this.chance = chance;
            this.inner = inner;
        }
        
        @Override
        public double getAmount(@Nonnull final Random random) {
            if (random.nextDouble() < this.chance) {
                return this.inner.getAmount(random);
            }
            return this.base;
        }
        
        @Override
        public String toString() {
            return "VariableAmount.OptionalAmount(base=" + this.base + ", chance=" + this.chance + ", inner=" + this.inner + ")";
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof OptionalAmount)) {
                return false;
            }
            final OptionalAmount other = (OptionalAmount)o;
            return Double.compare(this.base, other.base) == 0 && Double.compare(this.chance, other.chance) == 0 && this.inner.equals(other.inner);
        }
        
        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * 59 + (int)(Double.doubleToLongBits(this.base) >>> 32 ^ Double.doubleToLongBits(this.base));
            result = result * 59 + (int)(Double.doubleToLongBits(this.chance) >>> 32 ^ Double.doubleToLongBits(this.chance));
            result = result * 59 + this.inner.hashCode();
            return result;
        }
    }
}
