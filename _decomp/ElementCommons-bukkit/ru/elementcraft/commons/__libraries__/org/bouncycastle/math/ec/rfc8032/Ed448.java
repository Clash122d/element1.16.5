// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.rfc8032;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.rfc7748.X448;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHAKEDigest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Xof;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.rfc7748.X448Field;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.raw.Nat;

public abstract class Ed448
{
    private static final long M26L = 67108863L;
    private static final long M28L = 268435455L;
    private static final long M32L = 4294967295L;
    private static final int POINT_BYTES = 57;
    private static final int SCALAR_INTS = 14;
    private static final int SCALAR_BYTES = 57;
    public static final int PREHASH_SIZE = 64;
    public static final int PUBLIC_KEY_SIZE = 57;
    public static final int SECRET_KEY_SIZE = 57;
    public static final int SIGNATURE_SIZE = 114;
    private static final byte[] DOM4_PREFIX;
    private static final int[] P;
    private static final int[] L;
    private static final int L_0 = 78101261;
    private static final int L_1 = 141809365;
    private static final int L_2 = 175155932;
    private static final int L_3 = 64542499;
    private static final int L_4 = 158326419;
    private static final int L_5 = 191173276;
    private static final int L_6 = 104575268;
    private static final int L_7 = 137584065;
    private static final int L4_0 = 43969588;
    private static final int L4_1 = 30366549;
    private static final int L4_2 = 163752818;
    private static final int L4_3 = 258169998;
    private static final int L4_4 = 96434764;
    private static final int L4_5 = 227822194;
    private static final int L4_6 = 149865618;
    private static final int L4_7 = 550336261;
    private static final int[] B_x;
    private static final int[] B_y;
    private static final int C_d = -39081;
    private static final int WNAF_WIDTH_BASE = 7;
    private static final int PRECOMP_BLOCKS = 5;
    private static final int PRECOMP_TEETH = 5;
    private static final int PRECOMP_SPACING = 18;
    private static final int PRECOMP_POINTS = 16;
    private static final int PRECOMP_MASK = 15;
    private static final Object precompLock;
    private static PointExt[] precompBaseTable;
    private static int[] precompBase;
    
    private static byte[] calculateS(final byte[] array, final byte[] array2, final byte[] array3) {
        final int[] array4 = new int[28];
        decodeScalar(array, 0, array4);
        final int[] array5 = new int[14];
        decodeScalar(array2, 0, array5);
        final int[] array6 = new int[14];
        decodeScalar(array3, 0, array6);
        Nat.mulAddTo(14, array5, array6, array4);
        final byte[] array7 = new byte[114];
        for (int i = 0; i < array4.length; ++i) {
            encode32(array4[i], array7, i * 4);
        }
        return reduceScalar(array7);
    }
    
    private static boolean checkContextVar(final byte[] array) {
        return array != null && array.length < 256;
    }
    
    private static int checkPoint(final int[] array, final int[] array2) {
        final int[] create = X448Field.create();
        final int[] create2 = X448Field.create();
        final int[] create3 = X448Field.create();
        X448Field.sqr(array, create2);
        X448Field.sqr(array2, create3);
        X448Field.mul(create2, create3, create);
        X448Field.add(create2, create3, create2);
        X448Field.mul(create, 39081, create);
        X448Field.subOne(create);
        X448Field.add(create, create2, create);
        X448Field.normalize(create);
        return X448Field.isZero(create);
    }
    
    private static int checkPoint(final int[] array, final int[] array2, final int[] array3) {
        final int[] create = X448Field.create();
        final int[] create2 = X448Field.create();
        final int[] create3 = X448Field.create();
        final int[] create4 = X448Field.create();
        X448Field.sqr(array, create2);
        X448Field.sqr(array2, create3);
        X448Field.sqr(array3, create4);
        X448Field.mul(create2, create3, create);
        X448Field.add(create2, create3, create2);
        X448Field.mul(create2, create4, create2);
        X448Field.sqr(create4, create4);
        X448Field.mul(create, 39081, create);
        X448Field.sub(create, create4, create);
        X448Field.add(create, create2, create);
        X448Field.normalize(create);
        return X448Field.isZero(create);
    }
    
    private static boolean checkPointVar(final byte[] array) {
        if ((array[56] & 0x7F) != 0x0) {
            return false;
        }
        final int[] array2 = new int[14];
        decode32(array, 0, array2, 0, 14);
        return !Nat.gte(14, array2, Ed448.P);
    }
    
    private static boolean checkScalarVar(final byte[] array) {
        if (array[56] != 0) {
            return false;
        }
        final int[] array2 = new int[14];
        decodeScalar(array, 0, array2);
        return !Nat.gte(14, array2, Ed448.L);
    }
    
    public static Xof createPrehash() {
        return createXof();
    }
    
    private static Xof createXof() {
        return new SHAKEDigest(256);
    }
    
    private static int decode16(final byte[] array, int n) {
        return (array[n] & 0xFF) | (array[++n] & 0xFF) << 8;
    }
    
    private static int decode24(final byte[] array, int n) {
        return (array[n] & 0xFF) | (array[++n] & 0xFF) << 8 | (array[++n] & 0xFF) << 16;
    }
    
    private static int decode32(final byte[] array, int n) {
        return (array[n] & 0xFF) | (array[++n] & 0xFF) << 8 | (array[++n] & 0xFF) << 16 | array[++n] << 24;
    }
    
    private static void decode32(final byte[] array, final int n, final int[] array2, final int n2, final int n3) {
        for (int i = 0; i < n3; ++i) {
            array2[n2 + i] = decode32(array, n + i * 4);
        }
    }
    
    private static boolean decodePointVar(final byte[] array, final int n, final boolean b, final PointExt pointExt) {
        final byte[] copyOfRange = Arrays.copyOfRange(array, n, n + 57);
        if (!checkPointVar(copyOfRange)) {
            return false;
        }
        final int n2 = (copyOfRange[56] & 0x80) >>> 7;
        final byte[] array2 = copyOfRange;
        final int n3 = 56;
        array2[n3] &= 0x7F;
        X448Field.decode(copyOfRange, 0, pointExt.y);
        final int[] create = X448Field.create();
        final int[] create2 = X448Field.create();
        X448Field.sqr(pointExt.y, create);
        X448Field.mul(create, 39081, create2);
        X448Field.negate(create, create);
        X448Field.addOne(create);
        X448Field.addOne(create2);
        if (!X448Field.sqrtRatioVar(create, create2, pointExt.x)) {
            return false;
        }
        X448Field.normalize(pointExt.x);
        if (n2 == 1 && X448Field.isZeroVar(pointExt.x)) {
            return false;
        }
        if (b ^ n2 != (pointExt.x[0] & 0x1)) {
            X448Field.negate(pointExt.x, pointExt.x);
        }
        pointExtendXY(pointExt);
        return true;
    }
    
