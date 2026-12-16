// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.rfc8032;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.rfc7748.X25519;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.raw.Interleave;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.raw.Nat;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA512Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.rfc7748.X25519Field;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.raw.Nat256;

public abstract class Ed25519
{
    private static final long M08L = 255L;
    private static final long M28L = 268435455L;
    private static final long M32L = 4294967295L;
    private static final int POINT_BYTES = 32;
    private static final int SCALAR_INTS = 8;
    private static final int SCALAR_BYTES = 32;
    public static final int PREHASH_SIZE = 64;
    public static final int PUBLIC_KEY_SIZE = 32;
    public static final int SECRET_KEY_SIZE = 32;
    public static final int SIGNATURE_SIZE = 64;
    private static final byte[] DOM2_PREFIX;
    private static final int[] P;
    private static final int[] L;
    private static final int L0 = -50998291;
    private static final int L1 = 19280294;
    private static final int L2 = 127719000;
    private static final int L3 = -6428113;
    private static final int L4 = 5343;
    private static final int[] B_x;
    private static final int[] B_y;
    private static final int[] C_d;
    private static final int[] C_d2;
    private static final int[] C_d4;
    private static final int WNAF_WIDTH_BASE = 7;
    private static final int PRECOMP_BLOCKS = 8;
    private static final int PRECOMP_TEETH = 4;
    private static final int PRECOMP_SPACING = 8;
    private static final int PRECOMP_POINTS = 8;
    private static final int PRECOMP_MASK = 7;
    private static final Object precompLock;
    private static PointExt[] precompBaseTable;
    private static int[] precompBase;
    
    private static byte[] calculateS(final byte[] array, final byte[] array2, final byte[] array3) {
        final int[] array4 = new int[16];
        decodeScalar(array, 0, array4);
        final int[] array5 = new int[8];
        decodeScalar(array2, 0, array5);
        final int[] array6 = new int[8];
        decodeScalar(array3, 0, array6);
        Nat256.mulAddTo(array5, array6, array4);
        final byte[] array7 = new byte[64];
        for (int i = 0; i < array4.length; ++i) {
            encode32(array4[i], array7, i * 4);
        }
        return reduceScalar(array7);
    }
    
    private static boolean checkContextVar(final byte[] array, final byte b) {
        return (array == null && b == 0) || (array != null && array.length < 256);
    }
    
    private static int checkPoint(final int[] array, final int[] array2) {
        final int[] create = X25519Field.create();
        final int[] create2 = X25519Field.create();
        final int[] create3 = X25519Field.create();
        X25519Field.sqr(array, create2);
        X25519Field.sqr(array2, create3);
        X25519Field.mul(create2, create3, create);
        X25519Field.sub(create3, create2, create3);
        X25519Field.mul(create, Ed25519.C_d, create);
        X25519Field.addOne(create);
        X25519Field.sub(create, create3, create);
        X25519Field.normalize(create);
        return X25519Field.isZero(create);
    }
    
    private static int checkPoint(final int[] array, final int[] array2, final int[] array3) {
        final int[] create = X25519Field.create();
        final int[] create2 = X25519Field.create();
        final int[] create3 = X25519Field.create();
        final int[] create4 = X25519Field.create();
        X25519Field.sqr(array, create2);
        X25519Field.sqr(array2, create3);
        X25519Field.sqr(array3, create4);
        X25519Field.mul(create2, create3, create);
        X25519Field.sub(create3, create2, create3);
        X25519Field.mul(create3, create4, create3);
        X25519Field.sqr(create4, create4);
        X25519Field.mul(create, Ed25519.C_d, create);
        X25519Field.add(create, create4, create);
        X25519Field.sub(create, create3, create);
        X25519Field.normalize(create);
        return X25519Field.isZero(create);
    }
    
    private static boolean checkPointVar(final byte[] array) {
        final int[] array2 = new int[8];
        decode32(array, 0, array2, 0, 8);
        final int[] array3 = array2;
        final int n = 7;
        array3[n] &= Integer.MAX_VALUE;
        return !Nat256.gte(array2, Ed25519.P);
    }
    
    private static boolean checkScalarVar(final byte[] array) {
        final int[] array2 = new int[8];
        decodeScalar(array, 0, array2);
        return !Nat256.gte(array2, Ed25519.L);
    }
    
    private static Digest createDigest() {
        return new SHA512Digest();
    }
    
