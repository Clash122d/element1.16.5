// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.numbers;

final class ParsedDecimal
{
    private static final char MINUS_CHAR = '-';
    private static final char DECIMAL_SEP_CHAR = '.';
    private static final char EXPONENT_CHAR = 'E';
    private static final char ZERO_CHAR = '0';
    private static final int THOUSANDS_GROUP_SIZE = 3;
    private static final int DECIMAL_RADIX = 10;
    private static final int ROUND_CENTER = 5;
    private static final int ENG_EXPONENT_MOD = 3;
    final boolean negative;
    final int[] digits;
    int digitCount;
    int exponent;
    private char[] outputChars;
    private int outputIdx;
    
    private static int digitValue(final char ch) {
        return ch - '0';
    }
    
    public static ParsedDecimal from(final double d) {
        if (!Double.isFinite(d)) {
            throw new IllegalArgumentException("Double is not finite");
        }
        final char[] strChars = Double.toString(d).toCharArray();
        final int digitStartIdx;
        final boolean negative = (digitStartIdx = ((strChars[0] == '-') ? 1 : 0)) != 0;
        final int[] digits = new int[strChars.length - digitStartIdx - 1];
        boolean foundDecimalPoint = false;
        int digitCount = 0;
        int significantDigitCount = 0;
        int decimalPos = 0;
        int i;
        for (i = digitStartIdx; i < strChars.length; ++i) {
            final char ch = strChars[i];
            if (ch == '.') {
                foundDecimalPoint = true;
                decimalPos = digitCount;
            }
            else {
                if (ch == 'E') {
                    break;
                }
                if (ch != '0' || digitCount > 0) {
                    final int val = digitValue(ch);
                    if ((digits[digitCount++] = val) > 0) {
                        significantDigitCount = digitCount;
                    }
                }
                else if (foundDecimalPoint) {
                    --decimalPos;
                }
            }
        }
        if (digitCount > 0) {
            final int explicitExponent = (i < strChars.length) ? parseExponent(strChars, i + 1) : 0;
            final int exponent = explicitExponent + decimalPos - significantDigitCount;
            return new ParsedDecimal(negative, digits, significantDigitCount, exponent);
        }
        return new ParsedDecimal(negative, new int[] { 0 }, 1, 0);
    }
    
    private static int parseExponent(final char[] chars, final int start) {
        int i = start;
        final boolean neg = chars[i] == '-';
        if (neg) {
            ++i;
        }
        int exp = 0;
        while (i < chars.length) {
            exp = exp * 10 + digitValue(chars[i]);
            ++i;
        }
        return neg ? (-exp) : exp;
    }
    
    private ParsedDecimal(final boolean negative, final int[] digits, final int digitCount, final int exponent) {
        this.negative = negative;
        this.digits = digits;
        this.digitCount = digitCount;
        this.exponent = exponent;
    }
    
    private void append(final char ch) {
        this.outputChars[this.outputIdx++] = ch;
    }
    
    private void append(final char[] chars) {
        for (final char c : chars) {
            this.append(c);
        }
    }
    
    private void appendFraction(final int zeroCount, final int startIdx, final FormatOptions opts) {
        final char[] localizedDigits = opts.getDigits();
        final char localizedZero = localizedDigits[0];
        if (startIdx < this.digitCount) {
            this.append(opts.getDecimalSeparator());
            for (int i = 0; i < zeroCount; ++i) {
                this.append(localizedZero);
            }
            for (int i = startIdx; i < this.digitCount; ++i) {
                this.appendLocalizedDigit(this.digits[i], localizedDigits);
            }
        }
        else if (opts.isIncludeFractionPlaceholder()) {
            this.append(opts.getDecimalSeparator());
            this.append(localizedZero);
        }
    }
    
    private void appendLocalizedDigit(final int n, final char[] digitChars) {
        this.append(digitChars[n]);
    }
    