    private static void decodeScalar(final byte[] array, final int n, final int[] array2) {
        decode32(array, n, array2, 0, 14);
    }
    
    private static void dom4(final Xof xof, final byte b, final byte[] array) {
        final int length = Ed448.DOM4_PREFIX.length;
        final byte[] array2 = new byte[length + 2 + array.length];
        System.arraycopy(Ed448.DOM4_PREFIX, 0, array2, 0, length);
        array2[length] = b;
        array2[length + 1] = (byte)array.length;
        System.arraycopy(array, 0, array2, length + 2, array.length);
        xof.update(array2, 0, array2.length);
    }
    
    private static void encode24(final int n, final byte[] array, int n2) {
        array[n2] = (byte)n;
        array[++n2] = (byte)(n >>> 8);
        array[++n2] = (byte)(n >>> 16);
    }
    
    private static void encode32(final int n, final byte[] array, int n2) {
        array[n2] = (byte)n;
        array[++n2] = (byte)(n >>> 8);
        array[++n2] = (byte)(n >>> 16);
        array[++n2] = (byte)(n >>> 24);
    }
    
    private static void encode56(final long n, final byte[] array, final int n2) {
        encode32((int)n, array, n2);
        encode24((int)(n >>> 32), array, n2 + 4);
    }
    
    private static int encodePoint(final PointExt pointExt, final byte[] array, final int n) {
        final int[] create = X448Field.create();
        final int[] create2 = X448Field.create();
        X448Field.inv(pointExt.z, create2);
        X448Field.mul(pointExt.x, create2, create);
        X448Field.mul(pointExt.y, create2, create2);
        X448Field.normalize(create);
        X448Field.normalize(create2);
        final int checkPoint = checkPoint(create, create2);
        X448Field.encode(create2, array, n);
        array[n + 57 - 1] = (byte)((create[0] & 0x1) << 7);
        return checkPoint;
    }
    
    public static void generatePrivateKey(final SecureRandom secureRandom, final byte[] bytes) {
        secureRandom.nextBytes(bytes);
    }
    
    public static void generatePublicKey(final byte[] array, final int n, final byte[] array2, final int n2) {
        final Xof xof = createXof();
        final byte[] array3 = new byte[114];
        xof.update(array, n, 57);
        xof.doFinal(array3, 0, array3.length);
        final byte[] array4 = new byte[57];
        pruneScalar(array3, 0, array4);
        scalarMultBaseEncoded(array4, array2, n2);
    }
    
    private static int getWindow4(final int[] array, final int n) {
        return array[n >>> 3] >>> ((n & 0x7) << 2) & 0xF;
    }
    
    private static byte[] getWnafVar(final int[] array, final int n) {
        final int[] array2 = new int[28];
        int length = array2.length;
        int n2 = 0;
        int n3 = 14;
        while (--n3 >= 0) {
            final int n4 = array[n3];
            array2[--length] = (n4 >>> 16 | n2 << 16);
            n2 = (array2[--length] = n4);
        }
        final byte[] array3 = new byte[447];
        final int n5 = 1 << n;
        final int n6 = n5 - 1;
        final int n7 = n5 >>> 1;
        int i = 0;
        int n8 = 0;
        for (int j = 0; j < array2.length; ++j, i -= 16) {
            final int n9 = array2[j];
            while (i < 16) {
                final int n10 = n9 >>> i;
                if ((n10 & 0x1) == n8) {
                    ++i;
                }
                else {
                    final int n11 = (n10 & n6) + n8;
                    final int n12 = n11 & n7;
                    final int n13 = n11 - (n12 << 1);
                    n8 = n12 >>> n - 1;
                    array3[(j << 4) + i] = (byte)n13;
                    i += n;
                }
            }
        }
        return array3;
    }
    
    private static void implSign(final Xof xof, final byte[] array, final byte[] array2, final byte[] array3, final int n, final byte[] array4, final byte b, final byte[] array5, final int n2, final int n3, final byte[] array6, final int n4) {
        dom4(xof, b, array4);
        xof.update(array, 57, 57);
        xof.update(array5, n2, n3);
        xof.doFinal(array, 0, array.length);
        final byte[] reduceScalar = reduceScalar(array);
        final byte[] array7 = new byte[57];
        scalarMultBaseEncoded(reduceScalar, array7, 0);
        dom4(xof, b, array4);
        xof.update(array7, 0, 57);
        xof.update(array3, n, 57);
        xof.update(array5, n2, n3);
        xof.doFinal(array, 0, array.length);
        final byte[] calculateS = calculateS(reduceScalar, reduceScalar(array), array2);
        System.arraycopy(array7, 0, array6, n4, 57);
        System.arraycopy(calculateS, 0, array6, n4 + 57, 57);
    }
    
    private static void implSign(final byte[] array, final int n, final byte[] array2, final byte b, final byte[] array3, final int n2, final int n3, final byte[] array4, final int n4) {
        if (!checkContextVar(array2)) {
            throw new IllegalArgumentException("ctx");
        }
        final Xof xof = createXof();
        final byte[] array5 = new byte[114];
        xof.update(array, n, 57);
        xof.doFinal(array5, 0, array5.length);
        final byte[] array6 = new byte[57];
        pruneScalar(array5, 0, array6);
        final byte[] array7 = new byte[57];
        scalarMultBaseEncoded(array6, array7, 0);
        implSign(xof, array5, array6, array7, 0, array2, b, array3, n2, n3, array4, n4);
    }
    
    private static void implSign(final byte[] array, final int n, final byte[] array2, final int n2, final byte[] array3, final byte b, final byte[] array4, final int n3, final int n4, final byte[] array5, final int n5) {
        if (!checkContextVar(array3)) {
            throw new IllegalArgumentException("ctx");
        }
        final Xof xof = createXof();
        final byte[] array6 = new byte[114];
        xof.update(array, n, 57);
        xof.doFinal(array6, 0, array6.length);
        final byte[] array7 = new byte[57];
        pruneScalar(array6, 0, array7);
        implSign(xof, array6, array7, array2, n2, array3, b, array4, n3, n4, array5, n5);
    }
    
