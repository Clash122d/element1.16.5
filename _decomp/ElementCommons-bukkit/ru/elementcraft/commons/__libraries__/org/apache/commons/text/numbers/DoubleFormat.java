// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.numbers;

import java.util.Objects;
import java.text.DecimalFormatSymbols;
import java.util.function.Supplier;
import java.util.function.DoubleFunction;
import java.util.function.Function;

public enum DoubleFormat
{
    PLAIN((Function<Builder, DoubleFunction<String>>)PlainDoubleFormat::new), 
    SCIENTIFIC((Function<Builder, DoubleFunction<String>>)ScientificDoubleFormat::new), 
    ENGINEERING((Function<Builder, DoubleFunction<String>>)EngineeringDoubleFormat::new), 
    MIXED((Function<Builder, DoubleFunction<String>>)MixedDoubleFormat::new);
    
    private final Function<Builder, DoubleFunction<String>> factory;
    
    private DoubleFormat(final Function<Builder, DoubleFunction<String>> factory) {
        this.factory = factory;
    }
    
    public Builder builder() {
        return new Builder((Function)this.factory);
    }
    
    private abstract static class AbstractDoubleFormat implements DoubleFunction<String>, ParsedDecimal.FormatOptions
    {
        private final int maxPrecision;
        private final int minDecimalExponent;
        private final String positiveInfinity;
        private final String negativeInfinity;
        private final String nan;
        private final boolean fractionPlaceholder;
        private final boolean signedZero;
        private final char[] digits;
        private final char decimalSeparator;
        private final char groupingSeparator;
        private final boolean groupThousands;
        private final char minusSign;
        private final char[] exponentSeparatorChars;
        private final boolean alwaysIncludeExponent;
        
        AbstractDoubleFormat(final Builder builder) {
            this.maxPrecision = builder.maxPrecision;
            this.minDecimalExponent = builder.minDecimalExponent;
            this.positiveInfinity = builder.infinity;
            this.negativeInfinity = builder.minusSign + builder.infinity;
            this.nan = builder.nan;
            this.fractionPlaceholder = builder.fractionPlaceholder;
            this.signedZero = builder.signedZero;
            this.digits = builder.digits.toCharArray();
            this.decimalSeparator = builder.decimalSeparator;
            this.groupingSeparator = builder.groupingSeparator;
            this.groupThousands = builder.groupThousands;
            this.minusSign = builder.minusSign;
            this.exponentSeparatorChars = builder.exponentSeparator.toCharArray();
            this.alwaysIncludeExponent = builder.alwaysIncludeExponent;
        }
        
        @Override
        public String apply(final double d) {
            if (Double.isFinite(d)) {
                return this.applyFinite(d);
            }
            if (Double.isInfinite(d)) {
                return (d > 0.0) ? this.positiveInfinity : this.negativeInfinity;
            }
            return this.nan;
        }
        
        private String applyFinite(final double d) {
            final ParsedDecimal n = ParsedDecimal.from(d);
            int roundExponent = Math.max(n.getExponent(), this.minDecimalExponent);
            if (this.maxPrecision > 0) {
                roundExponent = Math.max(n.getScientificExponent() - this.maxPrecision + 1, roundExponent);
            }
            n.round(roundExponent);
            return this.applyFiniteInternal(n);
        }
        
        protected abstract String applyFiniteInternal(final ParsedDecimal p0);
        
        @Override
        public char getDecimalSeparator() {
            return this.decimalSeparator;
        }
        
        @Override
        public char[] getDigits() {
            return this.digits;
        }
        
        @Override
        public char[] getExponentSeparatorChars() {
            return this.exponentSeparatorChars;
        }
        
        @Override
        public char getGroupingSeparator() {
            return this.groupingSeparator;
        }
        
        @Override
        public char getMinusSign() {
            return this.minusSign;
        }
        
        @Override
        public boolean isAlwaysIncludeExponent() {
            return this.alwaysIncludeExponent;
        }
        
        @Override
        public boolean isGroupThousands() {
            return this.groupThousands;
        }
        
        @Override
        public boolean isIncludeFractionPlaceholder() {
            return this.fractionPlaceholder;
        }
        
        @Override
        public boolean isSignedZero() {
            return this.signedZero;
        }
    }
    
    public static final class Builder implements Supplier<DoubleFunction<String>>
    {
        private static final int DEFAULT_PLAIN_FORMAT_MAX_DECIMAL_EXPONENT = 6;
        private static final int DEFAULT_PLAIN_FORMAT_MIN_DECIMAL_EXPONENT = -3;
        private static final String DEFAULT_DECIMAL_DIGITS = "0123456789";
        private final Function<Builder, DoubleFunction<String>> factory;
        private int maxPrecision;
        private int minDecimalExponent;
        private int plainFormatMaxDecimalExponent;
        private int plainFormatMinDecimalExponent;
        private String infinity;
        private String nan;
        private boolean fractionPlaceholder;
        private boolean signedZero;
        private String digits;
        private char decimalSeparator;
        private char groupingSeparator;
        private boolean groupThousands;
        private char minusSign;
        private String exponentSeparator;
        private boolean alwaysIncludeExponent;
        
        private static String getDigitString(final DecimalFormatSymbols symbols) {
            final int zeroDelta = symbols.getZeroDigit() - "0123456789".charAt(0);
            final char[] digitChars = new char["0123456789".length()];
            for (int i = 0; i < "0123456789".length(); ++i) {
                digitChars[i] = (char)("0123456789".charAt(i) + zeroDelta);
            }
            return String.valueOf(digitChars);
        }
        
