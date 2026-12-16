// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.custom.sec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Pack;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.raw.Mod;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.raw.Nat;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.raw.Nat256;

public class SecP256K1Field
{
    static final int[] P;
    private static final int[] PExt;
    private static final int[] PExtInv;
    private static final int P7 = -1;
    private static final int PExt15 = -1;
    private static final int PInv33 = 977;
    
    public static void add(final int[] array, final int[] array2, final int[] array3) {
        if (Nat256.add(array, array2, array3) != 0 || (array3[7] == -1 && Nat256.gte(array3, SecP256K1Field.P))) {
            Nat.add33To(8, 977, array3);
        }
    }
    
    public static void addExt(final int[] array, final int[] array2, final int[] array3) {
        if ((Nat.add(16, array, array2, array3) != 0 || (array3[15] == -1 && Nat.gte(16, array3, SecP256K1Field.PExt))) && Nat.addTo(SecP256K1Field.PExtInv.length, SecP256K1Field.PExtInv, array3) != 0) {
            Nat.incAt(16, array3, SecP256K1Field.PExtInv.length);
        }
    }
    
    public static void addOne(final int[] array, final int[] array2) {
        if (Nat.inc(8, array, array2) != 0 || (array2[7] == -1 && Nat256.gte(array2, SecP256K1Field.P))) {
            Nat.add33To(8, 977, array2);
        }
    }
    
    public static int[] fromBigInteger(final BigInteger bigInteger) {
        final int[] fromBigInteger = Nat256.fromBigInteger(bigInteger);
        if (fromBigInteger[7] == -1 && Nat256.gte(fromBigInteger, SecP256K1Field.P)) {
            Nat256.subFrom(SecP256K1Field.P, fromBigInteger);
        }
        return fromBigInteger;
    }
    
    public static void half(final int[] array, final int[] array2) {
        if ((array[0] & 0x1) == 0x0) {
            Nat.shiftDownBit(8, array, 0, array2);
        }
        else {
            Nat.shiftDownBit(8, array2, Nat256.add(array, SecP256K1Field.P, array2));
        }
    }
    
    public static void inv(final int[] array, final int[] array2) {
        Mod.checkedModOddInverse(SecP256K1Field.P, array, array2);
    }
    
    public static int isZero(final int[] array) {
        int n = 0;
        for (int i = 0; i < 8; ++i) {
            n |= array[i];
        }
        return (n >>> 1 | (n & 0x1)) - 1 >> 31;
    }
    
    public static void multiply(final int[] array, final int[] array2, final int[] array3) {
        final int[] ext = Nat256.createExt();
        Nat256.mul(array, array2, ext);
        reduce(ext, array3);
    }
    
    public static void multiplyAddToExt(final int[] array, final int[] array2, final int[] array3) {
        if ((Nat256.mulAddTo(array, array2, array3) != 0 || (array3[15] == -1 && Nat.gte(16, array3, SecP256K1Field.PExt))) && Nat.addTo(SecP256K1Field.PExtInv.length, SecP256K1Field.PExtInv, array3) != 0) {
            Nat.incAt(16, array3, SecP256K1Field.PExtInv.length);
        }
    }
    
    public static void negate(final int[] array, final int[] array2) {
        if (0 != isZero(array)) {
            Nat256.sub(SecP256K1Field.P, SecP256K1Field.P, array2);
        }
        else {
            Nat256.sub(SecP256K1Field.P, array, array2);
        }
    }
    
    public static void random(final SecureRandom secureRandom, final int[] array) {
        final byte[] bytes = new byte[32];
        do {
            secureRandom.nextBytes(bytes);
            Pack.littleEndianToInt(bytes, 0, array, 0, 8);
        } while (0 == Nat.lessThan(8, array, SecP256K1Field.P));
    }
    
    public static void randomMult(final SecureRandom secureRandom, final int[] array) {
        do {
            random(secureRandom, array);
        } while (0 != isZero(array));
    }
    
    public static void reduce(final int[] array, final int[] array2) {
        if (Nat256.mul33DWordAdd(977, Nat256.mul33Add(977, array, 8, array, 0, array2, 0), array2, 0) != 0 || (array2[7] == -1 && Nat256.gte(array2, SecP256K1Field.P))) {
            Nat.add33To(8, 977, array2);
        }
    }
    
    public static void reduce32(final int n, final int[] array) {
        if ((n != 0 && Nat256.mul33WordAdd(977, n, array, 0) != 0) || (array[7] == -1 && Nat256.gte(array, SecP256K1Field.P))) {
            Nat.add33To(8, 977, array);
        }
    }
    
    public static void square(final int[] array, final int[] array2) {
        final int[] ext = Nat256.createExt();
        Nat256.square(array, ext);
        reduce(ext, array2);
    }
    
    public static void squareN(final int[] array, int n, final int[] array2) {
        final int[] ext = Nat256.createExt();
        Nat256.square(array, ext);
        reduce(ext, array2);
        while (--n > 0) {
            Nat256.square(array2, ext);
            reduce(ext, array2);
        }
    }
    
    public static void subtract(final int[] array, final int[] array2, final int[] array3) {
        if (Nat256.sub(array, array2, array3) != 0) {
            Nat.sub33From(8, 977, array3);
        }
    }
    
    public static void subtractExt(final int[] array, final int[] array2, final int[] array3) {
        if (Nat.sub(16, array, array2, array3) != 0 && Nat.subFrom(SecP256K1Field.PExtInv.length, SecP256K1Field.PExtInv, array3) != 0) {
            Nat.decAt(16, array3, SecP256K1Field.PExtInv.length);
        }
    }
    
    public static void twice(final int[] array, final int[] array2) {
        if (Nat.shiftUpBit(8, array, 0, array2) != 0 || (array2[7] == -1 && Nat256.gte(array2, SecP256K1Field.P))) {
            Nat.add33To(8, 977, array2);
        }
    }
    
    static {
        P = new int[] { -977, -2, -1, -1, -1, -1, -1, -1 };
        PExt = new int[] { 954529, 1954, 1, 0, 0, 0, 0, 0, -1954, -3, -1, -1, -1, -1, -1, -1 };
        PExtInv = new int[] { -954529, -1955, -2, -1, -1, -1, -1, -1, 1953, 2 };
    }
}