    private static boolean implVerify(final byte[] array, final int n, final byte[] array2, final int n2, final byte[] array3, final byte b, final byte[] array4, final int n3, final int n4) {
        if (!checkContextVar(array3)) {
            throw new IllegalArgumentException("ctx");
        }
        final byte[] copyOfRange = Arrays.copyOfRange(array, n, n + 57);
        final byte[] copyOfRange2 = Arrays.copyOfRange(array, n + 57, n + 114);
        if (!checkPointVar(copyOfRange)) {
            return false;
        }
        if (!checkScalarVar(copyOfRange2)) {
            return false;
        }
        final PointExt pointExt = new PointExt();
        if (!decodePointVar(array2, n2, true, pointExt)) {
            return false;
        }
        final Xof xof = createXof();
        final byte[] array5 = new byte[114];
        dom4(xof, b, array3);
        xof.update(copyOfRange, 0, 57);
        xof.update(array2, n2, 57);
        xof.update(array4, n3, n4);
        xof.doFinal(array5, 0, array5.length);
        final byte[] reduceScalar = reduceScalar(array5);
        final int[] array6 = new int[14];
        decodeScalar(copyOfRange2, 0, array6);
        final int[] array7 = new int[14];
        decodeScalar(reduceScalar, 0, array7);
        final PointExt pointExt2 = new PointExt();
        scalarMultStrausVar(array6, array7, pointExt, pointExt2);
        final byte[] array8 = new byte[57];
        return 0 != encodePoint(pointExt2, array8, 0) && Arrays.areEqual(array8, copyOfRange);
    }
    
    private static void pointAdd(final PointExt pointExt, final PointExt pointExt2) {
        final int[] create = X448Field.create();
        final int[] create2 = X448Field.create();
        final int[] create3 = X448Field.create();
        final int[] create4 = X448Field.create();
        final int[] create5 = X448Field.create();
        final int[] create6 = X448Field.create();
        final int[] create7 = X448Field.create();
        final int[] create8 = X448Field.create();
        X448Field.mul(pointExt.z, pointExt2.z, create);
        X448Field.sqr(create, create2);
        X448Field.mul(pointExt.x, pointExt2.x, create3);
        X448Field.mul(pointExt.y, pointExt2.y, create4);
        X448Field.mul(create3, create4, create5);
        X448Field.mul(create5, 39081, create5);
        X448Field.add(create2, create5, create6);
        X448Field.sub(create2, create5, create7);
        X448Field.add(pointExt.x, pointExt.y, create2);
        X448Field.add(pointExt2.x, pointExt2.y, create5);
        X448Field.mul(create2, create5, create8);
        X448Field.add(create4, create3, create2);
        X448Field.sub(create4, create3, create5);
        X448Field.carry(create2);
        X448Field.sub(create8, create2, create8);
        X448Field.mul(create8, create, create8);
        X448Field.mul(create5, create, create5);
        X448Field.mul(create6, create8, pointExt2.x);
        X448Field.mul(create5, create7, pointExt2.y);
        X448Field.mul(create6, create7, pointExt2.z);
    }
    
    private static void pointAddVar(final boolean b, final PointExt pointExt, final PointExt pointExt2) {
        final int[] create = X448Field.create();
        final int[] create2 = X448Field.create();
        final int[] create3 = X448Field.create();
        final int[] create4 = X448Field.create();
        final int[] create5 = X448Field.create();
        final int[] create6 = X448Field.create();
        final int[] create7 = X448Field.create();
        final int[] create8 = X448Field.create();
        int[] array;
        int[] array2;
        int[] array3;
        int[] array4;
        if (b) {
            array = create5;
            array2 = create2;
            array3 = create7;
            array4 = create6;
            X448Field.sub(pointExt.y, pointExt.x, create8);
        }
        else {
            array = create2;
            array2 = create5;
            array3 = create6;
            array4 = create7;
            X448Field.add(pointExt.y, pointExt.x, create8);
        }
        X448Field.mul(pointExt.z, pointExt2.z, create);
        X448Field.sqr(create, create2);
        X448Field.mul(pointExt.x, pointExt2.x, create3);
        X448Field.mul(pointExt.y, pointExt2.y, create4);
        X448Field.mul(create3, create4, create5);
        X448Field.mul(create5, 39081, create5);
        X448Field.add(create2, create5, array3);
        X448Field.sub(create2, create5, array4);
        X448Field.add(pointExt2.x, pointExt2.y, create5);
        X448Field.mul(create8, create5, create8);
        X448Field.add(create4, create3, array);
        X448Field.sub(create4, create3, array2);
        X448Field.carry(array);
        X448Field.sub(create8, create2, create8);
        X448Field.mul(create8, create, create8);
        X448Field.mul(create5, create, create5);
        X448Field.mul(create6, create8, pointExt2.x);
        X448Field.mul(create5, create7, pointExt2.y);
        X448Field.mul(create6, create7, pointExt2.z);
    }
    
    private static void pointAddPrecomp(final PointPrecomp pointPrecomp, final PointExt pointExt) {
        final int[] create = X448Field.create();
        final int[] create2 = X448Field.create();
        final int[] create3 = X448Field.create();
        final int[] create4 = X448Field.create();
        final int[] create5 = X448Field.create();
        final int[] create6 = X448Field.create();
        final int[] create7 = X448Field.create();
        X448Field.sqr(pointExt.z, create);
        X448Field.mul(pointPrecomp.x, pointExt.x, create2);
        X448Field.mul(pointPrecomp.y, pointExt.y, create3);
        X448Field.mul(create2, create3, create4);
        X448Field.mul(create4, 39081, create4);
        X448Field.add(create, create4, create5);
        X448Field.sub(create, create4, create6);
        X448Field.add(pointPrecomp.x, pointPrecomp.y, create);
        X448Field.add(pointExt.x, pointExt.y, create4);
        X448Field.mul(create, create4, create7);
        X448Field.add(create3, create2, create);
        X448Field.sub(create3, create2, create4);
        X448Field.carry(create);
        X448Field.sub(create7, create, create7);
        X448Field.mul(create7, pointExt.z, create7);
        X448Field.mul(create4, pointExt.z, create4);
        X448Field.mul(create5, create7, pointExt.x);
        X448Field.mul(create4, create6, pointExt.y);
        X448Field.mul(create5, create6, pointExt.z);
    }
    
    private static PointExt pointCopy(final PointExt pointExt) {
        final PointExt pointExt2 = new PointExt();
        pointCopy(pointExt, pointExt2);
        return pointExt2;
    }
    
    private static void pointCopy(final PointExt pointExt, final PointExt pointExt2) {
        X448Field.copy(pointExt.x, 0, pointExt2.x, 0);
        X448Field.copy(pointExt.y, 0, pointExt2.y, 0);
        X448Field.copy(pointExt.z, 0, pointExt2.z, 0);
    }
    
