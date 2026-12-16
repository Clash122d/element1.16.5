// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.custom.sec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.raw.Nat512;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Pack;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.raw.Mod;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.raw.Nat;

public class SecP521R1Field
{
    static final int[] P;
    private static final int P16 = 511;
    
    public static void add(final int[] array, final int[] array2, final int[] array3) {
        int n = Nat.add(16, array, array2, array3) + array[16] + array2[16];
        if (n > 511 || (n == 511 && Nat.eq(16, array3, SecP521R1Field.P))) {
            n = (n + Nat.inc(16, array3) & 0x1FF);
        }
        array3[16] = n;
    }
    
    public static void addOne(final int[] array, final int[] array2) {
        int n = Nat.inc(16, array, array2) + array[16];
        if (n > 511 || (n == 511 && Nat.eq(16, array2, SecP521R1Field.P))) {
            n = (n + Nat.inc(16, array2) & 0x1FF);
        }
        array2[16] = n;
    }
    
    public static int[] fromBigInteger(final BigInteger bigInteger) {
        final int[] fromBigInteger = Nat.fromBigInteger(521, bigInteger);
        if (Nat.eq(17, fromBigInteger, SecP521R1Field.P)) {
            Nat.zero(17, fromBigInteger);
        }
        return fromBigInteger;
    }
    
    public static void half(final int[] array, final int[] array2) {
        final int n = array[16];
        array2[16] = (n >>> 1 | Nat.shiftDownBit(16, array, n, array2) >>> 23);
    }
    
    public static void inv(final int[] array, final int[] array2) {
        Mod.checkedModOddInverse(SecP521R1Field.P, array, array2);
    }
    
    public static int isZero(final int[] array) {
        int n = 0;
        for (int i = 0; i < 17; ++i) {
            n |= array[i];
        }
        return (n >>> 1 | (n & 0x1)) - 1 >> 31;
    }
    
    public static void multiply(final int[] array, final int[] array2, final int[] array3) {
        final int[] create = Nat.create(33);
        implMultiply(array, array2, create);
        reduce(create, array3);
    }
    
    public static void negate(final int[] array, final int[] array2) {
        if (0 != isZero(array)) {
            Nat.sub(17, SecP521R1Field.P, SecP521R1Field.P, array2);
        }
        else {
            Nat.sub(17, SecP521R1Field.P, array, array2);
        }
    }
    
    public static void random(final SecureRandom secureRandom, final int[] array) {
        final byte[] bytes = new byte[68];
        do {
            secureRandom.nextBytes(bytes);
            Pack.littleEndianToInt(bytes, 0, array, 0, 17);
            final int n = 16;
            array[n] &= 0x1FF;
        } while (0 == Nat.lessThan(17, array, SecP521R1Field.P));
    }
    
    public static void randomMult(final SecureRandom secureRandom, final int[] array) {
        do {
            random(secureRandom, array);
        } while (0 != isZero(array));
    }
    
    public static void reduce(final int[] array, final int[] array2) {
        final int n = array[32];
        int n2 = (Nat.shiftDownBits(16, array, 16, 9, n, array2, 0) >>> 23) + (n >>> 9) + Nat.addTo(16, array, array2);
        if (n2 > 511 || (n2 == 511 && Nat.eq(16, array2, SecP521R1Field.P))) {
            n2 = (n2 + Nat.inc(16, array2) & 0x1FF);
        }
        array2[16] = n2;
    }
    
    public static void reduce23(final int[] array) {
        final int n = array[16];
        int n2 = Nat.addWordTo(16, n >>> 9, array) + (n & 0x1FF);
        if (n2 > 511 || (n2 == 511 && Nat.eq(16, array, SecP521R1Field.P))) {
            n2 = (n2 + Nat.inc(16, array) & 0x1FF);
        }
        array[16] = n2;
    }
    
    public static void square(final int[] array, final int[] array2) {
        final int[] create = Nat.create(33);
        implSquare(array, create);
        reduce(create, array2);
    }
    
    public static void squareN(final int[] array, int n, final int[] array2) {
        final int[] create = Nat.create(33);
        implSquare(array, create);
        reduce(create, array2);
        while (--n > 0) {
            implSquare(array2, create);
            reduce(create, array2);
        }
    }
    
    public static void subtract(final int[] array, final int[] array2, final int[] array3) {
        int n = Nat.sub(16, array, array2, array3) + array[16] - array2[16];
        if (n < 0) {
            n = (n + Nat.dec(16, array3) & 0x1FF);
        }
        array3[16] = n;
    }
    
    public static void twice(final int[] array, final int[] array2) {
        final int n = array[16];
        array2[16] = ((Nat.shiftUpBit(16, array, n << 23, array2) | n << 1) & 0x1FF);
    }
    
    protected static void implMultiply(final int[] array, final int[] array2, final int[] array3) {
        Nat512.mul(array, array2, array3);
        final int n = array[16];
        final int n2 = array2[16];
        array3[32] = Nat.mul31BothAdd(16, n, array2, n2, array, array3, 16) + n * n2;
    }
    
    protected static void implSquare(final int[] array, final int[] array2) {
        Nat512.square(array, array2);
        final int n = array[16];
        array2[32] = Nat.mulWordAddTo(16, n << 1, array, 0, array2, 16) + n * n;
    }
    
    static {
        P = new int[] { -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 511 };
    }
}
