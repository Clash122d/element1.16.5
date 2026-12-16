// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.field.Polynomial;
import java.security.spec.ECFieldF2m;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.field.PolynomialExtensionField;
import java.security.spec.ECFieldFp;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECAlgorithms;
import java.security.spec.ECField;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.field.FiniteField;
import java.security.spec.EllipticCurve;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECCurve;
import java.security.spec.ECParameterSpec;

public class ECNamedCurveSpec extends ECParameterSpec
{
    private String name;
    
    private static EllipticCurve convertCurve(final ECCurve ecCurve, final byte[] seed) {
        return new EllipticCurve(convertField(ecCurve.getField()), ecCurve.getA().toBigInteger(), ecCurve.getB().toBigInteger(), seed);
    }
    
    private static ECField convertField(final FiniteField finiteField) {
        if (ECAlgorithms.isFpField(finiteField)) {
            return new ECFieldFp(finiteField.getCharacteristic());
        }
        final Polynomial minimalPolynomial = ((PolynomialExtensionField)finiteField).getMinimalPolynomial();
        final int[] exponentsPresent = minimalPolynomial.getExponentsPresent();
        return new ECFieldF2m(minimalPolynomial.getDegree(), Arrays.reverse(Arrays.copyOfRange(exponentsPresent, 1, exponentsPresent.length - 1)));
    }
    
    public ECNamedCurveSpec(final String name, final ECCurve ecCurve, final ECPoint ecPoint, final BigInteger n) {
        super(convertCurve(ecCurve, null), EC5Util.convertPoint(ecPoint), n, 1);
        this.name = name;
    }
    
    public ECNamedCurveSpec(final String name, final EllipticCurve curve, final java.security.spec.ECPoint g, final BigInteger n) {
        super(curve, g, n, 1);
        this.name = name;
    }
    
    public ECNamedCurveSpec(final String name, final ECCurve ecCurve, final ECPoint ecPoint, final BigInteger n, final BigInteger bigInteger) {
        super(convertCurve(ecCurve, null), EC5Util.convertPoint(ecPoint), n, bigInteger.intValue());
        this.name = name;
    }
    
    public ECNamedCurveSpec(final String name, final EllipticCurve curve, final java.security.spec.ECPoint g, final BigInteger n, final BigInteger bigInteger) {
        super(curve, g, n, bigInteger.intValue());
        this.name = name;
    }
    
    public ECNamedCurveSpec(final String name, final ECCurve ecCurve, final ECPoint ecPoint, final BigInteger n, final BigInteger bigInteger, final byte[] array) {
        super(convertCurve(ecCurve, array), EC5Util.convertPoint(ecPoint), n, bigInteger.intValue());
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
}