    private static void pointDouble(final PointExt pointExt) {
        final int[] create = X448Field.create();
        final int[] create2 = X448Field.create();
        final int[] create3 = X448Field.create();
        final int[] create4 = X448Field.create();
        final int[] create5 = X448Field.create();
        final int[] create6 = X448Field.create();
        X448Field.add(pointExt.x, pointExt.y, create);
        X448Field.sqr(create, create);
        X448Field.sqr(pointExt.x, create2);
        X448Field.sqr(pointExt.y, create3);
        X448Field.add(create2, create3, create4);
        X448Field.carry(create4);
        X448Field.sqr(pointExt.z, create5);
        X448Field.add(create5, create5, create5);
        X448Field.carry(create5);
        X448Field.sub(create4, create5, create6);
        X448Field.sub(create, create4, create);
        X448Field.sub(create2, create3, create2);
        X448Field.mul(create, create6, pointExt.x);
        X448Field.mul(create4, create2, pointExt.y);
        X448Field.mul(create4, create6, pointExt.z);
    }
    
    private static void pointExtendXY(final PointExt pointExt) {
        X448Field.one(pointExt.z);
    }
    
    private static void pointLookup(final int n, final int n2, final PointPrecomp pointPrecomp) {
        int n3 = n * 16 * 2 * 16;
        for (int i = 0; i < 16; ++i) {
            final int n4 = (i ^ n2) - 1 >> 31;
            X448Field.cmov(n4, Ed448.precompBase, n3, pointPrecomp.x, 0);
            n3 += 16;
            X448Field.cmov(n4, Ed448.precompBase, n3, pointPrecomp.y, 0);
            n3 += 16;
        }
    }
    
    private static void pointLookup(final int[] array, final int n, final int[] array2, final PointExt pointExt) {
        final int window4 = getWindow4(array, n);
        final int n2 = window4 >>> 3 ^ 0x1;
        final int n3 = (window4 ^ -n2) & 0x7;
        int i = 0;
        int n4 = 0;
        while (i < 8) {
            final int n5 = (i ^ n3) - 1 >> 31;
            X448Field.cmov(n5, array2, n4, pointExt.x, 0);
            n4 += 16;
            X448Field.cmov(n5, array2, n4, pointExt.y, 0);
            n4 += 16;
            X448Field.cmov(n5, array2, n4, pointExt.z, 0);
            n4 += 16;
            ++i;
        }
        X448Field.cnegate(n2, pointExt.x);
    }
    
    private static int[] pointPrecompute(final PointExt pointExt, final int n) {
        final PointExt pointCopy = pointCopy(pointExt);
        final PointExt pointCopy2 = pointCopy(pointCopy);
        pointDouble(pointCopy2);
        final int[] table = X448Field.createTable(n * 3);
        int n2 = 0;
        int n3 = 0;
        while (true) {
            X448Field.copy(pointCopy.x, 0, table, n2);
            n2 += 16;
            X448Field.copy(pointCopy.y, 0, table, n2);
            n2 += 16;
            X448Field.copy(pointCopy.z, 0, table, n2);
            n2 += 16;
            if (++n3 == n) {
                break;
            }
            pointAdd(pointCopy2, pointCopy);
        }
        return table;
    }
    
    private static PointExt[] pointPrecomputeVar(final PointExt pointExt, final int n) {
        final PointExt pointCopy = pointCopy(pointExt);
        pointDouble(pointCopy);
        final PointExt[] array = new PointExt[n];
        array[0] = pointCopy(pointExt);
        for (int i = 1; i < n; ++i) {
            pointAddVar(false, pointCopy, array[i] = pointCopy(array[i - 1]));
        }
        return array;
    }
    
    private static void pointSetNeutral(final PointExt pointExt) {
        X448Field.zero(pointExt.x);
        X448Field.one(pointExt.y);
        X448Field.one(pointExt.z);
    }
    
    public static void precompute() {
        synchronized (Ed448.precompLock) {
            if (Ed448.precompBase != null) {
                return;
            }
            final PointExt pointExt = new PointExt();
            X448Field.copy(Ed448.B_x, 0, pointExt.x, 0);
            X448Field.copy(Ed448.B_y, 0, pointExt.y, 0);
            pointExtendXY(pointExt);
            Ed448.precompBaseTable = pointPrecomputeVar(pointExt, 32);
            Ed448.precompBase = X448Field.createTable(160);
            int n = 0;
            for (int i = 0; i < 5; ++i) {
                final PointExt[] array = new PointExt[5];
                final PointExt pointExt2 = new PointExt();
                pointSetNeutral(pointExt2);
                for (int j = 0; j < 5; ++j) {
                    pointAddVar(true, pointExt, pointExt2);
                    pointDouble(pointExt);
                    array[j] = pointCopy(pointExt);
                    if (i + j != 8) {
                        for (int k = 1; k < 18; ++k) {
                            pointDouble(pointExt);
                        }
                    }
                }
                final PointExt[] array2 = new PointExt[16];
                int n2 = 0;
                array2[n2++] = pointExt2;
                for (int l = 0; l < 4; ++l) {
                    for (int n3 = 1 << l, n4 = 0; n4 < n3; ++n4, ++n2) {
                        array2[n2] = pointCopy(array2[n2 - n3]);
                        pointAddVar(false, array[l], array2[n2]);
                    }
                }
                final int[] table = X448Field.createTable(16);
                final int[] create = X448Field.create();
                X448Field.copy(array2[0].z, 0, create, 0);
                X448Field.copy(create, 0, table, 0);
                int n5 = 0;
                while (++n5 < 16) {
                    X448Field.mul(create, array2[n5].z, create);
                    X448Field.copy(create, 0, table, n5 * 16);
                }
                X448Field.invVar(create, create);
                --n5;
                final int[] create2 = X448Field.create();
                while (n5 > 0) {
                    final int n6 = n5--;
                    X448Field.copy(table, n5 * 16, create2, 0);
                    X448Field.mul(create2, create, create2);
                    X448Field.copy(create2, 0, table, n6 * 16);
                    X448Field.mul(create, array2[n6].z, create);
                }
                X448Field.copy(create, 0, table, 0);
                for (int n7 = 0; n7 < 16; ++n7) {
                    final PointExt pointExt3 = array2[n7];
                    X448Field.copy(table, n7 * 16, pointExt3.z, 0);
                    X448Field.mul(pointExt3.x, pointExt3.z, pointExt3.x);
                    X448Field.mul(pointExt3.y, pointExt3.z, pointExt3.y);
                    X448Field.copy(pointExt3.x, 0, Ed448.precompBase, n);
                    n += 16;
                    X448Field.copy(pointExt3.y, 0, Ed448.precompBase, n);
                    n += 16;
                }
            }
        }
    }
    