    private int appendWhole(final int wholeCount, final FormatOptions opts) {
        if (this.shouldIncludeMinus(opts)) {
            this.append(opts.getMinusSign());
        }
        final char[] localizedDigits = opts.getDigits();
        final char localizedZero = localizedDigits[0];
        final int significantDigitCount = Math.max(0, Math.min(wholeCount, this.digitCount));
        if (significantDigitCount > 0) {
            int i;
            for (i = 0; i < significantDigitCount; ++i) {
                this.appendLocalizedDigit(this.digits[i], localizedDigits);
            }
            while (i < wholeCount) {
                this.append(localizedZero);
                ++i;
            }
        }
        else {
            this.append(localizedZero);
        }
        return significantDigitCount;
    }
    
    private int appendWholeGrouped(final int wholeCount, final FormatOptions opts) {
        if (this.shouldIncludeMinus(opts)) {
            this.append(opts.getMinusSign());
        }
        final char[] localizedDigits = opts.getDigits();
        final char localizedZero = localizedDigits[0];
        final char groupingChar = opts.getGroupingSeparator();
        final int appendCount = Math.max(0, Math.min(wholeCount, this.digitCount));
        if (appendCount > 0) {
            int pos;
            int i;
            for (pos = wholeCount, i = 0; i < appendCount; ++i, --pos) {
                this.appendLocalizedDigit(this.digits[i], localizedDigits);
                if (this.requiresGroupingSeparatorAfterPosition(pos)) {
                    this.append(groupingChar);
                }
            }
            while (i < wholeCount) {
                this.append(localizedZero);
                if (this.requiresGroupingSeparatorAfterPosition(pos)) {
                    this.append(groupingChar);
                }
                ++i;
                --pos;
            }
        }
        else {
            this.append(localizedZero);
        }
        return appendCount;
    }
    
    private int getDigitStringSize(final int decimalPos, final FormatOptions opts) {
        int size = this.digitCount;
        if (this.shouldIncludeMinus(opts)) {
            ++size;
        }
        if (decimalPos < 1) {
            size += 2 + Math.abs(decimalPos);
        }
        else if (decimalPos >= this.digitCount) {
            size += decimalPos - this.digitCount;
            if (opts.isIncludeFractionPlaceholder()) {
                size += 2;
            }
        }
        else {
            ++size;
        }
        return size;
    }
    
    public int getExponent() {
        return this.exponent;
    }
    
    private int getPlainStringSize(final int decimalPos, final FormatOptions opts) {
        int size = this.getDigitStringSize(decimalPos, opts);
        if (opts.isGroupThousands() && decimalPos > 0) {
            size += (decimalPos - 1) / 3;
        }
        return size;
    }
    
    public int getScientificExponent() {
        return this.digitCount + this.exponent - 1;
    }
    
    boolean isZero() {
        return this.digits[0] == 0;
    }
    
    public void maxPrecision(final int precision) {
        if (precision > 0 && precision < this.digitCount) {
            if (this.shouldRoundUp(precision)) {
                this.roundUp(precision);
            }
            else {
                this.truncate(precision);
            }
        }
    }
    
    private String outputString() {
        final String str = String.valueOf(this.outputChars);
        this.outputChars = null;
        return str;
    }
    
    private void prepareOutput(final int size) {
        this.outputChars = new char[size];
        this.outputIdx = 0;
    }
    
    private boolean requiresGroupingSeparatorAfterPosition(final int pos) {
        return pos > 1 && pos % 3 == 1;
    }
    
    public void round(final int roundExponent) {
        if (roundExponent > this.exponent) {
            final int max = this.digitCount + this.exponent;
            if (roundExponent < max) {
                this.maxPrecision(max - roundExponent);
            }
            else if (roundExponent == max && this.shouldRoundUp(0)) {
                this.setSingleDigitValue(1, roundExponent);
            }
            else {
                this.setSingleDigitValue(0, 0);
            }
        }
    }
    
