// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.doubleconv;

class FixedDtoa
{
    static final int kDoubleSignificandSize = 53;
    
    static void fillDigits32FixedLength(int number, final int requested_length, final DtoaBuffer buffer) {
        for (int i = requested_length - 1; i >= 0; --i) {
            buffer.chars[buffer.length + i] = (char)(48 + Integer.remainderUnsigned(number, 10));
            number = Integer.divideUnsigned(number, 10);
        }
        buffer.length += requested_length;
    }
    
    static void fillDigits32(int number, final DtoaBuffer buffer) {
        int number_length;
        int digit;
        for (number_length = 0; number != 0; number = Integer.divideUnsigned(number, 10), buffer.chars[buffer.length + number_length] = (char)(48 + digit), ++number_length) {
            digit = Integer.remainderUnsigned(number, 10);
        }
        for (int i = buffer.length, j = buffer.length + number_length - 1; i < j; ++i, --j) {
            final char tmp = buffer.chars[i];
            buffer.chars[i] = buffer.chars[j];
            buffer.chars[j] = tmp;
        }
        buffer.length += number_length;
    }
    
    static void fillDigits64FixedLength(long number, final DtoaBuffer buffer) {
        final int kTen7 = 10000000;
        final int part2 = (int)Long.remainderUnsigned(number, 10000000L);
        number = Long.divideUnsigned(number, 10000000L);
        final int part3 = (int)Long.remainderUnsigned(number, 10000000L);
        final int part4 = (int)Long.divideUnsigned(number, 10000000L);
        fillDigits32FixedLength(part4, 3, buffer);
        fillDigits32FixedLength(part3, 7, buffer);
        fillDigits32FixedLength(part2, 7, buffer);
    }
    
    static void FillDigits64(long number, final DtoaBuffer buffer) {
        final int kTen7 = 10000000;
        final int part2 = (int)Long.remainderUnsigned(number, 10000000L);
        number = Long.divideUnsigned(number, 10000000L);
        final int part3 = (int)Long.remainderUnsigned(number, 10000000L);
        final int part4 = (int)Long.divideUnsigned(number, 10000000L);
        if (part4 != 0) {
            fillDigits32(part4, buffer);
            fillDigits32FixedLength(part3, 7, buffer);
            fillDigits32FixedLength(part2, 7, buffer);
        }
        else if (part3 != 0) {
            fillDigits32(part3, buffer);
            fillDigits32FixedLength(part2, 7, buffer);
        }
        else {
            fillDigits32(part2, buffer);
        }
    }
    
    static void roundUp(final DtoaBuffer buffer) {
        if (buffer.length == 0) {
            buffer.chars[0] = '1';
            buffer.decimalPoint = 1;
            buffer.length = 1;
            return;
        }
        final char[] chars = buffer.chars;
        final int n = buffer.length - 1;
        ++chars[n];
        for (int i = buffer.length - 1; i > 0; --i) {
            if (buffer.chars[i] != ':') {
                return;
            }
            buffer.chars[i] = '0';
            final char[] chars2 = buffer.chars;
            final int n2 = i - 1;
            ++chars2[n2];
        }
        if (buffer.chars[0] == ':') {
            buffer.chars[0] = '1';
            ++buffer.decimalPoint;
        }
    }
    
    static void fillFractionals(long fractionals, final int exponent, final int fractional_count, final DtoaBuffer buffer) {
        assert -128 <= exponent && exponent <= 0;
        if (-exponent <= 64) {
            assert fractionals >>> 56 == 0L;
            int point = -exponent;
            int digit;
            for (int i = 0; i < fractional_count && fractionals != 0L; fractionals -= (long)digit << point, ++i) {
                fractionals *= 5L;
                --point;
                digit = (int)(fractionals >>> point);
                assert digit <= 9;
                buffer.chars[buffer.length] = (char)(48 + digit);
                ++buffer.length;
            }
            assert point - 1 >= 0;
            if (fractionals != 0L && (fractionals >>> point - 1 & 0x1L) == 0x1L) {
                roundUp(buffer);
            }
        }
        else {
            assert 64 < -exponent && -exponent <= 128;
            final UInt128 fractionals2 = new UInt128(fractionals, 0L);
            fractionals2.shift(-exponent - 64);
            int point2 = 128;
            for (int j = 0; j < fractional_count && !fractionals2.isZero(); ++j) {
                fractionals2.multiply(5);
                --point2;
                final int digit2 = fractionals2.divModPowerOf2(point2);
                assert digit2 <= 9;
                buffer.chars[buffer.length] = (char)(48 + digit2);
                ++buffer.length;
            }
            if (fractionals2.bitAt(point2 - 1) == 1) {
                roundUp(buffer);
            }
        }
    }
    
    static void trimZeros(final DtoaBuffer buffer) {
        while (buffer.length > 0 && buffer.chars[buffer.length - 1] == '0') {
            --buffer.length;
        }
        int first_non_zero;
        for (first_non_zero = 0; first_non_zero < buffer.length && buffer.chars[first_non_zero] == '0'; ++first_non_zero) {}
        if (first_non_zero != 0) {
            for (int i = first_non_zero; i < buffer.length; ++i) {
                buffer.chars[i - first_non_zero] = buffer.chars[i];
            }
            buffer.length -= first_non_zero;
            buffer.decimalPoint -= first_non_zero;
        }
    }
    
