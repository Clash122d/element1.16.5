// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.math;

import java.math.BigInteger;
import org.apache.commons.lang3.Validate;

public final class Fraction extends Number implements Comparable<Fraction>
{
    private static final long serialVersionUID = 65382027393090L;
    public static final Fraction ZERO;
    public static final Fraction ONE;
    public static final Fraction ONE_HALF;
    public static final Fraction ONE_THIRD;
    public static final Fraction TWO_THIRDS;
    public static final Fraction ONE_QUARTER;
    public static final Fraction TWO_QUARTERS;
    public static final Fraction THREE_QUARTERS;
    public static final Fraction ONE_FIFTH;
    public static final Fraction TWO_FIFTHS;
    public static final Fraction THREE_FIFTHS;
    public static final Fraction FOUR_FIFTHS;
    private final int numerator;
    private final int denominator;
    private transient int hashCode;
    private transient String toString;
    private transient String toProperString;
    
    private Fraction(final int numerator, final int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
    }
    
    public static Fraction getFraction(int n, int n2) {
        if (n2 == 0) {
            throw new ArithmeticException("The denominator must not be zero");
        }
        if (n2 < 0) {
            if (n == Integer.MIN_VALUE || n2 == Integer.MIN_VALUE) {
                throw new ArithmeticException("overflow: can't negate");
            }
            n = -n;
            n2 = -n2;
        }
        return new Fraction(n, n2);
    }
    
    public static Fraction getFraction(final int n, final int n2, final int n3) {
        if (n3 == 0) {
            throw new ArithmeticException("The denominator must not be zero");
        }
        if (n3 < 0) {
            throw new ArithmeticException("The denominator must not be negative");
        }
        if (n2 < 0) {
            throw new ArithmeticException("The numerator must not be negative");
        }
        long n4;
        if (n < 0) {
            n4 = n * (long)n3 - n2;
        }
        else {
            n4 = n * (long)n3 + n2;
        }
        if (n4 < -2147483648L || n4 > 2147483647L) {
            throw new ArithmeticException("Numerator too large to represent as an Integer.");
        }
        return new Fraction((int)n4, n3);
    }
    
    public static Fraction getReducedFraction(int n, int n2) {
        if (n2 == 0) {
            throw new ArithmeticException("The denominator must not be zero");
        }
        if (n == 0) {
            return Fraction.ZERO;
        }
        if (n2 == Integer.MIN_VALUE && (n & 0x1) == 0x0) {
            n /= 2;
            n2 /= 2;
        }
        if (n2 < 0) {
            if (n == Integer.MIN_VALUE || n2 == Integer.MIN_VALUE) {
                throw new ArithmeticException("overflow: can't negate");
            }
            n = -n;
            n2 = -n2;
        }
        final int greatestCommonDivisor = greatestCommonDivisor(n, n2);
        n /= greatestCommonDivisor;
        n2 /= greatestCommonDivisor;
        return new Fraction(n, n2);
    }
    
    public static Fraction getFraction(double abs) {
        final int n = (abs < 0.0) ? -1 : 1;
        abs = Math.abs(abs);
        if (abs > 2.147483647E9 || Double.isNaN(abs)) {
            throw new ArithmeticException("The value must not be greater than Integer.MAX_VALUE or NaN");
        }
        final int n2 = (int)abs;
        abs -= n2;
        int n3 = 0;
        int n4 = 1;
        int n5 = 1;
        int n6 = 0;
        int n7 = (int)abs;
        double n8 = 1.0;
        double n9 = abs - n7;
        double abs2 = Double.MAX_VALUE;
        int n10 = 1;
        double n11;
        int n12;
        do {
            n11 = abs2;
            final int n13 = (int)(n8 / n9);
            final double n14 = n9;
            final double n15 = n8 - n13 * n9;
            final int n16 = n7 * n5 + n3;
            n12 = n7 * n6 + n4;
            abs2 = Math.abs(abs - n16 / (double)n12);
            n7 = n13;
            n8 = n14;
            n9 = n15;
            n3 = n5;
            n4 = n6;
            n5 = n16;
            n6 = n12;
            ++n10;
        } while (n11 > abs2 && n12 <= 10000 && n12 > 0 && n10 < 25);
        if (n10 == 25) {
            throw new ArithmeticException("Unable to convert double to fraction");
        }
        return getReducedFraction((n3 + n2 * n4) * n, n4);
    }
    