        private Builder(final Function<Builder, DoubleFunction<String>> factory) {
            this.minDecimalExponent = Integer.MIN_VALUE;
            this.plainFormatMaxDecimalExponent = 6;
            this.plainFormatMinDecimalExponent = -3;
            this.infinity = "Infinity";
            this.nan = "NaN";
            this.fractionPlaceholder = true;
            this.signedZero = true;
            this.digits = "0123456789";
            this.decimalSeparator = '.';
            this.groupingSeparator = ',';
            this.minusSign = '-';
            this.exponentSeparator = "E";
            this.factory = factory;
        }
        
        public Builder allowSignedZero(final boolean signedZero) {
            this.signedZero = signedZero;
            return this;
        }
        
        public Builder alwaysIncludeExponent(final boolean alwaysIncludeExponent) {
            this.alwaysIncludeExponent = alwaysIncludeExponent;
            return this;
        }
        
        @Deprecated
        public DoubleFunction<String> build() {
            return this.get();
        }
        
        public Builder decimalSeparator(final char decimalSeparator) {
            this.decimalSeparator = decimalSeparator;
            return this;
        }
        
        public Builder digits(final String digits) {
            Objects.requireNonNull(digits, "digits");
            if (digits.length() != "0123456789".length()) {
                throw new IllegalArgumentException("Digits string must contain exactly " + "0123456789".length() + " characters.");
            }
            this.digits = digits;
            return this;
        }
        
        public Builder exponentSeparator(final String exponentSeparator) {
            this.exponentSeparator = Objects.requireNonNull(exponentSeparator, "exponentSeparator");
            return this;
        }
        
        public Builder formatSymbols(final DecimalFormatSymbols symbols) {
            Objects.requireNonNull(symbols, "symbols");
            return this.digits(getDigitString(symbols)).decimalSeparator(symbols.getDecimalSeparator()).groupingSeparator(symbols.getGroupingSeparator()).minusSign(symbols.getMinusSign()).exponentSeparator(symbols.getExponentSeparator()).infinity(symbols.getInfinity()).nan(symbols.getNaN());
        }
        
        @Override
        public DoubleFunction<String> get() {
            return this.factory.apply(this);
        }
        
        public Builder groupingSeparator(final char groupingSeparator) {
            this.groupingSeparator = groupingSeparator;
            return this;
        }
        
        public Builder groupThousands(final boolean groupThousands) {
            this.groupThousands = groupThousands;
            return this;
        }
        
        public Builder includeFractionPlaceholder(final boolean fractionPlaceholder) {
            this.fractionPlaceholder = fractionPlaceholder;
            return this;
        }
        
        public Builder infinity(final String infinity) {
            this.infinity = Objects.requireNonNull(infinity, "infinity");
            return this;
        }
        
        public Builder maxPrecision(final int maxPrecision) {
            this.maxPrecision = maxPrecision;
            return this;
        }
        
        public Builder minDecimalExponent(final int minDecimalExponent) {
            this.minDecimalExponent = minDecimalExponent;
            return this;
        }
        
        public Builder minusSign(final char minusSign) {
            this.minusSign = minusSign;
            return this;
        }
        
        public Builder nan(final String nan) {
            this.nan = Objects.requireNonNull(nan, "nan");
            return this;
        }
        
        public Builder plainFormatMaxDecimalExponent(final int plainFormatMaxDecimalExponent) {
            this.plainFormatMaxDecimalExponent = plainFormatMaxDecimalExponent;
            return this;
        }
        
        public Builder plainFormatMinDecimalExponent(final int plainFormatMinDecimalExponent) {
            this.plainFormatMinDecimalExponent = plainFormatMinDecimalExponent;
            return this;
        }
    }
    
    private static final class EngineeringDoubleFormat extends AbstractDoubleFormat
    {
        EngineeringDoubleFormat(final Builder builder) {
            super(builder);
        }
        
        public String applyFiniteInternal(final ParsedDecimal val) {
            return val.toEngineeringString(this);
        }
    }
    
    private static final class MixedDoubleFormat extends AbstractDoubleFormat
    {
        private final int plainMaxExponent;
        private final int plainMinExponent;
        
        MixedDoubleFormat(final Builder builder) {
            super(builder);
            this.plainMaxExponent = builder.plainFormatMaxDecimalExponent;
            this.plainMinExponent = builder.plainFormatMinDecimalExponent;
        }
        
        @Override
        protected String applyFiniteInternal(final ParsedDecimal val) {
            final int sciExp = val.getScientificExponent();
            if (sciExp <= this.plainMaxExponent && sciExp >= this.plainMinExponent) {
                return val.toPlainString(this);
            }
            return val.toScientificString(this);
        }
    }
    
    private static final class PlainDoubleFormat extends AbstractDoubleFormat
    {
        PlainDoubleFormat(final Builder builder) {
            super(builder);
        }
        
        @Override
        protected String applyFiniteInternal(final ParsedDecimal val) {
            return val.toPlainString(this);
        }
    }
    
    private static final class ScientificDoubleFormat extends AbstractDoubleFormat
    {
        ScientificDoubleFormat(final Builder builder) {
            super(builder);
        }
        
        public String applyFiniteInternal(final ParsedDecimal val) {
            return val.toScientificString(this);
        }
    }
}
