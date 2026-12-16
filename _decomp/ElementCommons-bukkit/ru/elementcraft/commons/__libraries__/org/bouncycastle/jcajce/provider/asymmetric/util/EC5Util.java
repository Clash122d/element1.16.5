// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.util;

import java.util.Enumeration;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.ECNamedCurveTable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.ec.CustomNamedCurves;
import java.util.HashMap;
import java.security.spec.ECPoint;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.field.Polynomial;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.field.PolynomialExtensionField;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECAlgorithms;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.field.FiniteField;
import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec.ECNamedCurveParameterSpec;
import java.security.spec.EllipticCurve;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.ECGOST3410NamedCurveTable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec.ECNamedCurveSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.provider.BouncyCastleProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECDomainParameters;
import java.security.spec.ECParameterSpec;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X9ECParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECCurve;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X962Parameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import java.util.Map;

public class EC5Util
{
    private static Map customCurves;
    
    public static ECCurve getCurve(final ProviderConfiguration providerConfiguration, final X962Parameters x962Parameters) {
        final Set acceptableNamedCurves = providerConfiguration.getAcceptableNamedCurves();
        ECCurve ecCurve;
        if (x962Parameters.isNamedCurve()) {
            final ASN1ObjectIdentifier instance = ASN1ObjectIdentifier.getInstance(x962Parameters.getParameters());
            if (!acceptableNamedCurves.isEmpty() && !acceptableNamedCurves.contains(instance)) {
                throw new IllegalStateException("named curve not acceptable");
            }
            X9ECParameters namedCurveByOid = ECUtil.getNamedCurveByOid(instance);
            if (namedCurveByOid == null) {
                namedCurveByOid = providerConfiguration.getAdditionalECParameters().get(instance);
            }
            ecCurve = namedCurveByOid.getCurve();
        }
        else if (x962Parameters.isImplicitlyCA()) {
            ecCurve = providerConfiguration.getEcImplicitlyCa().getCurve();
        }
        else {
            final ASN1Sequence instance2 = ASN1Sequence.getInstance(x962Parameters.getParameters());
            if (!acceptableNamedCurves.isEmpty()) {
                throw new IllegalStateException("encoded parameters not acceptable");
            }
            if (instance2.size() > 3) {
                ecCurve = X9ECParameters.getInstance(instance2).getCurve();
            }
            else {
                ecCurve = ECGOST3410NamedCurves.getByOIDX9(ASN1ObjectIdentifier.getInstance(instance2.getObjectAt(0))).getCurve();
            }
        }
        return ecCurve;
    }
    
    public static ECDomainParameters getDomainParameters(final ProviderConfiguration providerConfiguration, final ECParameterSpec ecParameterSpec) {
        ECDomainParameters domainParameters;
        if (ecParameterSpec == null) {
            final ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec.ECParameterSpec ecImplicitlyCa = providerConfiguration.getEcImplicitlyCa();
            domainParameters = new ECDomainParameters(ecImplicitlyCa.getCurve(), ecImplicitlyCa.getG(), ecImplicitlyCa.getN(), ecImplicitlyCa.getH(), ecImplicitlyCa.getSeed());
        }
        else {
            domainParameters = ECUtil.getDomainParameters(providerConfiguration, convertSpec(ecParameterSpec));
        }
        return domainParameters;
    }
    
    public static ECParameterSpec convertToSpec(final X962Parameters x962Parameters, ECCurve curve) {
        ECParameterSpec ecParameterSpec;
        if (x962Parameters.isNamedCurve()) {
            final ASN1ObjectIdentifier asn1ObjectIdentifier = (ASN1ObjectIdentifier)x962Parameters.getParameters();
            X9ECParameters namedCurveByOid = ECUtil.getNamedCurveByOid(asn1ObjectIdentifier);
            if (namedCurveByOid == null) {
                final Map additionalECParameters = BouncyCastleProvider.CONFIGURATION.getAdditionalECParameters();
                if (!additionalECParameters.isEmpty()) {
                    namedCurveByOid = (X9ECParameters)additionalECParameters.get(asn1ObjectIdentifier);
                }
            }
            ecParameterSpec = new ECNamedCurveSpec(ECUtil.getCurveName(asn1ObjectIdentifier), convertCurve(curve, namedCurveByOid.getSeed()), convertPoint(namedCurveByOid.getG()), namedCurveByOid.getN(), namedCurveByOid.getH());
        }
        else if (x962Parameters.isImplicitlyCA()) {
            ecParameterSpec = null;
        }
        else {
            final ASN1Sequence instance = ASN1Sequence.getInstance(x962Parameters.getParameters());
            if (instance.size() > 3) {
                final X9ECParameters instance2 = X9ECParameters.getInstance(instance);
                final EllipticCurve convertCurve = convertCurve(curve, instance2.getSeed());
                if (instance2.getH() != null) {
                    ecParameterSpec = new ECParameterSpec(convertCurve, convertPoint(instance2.getG()), instance2.getN(), instance2.getH().intValue());
                }
                else {
                    ecParameterSpec = new ECParameterSpec(convertCurve, convertPoint(instance2.getG()), instance2.getN(), 1);
                }
            }
            else {
                final GOST3410PublicKeyAlgParameters instance3 = GOST3410PublicKeyAlgParameters.getInstance(instance);
                final ECNamedCurveParameterSpec parameterSpec = ECGOST3410NamedCurveTable.getParameterSpec(ECGOST3410NamedCurves.getName(instance3.getPublicKeyParamSet()));
                curve = parameterSpec.getCurve();
                ecParameterSpec = new ECNamedCurveSpec(ECGOST3410NamedCurves.getName(instance3.getPublicKeyParamSet()), convertCurve(curve, parameterSpec.getSeed()), convertPoint(parameterSpec.getG()), parameterSpec.getN(), parameterSpec.getH());
            }
        }
        return ecParameterSpec;
    }
    