    private static void pruneScalar(final byte[] array, final int n, final byte[] array2) {
        System.arraycopy(array, n, array2, 0, 56);
        final int n2 = 0;
        array2[n2] &= (byte)252;
        final int n3 = 55;
        array2[n3] |= (byte)128;
        array2[56] = 0;
    }
    
    private static byte[] reduceScalar(final byte[] array) {
        final long n = (long)decode32(array, 0) & 0xFFFFFFFFL;
        final long n2 = (long)(decode24(array, 4) << 4) & 0xFFFFFFFFL;
        final long n3 = (long)decode32(array, 7) & 0xFFFFFFFFL;
        final long n4 = (long)(decode24(array, 11) << 4) & 0xFFFFFFFFL;
        final long n5 = (long)decode32(array, 14) & 0xFFFFFFFFL;
        final long n6 = (long)(decode24(array, 18) << 4) & 0xFFFFFFFFL;
        final long n7 = (long)decode32(array, 21) & 0xFFFFFFFFL;
        final long n8 = (long)(decode24(array, 25) << 4) & 0xFFFFFFFFL;
        final long n9 = (long)decode32(array, 28) & 0xFFFFFFFFL;
        final long n10 = (long)(decode24(array, 32) << 4) & 0xFFFFFFFFL;
        final long n11 = (long)decode32(array, 35) & 0xFFFFFFFFL;
        final long n12 = (long)(decode24(array, 39) << 4) & 0xFFFFFFFFL;
        final long n13 = (long)decode32(array, 42) & 0xFFFFFFFFL;
        final long n14 = (long)(decode24(array, 46) << 4) & 0xFFFFFFFFL;
        final long n15 = (long)decode32(array, 49) & 0xFFFFFFFFL;
        final long n16 = (long)(decode24(array, 53) << 4) & 0xFFFFFFFFL;
        final long n17 = (long)decode32(array, 56) & 0xFFFFFFFFL;
        final long n18 = (long)(decode24(array, 60) << 4) & 0xFFFFFFFFL;
        final long n19 = (long)decode32(array, 63) & 0xFFFFFFFFL;
        final long n20 = (long)(decode24(array, 67) << 4) & 0xFFFFFFFFL;
        final long n21 = (long)decode32(array, 70) & 0xFFFFFFFFL;
        final long n22 = (long)(decode24(array, 74) << 4) & 0xFFFFFFFFL;
        final long n23 = (long)decode32(array, 77) & 0xFFFFFFFFL;
        final long n24 = (long)(decode24(array, 81) << 4) & 0xFFFFFFFFL;
        final long n25 = (long)decode32(array, 84) & 0xFFFFFFFFL;
        final long n26 = (long)(decode24(array, 88) << 4) & 0xFFFFFFFFL;
        final long n27 = (long)decode32(array, 91) & 0xFFFFFFFFL;
        final long n28 = (long)(decode24(array, 95) << 4) & 0xFFFFFFFFL;
        final long n29 = (long)decode32(array, 98) & 0xFFFFFFFFL;
        final long n30 = (long)(decode24(array, 102) << 4) & 0xFFFFFFFFL;
        final long n31 = (long)decode32(array, 105) & 0xFFFFFFFFL;
        final long n32 = (long)(decode24(array, 109) << 4) & 0xFFFFFFFFL;
        final long n33 = (long)decode16(array, 112) & 0xFFFFFFFFL;
        final long n34 = n17 + n33 * 43969588L;
        final long n35 = n18 + n33 * 30366549L;
        final long n36 = n19 + n33 * 163752818L;
        final long n37 = n20 + n33 * 258169998L;
        final long n38 = n21 + n33 * 96434764L;
        final long n39 = n22 + n33 * 227822194L;
        final long n40 = n23 + n33 * 149865618L;
        final long n41 = n24 + n33 * 550336261L;
        final long n42 = n32 + (n31 >>> 28);
        final long n43 = n31 & 0xFFFFFFFL;
        final long n44 = n16 + n42 * 43969588L;
        final long n45 = n34 + n42 * 30366549L;
        final long n46 = n35 + n42 * 163752818L;
        final long n47 = n36 + n42 * 258169998L;
        final long n48 = n37 + n42 * 96434764L;
        final long n49 = n38 + n42 * 227822194L;
        final long n50 = n39 + n42 * 149865618L;
        final long n51 = n40 + n42 * 550336261L;
        final long n52 = n15 + n43 * 43969588L;
        final long n53 = n44 + n43 * 30366549L;
        final long n54 = n45 + n43 * 163752818L;
        final long n55 = n46 + n43 * 258169998L;
        final long n56 = n47 + n43 * 96434764L;
        final long n57 = n48 + n43 * 227822194L;
        final long n58 = n49 + n43 * 149865618L;
        final long n59 = n50 + n43 * 550336261L;
        final long n60 = n30 + (n29 >>> 28);
        final long n61 = n29 & 0xFFFFFFFL;
        final long n62 = n14 + n60 * 43969588L;
        final long n63 = n52 + n60 * 30366549L;
        final long n64 = n53 + n60 * 163752818L;
        final long n65 = n54 + n60 * 258169998L;
        final long n66 = n55 + n60 * 96434764L;
        final long n67 = n56 + n60 * 227822194L;
        final long n68 = n57 + n60 * 149865618L;
        final long n69 = n58 + n60 * 550336261L;
        final long n70 = n13 + n61 * 43969588L;
        final long n71 = n62 + n61 * 30366549L;
        final long n72 = n63 + n61 * 163752818L;
        final long n73 = n64 + n61 * 258169998L;
        final long n74 = n65 + n61 * 96434764L;
        final long n75 = n66 + n61 * 227822194L;
        final long n76 = n67 + n61 * 149865618L;
        final long n77 = n68 + n61 * 550336261L;
        final long n78 = n28 + (n27 >>> 28);
        final long n79 = n27 & 0xFFFFFFFL;
        final long n80 = n12 + n78 * 43969588L;
        final long n81 = n70 + n78 * 30366549L;
        final long n82 = n71 + n78 * 163752818L;
        final long n83 = n72 + n78 * 258169998L;
        final long n84 = n73 + n78 * 96434764L;
        final long n85 = n74 + n78 * 227822194L;
        final long n86 = n75 + n78 * 149865618L;
        final long n87 = n76 + n78 * 550336261L;
        final long n88 = n11 + n79 * 43969588L;
        final long n89 = n80 + n79 * 30366549L;
        final long n90 = n81 + n79 * 163752818L;
        final long n91 = n82 + n79 * 258169998L;
        final long n92 = n83 + n79 * 96434764L;
        final long n93 = n84 + n79 * 227822194L;
        final long n94 = n85 + n79 * 149865618L;
        final long n95 = n86 + n79 * 550336261L;
        final long n96 = n26 + (n25 >>> 28);
        final long n97 = n25 & 0xFFFFFFFL;
        final long n98 = n10 + n96 * 43969588L;
        final long n99 = n88 + n96 * 30366549L;
        final long n100 = n89 + n96 * 163752818L;
        final long n101 = n90 + n96 * 258169998L;
        final long n102 = n91 + n96 * 96434764L;
        final long n103 = n92 + n96 * 227822194L;
        final long n104 = n93 + n96 * 149865618L;
        final long n105 = n94 + n96 * 550336261L;
        final long n106 = n59 + (n69 >>> 28);
        final long n107 = n69 & 0xFFFFFFFL;
        final long n108 = n51 + (n106 >>> 28);
        final long n109 = n106 & 0xFFFFFFFL;
        final long n110 = n41 + (n108 >>> 28);
        final long n111 = n108 & 0xFFFFFFFL;
        final long n112 = n97 + (n110 >>> 28);
        final long n113 = n110 & 0xFFFFFFFL;
        final long n114 = n9 + n112 * 43969588L;
        final long n115 = n98 + n112 * 30366549L;
        final long n116 = n99 + n112 * 163752818L;
        final long n117 = n100 + n112 * 258169998L;
        final long n118 = n101 + n112 * 96434764L;
        final long n119 = n102 + n112 * 227822194L;
        final long n120 = n103 + n112 * 149865618L;
        final long n121 = n104 + n112 * 550336261L;
        final long n122 = n8 + n113 * 43969588L;
        final long n123 = n114 + n113 * 30366549L;
        final long n124 = n115 + n113 * 163752818L;
        final long n125 = n116 + n113 * 258169998L;
        final long n126 = n117 + n113 * 96434764L;
        final long n127 = n118 + n113 * 227822194L;
        final long n128 = n119 + n113 * 149865618L;
        final long n129 = n120 + n113 * 550336261L;
        final long n130 = n7 + n111 * 43969588L;
        final long n131 = n122 + n111 * 30366549L;
        final long n132 = n123 + n111 * 163752818L;
        final long n133 = n124 + n111 * 258169998L;
        final long n134 = n125 + n111 * 96434764L;
        final long n135 = n126 + n111 * 227822194L;
        final long n136 = n127 + n111 * 149865618L;
        final long n137 = n128 + n111 * 550336261L;
        final long n138 = n87 + (n95 >>> 28);
        final long n139 = n95 & 0xFFFFFFFL;
        final long n140 = n77 + (n138 >>> 28);
        final long n141 = n138 & 0xFFFFFFFL;
        final long n142 = n107 + (n140 >>> 28);
        final long n143 = n140 & 0xFFFFFFFL;
        final long n144 = n109 + (n142 >>> 28);
        final long n145 = n142 & 0xFFFFFFFL;
        final long n146 = n6 + n144 * 43969588L;
        final long n147 = n130 + n144 * 30366549L;
        final long n148 = n131 + n144 * 163752818L;
        final long n149 = n132 + n144 * 258169998L;
        final long n150 = n133 + n144 * 96434764L;
        final long n151 = n134 + n144 * 227822194L;
        final long n152 = n135 + n144 * 149865618L;
        final long n153 = n136 + n144 * 550336261L;
        final long n154 = n5 + n145 * 43969588L;
        final long n155 = n146 + n145 * 30366549L;
        final long n156 = n147 + n145 * 163752818L;
        final long n157 = n148 + n145 * 258169998L;
        final long n158 = n149 + n145 * 96434764L;
        final long n159 = n150 + n145 * 227822194L;
        final long n160 = n151 + n145 * 149865618L;
        final long n161 = n152 + n145 * 550336261L;
        final long n162 = n4 + n143 * 43969588L;
        final long n163 = n154 + n143 * 30366549L;
        final long n164 = n155 + n143 * 163752818L;
        final long n165 = n156 + n143 * 258169998L;
        final long n166 = n157 + n143 * 96434764L;
        final long n167 = n158 + n143 * 227822194L;
        final long n168 = n159 + n143 * 149865618L;
        final long n169 = n160 + n143 * 550336261L;
        final long n170 = n121 + (n129 >>> 28);
        final long n171 = n129 & 0xFFFFFFFL;
        final long n172 = n105 + (n170 >>> 28);
        final long n173 = n170 & 0xFFFFFFFL;
        final long n174 = n139 + (n172 >>> 28);
        final long n175 = n172 & 0xFFFFFFFL;
        final long n176 = n141 + (n174 >>> 28);
        final long n177 = n174 & 0xFFFFFFFL;
        final long n178 = n3 + n176 * 43969588L;
        final long n179 = n162 + n176 * 30366549L;
        final long n180 = n163 + n176 * 163752818L;
        final long n181 = n164 + n176 * 258169998L;
        final long n182 = n165 + n176 * 96434764L;
        final long n183 = n166 + n176 * 227822194L;
        final long n184 = n167 + n176 * 149865618L;
        final long n185 = n168 + n176 * 550336261L;
        final long n186 = n2 + n177 * 43969588L;
        final long n187 = n178 + n177 * 30366549L;
        final long n188 = n179 + n177 * 163752818L;
        final long n189 = n180 + n177 * 258169998L;
        final long n190 = n181 + n177 * 96434764L;
        final long n191 = n182 + n177 * 227822194L;
        final long n192 = n183 + n177 * 149865618L;
        final long n193 = n184 + n177 * 550336261L;
        final long n194 = n175 * 4L + (n173 >>> 26);
        final long n195 = n173 & 0x3FFFFFFL;
        final long n196 = n194 + 1L;
        final long n197 = n + n196 * 78101261L;
        final long n198 = n186 + n196 * 141809365L;
        final long n199 = n187 + n196 * 175155932L;
        final long n200 = n188 + n196 * 64542499L;
        final long n201 = n189 + n196 * 158326419L;
        final long n202 = n190 + n196 * 191173276L;
        final long n203 = n191 + n196 * 104575268L;
        final long n204 = n192 + n196 * 137584065L;
        final long n205 = n198 + (n197 >>> 28);
        final long n206 = n197 & 0xFFFFFFFL;
        final long n207 = n199 + (n205 >>> 28);
        final long n208 = n205 & 0xFFFFFFFL;
        final long n209 = n200 + (n207 >>> 28);
        final long n210 = n207 & 0xFFFFFFFL;
        final long n211 = n201 + (n209 >>> 28);
        final long n212 = n209 & 0xFFFFFFFL;
        final long n213 = n202 + (n211 >>> 28);
        final long n214 = n211 & 0xFFFFFFFL;
        final long n215 = n203 + (n213 >>> 28);
        final long n216 = n213 & 0xFFFFFFFL;
        final long n217 = n204 + (n215 >>> 28);
        final long n218 = n215 & 0xFFFFFFFL;
        final long n219 = n193 + (n217 >>> 28);
        final long n220 = n217 & 0xFFFFFFFL;
        final long n221 = n185 + (n219 >>> 28);
        final long n222 = n219 & 0xFFFFFFFL;
        final long n223 = n169 + (n221 >>> 28);
        final long n224 = n221 & 0xFFFFFFFL;
        final long n225 = n161 + (n223 >>> 28);
        final long n226 = n223 & 0xFFFFFFFL;
        final long n227 = n153 + (n225 >>> 28);
        final long n228 = n225 & 0xFFFFFFFL;
        final long n229 = n137 + (n227 >>> 28);
        final long n230 = n227 & 0xFFFFFFFL;
        final long n231 = n171 + (n229 >>> 28);
        final long n232 = n229 & 0xFFFFFFFL;
        final long n233 = n195 + (n231 >>> 28);
        final long n234 = n231 & 0xFFFFFFFL;
        final long n235 = n233 >>> 26;
        final long n236 = n233 & 0x3FFFFFFL;
        final long n237 = n235 - 1L;
        final long n238 = n206 - (n237 & 0x4A7BB0DL);
        final long n239 = n208 - (n237 & 0x873D6D5L);
        final long n240 = n210 - (n237 & 0xA70AADCL);
        final long n241 = n212 - (n237 & 0x3D8D723L);
        final long n242 = n214 - (n237 & 0x96FDE93L);
        final long n243 = n216 - (n237 & 0xB65129CL);
        final long n244 = n218 - (n237 & 0x63BB124L);
        final long n245 = n220 - (n237 & 0x8335DC1L);
        final long n246 = n239 + (n238 >> 28);
        final long n247 = n238 & 0xFFFFFFFL;
        final long n248 = n240 + (n246 >> 28);
        final long n249 = n246 & 0xFFFFFFFL;
        final long n250 = n241 + (n248 >> 28);
        final long n251 = n248 & 0xFFFFFFFL;
        final long n252 = n242 + (n250 >> 28);
        final long n253 = n250 & 0xFFFFFFFL;
        final long n254 = n243 + (n252 >> 28);
        final long n255 = n252 & 0xFFFFFFFL;
        final long n256 = n244 + (n254 >> 28);
        final long n257 = n254 & 0xFFFFFFFL;
        final long n258 = n245 + (n256 >> 28);
        final long n259 = n256 & 0xFFFFFFFL;
        final long n260 = n222 + (n258 >> 28);
        final long n261 = n258 & 0xFFFFFFFL;
        final long n262 = n224 + (n260 >> 28);
        final long n263 = n260 & 0xFFFFFFFL;
        final long n264 = n226 + (n262 >> 28);
        final long n265 = n262 & 0xFFFFFFFL;
        final long n266 = n228 + (n264 >> 28);
        final long n267 = n264 & 0xFFFFFFFL;
        final long n268 = n230 + (n266 >> 28);
        final long n269 = n266 & 0xFFFFFFFL;
        final long n270 = n232 + (n268 >> 28);
        final long n271 = n268 & 0xFFFFFFFL;
        final long n272 = n234 + (n270 >> 28);
        final long n273 = n270 & 0xFFFFFFFL;
        final long n274 = n236 + (n272 >> 28);
        final long n275 = n272 & 0xFFFFFFFL;
        final byte[] array2 = new byte[57];
        encode56(n247 | n249 << 28, array2, 0);
        encode56(n251 | n253 << 28, array2, 7);
        encode56(n255 | n257 << 28, array2, 14);
        encode56(n259 | n261 << 28, array2, 21);
        encode56(n263 | n265 << 28, array2, 28);
        encode56(n267 | n269 << 28, array2, 35);
        encode56(n271 | n273 << 28, array2, 42);
        encode56(n275 | n274 << 28, array2, 49);
        return array2;
    }
    
