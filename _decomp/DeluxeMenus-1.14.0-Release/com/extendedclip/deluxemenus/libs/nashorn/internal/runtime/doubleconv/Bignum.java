// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.doubleconv;

import java.util.Arrays;

class Bignum
{
    static final int kMaxSignificantBits = 3584;
    static final int kChunkSize = 32;
    static final int kDoubleChunkSize = 64;
    static final int kBigitSize = 28;
    static final int kBigitMask = 268435455;
    static final int kBigitCapacity = 128;
    private int used_digits_;
    private int exponent_;
    private final int[] bigits_;
    
    Bignum() {
        this.bigits_ = new int[128];
    }
    
    void times10() {
        this.multiplyByUInt32(10);
    }
    
    static boolean equal(final Bignum a, final Bignum b) {
        return compare(a, b) == 0;
    }
    
    static boolean lessEqual(final Bignum a, final Bignum b) {
        return compare(a, b) <= 0;
    }
    
    static boolean less(final Bignum a, final Bignum b) {
        return compare(a, b) < 0;
    }
    
    static boolean plusEqual(final Bignum a, final Bignum b, final Bignum c) {
        return plusCompare(a, b, c) == 0;
    }
    
    static boolean plusLessEqual(final Bignum a, final Bignum b, final Bignum c) {
        return plusCompare(a, b, c) <= 0;
    }
    
    static boolean plusLess(final Bignum a, final Bignum b, final Bignum c) {
        return plusCompare(a, b, c) < 0;
    }
    
    private void ensureCapacity(final int size) {
        if (size > 128) {
            throw new RuntimeException();
        }
    }
    
    int bigitLength() {
        return this.used_digits_ + this.exponent_;
    }
    
    void assignUInt16(final char value) {
        this.zero();
        if (value == '\0') {
            return;
        }
        this.ensureCapacity(1);
        this.bigits_[0] = value;
        this.used_digits_ = 1;
    }
    
    void assignUInt64(long value) {
        final int kUInt64Size = 64;
        this.zero();
        if (value == 0L) {
            return;
        }
        final int needed_bigits = 3;
        this.ensureCapacity(3);
        for (int i = 0; i < 3; ++i) {
            this.bigits_[i] = (int)(value & 0xFFFFFFFL);
            value >>>= 28;
        }
        this.used_digits_ = 3;
        this.clamp();
    }
    
    void assignBignum(final Bignum other) {
        this.exponent_ = other.exponent_;
        for (int i = 0; i < other.used_digits_; ++i) {
            this.bigits_[i] = other.bigits_[i];
        }
        for (int i = other.used_digits_; i < this.used_digits_; ++i) {
            this.bigits_[i] = 0;
        }
        this.used_digits_ = other.used_digits_;
    }
    
    static long readUInt64(final String str, final int from, final int digits_to_read) {
        long result = 0L;
        for (int i = from; i < from + digits_to_read; ++i) {
            final int digit = str.charAt(i) - '0';
            assert 0 <= digit && digit <= 9;
            result = result * 10L + digit;
        }
        return result;
    }
    
    void assignDecimalString(final String str) {
        final int kMaxUint64DecimalDigits = 19;
        this.zero();
        int length = str.length();
        int pos = 0;
        while (length >= 19) {
            final long digits = readUInt64(str, pos, 19);
            pos += 19;
            length -= 19;
            this.multiplyByPowerOfTen(19);
            this.addUInt64(digits);
        }
        final long digits = readUInt64(str, pos, length);
        this.multiplyByPowerOfTen(length);
        this.addUInt64(digits);
        this.clamp();
    }
    
    static int hexCharValue(final char c) {
        if ('0' <= c && c <= '9') {
            return c - '0';
        }
        if ('a' <= c && c <= 'f') {
            return '\n' + c - 97;
        }
        assert 'A' <= c && c <= 'F';
        return '\n' + c - 65;
    }
    
    void assignHexString(final String str) {
        this.zero();
        final int length = str.length();
        final int needed_bigits = length * 4 / 28 + 1;
        this.ensureCapacity(needed_bigits);
        int string_index = length - 1;
        for (int i = 0; i < needed_bigits - 1; ++i) {
            int current_bigit = 0;
            for (int j = 0; j < 7; ++j) {
                current_bigit += hexCharValue(str.charAt(string_index--)) << j * 4;
            }
            this.bigits_[i] = current_bigit;
        }
        this.used_digits_ = needed_bigits - 1;
        int most_significant_bigit = 0;
        for (int k = 0; k <= string_index; ++k) {
            most_significant_bigit <<= 4;
            most_significant_bigit += hexCharValue(str.charAt(k));
        }
        if (most_significant_bigit != 0) {
            this.bigits_[this.used_digits_] = most_significant_bigit;
            ++this.used_digits_;
        }
        this.clamp();
    }
    