    public static ECParameterSpec convertToSpec(final X9ECParameters x9ECParameters) {
        return new ECParameterSpec(convertCurve(x9ECParameters.getCurve(), null), convertPoint(x9ECParameters.getG()), x9ECParameters.getN(), x9ECParameters.getH().intValue());
    }
    
    public static ECParameterSpec convertToSpec(final ECDomainParameters ecDomainParameters) {
        return new ECParameterSpec(convertCurve(ecDomainParameters.getCurve(), null), convertPoint(ecDomainParameters.getG()), ecDomainParameters.getN(), ecDomainParameters.getH().intValue());
    }
    
    public static EllipticCurve convertCurve(final ECCurve ecCurve, final byte[] array) {
        return new EllipticCurve(convertField(ecCurve.getField()), ecCurve.getA().toBigInteger(), ecCurve.getB().toBigInteger(), null);
    }
    
    public static ECCurve convertCurve(final EllipticCurve ellipticCurve) {
        final ECField field = ellipticCurve.getField();
        final BigInteger a = ellipticCurve.getA();
        final BigInteger b = ellipticCurve.getB();
        if (!(field instanceof ECFieldFp)) {
            final ECFieldF2m ecFieldF2m = (ECFieldF2m)field;
            final int m = ecFieldF2m.getM();
            final int[] convertMidTerms = ECUtil.convertMidTerms(ecFieldF2m.getMidTermsOfReductionPolynomial());
            return new ECCurve.F2m(m, convertMidTerms[0], convertMidTerms[1], convertMidTerms[2], a, b);
        }
        final ECCurve.Fp fp = new ECCurve.Fp(((ECFieldFp)field).getP(), a, b);
        if (EC5Util.customCurves.containsKey(fp)) {
            return (ECCurve)EC5Util.customCurves.get(fp);
        }
        return fp;
    }
    
    public static ECField convertField(final FiniteField finiteField) {
        if (ECAlgorithms.isFpField(finiteField)) {
            return new ECFieldFp(finiteField.getCharacteristic());
        }
        final Polynomial minimalPolynomial = ((PolynomialExtensionField)finiteField).getMinimalPolynomial();
        final int[] exponentsPresent = minimalPolynomial.getExponentsPresent();
        return new ECFieldF2m(minimalPolynomial.getDegree(), Arrays.reverse(Arrays.copyOfRange(exponentsPresent, 1, exponentsPresent.length - 1)));
    }
    
    public static ECParameterSpec convertSpec(final EllipticCurve curve, final ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec.ECParameterSpec ecParameterSpec) {
        final ECPoint convertPoint = convertPoint(ecParameterSpec.getG());
        if (ecParameterSpec instanceof ECNamedCurveParameterSpec) {
            return new ECNamedCurveSpec(((ECNamedCurveParameterSpec)ecParameterSpec).getName(), curve, convertPoint, ecParameterSpec.getN(), ecParameterSpec.getH());
        }
        return new ECParameterSpec(curve, convertPoint, ecParameterSpec.getN(), ecParameterSpec.getH().intValue());
    }
    
    public static ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec.ECParameterSpec convertSpec(final ECParameterSpec ecParameterSpec) {
        final ECCurve convertCurve = convertCurve(ecParameterSpec.getCurve());
        final ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint convertPoint = convertPoint(convertCurve, ecParameterSpec.getGenerator());
        final BigInteger order = ecParameterSpec.getOrder();
        final BigInteger value = BigInteger.valueOf(ecParameterSpec.getCofactor());
        final byte[] seed = ecParameterSpec.getCurve().getSeed();
        if (ecParameterSpec instanceof ECNamedCurveSpec) {
            return new ECNamedCurveParameterSpec(((ECNamedCurveSpec)ecParameterSpec).getName(), convertCurve, convertPoint, order, value, seed);
        }
        return new ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec.ECParameterSpec(convertCurve, convertPoint, order, value, seed);
    }
    
    public static ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint convertPoint(final ECParameterSpec ecParameterSpec, final ECPoint ecPoint) {
        return convertPoint(convertCurve(ecParameterSpec.getCurve()), ecPoint);
    }
    
    public static ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint convertPoint(final ECCurve ecCurve, final ECPoint ecPoint) {
        return ecCurve.createPoint(ecPoint.getAffineX(), ecPoint.getAffineY());
    }
    
    public static ECPoint convertPoint(ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint normalize) {
        normalize = normalize.normalize();
        return new ECPoint(normalize.getAffineXCoord().toBigInteger(), normalize.getAffineYCoord().toBigInteger());
    }
    
    static {
        EC5Util.customCurves = new HashMap();
        final Enumeration names = CustomNamedCurves.getNames();
        while (names.hasMoreElements()) {
            final String s = names.nextElement();
            final X9ECParameters byName = ECNamedCurveTable.getByName(s);
            if (byName != null) {
                EC5Util.customCurves.put(byName.getCurve(), CustomNamedCurves.getByName(s).getCurve());
            }
        }
        final ECCurve curve = CustomNamedCurves.getByName("Curve25519").getCurve();
        EC5Util.customCurves.put(new ECCurve.Fp(curve.getField().getCharacteristic(), curve.getA().toBigInteger(), curve.getB().toBigInteger(), curve.getOrder(), curve.getCofactor()), curve);
    }
}