    public static Fraction getFraction(String substring) {
        Validate.notNull(substring, "str", new Object[0]);
        if (substring.indexOf(46) >= 0) {
            return getFraction(Double.parseDouble(substring));
        }
        final int index = substring.indexOf(32);
        if (index > 0) {
            final int int1 = Integer.parseInt(substring.substring(0, index));
            substring = substring.substring(index + 1);
            final int index2 = substring.indexOf(47);
            if (index2 < 0) {
                throw new NumberFormatException("The fraction could not be parsed as the format X Y/Z");
            }
            return getFraction(int1, Integer.parseInt(substring.substring(0, index2)), Integer.parseInt(substring.substring(index2 + 1)));
        }
        else {
            final int index3 = substring.indexOf(47);
            if (index3 < 0) {
                return getFraction(Integer.parseInt(substring), 1);
            }
            return getFraction(Integer.parseInt(substring.substring(0, index3)), Integer.parseInt(substring.substring(index3 + 1)));
        }
    }
    
    public int getNumerator() {
        return this.numerator;
    }
    
    public int getDenominator() {
        return this.denominator;
    }
    
    public int getProperNumerator() {
        return Math.abs(this.numerator % this.denominator);
    }
    
    public int getProperWhole() {
        return this.numerator / this.denominator;
    }
    
    @Override
    public int intValue() {
        return this.numerator / this.denominator;
    }
    
    @Override
    public long longValue() {
        return this.numerator / (long)this.denominator;
    }
    
    @Override
    public float floatValue() {
        return this.numerator / (float)this.denominator;
    }
    
    @Override
    public double doubleValue() {
        return this.numerator / (double)this.denominator;
    }
    
    public Fraction reduce() {
        if (this.numerator == 0) {
            return this.equals(Fraction.ZERO) ? this : Fraction.ZERO;
        }
        final int greatestCommonDivisor = greatestCommonDivisor(Math.abs(this.numerator), this.denominator);
        if (greatestCommonDivisor == 1) {
            return this;
        }
        return getFraction(this.numerator / greatestCommonDivisor, this.denominator / greatestCommonDivisor);
    }
    
    public Fraction invert() {
        if (this.numerator == 0) {
            throw new ArithmeticException("Unable to invert zero.");
        }
        if (this.numerator == Integer.MIN_VALUE) {
            throw new ArithmeticException("overflow: can't negate numerator");
        }
        if (this.numerator < 0) {
            return new Fraction(-this.denominator, -this.numerator);
        }
        return new Fraction(this.denominator, this.numerator);
    }
    
    public Fraction negate() {
        if (this.numerator == Integer.MIN_VALUE) {
            throw new ArithmeticException("overflow: too large to negate");
        }
        return new Fraction(-this.numerator, this.denominator);
    }
    
    public Fraction abs() {
        if (this.numerator >= 0) {
            return this;
        }
        return this.negate();
    }
    
    public Fraction pow(final int n) {
        if (n == 1) {
            return this;
        }
        if (n == 0) {
            return Fraction.ONE;
        }
        if (n < 0) {
            if (n == Integer.MIN_VALUE) {
                return this.invert().pow(2).pow(-(n / 2));
            }
            return this.invert().pow(-n);
        }
        else {
            final Fraction multiplyBy = this.multiplyBy(this);
            if (n % 2 == 0) {
                return multiplyBy.pow(n / 2);
            }
            return multiplyBy.pow(n / 2).multiplyBy(this);
        }
    }
    
