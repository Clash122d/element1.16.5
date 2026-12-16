// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.custom.sec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECConstants;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.AbstractECLookupTable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.raw.Nat256;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECLookupTable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.WTauNafMultiplier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECMultiplier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.encoders.Hex;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECFieldElement;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECCurve;

public class SecT233K1Curve extends AbstractF2m
{
    private static final int SECT233K1_DEFAULT_COORDS = 6;
    private static final ECFieldElement[] SECT233K1_AFFINE_ZS;
    protected SecT233K1Point infinity;
    
    public SecT233K1Curve() {
        super(233, 74, 0, 0);
        this.infinity = new SecT233K1Point(this, null, null);
        this.a = this.fromBigInteger(BigInteger.valueOf(0L));
        this.b = this.fromBigInteger(BigInteger.valueOf(1L));
        this.order = new BigInteger(1, Hex.decodeStrict("8000000000000000000000000000069D5BB915BCD46EFB1AD5F173ABDF"));
        this.cofactor = BigInteger.valueOf(4L);
        this.coord = 6;
    }
    
    @Override
    protected ECCurve cloneCurve() {
        return new SecT233K1Curve();
    }
    
    @Override
    public boolean supportsCoordinateSystem(final int n) {
        switch (n) {
            case 6: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    protected ECMultiplier createDefaultMultiplier() {
        return new WTauNafMultiplier();
    }
    
    @Override
    public int getFieldSize() {
        return 233;
    }
    
    @Override
    public ECFieldElement fromBigInteger(final BigInteger bigInteger) {
        return new SecT233FieldElement(bigInteger);
    }
    
    @Override
    protected ECPoint createRawPoint(final ECFieldElement ecFieldElement, final ECFieldElement ecFieldElement2) {
        return new SecT233K1Point(this, ecFieldElement, ecFieldElement2);
    }
    
    @Override
    protected ECPoint createRawPoint(final ECFieldElement ecFieldElement, final ECFieldElement ecFieldElement2, final ECFieldElement[] array) {
        return new SecT233K1Point(this, ecFieldElement, ecFieldElement2, array);
    }
    
    @Override
    public ECPoint getInfinity() {
        return this.infinity;
    }
    
    @Override
    public boolean isKoblitz() {
        return true;
    }
    
    public int getM() {
        return 233;
    }
    
    public boolean isTrinomial() {
        return true;
    }
    
    public int getK1() {
        return 74;
    }
    
    public int getK2() {
        return 0;
    }
    
    public int getK3() {
        return 0;
    }
    
    @Override
    public ECLookupTable createCacheSafeLookupTable(final ECPoint[] array, final int n, final int n2) {
        final long[] array2 = new long[n2 * 4 * 2];
        int n3 = 0;
        for (int i = 0; i < n2; ++i) {
            final ECPoint ecPoint = array[n + i];
            Nat256.copy64(((SecT233FieldElement)ecPoint.getRawXCoord()).x, 0, array2, n3);
            n3 += 4;
            Nat256.copy64(((SecT233FieldElement)ecPoint.getRawYCoord()).x, 0, array2, n3);
            n3 += 4;
        }
        return new AbstractECLookupTable() {
            public int getSize() {
                return n2;
            }
            
            public ECPoint lookup(final int n) {
                final long[] create64 = Nat256.create64();
                final long[] create65 = Nat256.create64();
                int n2 = 0;
                for (int i = 0; i < n2; ++i) {
                    final long n3 = (i ^ n) - 1 >> 31;
                    for (int j = 0; j < 4; ++j) {
                        final long[] array = create64;
                        final int n4 = j;
                        array[n4] ^= (array2[n2 + j] & n3);
                        final long[] array2 = create65;
                        final int n5 = j;
                        array2[n5] ^= (array2[n2 + 4 + j] & n3);
                    }
                    n2 += 8;
                }
                return this.createPoint(create64, create65);
            }
            
            @Override
            public ECPoint lookupVar(final int n) {
                final long[] create64 = Nat256.create64();
                final long[] create65 = Nat256.create64();
                final int n2 = n * 4 * 2;
                for (int i = 0; i < 4; ++i) {
                    create64[i] = array2[n2 + i];
                    create65[i] = array2[n2 + 4 + i];
                }
                return this.createPoint(create64, create65);
            }
            
            private ECPoint createPoint(final long[] array, final long[] array2) {
                return SecT233K1Curve.this.createRawPoint(new SecT233FieldElement(array), new SecT233FieldElement(array2), SecT233K1Curve.SECT233K1_AFFINE_ZS);
            }
        };
    }
    
    static {
        SECT233K1_AFFINE_ZS = new ECFieldElement[] { new SecT233FieldElement(ECConstants.ONE) };
    }
}