    static boolean fastFixedDtoa(final double v, final int fractional_count, final DtoaBuffer buffer) {
        final long kMaxUInt32 = 4294967295L;
        final long l = IeeeDouble.doubleToLong(v);
        long significand = IeeeDouble.significand(l);
        final int exponent = IeeeDouble.exponent(l);
        if (exponent > 20) {
            return false;
        }
        if (fractional_count > 20) {
            return false;
        }
        if (exponent + 53 > 64) {
            final long kFive17 = 762939453125L;
            long divisor = 762939453125L;
            final int divisor_power = 17;
            long dividend = significand;
            int quotient;
            long remainder;
            if (exponent > 17) {
                dividend <<= exponent - 17;
                quotient = (int)Long.divideUnsigned(dividend, divisor);
                remainder = Long.remainderUnsigned(dividend, divisor) << 17;
            }
            else {
                divisor <<= 17 - exponent;
                quotient = (int)Long.divideUnsigned(dividend, divisor);
                remainder = Long.remainderUnsigned(dividend, divisor) << exponent;
            }
            fillDigits32(quotient, buffer);
            fillDigits64FixedLength(remainder, buffer);
            buffer.decimalPoint = buffer.length;
        }
        else if (exponent >= 0) {
            significand <<= exponent;
            FillDigits64(significand, buffer);
            buffer.decimalPoint = buffer.length;
        }
        else if (exponent > -53) {
            final long integrals = significand >>> -exponent;
            final long fractionals = significand - (integrals << -exponent);
            if (Long.compareUnsigned(integrals, 4294967295L) > 0) {
                FillDigits64(integrals, buffer);
            }
            else {
                fillDigits32((int)integrals, buffer);
            }
            buffer.decimalPoint = buffer.length;
            fillFractionals(fractionals, exponent, fractional_count, buffer);
        }
        else if (exponent < -128) {
            assert fractional_count <= 20;
            buffer.reset();
            buffer.decimalPoint = -fractional_count;
        }
        else {
            buffer.decimalPoint = 0;
            fillFractionals(significand, exponent, fractional_count, buffer);
        }
        trimZeros(buffer);
        if (buffer.length == 0) {
            buffer.decimalPoint = -fractional_count;
        }
        return true;
    }
    
    static class UInt128
    {
        private static final long kMask32 = 4294967295L;
        private long high_bits_;
        private long low_bits_;
        
        UInt128(final long high_bits, final long low_bits) {
            this.high_bits_ = high_bits;
            this.low_bits_ = low_bits;
        }
        
        void multiply(final int multiplicand) {
            long accumulator = (this.low_bits_ & 0xFFFFFFFFL) * multiplicand;
            long part = accumulator & 0xFFFFFFFFL;
            accumulator >>>= 32;
            accumulator += (this.low_bits_ >>> 32) * multiplicand;
            this.low_bits_ = (accumulator << 32) + part;
            accumulator >>>= 32;
            accumulator += (this.high_bits_ & 0xFFFFFFFFL) * multiplicand;
            part = (accumulator & 0xFFFFFFFFL);
            accumulator >>>= 32;
            accumulator += (this.high_bits_ >>> 32) * multiplicand;
            this.high_bits_ = (accumulator << 32) + part;
            assert accumulator >>> 32 == 0L;
        }
        
        void shift(final int shift_amount) {
            assert -64 <= shift_amount && shift_amount <= 64;
            if (shift_amount == 0) {
                return;
            }
            if (shift_amount == -64) {
                this.high_bits_ = this.low_bits_;
                this.low_bits_ = 0L;
            }
            else if (shift_amount == 64) {
                this.low_bits_ = this.high_bits_;
                this.high_bits_ = 0L;
            }
            else if (shift_amount <= 0) {
                this.high_bits_ <<= -shift_amount;
                this.high_bits_ += this.low_bits_ >>> 64 + shift_amount;
                this.low_bits_ <<= -shift_amount;
            }
            else {
                this.low_bits_ >>>= shift_amount;
                this.low_bits_ += this.high_bits_ << 64 - shift_amount;
                this.high_bits_ >>>= shift_amount;
            }
        }
        
        int divModPowerOf2(final int power) {
            if (power >= 64) {
                final int result = (int)(this.high_bits_ >>> power - 64);
                this.high_bits_ -= (long)result << power - 64;
                return result;
            }
            final long part_low = this.low_bits_ >>> power;
            final long part_high = this.high_bits_ << 64 - power;
            final int result2 = (int)(part_low + part_high);
            this.high_bits_ = 0L;
            this.low_bits_ -= part_low << power;
            return result2;
        }
        
        boolean isZero() {
            return this.high_bits_ == 0L && this.low_bits_ == 0L;
        }
        
        int bitAt(final int position) {
            if (position >= 64) {
                return (int)(this.high_bits_ >>> position - 64) & 0x1;
            }
            return (int)(this.low_bits_ >>> position) & 0x1;
        }
    }
}