    void addUInt64(final long operand) {
        if (operand == 0L) {
            return;
        }
        final Bignum other = new Bignum();
        other.assignUInt64(operand);
        this.addBignum(other);
    }
    
    void addBignum(final Bignum other) {
        assert this.isClamped();
        assert other.isClamped();
        this.align(other);
        this.ensureCapacity(1 + Math.max(this.bigitLength(), other.bigitLength()) - this.exponent_);
        int carry = 0;
        int bigit_pos = other.exponent_ - this.exponent_;
        assert bigit_pos >= 0;
        for (int i = 0; i < other.used_digits_; ++i) {
            final int sum = this.bigits_[bigit_pos] + other.bigits_[i] + carry;
            this.bigits_[bigit_pos] = (sum & 0xFFFFFFF);
            carry = sum >>> 28;
            ++bigit_pos;
        }
        while (carry != 0) {
            final int sum2 = this.bigits_[bigit_pos] + carry;
            this.bigits_[bigit_pos] = (sum2 & 0xFFFFFFF);
            carry = sum2 >>> 28;
            ++bigit_pos;
        }
        this.used_digits_ = Math.max(bigit_pos, this.used_digits_);
        assert this.isClamped();
    }
    
    void subtractBignum(final Bignum other) {
        assert this.isClamped();
        assert other.isClamped();
        assert lessEqual(other, this);
        this.align(other);
        final int offset = other.exponent_ - this.exponent_;
        int borrow = 0;
        int i;
        for (i = 0; i < other.used_digits_; ++i) {
            assert borrow == 1;
            final int difference = this.bigits_[i + offset] - other.bigits_[i] - borrow;
            this.bigits_[i + offset] = (difference & 0xFFFFFFF);
            borrow = difference >>> 31;
        }
        while (borrow != 0) {
            final int difference = this.bigits_[i + offset] - borrow;
            this.bigits_[i + offset] = (difference & 0xFFFFFFF);
            borrow = difference >>> 31;
            ++i;
        }
        this.clamp();
    }
    
    void shiftLeft(final int shift_amount) {
        if (this.used_digits_ == 0) {
            return;
        }
        this.exponent_ += shift_amount / 28;
        final int local_shift = shift_amount % 28;
        this.ensureCapacity(this.used_digits_ + 1);
        this.bigitsShiftLeft(local_shift);
    }
    
    void multiplyByUInt32(final int factor) {
        if (factor == 1) {
            return;
        }
        if (factor == 0) {
            this.zero();
            return;
        }
        if (this.used_digits_ == 0) {
            return;
        }
        long carry = 0L;
        for (int i = 0; i < this.used_digits_; ++i) {
            final long product = ((long)factor & 0xFFFFFFFFL) * this.bigits_[i] + carry;
            this.bigits_[i] = (int)(product & 0xFFFFFFFL);
            carry = product >>> 28;
        }
        while (carry != 0L) {
            this.ensureCapacity(this.used_digits_ + 1);
            this.bigits_[this.used_digits_] = (int)(carry & 0xFFFFFFFL);
            ++this.used_digits_;
            carry >>>= 28;
        }
    }
    
    void multiplyByUInt64(final long factor) {
        if (factor == 1L) {
            return;
        }
        if (factor == 0L) {
            this.zero();
            return;
        }
        long carry = 0L;
        final long low = factor & 0xFFFFFFFFL;
        final long high = factor >>> 32;
        for (int i = 0; i < this.used_digits_; ++i) {
            final long product_low = low * this.bigits_[i];
            final long product_high = high * this.bigits_[i];
            final long tmp = (carry & 0xFFFFFFFL) + product_low;
            this.bigits_[i] = (int)(tmp & 0xFFFFFFFL);
            carry = (carry >>> 28) + (tmp >>> 28) + (product_high << 4);
        }
        while (carry != 0L) {
            this.ensureCapacity(this.used_digits_ + 1);
            this.bigits_[this.used_digits_] = (int)(carry & 0xFFFFFFFL);
            ++this.used_digits_;
            carry >>>= 28;
        }
    }
    
