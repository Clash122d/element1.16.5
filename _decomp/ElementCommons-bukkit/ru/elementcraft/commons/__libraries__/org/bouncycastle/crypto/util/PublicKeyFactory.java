// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.X448PublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.X25519PublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.RSAKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.RSAPublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECGOST3410Parameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ElGamalPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ElGamalParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.oiw.ElGamalParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed448PublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X9ECPoint;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X9IntegerConverter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X9ECParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECNamedDomainParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.ECNamedCurveTable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.ec.CustomNamedCurves;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X962Parameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ua.DSTU4145BinaryField;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ua.DSTU4145ECBinary;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECDomainParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ua.DSTU4145PointEncoder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECCurve;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ua.DSTU4145NamedCurves;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ua.DSTU4145Params;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DSAPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DSAParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.DSAParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.ValidationParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DHValidationParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.DomainParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.DHPublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DHPublicKeyParameters;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DHParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Integer;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.DHParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.edec.EdECObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ua.UAObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1InputStream;
import java.io.InputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import java.util.Map;

public class PublicKeyFactory
{
    private static Map converters;
    
    public static AsymmetricKeyParameter createKey(final byte[] array) throws IOException {
        return createKey(SubjectPublicKeyInfo.getInstance(ASN1Primitive.fromByteArray(array)));
    }
    
    public static AsymmetricKeyParameter createKey(final InputStream inputStream) throws IOException {
        return createKey(SubjectPublicKeyInfo.getInstance(new ASN1InputStream(inputStream).readObject()));
    }
    
    public static AsymmetricKeyParameter createKey(final SubjectPublicKeyInfo subjectPublicKeyInfo) throws IOException {
        return createKey(subjectPublicKeyInfo, null);
    }
    
    public static AsymmetricKeyParameter createKey(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) throws IOException {
        final AlgorithmIdentifier algorithm = subjectPublicKeyInfo.getAlgorithm();
        final SubjectPublicKeyInfoConverter subjectPublicKeyInfoConverter = PublicKeyFactory.converters.get(algorithm.getAlgorithm());
        if (null == subjectPublicKeyInfoConverter) {
            throw new IOException("algorithm identifier in public key not recognised: " + algorithm.getAlgorithm());
        }
        return subjectPublicKeyInfoConverter.getPublicKeyParameters(subjectPublicKeyInfo, o);
    }
    
    private static byte[] getRawKey(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o, final int n) {
        final byte[] octets = subjectPublicKeyInfo.getPublicKeyData().getOctets();
        if (n != octets.length) {
            throw new RuntimeException("public key encoding has incorrect length");
        }
        return octets;
    }
    
    static {
        (PublicKeyFactory.converters = new HashMap()).put(PKCSObjectIdentifiers.rsaEncryption, new RSAConverter());
        PublicKeyFactory.converters.put(PKCSObjectIdentifiers.id_RSASSA_PSS, new RSAConverter());
        PublicKeyFactory.converters.put(X509ObjectIdentifiers.id_ea_rsa, new RSAConverter());
        PublicKeyFactory.converters.put(X9ObjectIdentifiers.dhpublicnumber, new DHPublicNumberConverter());
        PublicKeyFactory.converters.put(PKCSObjectIdentifiers.dhKeyAgreement, new DHAgreementConverter());
        PublicKeyFactory.converters.put(X9ObjectIdentifiers.id_dsa, new DSAConverter());
        PublicKeyFactory.converters.put(OIWObjectIdentifiers.dsaWithSHA1, new DSAConverter());
        PublicKeyFactory.converters.put(OIWObjectIdentifiers.elGamalAlgorithm, new ElGamalConverter());
        PublicKeyFactory.converters.put(X9ObjectIdentifiers.id_ecPublicKey, new ECConverter());
        PublicKeyFactory.converters.put(CryptoProObjectIdentifiers.gostR3410_2001, new GOST3410_2001Converter());
        PublicKeyFactory.converters.put(RosstandartObjectIdentifiers.id_tc26_gost_3410_12_256, new GOST3410_2012Converter());
        PublicKeyFactory.converters.put(RosstandartObjectIdentifiers.id_tc26_gost_3410_12_512, new GOST3410_2012Converter());
        PublicKeyFactory.converters.put(UAObjectIdentifiers.dstu4145be, new DSTUConverter());
        PublicKeyFactory.converters.put(UAObjectIdentifiers.dstu4145le, new DSTUConverter());
        PublicKeyFactory.converters.put(EdECObjectIdentifiers.id_X25519, new X25519Converter());
        PublicKeyFactory.converters.put(EdECObjectIdentifiers.id_X448, new X448Converter());
        PublicKeyFactory.converters.put(EdECObjectIdentifiers.id_Ed25519, new Ed25519Converter());
        PublicKeyFactory.converters.put(EdECObjectIdentifiers.id_Ed448, new Ed448Converter());
    }
    
