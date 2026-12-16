// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.util;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.raw.Mod;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.raw.Nat;
import java.security.SecureRandom;
import java.math.BigInteger;

public final class BigIntegers
{
    public static final BigInteger ZERO;
    public static final BigInteger ONE;
    public static final BigInteger TWO;
    private static final BigInteger THREE;
    private static final int MAX_ITERATIONS = 1000;
    private static final BigInteger SMALL_PRIMES_PRODUCT;
    private static final int MAX_SMALL;
    
    public static byte[] asUnsignedByteArray(final BigInteger bigInteger) {
        final byte[] byteArray = bigInteger.toByteArray();
        if (byteArray[0] == 0 && byteArray.length != 1) {
            final byte[] array = new byte[byteArray.length - 1];
            System.arraycopy(byteArray, 1, array, 0, array.length);
            return array;
        }
        return byteArray;
    }
    
    public static byte[] asUnsignedByteArray(final int n, final BigInteger bigInteger) {
        final byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == n) {
            return byteArray;
        }
        final int n2 = (byteArray[0] == 0 && byteArray.length != 1) ? 1 : 0;
        final int n3 = byteArray.length - n2;
        if (n3 > n) {
            throw new IllegalArgumentException("standard length exceeded for value");
        }
        final byte[] array = new byte[n];
        System.arraycopy(byteArray, n2, array, array.length - n3, n3);
        return array;
    }
    
    public static void asUnsignedByteArray(final BigInteger bigInteger, final byte[] array, final int n, final int n2) {
        final byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == n2) {
            System.arraycopy(byteArray, 0, array, n, n2);
            return;
        }
        final int n3 = (byteArray[0] == 0 && byteArray.length != 1) ? 1 : 0;
        final int n4 = byteArray.length - n3;
        if (n4 > n2) {
            throw new IllegalArgumentException("standard length exceeded for value");
        }
        final int n5 = n2 - n4;
        Arrays.fill(array, n, n + n5, (byte)0);
        System.arraycopy(byteArray, n3, array, n + n5, n4);
    }
    
    public static BigInteger createRandomInRange(final BigInteger val, final BigInteger bigInteger, final SecureRandom secureRandom) {
        final int compareTo = val.compareTo(bigInteger);
        if (compareTo >= 0) {
            if (compareTo > 0) {
                throw new IllegalArgumentException("'min' may not be greater than 'max'");
            }
            return val;
        }
        else {
            if (val.bitLength() > bigInteger.bitLength() / 2) {
                return createRandomInRange(BigIntegers.ZERO, bigInteger.subtract(val), secureRandom).add(val);
            }
            for (int i = 0; i < 1000; ++i) {
                final BigInteger randomBigInteger = createRandomBigInteger(bigInteger.bitLength(), secureRandom);
                if (randomBigInteger.compareTo(val) >= 0 && randomBigInteger.compareTo(bigInteger) <= 0) {
                    return randomBigInteger;
                }
            }
            return createRandomBigInteger(bigInteger.subtract(val).bitLength() - 1, secureRandom).add(val);
        }
    }
    
    public static BigInteger fromUnsignedByteArray(final byte[] magnitude) {
        return new BigInteger(1, magnitude);
    }
    
    public static BigInteger fromUnsignedByteArray(final byte[] array, final int n, final int n2) {
        byte[] magnitude = array;
        if (n != 0 || n2 != array.length) {
            magnitude = new byte[n2];
            System.arraycopy(array, n, magnitude, 0, n2);
        }
        return new BigInteger(1, magnitude);
    }
    
    public static int intValueExact(final BigInteger bigInteger) {
        if (bigInteger.bitLength() > 31) {
            throw new ArithmeticException("BigInteger out of int range");
        }
        return bigInteger.intValue();
    }
    
    public static long longValueExact(final BigInteger bigInteger) {
        if (bigInteger.bitLength() > 63) {
            throw new ArithmeticException("BigInteger out of long range");
        }
        return bigInteger.longValue();
    }
    
    public static BigInteger modOddInverse(final BigInteger bigInteger, BigInteger mod) {
        if (!bigInteger.testBit(0)) {
            throw new IllegalArgumentException("'M' must be odd");
        }
        if (bigInteger.signum() != 1) {
            throw new ArithmeticException("BigInteger: modulus not positive");
        }
        if (mod.signum() < 0 || mod.compareTo(bigInteger) >= 0) {
            mod = mod.mod(bigInteger);
        }
        final int bitLength = bigInteger.bitLength();
        final int[] fromBigInteger = Nat.fromBigInteger(bitLength, bigInteger);
        final int[] fromBigInteger2 = Nat.fromBigInteger(bitLength, mod);
        final int length = fromBigInteger.length;
        final int[] create = Nat.create(length);
        if (0 == Mod.modOddInverse(fromBigInteger, fromBigInteger2, create)) {
            throw new ArithmeticException("BigInteger not invertible.");
        }
        return Nat.toBigInteger(length, create);
    }
    
    public static BigInteger modOddInverseVar(final BigInteger bigInteger, BigInteger mod) {
        if (!bigInteger.testBit(0)) {
            throw new IllegalArgumentException("'M' must be odd");
        }
        if (bigInteger.signum() != 1) {
            throw new ArithmeticException("BigInteger: modulus not positive");
        }
        if (bigInteger.equals(BigIntegers.ONE)) {
            return BigIntegers.ZERO;
        }
        if (mod.signum() < 0 || mod.compareTo(bigInteger) >= 0) {
            mod = mod.mod(bigInteger);
        }
        if (mod.equals(BigIntegers.ONE)) {
            return BigIntegers.ONE;
        }
        final int bitLength = bigInteger.bitLength();
        final int[] fromBigInteger = Nat.fromBigInteger(bitLength, bigInteger);
        final int[] fromBigInteger2 = Nat.fromBigInteger(bitLength, mod);
        final int length = fromBigInteger.length;
        final int[] create = Nat.create(length);
        if (!Mod.modOddInverseVar(fromBigInteger, fromBigInteger2, create)) {
            throw new ArithmeticException("BigInteger not invertible.");
        }
        return Nat.toBigInteger(length, create);
    }
    
    public static int getUnsignedByteLength(final BigInteger bigInteger) {
        if (bigInteger.equals(BigIntegers.ZERO)) {
            return 1;
        }
        return (bigInteger.bitLength() + 7) / 8;
    }
    
    public static BigInteger createRandomBigInteger(final int n, final SecureRandom secureRandom) {
        return new BigInteger(1, createRandom(n, secureRandom));
    }
    
    public static BigInteger createRandomPrime(final int n, final int certainty, final SecureRandom secureRandom) {
        if (n < 2) {
            throw new IllegalArgumentException("bitLength < 2");
        }
        if (n == 2) {
            return (secureRandom.nextInt() < 0) ? BigIntegers.TWO : BigIntegers.THREE;
        }
        BigInteger add;
        do {
            final byte[] random = createRandom(n, secureRandom);
            final byte b = (byte)(1 << 7 - (8 * random.length - n));
            final byte[] array = random;
            final int n2 = 0;
            array[n2] |= b;
            final byte[] array2 = random;
            final int n3 = random.length - 1;
            array2[n3] |= 0x1;
            add = new BigInteger(1, random);
            if (n > BigIntegers.MAX_SMALL) {
                while (!add.gcd(BigIntegers.SMALL_PRIMES_PRODUCT).equals(BigIntegers.ONE)) {
                    add = add.add(BigIntegers.TWO);
                }
            }
        } while (!add.isProbablePrime(certainty));
        return add;
    }
    
    private static byte[] createRandom(final int n, final SecureRandom secureRandom) throws IllegalArgumentException {
        if (n < 1) {
            throw new IllegalArgumentException("bitLength must be at least 1");
        }
        final int n2 = (n + 7) / 8;
        final byte[] bytes = new byte[n2];
        secureRandom.nextBytes(bytes);
        final int n3 = 8 * n2 - n;
        final byte[] array = bytes;
        final int n4 = 0;
        array[n4] &= (byte)(255 >>> n3);
        return bytes;
    }
    
    static {
        ZERO = BigInteger.valueOf(0L);
        ONE = BigInteger.valueOf(1L);
        TWO = BigInteger.valueOf(2L);
        THREE = BigInteger.valueOf(3L);
        SMALL_PRIMES_PRODUCT = new BigInteger("8138e8a0fcf3a4e84a771d40fd305d7f4aa59306d7251de54d98af8fe95729a1f73d893fa424cd2edc8636a6c3285e022b0e3866a565ae8108eed8591cd4fe8d2ce86165a978d719ebf647f362d33fca29cd179fb42401cbaf3df0c614056f9c8f3cfd51e474afb6bc6974f78db8aba8e9e517fded658591ab7502bd41849462f", 16);
        MAX_SMALL = BigInteger.valueOf(743L).bitLength();
    }
}