    void multiplyByPowerOfTen(final int exponent) {
        final long kFive27 = 7450580596923828125L;
        final int kFive28 = 5;
        final int kFive29 = 25;
        final int kFive30 = 125;
        final int kFive31 = 625;
        final int kFive32 = 3125;
        final int kFive33 = 15625;
        final int kFive34 = 78125;
        final int kFive35 = 390625;
        final int kFive36 = 1953125;
        final int kFive37 = 9765625;
        final int kFive38 = 48828125;
        final int kFive39 = 244140625;
        final int kFive40 = 1220703125;
        final int[] kFive1_to_12 = { 5, 25, 125, 625, 3125, 15625, 78125, 390625, 1953125, 9765625, 48828125, 244140625 };
        assert exponent >= 0;
        if (exponent == 0) {
            return;
        }
        if (this.used_digits_ == 0) {
            return;
        }
        int remaining_exponent;
        for (remaining_exponent = exponent; remaining_exponent >= 27; remaining_exponent -= 27) {
            this.multiplyByUInt64(7450580596923828125L);
        }
        while (remaining_exponent >= 13) {
            this.multiplyByUInt32(1220703125);
            remaining_exponent -= 13;
        }
        if (remaining_exponent > 0) {
            this.multiplyByUInt32(kFive1_to_12[remaining_exponent - 1]);
        }
        this.shiftLeft(exponent);
    }
    
    void square() {
        assert this.isClamped();
        final int product_length = 2 * this.used_digits_;
        this.ensureCapacity(product_length);
        if (256L <= this.used_digits_) {
            throw new RuntimeException("unimplemented");
        }
        long accumulator = 0L;
        final int copy_offset = this.used_digits_;
        for (int i = 0; i < this.used_digits_; ++i) {
            this.bigits_[copy_offset + i] = this.bigits_[i];
        }
        for (int i = 0; i < this.used_digits_; ++i) {
            for (int bigit_index1 = i, bigit_index2 = 0; bigit_index1 >= 0; --bigit_index1, ++bigit_index2) {
                final int int1 = this.bigits_[copy_offset + bigit_index1];
                final int int2 = this.bigits_[copy_offset + bigit_index2];
                accumulator += int1 * (long)int2;
            }
            this.bigits_[i] = (int)(accumulator & 0xFFFFFFFL);
            accumulator >>>= 28;
        }
        for (int i = this.used_digits_; i < product_length; ++i) {
            int bigit_index1 = this.used_digits_ - 1;
            for (int bigit_index2 = i - bigit_index1; bigit_index2 < this.used_digits_; ++bigit_index2) {
                final int int1 = this.bigits_[copy_offset + bigit_index1];
                final int int2 = this.bigits_[copy_offset + bigit_index2];
                accumulator += int1 * (long)int2;
                --bigit_index1;
            }
            this.bigits_[i] = (int)(accumulator & 0xFFFFFFFL);
            accumulator >>>= 28;
        }
        assert accumulator == 0L;
        this.used_digits_ = product_length;
        this.exponent_ *= 2;
        this.clamp();
    }
    
    void assignPowerUInt16(int base, final int power_exponent) {
        assert base != 0;
        assert power_exponent >= 0;
        if (power_exponent == 0) {
            this.assignUInt16('\u0001');
            return;
        }
        this.zero();
        int shifts;
        for (shifts = 0; (base & 0x1) == 0x0; base >>>= 1, ++shifts) {}
        int bit_size = 0;
        for (int tmp_base = base; tmp_base != 0; tmp_base >>>= 1, ++bit_size) {}
        final int final_size = bit_size * power_exponent;
        this.ensureCapacity(final_size / 28 + 2);
        int mask;
        for (mask = 1; power_exponent >= mask; mask <<= 1) {}
        mask >>>= 2;
        long this_value = base;
        boolean delayed_multiplication = false;
        final long max_32bits = 4294967295L;
        while (mask != 0 && this_value <= 4294967295L) {
            this_value *= this_value;
            if ((power_exponent & mask) != 0x0) {
                assert bit_size > 0;
                final long base_bits_mask = ~((1L << 64 - bit_size) - 1L);
                final boolean high_bits_zero = (this_value & base_bits_mask) == 0x0L;
                if (high_bits_zero) {
                    this_value *= base;
                }
                else {
                    delayed_multiplication = true;
                }
            }
            mask >>>= 1;
        }
        this.assignUInt64(this_value);
        if (delayed_multiplication) {
            this.multiplyByUInt32(base);
        }
        while (mask != 0) {
            this.square();
            if ((power_exponent & mask) != 0x0) {
                this.multiplyByUInt32(base);
            }
            mask >>>= 1;
        }
        this.shiftLeft(shifts * power_exponent);
    }
    