    public static Digest createPrehash() {
        return createDigest();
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
    
    private static boolean decodePointVar(final byte[] array, final int n, final boolean b, final PointAffine pointAffine) {
        final byte[] copyOfRange = Arrays.copyOfRange(array, n, n + 32);
        if (!checkPointVar(copyOfRange)) {
            return false;
        }
        final int n2 = (copyOfRange[31] & 0x80) >>> 7;
        final byte[] array2 = copyOfRange;
        final int n3 = 31;
        array2[n3] &= 0x7F;
        X25519Field.decode(copyOfRange, 0, pointAffine.y);
        final int[] create = X25519Field.create();
        final int[] create2 = X25519Field.create();
        X25519Field.sqr(pointAffine.y, create);
        X25519Field.mul(Ed25519.C_d, create, create2);
        X25519Field.subOne(create);
        X25519Field.addOne(create2);
        if (!X25519Field.sqrtRatioVar(create, create2, pointAffine.x)) {
            return false;
        }
        X25519Field.normalize(pointAffine.x);
        if (n2 == 1 && X25519Field.isZeroVar(pointAffine.x)) {
            return false;
        }
        if (b ^ n2 != (pointAffine.x[0] & 0x1)) {
            X25519Field.negate(pointAffine.x, pointAffine.x);
        }
        return true;
    }
    
    private static void decodeScalar(final byte[] array, final int n, final int[] array2) {
        decode32(array, n, array2, 0, 8);
    }
    
    private static void dom2(final Digest digest, final byte b, final byte[] array) {
        if (array != null) {
            final int length = Ed25519.DOM2_PREFIX.length;
            final byte[] array2 = new byte[length + 2 + array.length];
            System.arraycopy(Ed25519.DOM2_PREFIX, 0, array2, 0, length);
            array2[length] = b;
            array2[length + 1] = (byte)array.length;
            System.arraycopy(array, 0, array2, length + 2, array.length);
            digest.update(array2, 0, array2.length);
        }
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
    
    private static int encodePoint(final PointAccum pointAccum, final byte[] array, final int n) {
        final int[] create = X25519Field.create();
        final int[] create2 = X25519Field.create();
        X25519Field.inv(pointAccum.z, create2);
        X25519Field.mul(pointAccum.x, create2, create);
        X25519Field.mul(pointAccum.y, create2, create2);
        X25519Field.normalize(create);
        X25519Field.normalize(create2);
        final int checkPoint = checkPoint(create, create2);
        X25519Field.encode(create2, array, n);
        final int n2 = n + 32 - 1;
        array[n2] |= (byte)((create[0] & 0x1) << 7);
        return checkPoint;
    }
    
    public static void generatePrivateKey(final SecureRandom secureRandom, final byte[] bytes) {
        secureRandom.nextBytes(bytes);
    }
    
    public static void generatePublicKey(final byte[] array, final int n, final byte[] array2, final int n2) {
        final Digest digest = createDigest();
        final byte[] array3 = new byte[digest.getDigestSize()];
        digest.update(array, n, 32);
        digest.doFinal(array3, 0);
        final byte[] array4 = new byte[32];
        pruneScalar(array3, 0, array4);
        scalarMultBaseEncoded(array4, array2, n2);
    }
    
    private static int getWindow4(final int[] array, final int n) {
        return array[n >>> 3] >>> ((n & 0x7) << 2) & 0xF;
    }
    
    private static byte[] getWnafVar(final int[] array, final int n) {
        final int[] array2 = new int[16];
        int length = array2.length;
        int n2 = 0;
        int n3 = 8;
        while (--n3 >= 0) {
            final int n4 = array[n3];
            array2[--length] = (n4 >>> 16 | n2 << 16);
            n2 = (array2[--length] = n4);
        }
        final byte[] array3 = new byte[253];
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
    
    private static void implSign(final Digest digest, final byte[] array, final byte[] array2, final byte[] array3, final int n, final byte[] array4, final byte b, final byte[] array5, final int n2, final int n3, final byte[] array6, final int n4) {
        dom2(digest, b, array4);
        digest.update(array, 32, 32);
        digest.update(array5, n2, n3);
        digest.doFinal(array, 0);
        final byte[] reduceScalar = reduceScalar(array);
        final byte[] array7 = new byte[32];
        scalarMultBaseEncoded(reduceScalar, array7, 0);
        dom2(digest, b, array4);
        digest.update(array7, 0, 32);
        digest.update(array3, n, 32);
        digest.update(array5, n2, n3);
        digest.doFinal(array, 0);
        final byte[] calculateS = calculateS(reduceScalar, reduceScalar(array), array2);
        System.arraycopy(array7, 0, array6, n4, 32);
        System.arraycopy(calculateS, 0, array6, n4 + 32, 32);
    }
    
    private static void implSign(final byte[] array, final int n, final byte[] array2, final byte b, final byte[] array3, final int n2, final int n3, final byte[] array4, final int n4) {
        if (!checkContextVar(array2, b)) {
            throw new IllegalArgumentException("ctx");
        }
        final Digest digest = createDigest();
        final byte[] array5 = new byte[digest.getDigestSize()];
        digest.update(array, n, 32);
        digest.doFinal(array5, 0);
        final byte[] array6 = new byte[32];
        pruneScalar(array5, 0, array6);
        final byte[] array7 = new byte[32];
        scalarMultBaseEncoded(array6, array7, 0);
        implSign(digest, array5, array6, array7, 0, array2, b, array3, n2, n3, array4, n4);
    }
    
    private static void implSign(final byte[] array, final int n, final byte[] array2, final int n2, final byte[] array3, final byte b, final byte[] array4, final int n3, final int n4, final byte[] array5, final int n5) {
        if (!checkContextVar(array3, b)) {
            throw new IllegalArgumentException("ctx");
        }
        final Digest digest = createDigest();
        final byte[] array6 = new byte[digest.getDigestSize()];
        digest.update(array, n, 32);
        digest.doFinal(array6, 0);
        final byte[] array7 = new byte[32];
        pruneScalar(array6, 0, array7);
        implSign(digest, array6, array7, array2, n2, array3, b, array4, n3, n4, array5, n5);
    }
    
    private static boolean implVerify(final byte[] array, final int n, final byte[] array2, final int n2, final byte[] array3, final byte b, final byte[] array4, final int n3, final int n4) {
        if (!checkContextVar(array3, b)) {
            throw new IllegalArgumentException("ctx");
        }
        final byte[] copyOfRange = Arrays.copyOfRange(array, n, n + 32);
        final byte[] copyOfRange2 = Arrays.copyOfRange(array, n + 32, n + 64);
        if (!checkPointVar(copyOfRange)) {
            return false;
        }
        if (!checkScalarVar(copyOfRange2)) {
            return false;
        }
        final PointAffine pointAffine = new PointAffine();
        if (!decodePointVar(array2, n2, true, pointAffine)) {
            return false;
        }
        final Digest digest = createDigest();
        final byte[] array5 = new byte[digest.getDigestSize()];
        dom2(digest, b, array3);
        digest.update(copyOfRange, 0, 32);
        digest.update(array2, n2, 32);
        digest.update(array4, n3, n4);
        digest.doFinal(array5, 0);
        final byte[] reduceScalar = reduceScalar(array5);
        final int[] array6 = new int[8];
        decodeScalar(copyOfRange2, 0, array6);
        final int[] array7 = new int[8];
        decodeScalar(reduceScalar, 0, array7);
        final PointAccum pointAccum = new PointAccum();
        scalarMultStrausVar(array6, array7, pointAffine, pointAccum);
        final byte[] array8 = new byte[32];
        return 0 != encodePoint(pointAccum, array8, 0) && Arrays.areEqual(array8, copyOfRange);
    }
    
    private static void pointAdd(final PointExt pointExt, final PointAccum pointAccum) {
        final int[] create = X25519Field.create();
        final int[] create2 = X25519Field.create();
        final int[] create3 = X25519Field.create();
        final int[] create4 = X25519Field.create();
        final int[] u = pointAccum.u;
        final int[] create5 = X25519Field.create();
        final int[] create6 = X25519Field.create();
        final int[] v = pointAccum.v;
        X25519Field.apm(pointAccum.y, pointAccum.x, create2, create);
        X25519Field.apm(pointExt.y, pointExt.x, create4, create3);
        X25519Field.mul(create, create3, create);
        X25519Field.mul(create2, create4, create2);
        X25519Field.mul(pointAccum.u, pointAccum.v, create3);
        X25519Field.mul(create3, pointExt.t, create3);
        X25519Field.mul(create3, Ed25519.C_d2, create3);
        X25519Field.mul(pointAccum.z, pointExt.z, create4);
        X25519Field.add(create4, create4, create4);
        X25519Field.apm(create2, create, v, u);
        X25519Field.apm(create4, create3, create6, create5);
        X25519Field.carry(create6);
        X25519Field.mul(u, create5, pointAccum.x);
        X25519Field.mul(create6, v, pointAccum.y);
        X25519Field.mul(create5, create6, pointAccum.z);
    }
    
    private static void pointAdd(final PointExt pointExt, final PointExt pointExt2) {
        final int[] create = X25519Field.create();
        final int[] create2 = X25519Field.create();
        final int[] create3 = X25519Field.create();
        final int[] create4 = X25519Field.create();
        final int[] create5 = X25519Field.create();
        final int[] create6 = X25519Field.create();
        final int[] create7 = X25519Field.create();
        final int[] create8 = X25519Field.create();
        X25519Field.apm(pointExt.y, pointExt.x, create2, create);
        X25519Field.apm(pointExt2.y, pointExt2.x, create4, create3);
        X25519Field.mul(create, create3, create);
        X25519Field.mul(create2, create4, create2);
        X25519Field.mul(pointExt.t, pointExt2.t, create3);
        X25519Field.mul(create3, Ed25519.C_d2, create3);
        X25519Field.mul(pointExt.z, pointExt2.z, create4);
        X25519Field.add(create4, create4, create4);
        X25519Field.apm(create2, create, create8, create5);
        X25519Field.apm(create4, create3, create7, create6);
        X25519Field.carry(create7);
        X25519Field.mul(create5, create6, pointExt2.x);
        X25519Field.mul(create7, create8, pointExt2.y);
        X25519Field.mul(create6, create7, pointExt2.z);
        X25519Field.mul(create5, create8, pointExt2.t);
    }
    
    private static void pointAddVar(final boolean b, final PointExt pointExt, final PointAccum pointAccum) {
        final int[] create = X25519Field.create();
        final int[] create2 = X25519Field.create();
        final int[] create3 = X25519Field.create();
        final int[] create4 = X25519Field.create();
        final int[] u = pointAccum.u;
        final int[] create5 = X25519Field.create();
        final int[] create6 = X25519Field.create();
        final int[] v = pointAccum.v;
        int[] array;
        int[] array2;
        int[] array3;
        int[] array4;
        if (b) {
            array = create4;
            array2 = create3;
            array3 = create6;
            array4 = create5;
        }
        else {
            array = create3;
            array2 = create4;
            array3 = create5;
            array4 = create6;
        }
        X25519Field.apm(pointAccum.y, pointAccum.x, create2, create);
        X25519Field.apm(pointExt.y, pointExt.x, array2, array);
        X25519Field.mul(create, create3, create);
        X25519Field.mul(create2, create4, create2);
        X25519Field.mul(pointAccum.u, pointAccum.v, create3);
        X25519Field.mul(create3, pointExt.t, create3);
        X25519Field.mul(create3, Ed25519.C_d2, create3);
        X25519Field.mul(pointAccum.z, pointExt.z, create4);
        X25519Field.add(create4, create4, create4);
        X25519Field.apm(create2, create, v, u);
        X25519Field.apm(create4, create3, array4, array3);
        X25519Field.carry(array4);
        X25519Field.mul(u, create5, pointAccum.x);
        X25519Field.mul(create6, v, pointAccum.y);
        X25519Field.mul(create5, create6, pointAccum.z);
    }
    
    private static void pointAddVar(final boolean b, final PointExt pointExt, final PointExt pointExt2, final PointExt pointExt3) {
        final int[] create = X25519Field.create();
        final int[] create2 = X25519Field.create();
        final int[] create3 = X25519Field.create();
        final int[] create4 = X25519Field.create();
        final int[] create5 = X25519Field.create();
        final int[] create6 = X25519Field.create();
        final int[] create7 = X25519Field.create();
        final int[] create8 = X25519Field.create();
        int[] array;
        int[] array2;
        int[] array3;
        int[] array4;
        if (b) {
            array = create4;
            array2 = create3;
            array3 = create7;
            array4 = create6;
        }
        else {
            array = create3;
            array2 = create4;
            array3 = create6;
            array4 = create7;
        }
        X25519Field.apm(pointExt.y, pointExt.x, create2, create);
        X25519Field.apm(pointExt2.y, pointExt2.x, array2, array);
        X25519Field.mul(create, create3, create);
        X25519Field.mul(create2, create4, create2);
        X25519Field.mul(pointExt.t, pointExt2.t, create3);
        X25519Field.mul(create3, Ed25519.C_d2, create3);
        X25519Field.mul(pointExt.z, pointExt2.z, create4);
        X25519Field.add(create4, create4, create4);
        X25519Field.apm(create2, create, create8, create5);
        X25519Field.apm(create4, create3, array4, array3);
        X25519Field.carry(array4);
        X25519Field.mul(create5, create6, pointExt3.x);
        X25519Field.mul(create7, create8, pointExt3.y);
        X25519Field.mul(create6, create7, pointExt3.z);
        X25519Field.mul(create5, create8, pointExt3.t);
    }
    
    private static void pointAddPrecomp(final PointPrecomp pointPrecomp, final PointAccum pointAccum) {
        final int[] create = X25519Field.create();
        final int[] create2 = X25519Field.create();
        final int[] create3 = X25519Field.create();
        final int[] u = pointAccum.u;
        final int[] create4 = X25519Field.create();
        final int[] create5 = X25519Field.create();
        final int[] v = pointAccum.v;
        X25519Field.apm(pointAccum.y, pointAccum.x, create2, create);
        X25519Field.mul(create, pointPrecomp.ymx_h, create);
        X25519Field.mul(create2, pointPrecomp.ypx_h, create2);
        X25519Field.mul(pointAccum.u, pointAccum.v, create3);
        X25519Field.mul(create3, pointPrecomp.xyd, create3);
        X25519Field.apm(create2, create, v, u);
        X25519Field.apm(pointAccum.z, create3, create5, create4);
        X25519Field.carry(create5);
        X25519Field.mul(u, create4, pointAccum.x);
        X25519Field.mul(create5, v, pointAccum.y);
        X25519Field.mul(create4, create5, pointAccum.z);
    }
    
    private static PointExt pointCopy(final PointAccum pointAccum) {
        final PointExt pointExt = new PointExt();
        X25519Field.copy(pointAccum.x, 0, pointExt.x, 0);
        X25519Field.copy(pointAccum.y, 0, pointExt.y, 0);
        X25519Field.copy(pointAccum.z, 0, pointExt.z, 0);
        X25519Field.mul(pointAccum.u, pointAccum.v, pointExt.t);
        return pointExt;
    }
    
    private static PointExt pointCopy(final PointAffine pointAffine) {
        final PointExt pointExt = new PointExt();
        X25519Field.copy(pointAffine.x, 0, pointExt.x, 0);
        X25519Field.copy(pointAffine.y, 0, pointExt.y, 0);
        pointExtendXY(pointExt);
        return pointExt;
    }
    
    private static PointExt pointCopy(final PointExt pointExt) {
        final PointExt pointExt2 = new PointExt();
        pointCopy(pointExt, pointExt2);
        return pointExt2;
    }
    
    private static void pointCopy(final PointAffine pointAffine, final PointAccum pointAccum) {
        X25519Field.copy(pointAffine.x, 0, pointAccum.x, 0);
        X25519Field.copy(pointAffine.y, 0, pointAccum.y, 0);
        pointExtendXY(pointAccum);
    }
    
    private static void pointCopy(final PointExt pointExt, final PointExt pointExt2) {
        X25519Field.copy(pointExt.x, 0, pointExt2.x, 0);
        X25519Field.copy(pointExt.y, 0, pointExt2.y, 0);
        X25519Field.copy(pointExt.z, 0, pointExt2.z, 0);
        X25519Field.copy(pointExt.t, 0, pointExt2.t, 0);
    }
    
    private static void pointDouble(final PointAccum pointAccum) {
        final int[] create = X25519Field.create();
        final int[] create2 = X25519Field.create();
        final int[] create3 = X25519Field.create();
        final int[] u = pointAccum.u;
        final int[] create4 = X25519Field.create();
        final int[] create5 = X25519Field.create();
        final int[] v = pointAccum.v;
        X25519Field.sqr(pointAccum.x, create);
        X25519Field.sqr(pointAccum.y, create2);
        X25519Field.sqr(pointAccum.z, create3);
        X25519Field.add(create3, create3, create3);
        X25519Field.apm(create, create2, v, create5);
        X25519Field.add(pointAccum.x, pointAccum.y, u);
        X25519Field.sqr(u, u);
        X25519Field.sub(v, u, u);
        X25519Field.add(create3, create5, create4);
        X25519Field.carry(create4);
        X25519Field.mul(u, create4, pointAccum.x);
        X25519Field.mul(create5, v, pointAccum.y);
        X25519Field.mul(create4, create5, pointAccum.z);
    }
    
    private static void pointExtendXY(final PointAccum pointAccum) {
        X25519Field.one(pointAccum.z);
        X25519Field.copy(pointAccum.x, 0, pointAccum.u, 0);
        X25519Field.copy(pointAccum.y, 0, pointAccum.v, 0);
    }
    
    private static void pointExtendXY(final PointExt pointExt) {
        X25519Field.one(pointExt.z);
        X25519Field.mul(pointExt.x, pointExt.y, pointExt.t);
    }
    
    private static void pointLookup(final int n, final int n2, final PointPrecomp pointPrecomp) {
        int n3 = n * 8 * 3 * 10;
        for (int i = 0; i < 8; ++i) {
            final int n4 = (i ^ n2) - 1 >> 31;
            X25519Field.cmov(n4, Ed25519.precompBase, n3, pointPrecomp.ypx_h, 0);
            n3 += 10;
            X25519Field.cmov(n4, Ed25519.precompBase, n3, pointPrecomp.ymx_h, 0);
            n3 += 10;
            X25519Field.cmov(n4, Ed25519.precompBase, n3, pointPrecomp.xyd, 0);
            n3 += 10;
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
            X25519Field.cmov(n5, array2, n4, pointExt.x, 0);
            n4 += 10;
            X25519Field.cmov(n5, array2, n4, pointExt.y, 0);
            n4 += 10;
            X25519Field.cmov(n5, array2, n4, pointExt.z, 0);
            n4 += 10;
            X25519Field.cmov(n5, array2, n4, pointExt.t, 0);
            n4 += 10;
            ++i;
        }
        X25519Field.cnegate(n2, pointExt.x);
        X25519Field.cnegate(n2, pointExt.t);
    }
    
    private static void pointLookup(final int[] array, final int n, final PointExt pointExt) {
        int n2 = 40 * n;
        X25519Field.copy(array, n2, pointExt.x, 0);
        n2 += 10;
        X25519Field.copy(array, n2, pointExt.y, 0);
        n2 += 10;
        X25519Field.copy(array, n2, pointExt.z, 0);
        n2 += 10;
        X25519Field.copy(array, n2, pointExt.t, 0);
    }
    
    private static int[] pointPrecompute(final PointAffine pointAffine, final int n) {
        final PointExt pointCopy = pointCopy(pointAffine);
        final PointExt pointCopy2 = pointCopy(pointCopy);
        pointAdd(pointCopy, pointCopy2);
        final int[] table = X25519Field.createTable(n * 4);
        int n2 = 0;
        int n3 = 0;
        while (true) {
            X25519Field.copy(pointCopy.x, 0, table, n2);
            n2 += 10;
            X25519Field.copy(pointCopy.y, 0, table, n2);
            n2 += 10;
            X25519Field.copy(pointCopy.z, 0, table, n2);
            n2 += 10;
            X25519Field.copy(pointCopy.t, 0, table, n2);
            n2 += 10;
            if (++n3 == n) {
                break;
            }
            pointAdd(pointCopy2, pointCopy);
        }
        return table;
    }
    
    private static PointExt[] pointPrecomputeVar(final PointExt pointExt, final int n) {
        final PointExt pointExt2 = new PointExt();
        pointAddVar(false, pointExt, pointExt, pointExt2);
        final PointExt[] array = new PointExt[n];
        array[0] = pointCopy(pointExt);
        for (int i = 1; i < n; ++i) {
            pointAddVar(false, array[i - 1], pointExt2, array[i] = new PointExt());
        }
        return array;
    }
    
    private static void pointSetNeutral(final PointAccum pointAccum) {
        X25519Field.zero(pointAccum.x);
        X25519Field.one(pointAccum.y);
        X25519Field.one(pointAccum.z);
        X25519Field.zero(pointAccum.u);
        X25519Field.one(pointAccum.v);
    }
    
    private static void pointSetNeutral(final PointExt pointExt) {
        X25519Field.zero(pointExt.x);
        X25519Field.one(pointExt.y);
        X25519Field.one(pointExt.z);
        X25519Field.zero(pointExt.t);
    }
    
    public static void precompute() {
        synchronized (Ed25519.precompLock) {
            if (Ed25519.precompBase != null) {
                return;
            }
            final PointExt pointExt = new PointExt();
            X25519Field.copy(Ed25519.B_x, 0, pointExt.x, 0);
            X25519Field.copy(Ed25519.B_y, 0, pointExt.y, 0);
            pointExtendXY(pointExt);
            Ed25519.precompBaseTable = pointPrecomputeVar(pointExt, 32);
            final PointAccum pointAccum = new PointAccum();
            X25519Field.copy(Ed25519.B_x, 0, pointAccum.x, 0);
            X25519Field.copy(Ed25519.B_y, 0, pointAccum.y, 0);
            pointExtendXY(pointAccum);
            Ed25519.precompBase = X25519Field.createTable(192);
            int n = 0;
            for (int i = 0; i < 8; ++i) {
                final PointExt[] array = new PointExt[4];
                final PointExt pointExt2 = new PointExt();
                pointSetNeutral(pointExt2);
                for (int j = 0; j < 4; ++j) {
                    pointAddVar(true, pointExt2, pointCopy(pointAccum), pointExt2);
                    pointDouble(pointAccum);
                    array[j] = pointCopy(pointAccum);
                    if (i + j != 10) {
                        for (int k = 1; k < 8; ++k) {
                            pointDouble(pointAccum);
                        }
                    }
                }
                final PointExt[] array2 = new PointExt[8];
                int n2 = 0;
                array2[n2++] = pointExt2;
                for (int l = 0; l < 3; ++l) {
                    for (int n3 = 1 << l, n4 = 0; n4 < n3; ++n4, ++n2) {
                        pointAddVar(false, array2[n2 - n3], array[l], array2[n2] = new PointExt());
                    }
                }
                final int[] table = X25519Field.createTable(8);
                final int[] create = X25519Field.create();
                X25519Field.copy(array2[0].z, 0, create, 0);
                X25519Field.copy(create, 0, table, 0);
                int n5 = 0;
                while (++n5 < 8) {
                    X25519Field.mul(create, array2[n5].z, create);
                    X25519Field.copy(create, 0, table, n5 * 10);
                }
                X25519Field.add(create, create, create);
                X25519Field.invVar(create, create);
                --n5;
                final int[] create2 = X25519Field.create();
                while (n5 > 0) {
                    final int n6 = n5--;
                    X25519Field.copy(table, n5 * 10, create2, 0);
                    X25519Field.mul(create2, create, create2);
                    X25519Field.copy(create2, 0, table, n6 * 10);
                    X25519Field.mul(create, array2[n6].z, create);
                }
                X25519Field.copy(create, 0, table, 0);
                for (int n7 = 0; n7 < 8; ++n7) {
                    final PointExt pointExt3 = array2[n7];
                    final int[] create3 = X25519Field.create();
                    final int[] create4 = X25519Field.create();
                    X25519Field.copy(table, n7 * 10, create4, 0);
                    X25519Field.mul(pointExt3.x, create4, create3);
                    X25519Field.mul(pointExt3.y, create4, create4);
                    final PointPrecomp pointPrecomp = new PointPrecomp();
                    X25519Field.apm(create4, create3, pointPrecomp.ypx_h, pointPrecomp.ymx_h);
                    X25519Field.mul(create3, create4, pointPrecomp.xyd);
                    X25519Field.mul(pointPrecomp.xyd, Ed25519.C_d4, pointPrecomp.xyd);
                    X25519Field.normalize(pointPrecomp.ypx_h);
                    X25519Field.normalize(pointPrecomp.ymx_h);
                    X25519Field.copy(pointPrecomp.ypx_h, 0, Ed25519.precompBase, n);
                    n += 10;
                    X25519Field.copy(pointPrecomp.ymx_h, 0, Ed25519.precompBase, n);
                    n += 10;
                    X25519Field.copy(pointPrecomp.xyd, 0, Ed25519.precompBase, n);
                    n += 10;
                }
            }
        }
    }
    
    private static void pruneScalar(final byte[] array, final int n, final byte[] array2) {
        System.arraycopy(array, n, array2, 0, 32);
        final int n2 = 0;
        array2[n2] &= (byte)248;
        final int n3 = 31;
        array2[n3] &= 0x7F;
        final int n4 = 31;
        array2[n4] |= 0x40;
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
        final long n19 = (long)array[63] & 0xFFL;
        final long n20 = n10 - n19 * -50998291L;
        final long n21 = n11 - n19 * 19280294L;
        final long n22 = n12 - n19 * 127719000L;
        final long n23 = n13 - n19 * -6428113L;
        final long n24 = n14 - n19 * 5343L;
        final long n25 = n18 + (n17 >> 28);
        final long n26 = n17 & 0xFFFFFFFL;
        final long n27 = n9 - n25 * -50998291L;
        final long n28 = n20 - n25 * 19280294L;
        final long n29 = n21 - n25 * 127719000L;
        final long n30 = n22 - n25 * -6428113L;
        final long n31 = n23 - n25 * 5343L;
        final long n32 = n8 - n26 * -50998291L;
        final long n33 = n27 - n26 * 19280294L;
        final long n34 = n28 - n26 * 127719000L;
        final long n35 = n29 - n26 * -6428113L;
        final long n36 = n30 - n26 * 5343L;
        final long n37 = n16 + (n15 >> 28);
        final long n38 = n15 & 0xFFFFFFFL;
        final long n39 = n7 - n37 * -50998291L;
        final long n40 = n32 - n37 * 19280294L;
        final long n41 = n33 - n37 * 127719000L;
        final long n42 = n34 - n37 * -6428113L;
        final long n43 = n35 - n37 * 5343L;
        final long n44 = n6 - n38 * -50998291L;
        final long n45 = n39 - n38 * 19280294L;
        final long n46 = n40 - n38 * 127719000L;
        final long n47 = n41 - n38 * -6428113L;
        final long n48 = n42 - n38 * 5343L;
        final long n49 = n24 + (n31 >> 28);
        final long n50 = n31 & 0xFFFFFFFL;
        final long n51 = n5 - n49 * -50998291L;
        final long n52 = n44 - n49 * 19280294L;
        final long n53 = n45 - n49 * 127719000L;
        final long n54 = n46 - n49 * -6428113L;
        final long n55 = n47 - n49 * 5343L;
        final long n56 = n50 + (n36 >> 28);
        final long n57 = n36 & 0xFFFFFFFL;
        final long n58 = n4 - n56 * -50998291L;
        final long n59 = n51 - n56 * 19280294L;
        final long n60 = n52 - n56 * 127719000L;
        final long n61 = n53 - n56 * -6428113L;
        final long n62 = n54 - n56 * 5343L;
        final long n63 = n57 + (n43 >> 28);
        final long n64 = n43 & 0xFFFFFFFL;
        final long n65 = n3 - n63 * -50998291L;
        final long n66 = n58 - n63 * 19280294L;
        final long n67 = n59 - n63 * 127719000L;
        final long n68 = n60 - n63 * -6428113L;
        final long n69 = n61 - n63 * 5343L;
        final long n70 = n64 + (n48 >> 28);
        final long n71 = n48 & 0xFFFFFFFL;
        final long n72 = n2 - n70 * -50998291L;
        final long n73 = n65 - n70 * 19280294L;
        final long n74 = n66 - n70 * 127719000L;
        final long n75 = n67 - n70 * -6428113L;
        final long n76 = n68 - n70 * 5343L;
        final long n77 = n55 + (n62 >> 28);
        final long n78 = n62 & 0xFFFFFFFL;
        final long n79 = n71 + (n77 >> 28);
        final long n80 = n77 & 0xFFFFFFFL;
        final long n81 = n80 >>> 27;
        final long n82 = n79 + n81;
        final long n83 = n - n82 * -50998291L;
        final long n84 = n72 - n82 * 19280294L;
        final long n85 = n73 - n82 * 127719000L;
        final long n86 = n74 - n82 * -6428113L;
        final long n87 = n75 - n82 * 5343L;
        final long n88 = n84 + (n83 >> 28);
        final long n89 = n83 & 0xFFFFFFFL;
        final long n90 = n85 + (n88 >> 28);
        final long n91 = n88 & 0xFFFFFFFL;
        final long n92 = n86 + (n90 >> 28);
        final long n93 = n90 & 0xFFFFFFFL;
        final long n94 = n87 + (n92 >> 28);
        final long n95 = n92 & 0xFFFFFFFL;
        final long n96 = n76 + (n94 >> 28);
        final long n97 = n94 & 0xFFFFFFFL;
        final long n98 = n69 + (n96 >> 28);
        final long n99 = n96 & 0xFFFFFFFL;
        final long n100 = n78 + (n98 >> 28);
        final long n101 = n98 & 0xFFFFFFFL;
        final long n102 = n80 + (n100 >> 28);
        final long n103 = n100 & 0xFFFFFFFL;
        final long n104 = n102 >> 28;
        final long n105 = n102 & 0xFFFFFFFL;
        final long n106 = n104 - n81;
        final long n107 = n89 + (n106 & 0xFFFFFFFFFCF5D3EDL);
        final long n108 = n91 + (n106 & 0x12631A6L);
        final long n109 = n93 + (n106 & 0x79CD658L);
        final long n110 = n95 + (n106 & 0xFFFFFFFFFF9DEA2FL);
        final long n111 = n97 + (n106 & 0x14DFL);
        final long n112 = n108 + (n107 >> 28);
        final long n113 = n107 & 0xFFFFFFFL;
        final long n114 = n109 + (n112 >> 28);
        final long n115 = n112 & 0xFFFFFFFL;
        final long n116 = n110 + (n114 >> 28);
        final long n117 = n114 & 0xFFFFFFFL;
        final long n118 = n111 + (n116 >> 28);
        final long n119 = n116 & 0xFFFFFFFL;
        final long n120 = n99 + (n118 >> 28);
        final long n121 = n118 & 0xFFFFFFFL;
        final long n122 = n101 + (n120 >> 28);
        final long n123 = n120 & 0xFFFFFFFL;
        final long n124 = n103 + (n122 >> 28);
        final long n125 = n122 & 0xFFFFFFFL;
        final long n126 = n105 + (n124 >> 28);
        final long n127 = n124 & 0xFFFFFFFL;
        final byte[] array2 = new byte[32];
        encode56(n113 | n115 << 28, array2, 0);
        encode56(n117 | n119 << 28, array2, 7);
        encode56(n121 | n123 << 28, array2, 14);
        encode56(n125 | n127 << 28, array2, 21);
        encode32((int)n126, array2, 28);
        return array2;
    }
    
    private static void scalarMult(final byte[] array, final PointAffine pointAffine, final PointAccum pointAccum) {
        final int[] array2 = new int[8];
        decodeScalar(array, 0, array2);
        Nat.shiftDownBits(8, array2, 3, 1);
        Nat.cadd(8, ~array2[0] & 0x1, array2, Ed25519.L, array2);
        Nat.shiftDownBit(8, array2, 0);
        final int[] pointPrecompute = pointPrecompute(pointAffine, 8);
        final PointExt pointExt = new PointExt();
        pointCopy(pointAffine, pointAccum);
        pointLookup(pointPrecompute, 7, pointExt);
        pointAdd(pointExt, pointAccum);
        int n = 62;
        while (true) {
            pointLookup(array2, n, pointPrecompute, pointExt);
            pointAdd(pointExt, pointAccum);
            pointDouble(pointAccum);
            pointDouble(pointAccum);
            pointDouble(pointAccum);
            if (--n < 0) {
                break;
            }
            pointDouble(pointAccum);
        }
    }
    
    private static void scalarMultBase(final byte[] array, final PointAccum pointAccum) {
        precompute();
        final int[] array2 = new int[8];
        decodeScalar(array, 0, array2);
        Nat.cadd(8, ~array2[0] & 0x1, array2, Ed25519.L, array2);
        Nat.shiftDownBit(8, array2, 1);
        for (int i = 0; i < 8; ++i) {
            array2[i] = Interleave.shuffle2(array2[i]);
        }
        final PointPrecomp pointPrecomp = new PointPrecomp();
        pointSetNeutral(pointAccum);
        int n = 28;
        while (true) {
            for (int j = 0; j < 8; ++j) {
                final int n2 = array2[j] >>> n;
                final int n3 = n2 >>> 3 & 0x1;
                pointLookup(j, (n2 ^ -n3) & 0x7, pointPrecomp);
                X25519Field.cswap(n3, pointPrecomp.ypx_h, pointPrecomp.ymx_h);
                X25519Field.cnegate(n3, pointPrecomp.xyd);
                pointAddPrecomp(pointPrecomp, pointAccum);
            }
            n -= 4;
            if (n < 0) {
                break;
            }
            pointDouble(pointAccum);
        }
    }
    
    private static void scalarMultBaseEncoded(final byte[] array, final byte[] array2, final int n) {
        final PointAccum pointAccum = new PointAccum();
        scalarMultBase(array, pointAccum);
        if (0 == encodePoint(pointAccum, array2, n)) {
            throw new IllegalStateException();
        }
    }
    
    public static void scalarMultBaseYZ(final X25519.Friend friend, final byte[] array, final int n, final int[] array2, final int[] array3) {
        if (null == friend) {
            throw new NullPointerException("This method is only for use by X25519");
        }
        final byte[] array4 = new byte[32];
        pruneScalar(array, n, array4);
        final PointAccum pointAccum = new PointAccum();
        scalarMultBase(array4, pointAccum);
        if (0 == checkPoint(pointAccum.x, pointAccum.y, pointAccum.z)) {
            throw new IllegalStateException();
        }
        X25519Field.copy(pointAccum.y, 0, array2, 0);
        X25519Field.copy(pointAccum.z, 0, array3, 0);
    }
    
    private static void scalarMultStrausVar(final int[] array, final int[] array2, final PointAffine pointAffine, final PointAccum pointAccum) {
        precompute();
        final byte[] wnafVar = getWnafVar(array, 7);
        final byte[] wnafVar2 = getWnafVar(array2, 5);
        final PointExt[] pointPrecomputeVar = pointPrecomputeVar(pointCopy(pointAffine), 8);
        pointSetNeutral(pointAccum);
        int n = 252;
        while (true) {
            final byte b = wnafVar[n];
            if (b != 0) {
                final int n2 = b >> 31;
                pointAddVar(n2 != 0, Ed25519.precompBaseTable[(b ^ n2) >>> 1], pointAccum);
            }
            final byte b2 = wnafVar2[n];
            if (b2 != 0) {
                final int n3 = b2 >> 31;
                pointAddVar(n3 != 0, pointPrecomputeVar[(b2 ^ n3) >>> 1], pointAccum);
            }
            if (--n < 0) {
                break;
            }
            pointDouble(pointAccum);
        }
    }
    
    public static void sign(final byte[] array, final int n, final byte[] array2, final int n2, final int n3, final byte[] array3, final int n4) {
        implSign(array, n, null, (byte)0, array2, n2, n3, array3, n4);
    }
    
    public static void sign(final byte[] array, final int n, final byte[] array2, final int n2, final byte[] array3, final int n3, final int n4, final byte[] array4, final int n5) {
        implSign(array, n, array2, n2, null, (byte)0, array3, n3, n4, array4, n5);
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
    
    public static void signPrehash(final byte[] array, final int n, final byte[] array2, final Digest digest, final byte[] array3, final int n2) {
        final byte[] array4 = new byte[64];
        if (64 != digest.doFinal(array4, 0)) {
            throw new IllegalArgumentException("ph");
        }
        implSign(array, n, array2, (byte)1, array4, 0, array4.length, array3, n2);
    }
    
    public static void signPrehash(final byte[] array, final int n, final byte[] array2, final int n2, final byte[] array3, final Digest digest, final byte[] array4, final int n3) {
        final byte[] array5 = new byte[64];
        if (64 != digest.doFinal(array5, 0)) {
            throw new IllegalArgumentException("ph");
        }
        implSign(array, n, array2, n2, array3, (byte)1, array5, 0, array5.length, array4, n3);
    }
    
    public static boolean verify(final byte[] array, final int n, final byte[] array2, final int n2, final byte[] array3, final int n3, final int n4) {
        return implVerify(array, n, array2, n2, null, (byte)0, array3, n3, n4);
    }
    
    public static boolean verify(final byte[] array, final int n, final byte[] array2, final int n2, final byte[] array3, final byte[] array4, final int n3, final int n4) {
        return implVerify(array, n, array2, n2, array3, (byte)0, array4, n3, n4);
    }
    
    public static boolean verifyPrehash(final byte[] array, final int n, final byte[] array2, final int n2, final byte[] array3, final byte[] array4, final int n3) {
        return implVerify(array, n, array2, n2, array3, (byte)1, array4, n3, 64);
    }
    
    public static boolean verifyPrehash(final byte[] array, final int n, final byte[] array2, final int n2, final byte[] array3, final Digest digest) {
        final byte[] array4 = new byte[64];
        if (64 != digest.doFinal(array4, 0)) {
            throw new IllegalArgumentException("ph");
        }
        return implVerify(array, n, array2, n2, array3, (byte)1, array4, 0, array4.length);
    }
    
    static {
        DOM2_PREFIX = new byte[] { 83, 105, 103, 69, 100, 50, 53, 53, 49, 57, 32, 110, 111, 32, 69, 100, 50, 53, 53, 49, 57, 32, 99, 111, 108, 108, 105, 115, 105, 111, 110, 115 };
        P = new int[] { -19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE };
        L = new int[] { 1559614445, 1477600026, -1560830762, 350157278, 0, 0, 0, 268435456 };
        B_x = new int[] { 52811034, 25909283, 8072341, 50637101, 13785486, 30858332, 20483199, 20966410, 43936626, 4379245 };
        B_y = new int[] { 40265304, 26843545, 6710886, 53687091, 13421772, 40265318, 26843545, 6710886, 53687091, 13421772 };
        C_d = new int[] { 56195235, 47411844, 25868126, 40503822, 57364, 58321048, 30416477, 31930572, 57760639, 10749657 };
        C_d2 = new int[] { 45281625, 27714825, 18181821, 13898781, 114729, 49533232, 60832955, 30306712, 48412415, 4722099 };
        C_d4 = new int[] { 23454386, 55429651, 2809210, 27797563, 229458, 31957600, 54557047, 27058993, 29715967, 9444199 };
        precompLock = new Object();
        Ed25519.precompBaseTable = null;
        Ed25519.precompBase = null;
    }
    
    public static final class Algorithm
    {
        public static final int Ed25519 = 0;
        public static final int Ed25519ctx = 1;
        public static final int Ed25519ph = 2;
    }
    
    private static class F extends X25519Field
    {
    }
    
    private static class PointAccum
    {
        int[] x;
        int[] y;
        int[] z;
        int[] u;
        int[] v;
        
        private PointAccum() {
            this.x = X25519Field.create();
            this.y = X25519Field.create();
            this.z = X25519Field.create();
            this.u = X25519Field.create();
            this.v = X25519Field.create();
        }
    }
    
    private static class PointAffine
    {
        int[] x;
        int[] y;
        
        private PointAffine() {
            this.x = X25519Field.create();
            this.y = X25519Field.create();
        }
    }
    
    private static class PointExt
    {
        int[] x;
        int[] y;
        int[] z;
        int[] t;
        
        private PointExt() {
            this.x = X25519Field.create();
            this.y = X25519Field.create();
            this.z = X25519Field.create();
            this.t = X25519Field.create();
        }
    }
    
    private static class PointPrecomp
    {
        int[] ypx_h;
        int[] ymx_h;
        int[] xyd;
        
        private PointPrecomp() {
            this.ypx_h = X25519Field.create();
            this.ymx_h = X25519Field.create();
            this.xyd = X25519Field.create();
        }
    }
}
