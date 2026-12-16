// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.function;

import java.util.OptionalDouble;
import java.util.OptionalLong;
import java.util.OptionalInt;
import java.util.Optional;
import javax.annotation.Nullable;
import java.text.ParseException;
import java.text.NumberFormat;
import java.util.Objects;
import javax.annotation.Nonnull;

public final class Numbers
{
    @Nullable
    public static Number parseNullable(@Nonnull final String s) {
        Objects.requireNonNull(s);
        try {
            return NumberFormat.getInstance().parse(s);
        }
        catch (final ParseException e) {
            return null;
        }
    }
    
    @Nonnull
    public static Optional<Number> parse(@Nonnull final String s) {
        return Optional.ofNullable(parseNullable(s));
    }
    
    @Nullable
    public static Integer parseIntegerNullable(@Nonnull final String s) {
        Objects.requireNonNull(s);
        try {
            return Integer.parseInt(s);
        }
        catch (final NumberFormatException e) {
            return null;
        }
    }
    
    @Nonnull
    public static Optional<Integer> parseIntegerOpt(@Nonnull final String s) {
        return Optional.ofNullable(parseIntegerNullable(s));
    }
    
    @Nonnull
    public static OptionalInt parseInteger(@Nonnull final String s) {
        try {
            return OptionalInt.of(Integer.parseInt(s));
        }
        catch (final NumberFormatException e) {
            return OptionalInt.empty();
        }
    }
    
    @Nullable
    public static Long parseLongNullable(@Nonnull final String s) {
        Objects.requireNonNull(s);
        try {
            return Long.parseLong(s);
        }
        catch (final NumberFormatException e) {
            return null;
        }
    }
    
    @Nonnull
    public static Optional<Long> parseLongOpt(@Nonnull final String s) {
        return Optional.ofNullable(parseLongNullable(s));
    }
    
    @Nonnull
    public static OptionalLong parseLong(@Nonnull final String s) {
        try {
            return OptionalLong.of(Long.parseLong(s));
        }
        catch (final NumberFormatException e) {
            return OptionalLong.empty();
        }
    }
    
    @Nullable
    public static Float parseFloatNullable(@Nonnull final String s) {
        Objects.requireNonNull(s);
        try {
            return Float.parseFloat(s);
        }
        catch (final NumberFormatException e) {
            return null;
        }
    }
    
    @Nonnull
    public static Optional<Float> parseFloatOpt(@Nonnull final String s) {
        return Optional.ofNullable(parseFloatNullable(s));
    }
    
    @Nonnull
    public static OptionalDouble parseFloat(@Nonnull final String s) {
        try {
            return OptionalDouble.of(Float.parseFloat(s));
        }
        catch (final NumberFormatException e) {
            return OptionalDouble.empty();
        }
    }
    
    @Nullable
    public static Double parseDoubleNullable(@Nonnull final String s) {
        Objects.requireNonNull(s);
        try {
            return Double.parseDouble(s);
        }
        catch (final NumberFormatException e) {
            return null;
        }
    }
    
    @Nonnull
    public static Optional<Double> parseDoubleOpt(@Nonnull final String s) {
        return Optional.ofNullable(parseDoubleNullable(s));
    }
    
    @Nonnull
    public static OptionalDouble parseDouble(@Nonnull final String s) {
        try {
            return OptionalDouble.of(Double.parseDouble(s));
        }
        catch (final NumberFormatException e) {
            return OptionalDouble.empty();
        }
    }
    
    @Nullable
    public static Byte parseByteNullable(@Nonnull final String s) {
        Objects.requireNonNull(s);
        try {
            return Byte.parseByte(s);
        }
        catch (final NumberFormatException e) {
            return null;
        }
    }
    
    @Nonnull
    public static Optional<Byte> parseByteOpt(@Nonnull final String s) {
        return Optional.ofNullable(parseByteNullable(s));
    }
    
    private Numbers() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
}