    private void roundUp(final int count) {
        int removedDigits = this.digitCount - count;
        int i;
        for (i = count - 1; i >= 0; --i) {
            final int d = this.digits[i] + 1;
            if (d < 10) {
                this.digits[i] = d;
                break;
            }
            ++removedDigits;
        }
        if (i < 0) {
            this.setSingleDigitValue(1, this.exponent + removedDigits);
        }
        else {
            this.truncate(this.digitCount - removedDigits);
        }
    }
    
    private void setSingleDigitValue(final int digit, final int newExponent) {
        this.digits[0] = digit;
        this.digitCount = 1;
        this.exponent = newExponent;
    }
    
    private boolean shouldIncludeExponent(final int targetExponent, final FormatOptions opts) {
        return targetExponent != 0 || opts.isAlwaysIncludeExponent();
    }
    
    private boolean shouldIncludeMinus(final FormatOptions opts) {
        return this.negative && (opts.isSignedZero() || !this.isZero());
    }
    
    private boolean shouldRoundUp(final int count) {
        final int digitAfterLast = this.digits[count];
        return digitAfterLast > 5 || (digitAfterLast == 5 && (count < this.digitCount - 1 || this.digits[count - 1] % 2 != 0));
    }
    
    public String toEngineeringString(final FormatOptions opts) {
        final int decimalPos = 1 + Math.floorMod(this.getScientificExponent(), 3);
        return this.toScientificString(decimalPos, opts);
    }
    
    public String toPlainString(final FormatOptions opts) {
        final int decimalPos = this.digitCount + this.exponent;
        final int fractionZeroCount = (decimalPos < 1) ? Math.abs(decimalPos) : 0;
        this.prepareOutput(this.getPlainStringSize(decimalPos, opts));
        final int fractionStartIdx = opts.isGroupThousands() ? this.appendWholeGrouped(decimalPos, opts) : this.appendWhole(decimalPos, opts);
        this.appendFraction(fractionZeroCount, fractionStartIdx, opts);
        return this.outputString();
    }
    
    public String toScientificString(final FormatOptions opts) {
        return this.toScientificString(1, opts);
    }
    
    private String toScientificString(final int decimalPos, final FormatOptions opts) {
        final int targetExponent = this.digitCount + this.exponent - decimalPos;
        final int absTargetExponent = Math.abs(targetExponent);
        final boolean includeExponent = this.shouldIncludeExponent(targetExponent, opts);
        final boolean negativeExponent = targetExponent < 0;
        int size = this.getDigitStringSize(decimalPos, opts);
        int exponentDigitCount = 0;
        if (includeExponent) {
            exponentDigitCount = ((absTargetExponent > 0) ? ((int)Math.floor(Math.log10(absTargetExponent)) + 1) : 1);
            size += opts.getExponentSeparatorChars().length + exponentDigitCount;
            if (negativeExponent) {
                ++size;
            }
        }
        this.prepareOutput(size);
        final int fractionStartIdx = this.appendWhole(decimalPos, opts);
        this.appendFraction(0, fractionStartIdx, opts);
        if (includeExponent) {
            this.append(opts.getExponentSeparatorChars());
            if (negativeExponent) {
                this.append(opts.getMinusSign());
            }
            final char[] localizedDigits = opts.getDigits();
            int rem = absTargetExponent;
            for (int i = size - 1; i >= this.outputIdx; --i) {
                this.outputChars[i] = localizedDigits[rem % 10];
                rem /= 10;
            }
            this.outputIdx = size;
        }
        return this.outputString();
    }
    
    private void truncate(final int count) {
        int nonZeroCount = count;
        for (int i = count - 1; i > 0 && this.digits[i] == 0; --i) {
            --nonZeroCount;
        }
        this.exponent += this.digitCount - nonZeroCount;
        this.digitCount = nonZeroCount;
    }
    
    interface FormatOptions
    {
        char getDecimalSeparator();
        
        char[] getDigits();
        
        char[] getExponentSeparatorChars();
        
        char getGroupingSeparator();
        
        char getMinusSign();
        
        boolean isAlwaysIncludeExponent();
        
        boolean isGroupThousands();
        
        boolean isIncludeFractionPlaceholder();
        
        boolean isSignedZero();
    }
}
