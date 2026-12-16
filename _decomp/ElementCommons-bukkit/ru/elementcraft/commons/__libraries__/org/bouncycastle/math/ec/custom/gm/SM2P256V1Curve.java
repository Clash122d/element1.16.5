// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.custom.gm;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECConstants;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.AbstractECLookupTable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.raw.Nat256;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECLookupTable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.encoders.Hex;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECFieldElement;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECCurve;

public class SM2P256V1Curve extends AbstractFp
{
    public static final BigInteger q;
    private static final int SM2P256V1_DEFAULT_COORDS = 2;
    private static final ECFieldElement[] SM2P256V1_AFFINE_ZS;
    protected SM2P256V1Point infinity;
    
    public SM2P256V1Curve() {
        super(SM2P256V1Curve.q);
        this.infinity = new SM2P256V1Point(this, null, null);
        this.a = this.fromBigInteger(new BigInteger(1, Hex.decodeStrict("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC")));
        this.b = this.fromBigInteger(new BigInteger(1, Hex.decodeStrict("28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93")));
        this.order = new BigInteger(1, Hex.decodeStrict("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123"));
        this.cofactor = BigInteger.valueOf(1L);
        this.coord = 2;
    }
    
    @Override
    protected ECCurve cloneCurve() {
        return new SM2P256V1Curve();
    }
    
    @Override
    public boolean supportsCoordinateSystem(final int n) {
        switch (n) {
            case 2: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public BigInteger getQ() {
        return SM2P256V1Curve.q;
    }
    
    @Override
    public int getFieldSize() {
        return SM2P256V1Curve.q.bitLength();
    }
    
    @Override
    public ECFieldElement fromBigInteger(final BigInteger bigInteger) {
        return new SM2P256V1FieldElement(bigInteger);
    }
    
    @Override
    protected ECPoint createRawPoint(final ECFieldElement ecFieldElement, final ECFieldElement ecFieldElement2) {
        return new SM2P256V1Point(this, ecFieldElement, ecFieldElement2);
    }
    
    @Override
    protected ECPoint createRawPoint(final ECFieldElement ecFieldElement, final ECFieldElement ecFieldElement2, final ECFieldElement[] array) {
        return new SM2P256V1Point(this, ecFieldElement, ecFieldElement2, array);
    }
    
    @Override
    public ECPoint getInfinity() {
        return this.infinity;
    }
    
    @Override
    public ECLookupTable createCacheSafeLookupTable(final ECPoint[] array, final int n, final int n2) {
        final int[] array2 = new int[n2 * 8 * 2];
        int n3 = 0;
        for (int i = 0; i < n2; ++i) {
            final ECPoint ecPoint = array[n + i];
            Nat256.copy(((SM2P256V1FieldElement)ecPoint.getRawXCoord()).x, 0, array2, n3);
            n3 += 8;
            Nat256.copy(((SM2P256V1FieldElement)ecPoint.getRawYCoord()).x, 0, array2, n3);
            n3 += 8;
        }
        return new AbstractECLookupTable() {
            public int getSize() {
                return n2;
            }
            
            public ECPoint lookup(final int n) {
                final int[] create = Nat256.create();
                final int[] create2 = Nat256.create();
                int n2 = 0;
                for (int i = 0; i < n2; ++i) {
                    final int n3 = (i ^ n) - 1 >> 31;
                    for (int j = 0; j < 8; ++j) {
                        final int[] array = create;
                        final int n4 = j;
                        array[n4] ^= (array2[n2 + j] & n3);
                        final int[] array2 = create2;
                        final int n5 = j;
                        array2[n5] ^= (array2[n2 + 8 + j] & n3);
                    }
                    n2 += 16;
                }
                return this.createPoint(create, create2);
            }
            
            @Override
            public ECPoint lookupVar(final int n) {
                final int[] create = Nat256.create();
                final int[] create2 = Nat256.create();
                final int n2 = n * 8 * 2;
                for (int i = 0; i < 8; ++i) {
                    create[i] = array2[n2 + i];
                    create2[i] = array2[n2 + 8 + i];
                }
                return this.createPoint(create, create2);
            }
            
            private ECPoint createPoint(final int[] array, final int[] array2) {
                return SM2P256V1Curve.this.createRawPoint(new SM2P256V1FieldElement(array), new SM2P256V1FieldElement(array2), SM2P256V1Curve.SM2P256V1_AFFINE_ZS);
            }
        };
    }
    
    @Override
    public ECFieldElement randomFieldElement(final SecureRandom secureRandom) {
        final int[] create = Nat256.create();
        SM2P256V1Field.random(secureRandom, create);
        return new SM2P256V1FieldElement(create);
    }
    
    @Override
    public ECFieldElement randomFieldElementMult(final SecureRandom secureRandom) {
        final int[] create = Nat256.create();
        SM2P256V1Field.randomMult(secureRandom, create);
        return new SM2P256V1FieldElement(create);
    }
    
    static {
        q = SM2P256V1FieldElement.Q;
        SM2P256V1_AFFINE_ZS = new ECFieldElement[] { new SM2P256V1FieldElement(ECConstants.ONE) };
    }
}