    private static class DHAgreementConverter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) throws IOException {
            final DHParameter instance = DHParameter.getInstance(subjectPublicKeyInfo.getAlgorithm().getParameters());
            final ASN1Integer asn1Integer = (ASN1Integer)subjectPublicKeyInfo.parsePublicKey();
            final BigInteger l = instance.getL();
            return new DHPublicKeyParameters(asn1Integer.getValue(), new DHParameters(instance.getP(), instance.getG(), null, (l == null) ? 0 : l.intValue()));
        }
    }
    
    private abstract static class SubjectPublicKeyInfoConverter
    {
        abstract AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo p0, final Object p1) throws IOException;
    }
    
    private static class DHPublicNumberConverter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) throws IOException {
            final BigInteger y = DHPublicKey.getInstance(subjectPublicKeyInfo.parsePublicKey()).getY();
            final DomainParameters instance = DomainParameters.getInstance(subjectPublicKeyInfo.getAlgorithm().getParameters());
            final BigInteger p2 = instance.getP();
            final BigInteger g = instance.getG();
            final BigInteger q = instance.getQ();
            BigInteger j = null;
            if (instance.getJ() != null) {
                j = instance.getJ();
            }
            DHValidationParameters dhValidationParameters = null;
            final ValidationParams validationParams = instance.getValidationParams();
            if (validationParams != null) {
                dhValidationParameters = new DHValidationParameters(validationParams.getSeed(), validationParams.getPgenCounter().intValue());
            }
            return new DHPublicKeyParameters(y, new DHParameters(p2, g, q, j, dhValidationParameters));
        }
    }
    
    private static class DSAConverter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) throws IOException {
            final ASN1Integer asn1Integer = (ASN1Integer)subjectPublicKeyInfo.parsePublicKey();
            final ASN1Encodable parameters = subjectPublicKeyInfo.getAlgorithm().getParameters();
            DSAParameters dsaParameters = null;
            if (parameters != null) {
                final DSAParameter instance = DSAParameter.getInstance(parameters.toASN1Primitive());
                dsaParameters = new DSAParameters(instance.getP(), instance.getQ(), instance.getG());
            }
            return new DSAPublicKeyParameters(asn1Integer.getValue(), dsaParameters);
        }
    }
    
    private static class DSTUConverter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) throws IOException {
            final AlgorithmIdentifier algorithm = subjectPublicKeyInfo.getAlgorithm();
            final ASN1ObjectIdentifier algorithm2 = algorithm.getAlgorithm();
            final DSTU4145Params instance = DSTU4145Params.getInstance(algorithm.getParameters());
            ASN1OctetString asn1OctetString;
            try {
                asn1OctetString = (ASN1OctetString)subjectPublicKeyInfo.parsePublicKey();
            }
            catch (final IOException ex) {
                throw new IllegalArgumentException("error recovering DSTU public key");
            }
            final byte[] clone = Arrays.clone(asn1OctetString.getOctets());
            if (algorithm2.equals(UAObjectIdentifiers.dstu4145le)) {
                this.reverseBytes(clone);
            }
            ECDomainParameters byOID;
            if (instance.isNamedCurve()) {
                byOID = DSTU4145NamedCurves.getByOID(instance.getNamedCurve());
            }
            else {
                final DSTU4145ECBinary ecBinary = instance.getECBinary();
                final byte[] b = ecBinary.getB();
                if (algorithm2.equals(UAObjectIdentifiers.dstu4145le)) {
                    this.reverseBytes(b);
                }
                final BigInteger bigInteger = new BigInteger(1, b);
                final DSTU4145BinaryField field = ecBinary.getField();
                final ECCurve.F2m f2m = new ECCurve.F2m(field.getM(), field.getK1(), field.getK2(), field.getK3(), ecBinary.getA(), bigInteger);
                final byte[] g = ecBinary.getG();
                if (algorithm2.equals(UAObjectIdentifiers.dstu4145le)) {
                    this.reverseBytes(g);
                }
                byOID = new ECDomainParameters(f2m, DSTU4145PointEncoder.decodePoint(f2m, g), ecBinary.getN());
            }
            return new ECPublicKeyParameters(DSTU4145PointEncoder.decodePoint(byOID.getCurve(), clone), byOID);
        }
        
        private void reverseBytes(final byte[] array) {
            for (int i = 0; i < array.length / 2; ++i) {
                final byte b = array[i];
                array[i] = array[array.length - 1 - i];
                array[array.length - 1 - i] = b;
            }
        }
    }
    
    private static class ECConverter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) {
            final X962Parameters instance = X962Parameters.getInstance(subjectPublicKeyInfo.getAlgorithm().getParameters());
            Object o2;
            if (instance.isNamedCurve()) {
                final ASN1ObjectIdentifier asn1ObjectIdentifier = (ASN1ObjectIdentifier)instance.getParameters();
                X9ECParameters x9ECParameters = CustomNamedCurves.getByOID(asn1ObjectIdentifier);
                if (x9ECParameters == null) {
                    x9ECParameters = ECNamedCurveTable.getByOID(asn1ObjectIdentifier);
                }
                o2 = new ECNamedDomainParameters(asn1ObjectIdentifier, x9ECParameters);
            }
            else if (instance.isImplicitlyCA()) {
                o2 = o;
            }
            else {
                o2 = new ECDomainParameters(X9ECParameters.getInstance(instance.getParameters()));
            }
            final byte[] bytes = subjectPublicKeyInfo.getPublicKeyData().getBytes();
            ASN1OctetString asn1OctetString = new DEROctetString(bytes);
            if (bytes[0] == 4 && bytes[1] == bytes.length - 2 && (bytes[2] == 2 || bytes[2] == 3) && new X9IntegerConverter().getByteLength(((ECDomainParameters)o2).getCurve()) >= bytes.length - 3) {
                try {
                    asn1OctetString = (ASN1OctetString)ASN1Primitive.fromByteArray(bytes);
                }
                catch (final IOException ex) {
                    throw new IllegalArgumentException("error recovering public key");
                }
            }
            return new ECPublicKeyParameters(new X9ECPoint(((ECDomainParameters)o2).getCurve(), asn1OctetString).getPoint(), (ECDomainParameters)o2);
        }
    }
    
    private static class Ed25519Converter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) {
            return new Ed25519PublicKeyParameters(getRawKey(subjectPublicKeyInfo, o, 32), 0);
        }
    }
    
    private static class Ed448Converter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) {
            return new Ed448PublicKeyParameters(getRawKey(subjectPublicKeyInfo, o, 57), 0);
        }
    }
    
    private static class ElGamalConverter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) throws IOException {
            final ElGamalParameter instance = ElGamalParameter.getInstance(subjectPublicKeyInfo.getAlgorithm().getParameters());
            return new ElGamalPublicKeyParameters(((ASN1Integer)subjectPublicKeyInfo.parsePublicKey()).getValue(), new ElGamalParameters(instance.getP(), instance.getG()));
        }
    }
    
    private static class GOST3410_2001Converter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) {
            final GOST3410PublicKeyAlgParameters instance = GOST3410PublicKeyAlgParameters.getInstance(subjectPublicKeyInfo.getAlgorithm().getParameters());
            final ASN1ObjectIdentifier publicKeyParamSet = instance.getPublicKeyParamSet();
            final ECGOST3410Parameters ecgost3410Parameters = new ECGOST3410Parameters(new ECNamedDomainParameters(publicKeyParamSet, ECGOST3410NamedCurves.getByOIDX9(publicKeyParamSet)), publicKeyParamSet, instance.getDigestParamSet(), instance.getEncryptionParamSet());
            ASN1OctetString asn1OctetString;
            try {
                asn1OctetString = (ASN1OctetString)subjectPublicKeyInfo.parsePublicKey();
            }
            catch (final IOException ex) {
                throw new IllegalArgumentException("error recovering GOST3410_2001 public key");
            }
            final int n = 32;
            final int n2 = 2 * n;
            final byte[] octets = asn1OctetString.getOctets();
            if (octets.length != n2) {
                throw new IllegalArgumentException("invalid length for GOST3410_2001 public key");
            }
            final byte[] array = new byte[1 + n2];
            array[0] = 4;
            for (int i = 1; i <= n; ++i) {
                array[i] = octets[n - i];
                array[i + n] = octets[n2 - i];
            }
            return new ECPublicKeyParameters(ecgost3410Parameters.getCurve().decodePoint(array), ecgost3410Parameters);
        }
    }
    
    private static class GOST3410_2012Converter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) {
            final AlgorithmIdentifier algorithm = subjectPublicKeyInfo.getAlgorithm();
            final ASN1ObjectIdentifier algorithm2 = algorithm.getAlgorithm();
            final GOST3410PublicKeyAlgParameters instance = GOST3410PublicKeyAlgParameters.getInstance(algorithm.getParameters());
            final ASN1ObjectIdentifier publicKeyParamSet = instance.getPublicKeyParamSet();
            final ECGOST3410Parameters ecgost3410Parameters = new ECGOST3410Parameters(new ECNamedDomainParameters(publicKeyParamSet, ECGOST3410NamedCurves.getByOIDX9(publicKeyParamSet)), publicKeyParamSet, instance.getDigestParamSet(), instance.getEncryptionParamSet());
            ASN1OctetString asn1OctetString;
            try {
                asn1OctetString = (ASN1OctetString)subjectPublicKeyInfo.parsePublicKey();
            }
            catch (final IOException ex) {
                throw new IllegalArgumentException("error recovering GOST3410_2012 public key");
            }
            int n = 32;
            if (algorithm2.equals(RosstandartObjectIdentifiers.id_tc26_gost_3410_12_512)) {
                n = 64;
            }
            final int n2 = 2 * n;
            final byte[] octets = asn1OctetString.getOctets();
            if (octets.length != n2) {
                throw new IllegalArgumentException("invalid length for GOST3410_2012 public key");
            }
            final byte[] array = new byte[1 + n2];
            array[0] = 4;
            for (int i = 1; i <= n; ++i) {
                array[i] = octets[n - i];
                array[i + n] = octets[n2 - i];
            }
            return new ECPublicKeyParameters(ecgost3410Parameters.getCurve().decodePoint(array), ecgost3410Parameters);
        }
    }
    
    private static class RSAConverter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) throws IOException {
            final RSAPublicKey instance = RSAPublicKey.getInstance(subjectPublicKeyInfo.parsePublicKey());
            return new RSAKeyParameters(false, instance.getModulus(), instance.getPublicExponent());
        }
    }
    
    private static class X25519Converter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) {
            return new X25519PublicKeyParameters(getRawKey(subjectPublicKeyInfo, o, 32), 0);
        }
    }
    
    private static class X448Converter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) {
            return new X448PublicKeyParameters(getRawKey(subjectPublicKeyInfo, o, 56), 0);
        }
    }
}