    char divideModuloIntBignum(final Bignum other) {
        assert this.isClamped();
        assert other.isClamped();
        assert other.used_digits_ > 0;
        if (this.bigitLength() < other.bigitLength()) {
            return '\0';
        }
        this.align(other);
        char result = '\0';
        while (this.bigitLength() > other.bigitLength()) {
            assert other.bigits_[other.used_digits_ - 1] >= 16777216;
            assert this.bigits_[this.used_digits_ - 1] < 65536;
            result += (char)this.bigits_[this.used_digits_ - 1];
            this.subtractTimes(other, this.bigits_[this.used_digits_ - 1]);
        }
        assert this.bigitLength() == other.bigitLength();
        final int this_bigit = this.bigits_[this.used_digits_ - 1];
        final int other_bigit = other.bigits_[other.used_digits_ - 1];
        if (other.used_digits_ == 1) {
            final int quotient = Integer.divideUnsigned(this_bigit, other_bigit);
            this.bigits_[this.used_digits_ - 1] = this_bigit - other_bigit * quotient;
            assert Integer.compareUnsigned(quotient, 65536) < 0;
            result += (char)quotient;
            this.clamp();
            return result;
        }
        else {
            final int division_estimate = Integer.divideUnsigned(this_bigit, other_bigit + 1);
            assert Integer.compareUnsigned(division_estimate, 65536) < 0;
            result += (char)division_estimate;
            this.subtractTimes(other, division_estimate);
            if (other_bigit * (division_estimate + 1) > this_bigit) {
                return result;
            }
            while (lessEqual(other, this)) {
                this.subtractBignum(other);
                ++result;
            }
            return result;
        }
    }
    
    static int sizeInHexChars(int number) {
        assert number > 0;
        int result;
        for (result = 0; number != 0; number >>>= 4, ++result) {}
        return result;
    }
    
    static char hexCharOfValue(final int value) {
        assert 0 <= value && value <= 16;
        if (value < 10) {
            return (char)(value + 48);
        }
        return (char)(value - 10 + 65);
    }
    
    String toHexString() {
        assert this.isClamped();
        final int kHexCharsPerBigit = 7;
        if (this.used_digits_ == 0) {
            return "0";
        }
        final int needed_chars = (this.bigitLength() - 1) * 7 + sizeInHexChars(this.bigits_[this.used_digits_ - 1]);
        final StringBuilder buffer = new StringBuilder(needed_chars);
        buffer.setLength();
        final int string_index = needed_chars - 1;
        for (int i = 0; i < this.exponent_; ++i) {
            for (int j = 0; j < 7; ++j) {
                buffer.setCharAt();
            }
        }
        for (int i = 0; i < this.used_digits_ - 1; ++i) {
            int current_bigit = this.bigits_[i];
            for (int k = 0; k < 7; ++k) {
                buffer.setCharAt();
                current_bigit >>>= 4;
            }
        }
        for (int most_significant_bigit = this.bigits_[this.used_digits_ - 1]; most_significant_bigit != 0; most_significant_bigit >>>= 4) {
            buffer.setCharAt();
        }
        return buffer.toString();
    }
    
    int bigitOrZero(final int index) {
        if (index >= this.bigitLength()) {
            return 0;
        }
        if (index < this.exponent_) {
            return 0;
        }
        return this.bigits_[index - this.exponent_];
    }
    
    static int compare(final Bignum a, final Bignum b) {
        assert a.isClamped();
        assert b.isClamped();
        final int bigit_length_a = a.bigitLength();
        final int bigit_length_b = b.bigitLength();
        if (bigit_length_a < bigit_length_b) {
            return -1;
        }
        if (bigit_length_a > bigit_length_b) {
            return 1;
        }
        for (int i = bigit_length_a - 1; i >= Math.min(a.exponent_, b.exponent_); --i) {
            final int bigit_a = a.bigitOrZero(i);
            final int bigit_b = b.bigitOrZero(i);
            if (bigit_a < bigit_b) {
                return -1;
            }
            if (bigit_a > bigit_b) {
                return 1;
            }
        }
        return 0;
    }
    