    private static int greatestCommonDivisor(int n, int n2) {
        if (n == 0 || n2 == 0) {
            if (n == Integer.MIN_VALUE || n2 == Integer.MIN_VALUE) {
                throw new ArithmeticException("overflow: gcd is 2^31");
            }
            return Math.abs(n) + Math.abs(n2);
        }
        else {
            if (Math.abs(n) == 1 || Math.abs(n2) == 1) {
                return 1;
            }
            if (n > 0) {
                n = -n;
            }
            if (n2 > 0) {
                n2 = -n2;
            }
            int n3;
            for (n3 = 0; (n & 0x1) == 0x0 && (n2 & 0x1) == 0x0 && n3 < 31; n /= 2, n2 /= 2, ++n3) {}
            if (n3 == 31) {
                throw new ArithmeticException("overflow: gcd is 2^31");
            }
            int n4 = ((n & 0x1) == 0x1) ? n2 : (-(n / 2));
            while (true) {
                if ((n4 & 0x1) == 0x0) {
                    n4 /= 2;
                }
                else {
                    if (n4 > 0) {
                        n = -n4;
                    }
                    else {
                        n2 = n4;
                    }
                    n4 = (n2 - n) / 2;
                    if (n4 == 0) {
                        break;
                    }
                    continue;
                }
            }
            return -n * (1 << n3);
        }
    }
    
    private static int mulAndCheck(final int n, final int n2) {
        final long n3 = n * (long)n2;
        if (n3 < -2147483648L || n3 > 2147483647L) {
            throw new ArithmeticException("overflow: mul");
        }
        return (int)n3;
    }
    
    private static int mulPosAndCheck(final int n, final int n2) {
        final long n3 = n * (long)n2;
        if (n3 > 2147483647L) {
            throw new ArithmeticException("overflow: mulPos");
        }
        return (int)n3;
    }
    
    private static int addAndCheck(final int n, final int n2) {
        final long n3 = n + (long)n2;
        if (n3 < -2147483648L || n3 > 2147483647L) {
            throw new ArithmeticException("overflow: add");
        }
        return (int)n3;
    }
    
    private static int subAndCheck(final int n, final int n2) {
        final long n3 = n - (long)n2;
        if (n3 < -2147483648L || n3 > 2147483647L) {
            throw new ArithmeticException("overflow: add");
        }
        return (int)n3;
    }
    
    public Fraction add(final Fraction fraction) {
        return this.addSub(fraction, true);
    }
    
    public Fraction subtract(final Fraction fraction) {
        return this.addSub(fraction, false);
    }
    
    private Fraction addSub(final Fraction fraction, final boolean b) {
        Validate.notNull(fraction, "fraction", new Object[0]);
        if (this.numerator == 0) {
            return b ? fraction : fraction.negate();
        }
        if (fraction.numerator == 0) {
            return this;
        }
        final int greatestCommonDivisor = greatestCommonDivisor(this.denominator, fraction.denominator);
        if (greatestCommonDivisor == 1) {
            final int mulAndCheck = mulAndCheck(this.numerator, fraction.denominator);
            final int mulAndCheck2 = mulAndCheck(fraction.numerator, this.denominator);
            return new Fraction(b ? addAndCheck(mulAndCheck, mulAndCheck2) : subAndCheck(mulAndCheck, mulAndCheck2), mulPosAndCheck(this.denominator, fraction.denominator));
        }
        final BigInteger multiply = BigInteger.valueOf(this.numerator).multiply(BigInteger.valueOf(fraction.denominator / greatestCommonDivisor));
        final BigInteger multiply2 = BigInteger.valueOf(fraction.numerator).multiply(BigInteger.valueOf(this.denominator / greatestCommonDivisor));
        final BigInteger bigInteger = b ? multiply.add(multiply2) : multiply.subtract(multiply2);
        final int intValue = bigInteger.mod(BigInteger.valueOf(greatestCommonDivisor)).intValue();
        final int n = (intValue == 0) ? greatestCommonDivisor : greatestCommonDivisor(intValue, greatestCommonDivisor);
        final BigInteger divide = bigInteger.divide(BigInteger.valueOf(n));
        if (divide.bitLength() > 31) {
            throw new ArithmeticException("overflow: numerator too large after multiply");
        }
        return new Fraction(divide.intValue(), mulPosAndCheck(this.denominator / greatestCommonDivisor, fraction.denominator / n));
    }
    