    private static void scalarMult(final byte[] array, final PointExt pointExt, final PointExt pointExt2) {
        final int[] array2 = new int[14];
        decodeScalar(array, 0, array2);
        Nat.shiftDownBits(14, array2, 2, 0);
        Nat.cadd(14, ~array2[0] & 0x1, array2, Ed448.L, array2);
        Nat.shiftDownBit(14, array2, 1);
        final int[] pointPrecompute = pointPrecompute(pointExt, 8);
        final PointExt pointExt3 = new PointExt();
        pointLookup(array2, 111, pointPrecompute, pointExt2);
        for (int i = 110; i >= 0; --i) {
            for (int j = 0; j < 4; ++j) {
                pointDouble(pointExt2);
            }
            pointLookup(array2, i, pointPrecompute, pointExt3);
            pointAdd(pointExt3, pointExt2);
        }
        for (int k = 0; k < 2; ++k) {
            pointDouble(pointExt2);
        }
    }
    
    private static void scalarMultBase(final byte[] array, final PointExt pointExt) {
        precompute();
        final int[] array2 = new int[15];
        decodeScalar(array, 0, array2);
        array2[14] = 4 + Nat.cadd(14, ~array2[0] & 0x1, array2, Ed448.L, array2);
        Nat.shiftDownBit(array2.length, array2, 0);
        final PointPrecomp pointPrecomp = new PointPrecomp();
        pointSetNeutral(pointExt);
        int n = 17;
        while (true) {
            int n2 = n;
            for (int i = 0; i < 5; ++i) {
                int n3 = 0;
                for (int j = 0; j < 5; ++j) {
                    n3 = ((n3 & ~(1 << j)) ^ array2[n2 >>> 5] >>> (n2 & 0x1F) << j);
                    n2 += 18;
                }
                final int n4 = n3 >>> 4 & 0x1;
                pointLookup(i, (n3 ^ -n4) & 0xF, pointPrecomp);
                X448Field.cnegate(n4, pointPrecomp.x);
                pointAddPrecomp(pointPrecomp, pointExt);
            }
            if (--n < 0) {
                break;
            }
            pointDouble(pointExt);
        }
    }
    