    static int plusCompare(final Bignum a, final Bignum b, final Bignum c) {
        assert a.isClamped();
        assert b.isClamped();
        assert c.isClamped();
        if (a.bigitLength() < b.bigitLength()) {
            return plusCompare(b, a, c);
        }
        if (a.bigitLength() + 1 < c.bigitLength()) {
            return -1;
        }
        if (a.bigitLength() > c.bigitLength()) {
            return 1;
        }
        if (a.exponent_ >= b.bigitLength() && a.bigitLength() < c.bigitLength()) {
            return -1;
        }
        int borrow = 0;
        for (int min_exponent = Math.min(Math.min(a.exponent_, b.exponent_), c.exponent_), i = c.bigitLength() - 1; i >= min_exponent; --i) {
            final int int_a = a.bigitOrZero(i);
            final int int_b = b.bigitOrZero(i);
            final int int_c = c.bigitOrZero(i);
            final int sum = int_a + int_b;
            if (sum > int_c + borrow) {
                return 1;
            }
            borrow = int_c + borrow - sum;
            if (borrow > 1) {
                return -1;
            }
            borrow <<= 28;
        }
        if (borrow == 0) {
            return 0;
        }
        return -1;
    }
    
    void clamp() {
        while (this.used_digits_ > 0 && this.bigits_[this.used_digits_ - 1] == 0) {
            --this.used_digits_;
        }
        if (this.used_digits_ == 0) {
            this.exponent_ = 0;
        }
    }
    
    boolean isClamped() {
        return this.used_digits_ == 0 || this.bigits_[this.used_digits_ - 1] != 0;
    }
    
    void zero() {
        for (int i = 0; i < this.used_digits_; ++i) {
            this.bigits_[i] = 0;
        }
        this.used_digits_ = 0;
        this.exponent_ = 0;
    }
    
    void align(final Bignum other) {
        if (this.exponent_ > other.exponent_) {
            final int zero_digits = this.exponent_ - other.exponent_;
            this.ensureCapacity(this.used_digits_ + zero_digits);
            for (int i = this.used_digits_ - 1; i >= 0; --i) {
                this.bigits_[i + zero_digits] = this.bigits_[i];
            }
            for (int i = 0; i < zero_digits; ++i) {
                this.bigits_[i] = 0;
            }
            this.used_digits_ += zero_digits;
            this.exponent_ -= zero_digits;
            assert this.used_digits_ >= 0;
            assert this.exponent_ >= 0;
        }
    }
    
    void bigitsShiftLeft(final int shift_amount) {
        assert shift_amount < 28;
        assert shift_amount >= 0;
        int carry = 0;
        for (int i = 0; i < this.used_digits_; ++i) {
            final int new_carry = this.bigits_[i] >>> 28 - shift_amount;
            this.bigits_[i] = ((this.bigits_[i] << shift_amount) + carry & 0xFFFFFFF);
            carry = new_carry;
        }
        if (carry != 0) {
            this.bigits_[this.used_digits_] = carry;
            ++this.used_digits_;
        }
    }
    
    void subtractTimes(final Bignum other, final int factor) {
        assert this.exponent_ <= other.exponent_;
        if (factor < 3) {
            for (int i = 0; i < factor; ++i) {
                this.subtractBignum(other);
            }
            return;
        }
        int borrow = 0;
        final int exponent_diff = other.exponent_ - this.exponent_;
        for (int j = 0; j < other.used_digits_; ++j) {
            final long product = factor * (long)other.bigits_[j];
            final long remove = borrow + product;
            final int difference = this.bigits_[j + exponent_diff] - (int)(remove & 0xFFFFFFFL);
            this.bigits_[j + exponent_diff] = (difference & 0xFFFFFFF);
            borrow = (int)((difference >>> 31) + (remove >>> 28));
        }
        for (int j = other.used_digits_ + exponent_diff; j < this.used_digits_; ++j) {
            if (borrow == 0) {
                return;
            }
            final int difference2 = this.bigits_[j] - borrow;
            this.bigits_[j] = (difference2 & 0xFFFFFFF);
            borrow = difference2 >>> 31;
        }
        this.clamp();
    }
    
    @Override
    public String toString() {
        return "Bignum" + Arrays.toString(this.bigits_);
    }
}