    public Fraction multiplyBy(final Fraction fraction) {
        Validate.notNull(fraction, "fraction", new Object[0]);
        if (this.numerator == 0 || fraction.numerator == 0) {
            return Fraction.ZERO;
        }
        final int greatestCommonDivisor = greatestCommonDivisor(this.numerator, fraction.denominator);
        final int greatestCommonDivisor2 = greatestCommonDivisor(fraction.numerator, this.denominator);
        return getReducedFraction(mulAndCheck(this.numerator / greatestCommonDivisor, fraction.numerator / greatestCommonDivisor2), mulPosAndCheck(this.denominator / greatestCommonDivisor2, fraction.denominator / greatestCommonDivisor));
    }
    
    public Fraction divideBy(final Fraction fraction) {
        Validate.notNull(fraction, "fraction", new Object[0]);
        if (fraction.numerator == 0) {
            throw new ArithmeticException("The fraction to divide by must not be zero");
        }
        return this.multiplyBy(fraction.invert());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Fraction)) {
            return false;
        }
        final Fraction fraction = (Fraction)o;
        return this.getNumerator() == fraction.getNumerator() && this.getDenominator() == fraction.getDenominator();
    }
    
    @Override
    public int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = 37 * (629 + this.getNumerator()) + this.getDenominator();
        }
        return this.hashCode;
    }
    
    @Override
    public int compareTo(final Fraction fraction) {
        if (this == fraction) {
            return 0;
        }
        if (this.numerator == fraction.numerator && this.denominator == fraction.denominator) {
            return 0;
        }
        return Long.compare(this.numerator * (long)fraction.denominator, fraction.numerator * (long)this.denominator);
    }
    
    @Override
    public String toString() {
        if (this.toString == null) {
            this.toString = this.getNumerator() + "/" + this.getDenominator();
        }
        return this.toString;
    }
    
    public String toProperString() {
        if (this.toProperString == null) {
            if (this.numerator == 0) {
                this.toProperString = "0";
            }
            else if (this.numerator == this.denominator) {
                this.toProperString = "1";
            }
            else if (this.numerator == -1 * this.denominator) {
                this.toProperString = "-1";
            }
            else if (((this.numerator > 0) ? (-this.numerator) : this.numerator) < -this.denominator) {
                final int properNumerator = this.getProperNumerator();
                if (properNumerator == 0) {
                    this.toProperString = Integer.toString(this.getProperWhole());
                }
                else {
                    this.toProperString = this.getProperWhole() + " " + properNumerator + "/" + this.getDenominator();
                }
            }
            else {
                this.toProperString = this.getNumerator() + "/" + this.getDenominator();
            }
        }
        return this.toProperString;
    }
    
    static {
        ZERO = new Fraction(0, 1);
        ONE = new Fraction(1, 1);
        ONE_HALF = new Fraction(1, 2);
        ONE_THIRD = new Fraction(1, 3);
        TWO_THIRDS = new Fraction(2, 3);
        ONE_QUARTER = new Fraction(1, 4);
        TWO_QUARTERS = new Fraction(2, 4);
        THREE_QUARTERS = new Fraction(3, 4);
        ONE_FIFTH = new Fraction(1, 5);
        TWO_FIFTHS = new Fraction(2, 5);
        THREE_FIFTHS = new Fraction(3, 5);
        FOUR_FIFTHS = new Fraction(4, 5);
    }
}