    private static void scalarMultBaseEncoded(final byte[] array, final byte[] array2, final int n) {
        final PointExt pointExt = new PointExt();
        scalarMultBase(array, pointExt);
        if (0 == encodePoint(pointExt, array2, n)) {
            throw new IllegalStateException();
        }
    }
    
    public static void scalarMultBaseXY(final X448.Friend friend, final byte[] array, final int n, final int[] array2, final int[] array3) {
        if (null == friend) {
            throw new NullPointerException("This method is only for use by X448");
        }
        final byte[] array4 = new byte[57];
        pruneScalar(array, n, array4);
        final PointExt pointExt = new PointExt();
        scalarMultBase(array4, pointExt);
        if (0 == checkPoint(pointExt.x, pointExt.y, pointExt.z)) {
            throw new IllegalStateException();
        }
        X448Field.copy(pointExt.x, 0, array2, 0);
        X448Field.copy(pointExt.y, 0, array3, 0);
    }
    
    private static void scalarMultStrausVar(final int[] array, final int[] array2, final PointExt pointExt, final PointExt pointExt2) {
        precompute();
        final byte[] wnafVar = getWnafVar(array, 7);
        final byte[] wnafVar2 = getWnafVar(array2, 5);
        final PointExt[] pointPrecomputeVar = pointPrecomputeVar(pointExt, 8);
        pointSetNeutral(pointExt2);
        int n = 446;
        while (true) {
            final byte b = wnafVar[n];
            if (b != 0) {
                final int n2 = b >> 31;
                pointAddVar(n2 != 0, Ed448.precompBaseTable[(b ^ n2) >>> 1], pointExt2);
            }
            final byte b2 = wnafVar2[n];
            if (b2 != 0) {
                final int n3 = b2 >> 31;
                pointAddVar(n3 != 0, pointPrecomputeVar[(b2 ^ n3) >>> 1], pointExt2);
            }
            if (--n < 0) {
                break;
            }
            pointDouble(pointExt2);
        }
    }
    
