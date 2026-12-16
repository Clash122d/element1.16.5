// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.custom.sec;

import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.AbstractECLookupTable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.raw.Nat224;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECLookupTable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.encoders.Hex;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECConstants;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECFieldElement;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECCurve;

public class SecP224K1Curve extends AbstractFp
{
    public static final BigInteger q;
    private static final int SECP224K1_DEFAULT_COORDS = 2;
    private static final ECFieldElement[] SECP224K1_AFFINE_ZS;
    protected SecP224K1Point infinity;
    
    public SecP224K1Curve() {
        super(SecP224K1Curve.q);
        this.infinity = new SecP224K1Point(this, null, null);
        this.a = this.fromBigInteger(ECConstants.ZERO);
        this.b = this.fromBigInteger(BigInteger.valueOf(5L));
        this.order = new BigInteger(1, Hex.decodeStrict("010000000000000000000000000001DCE8D2EC6184CAF0A971769FB1F7"));
        this.cofactor = BigInteger.valueOf(1L);
        this.coord = 2;
    }
    
    @Override
    protected ECCurve cloneCurve() {
        return new SecP224K1Curve();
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
        return SecP224K1Curve.q;
    }
    
    @Override
    public int getFieldSize() {
        return SecP224K1Curve.q.bitLength();
    }
    
    @Override
    public ECFieldElement fromBigInteger(final BigInteger bigInteger) {
        return new SecP224K1FieldElement(bigInteger);
    }
    
    @Override
    protected ECPoint createRawPoint(final ECFieldElement ecFieldElement, final ECFieldElement ecFieldElement2) {
        return new SecP224K1Point(this, ecFieldElement, ecFieldElement2);
    }
    
    @Override
    protected ECPoint createRawPoint(final ECFieldElement ecFieldElement, final ECFieldElement ecFieldElement2, final ECFieldElement[] array) {
        return new SecP224K1Point(this, ecFieldElement, ecFieldElement2, array);
    }
    
    @Override
    public ECPoint getInfinity() {
        return this.infinity;
    }
    
    @Override
    public ECLookupTable createCacheSafeLookupTable(final ECPoint[] array, final int n, final int n2) {
        final int[] array2 = new int[n2 * 7 * 2];
        int n3 = 0;
        for (int i = 0; i < n2; ++i) {
            final ECPoint ecPoint = array[n + i];
            Nat224.copy(((SecP224K1FieldElement)ecPoint.getRawXCoord()).x, 0, array2, n3);
            n3 += 7;
            Nat224.copy(((SecP224K1FieldElement)ecPoint.getRawYCoord()).x, 0, array2, n3);
            n3 += 7;
        }
        return new AbstractECLookupTable() {
            public int getSize() {
                return n2;
            }
            
            public ECPoint lookup(final int n) {
                final int[] create = Nat224.create();
                final int[] create2 = Nat224.create();
                int n2 = 0;
                for (int i = 0; i < n2; ++i) {
                    final int n3 = (i ^ n) - 1 >> 31;
                    for (int j = 0; j < 7; ++j) {
                        final int[] array = create;
                        final int n4 = j;
                        array[n4] ^= (array2[n2 + j] & n3);
                        final int[] array2 = create2;
                        final int n5 = j;
                        array2[n5] ^= (array2[n2 + 7 + j] & n3);
                    }
                    n2 += 14;
                }
                return this.createPoint(create, create2);
            }
            
            @Override
            public ECPoint lookupVar(final int n) {
                final int[] create = Nat224.create();
                final int[] create2 = Nat224.create();
                int n2 = 0;
                for (int i = 0; i < n2; ++i) {
                    final int n3 = (i ^ n) - 1 >> 31;
                    for (int j = 0; j < 7; ++j) {
                        final int[] array = create;
                        final int n4 = j;
                        array[n4] ^= (array2[n2 + j] & n3);
                        final int[] array2 = create2;
                        final int n5 = j;
                        array2[n5] ^= (array2[n2 + 7 + j] & n3);
                    }
                    n2 += 14;
                }
                return this.createPoint(create, create2);
            }
            
            private ECPoint createPoint(final int[] array, final int[] array2) {
                return SecP224K1Curve.this.createRawPoint(new SecP224K1FieldElement(array), new SecP224K1FieldElement(array2), SecP224K1Curve.SECP224K1_AFFINE_ZS);
            }
        };
    }
    
    @Override
    public ECFieldElement randomFieldElement(final SecureRandom secureRandom) {
        final int[] create = Nat224.create();
        SecP224K1Field.random(secureRandom, create);
        return new SecP224K1FieldElement(create);
    }
    
    @Override
    public ECFieldElement randomFieldElementMult(final SecureRandom secureRandom) {
        final int[] create = Nat224.create();
        SecP224K1Field.randomMult(secureRandom, create);
        return new SecP224K1FieldElement(create);
    }
    
    static {
        q = SecP224K1FieldElement.Q;
        SECP224K1_AFFINE_ZS = new ECFieldElement[] { new SecP224K1FieldElement(ECConstants.ONE) };
    }
}
