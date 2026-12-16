// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command.amount;

@FunctionalInterface
public interface AmountValidator
{
    public static final AmountValidator NONE = length -> true;
    public static final AmountValidator POSITIVE = length -> length > 0;
    public static final AmountValidator POSITIVE_OR_ZERO = length -> length >= 0;
    public static final AmountValidator NEGATIVE = length -> length < 0;
    public static final AmountValidator NEGATIVE_OR_ZERO = length -> length <= 0;
    
    boolean valid(final int p0);
    
    default AmountValidator none() {
        return AmountValidator.NONE;
    }
    
    default AmountValidator positive() {
        return AmountValidator.POSITIVE;
    }
    
    default AmountValidator positiveOrZero() {
        return AmountValidator.POSITIVE_OR_ZERO;
    }
    
    default AmountValidator negative() {
        return AmountValidator.NEGATIVE;
    }
    
    default AmountValidator negativeOrZero() {
        return AmountValidator.NEGATIVE_OR_ZERO;
    }
    
    default AmountValidator min(final int min) {
        return this.and(length -> length >= min);
    }
    
    default AmountValidator max(final int max) {
        return this.and(length -> length <= max);
    }
    
    default AmountValidator required(final int required) {
        return length -> length == required;
    }
    
    default AmountValidator and(final AmountValidator validator) {
        if (this.equals(AmountValidator.NONE)) {
            return validator;
        }
        return length -> this.valid(length) && validator.valid(length);
    }
    
    default AmountValidator and(final int value) {
        return this.and(this.required(value));
    }
    
    default AmountValidator or(final AmountValidator validator) {
        if (this.equals(AmountValidator.NONE)) {
            return validator;
        }
        return length -> this.valid(length) || validator.valid(length);
    }
    
    default AmountValidator or(final int value) {
        return this.or(this.required(value));
    }
}