    public static void sign(final byte[] array, final int n, final byte[] array2, final byte[] array3, final int n2, final int n3, final byte[] array4, final int n4) {
        implSign(array, n, array2, (byte)0, array3, n2, n3, array4, n4);
    }
    
    public static void sign(final byte[] array, final int n, final byte[] array2, final int n2, final byte[] array3, final byte[] array4, final int n3, final int n4, final byte[] array5, final int n5) {
        implSign(array, n, array2, n2, array3, (byte)0, array4, n3, n4, array5, n5);
    }
    
    public static void signPrehash(final byte[] array, final int n, final byte[] array2, final byte[] array3, final int n2, final byte[] array4, final int n3) {
        implSign(array, n, array2, (byte)1, array3, n2, 64, array4, n3);
    }
    
    public static void signPrehash(final byte[] array, final int n, final byte[] array2, final int n2, final byte[] array3, final byte[] array4, final int n3, final byte[] array5, final int n4) {
        implSign(array, n, array2, n2, array3, (byte)1, array4, n3, 64, array5, n4);
    }
    
    public static void signPrehash(final byte[] array, final int n, final byte[] array2, final Xof xof, final byte[] array3, final int n2) {
        final byte[] array4 = new byte[64];
        if (64 != xof.doFinal(array4, 0, 64)) {
            throw new IllegalArgumentException("ph");
        }
        implSign(array, n, array2, (byte)1, array4, 0, array4.length, array3, n2);
    }
    
    public static void signPrehash(final byte[] array, final int n, final byte[] array2, final int n2, final byte[] array3, final Xof xof, final byte[] array4, final int n3) {
        final byte[] array5 = new byte[64];
        if (64 != xof.doFinal(array5, 0, 64)) {
            throw new IllegalArgumentException("ph");
        }
        implSign(array, n, array2, n2, array3, (byte)1, array5, 0, array5.length, array4, n3);
    }
    
    public static boolean verify(final byte[] array, final int n, final byte[] array2, final int n2, final byte[] array3, final byte[] array4, final int n3, final int n4) {
        return implVerify(array, n, array2, n2, array3, (byte)0, array4, n3, n4);
    }
    
    public static boolean verifyPrehash(final byte[] array, final int n, final byte[] array2, final int n2, final byte[] array3, final byte[] array4, final int n3) {
        return implVerify(array, n, array2, n2, array3, (byte)1, array4, n3, 64);
    }
    
    public static boolean verifyPrehash(final byte[] array, final int n, final byte[] array2, final int n2, final byte[] array3, final Xof xof) {
        final byte[] array4 = new byte[64];
        if (64 != xof.doFinal(array4, 0, 64)) {
            throw new IllegalArgumentException("ph");
        }
        return implVerify(array, n, array2, n2, array3, (byte)1, array4, 0, array4.length);
    }
    
    static {
        DOM4_PREFIX = new byte[] { 83, 105, 103, 69, 100, 52, 52, 56 };
        P = new int[] { -1, -1, -1, -1, -1, -1, -1, -2, -1, -1, -1, -1, -1, -1 };
        L = new int[] { -1420278541, 595116690, -1916432555, 560775794, -1361693040, -1001465015, 2093622249, -1, -1, -1, -1, -1, -1, 1073741823 };
        B_x = new int[] { 118276190, 40534716, 9670182, 135141552, 85017403, 259173222, 68333082, 171784774, 174973732, 15824510, 73756743, 57518561, 94773951, 248652241, 107736333, 82941708 };
        B_y = new int[] { 36764180, 8885695, 130592152, 20104429, 163904957, 30304195, 121295871, 5901357, 125344798, 171541512, 175338348, 209069246, 3626697, 38307682, 24032956, 110359655 };
        precompLock = new Object();
        Ed448.precompBaseTable = null;
        Ed448.precompBase = null;
    }
    
    public static final class Algorithm
    {
        public static final int Ed448 = 0;
        public static final int Ed448ph = 1;
    }
    
    private static class F extends X448Field
    {
    }
    
    private static class PointExt
    {
        int[] x;
        int[] y;
        int[] z;
        
        private PointExt() {
            this.x = X448Field.create();
            this.y = X448Field.create();
            this.z = X448Field.create();
        }
    }
    
    private static class PointPrecomp
    {
        int[] x;
        int[] y;
        
        private PointPrecomp() {
            this.x = X448Field.create();
            this.y = X448Field.create();
        }
    }
}
