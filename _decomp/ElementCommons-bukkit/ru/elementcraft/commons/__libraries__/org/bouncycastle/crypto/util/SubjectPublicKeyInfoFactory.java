// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util;

import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECDomainParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DSAParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed448PublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.X25519PublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.edec.EdECObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.X448PublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X9ECParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X9ECPoint;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECNamedDomainParameters;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECGOST3410Parameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Null;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X962Parameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Integer;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.DSAParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DSAPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.RSAPublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERNull;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.RSAKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import java.util.Set;

public class SubjectPublicKeyInfoFactory
{
    private static Set cryptoProOids;
    
    private SubjectPublicKeyInfoFactory() {
    }
    
    public static SubjectPublicKeyInfo createSubjectPublicKeyInfo(final AsymmetricKeyParameter asymmetricKeyParameter) throws IOException {
        if (asymmetricKeyParameter instanceof RSAKeyParameters) {
            final RSAKeyParameters rsaKeyParameters = (RSAKeyParameters)asymmetricKeyParameter;
            return new SubjectPublicKeyInfo(new AlgorithmIdentifier(PKCSObjectIdentifiers.rsaEncryption, DERNull.INSTANCE), new RSAPublicKey(rsaKeyParameters.getModulus(), rsaKeyParameters.getExponent()));
        }
        if (asymmetricKeyParameter instanceof DSAPublicKeyParameters) {
            final DSAPublicKeyParameters dsaPublicKeyParameters = (DSAPublicKeyParameters)asymmetricKeyParameter;
            ASN1Encodable asn1Encodable = null;
            final DSAParameters parameters = dsaPublicKeyParameters.getParameters();
            if (parameters != null) {
                asn1Encodable = new DSAParameter(parameters.getP(), parameters.getQ(), parameters.getG());
            }
            return new SubjectPublicKeyInfo(new AlgorithmIdentifier(X9ObjectIdentifiers.id_dsa, asn1Encodable), new ASN1Integer(dsaPublicKeyParameters.getY()));
        }
        if (asymmetricKeyParameter instanceof ECPublicKeyParameters) {
            final ECPublicKeyParameters ecPublicKeyParameters = (ECPublicKeyParameters)asymmetricKeyParameter;
            final ECDomainParameters parameters2 = ecPublicKeyParameters.getParameters();
            X962Parameters x962Parameters;
            if (parameters2 == null) {
                x962Parameters = new X962Parameters(DERNull.INSTANCE);
            }
            else {
                if (parameters2 instanceof ECGOST3410Parameters) {
                    final ECGOST3410Parameters ecgost3410Parameters = (ECGOST3410Parameters)parameters2;
                    final BigInteger bigInteger = ecPublicKeyParameters.getQ().getAffineXCoord().toBigInteger();
                    final BigInteger bigInteger2 = ecPublicKeyParameters.getQ().getAffineYCoord().toBigInteger();
                    final GOST3410PublicKeyAlgParameters gost3410PublicKeyAlgParameters = new GOST3410PublicKeyAlgParameters(ecgost3410Parameters.getPublicKeyParamSet(), ecgost3410Parameters.getDigestParamSet());
                    int n;
                    int n2;
                    ASN1ObjectIdentifier asn1ObjectIdentifier;
                    if (SubjectPublicKeyInfoFactory.cryptoProOids.contains(ecgost3410Parameters.getPublicKeyParamSet())) {
                        n = 64;
                        n2 = 32;
                        asn1ObjectIdentifier = CryptoProObjectIdentifiers.gostR3410_2001;
                    }
                    else if (bigInteger.bitLength() > 256) {
                        n = 128;
                        n2 = 64;
                        asn1ObjectIdentifier = RosstandartObjectIdentifiers.id_tc26_gost_3410_12_512;
                    }
                    else {
                        n = 64;
                        n2 = 32;
                        asn1ObjectIdentifier = RosstandartObjectIdentifiers.id_tc26_gost_3410_12_256;
                    }
                    final byte[] array = new byte[n];
                    extractBytes(array, n / 2, 0, bigInteger);
                    extractBytes(array, n / 2, n2, bigInteger2);
                    try {
                        return new SubjectPublicKeyInfo(new AlgorithmIdentifier(asn1ObjectIdentifier, gost3410PublicKeyAlgParameters), new DEROctetString(array));
                    }
                    catch (final IOException ex) {
                        return null;
                    }
                }
                if (parameters2 instanceof ECNamedDomainParameters) {
                    x962Parameters = new X962Parameters(((ECNamedDomainParameters)parameters2).getName());
                }
                else {
                    x962Parameters = new X962Parameters(new X9ECParameters(parameters2.getCurve(), new X9ECPoint(parameters2.getG(), false), parameters2.getN(), parameters2.getH(), parameters2.getSeed()));
                }
            }
            return new SubjectPublicKeyInfo(new AlgorithmIdentifier(X9ObjectIdentifiers.id_ecPublicKey, x962Parameters), ecPublicKeyParameters.getQ().getEncoded(false));
        }
        if (asymmetricKeyParameter instanceof X448PublicKeyParameters) {
            return new SubjectPublicKeyInfo(new AlgorithmIdentifier(EdECObjectIdentifiers.id_X448), ((X448PublicKeyParameters)asymmetricKeyParameter).getEncoded());
        }
        if (asymmetricKeyParameter instanceof X25519PublicKeyParameters) {
            return new SubjectPublicKeyInfo(new AlgorithmIdentifier(EdECObjectIdentifiers.id_X25519), ((X25519PublicKeyParameters)asymmetricKeyParameter).getEncoded());
        }
        if (asymmetricKeyParameter instanceof Ed448PublicKeyParameters) {
            return new SubjectPublicKeyInfo(new AlgorithmIdentifier(EdECObjectIdentifiers.id_Ed448), ((Ed448PublicKeyParameters)asymmetricKeyParameter).getEncoded());
        }
        if (asymmetricKeyParameter instanceof Ed25519PublicKeyParameters) {
            return new SubjectPublicKeyInfo(new AlgorithmIdentifier(EdECObjectIdentifiers.id_Ed25519), ((Ed25519PublicKeyParameters)asymmetricKeyParameter).getEncoded());
        }
        throw new IOException("key parameters not recognized");
    }
    
    private static void extractBytes(final byte[] array, final int n, final int n2, final BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < n) {
            final byte[] array2 = new byte[n];
            System.arraycopy(byteArray, 0, array2, array2.length - byteArray.length, byteArray.length);
            byteArray = array2;
        }
        for (int i = 0; i != n; ++i) {
            array[n2 + i] = byteArray[byteArray.length - 1 - i];
        }
    }
    
    static {
        (SubjectPublicKeyInfoFactory.cryptoProOids = new HashSet(5)).add(CryptoProObjectIdentifiers.gostR3410_2001_CryptoPro_A);
        SubjectPublicKeyInfoFactory.cryptoProOids.add(CryptoProObjectIdentifiers.gostR3410_2001_CryptoPro_B);
        SubjectPublicKeyInfoFactory.cryptoProOids.add(CryptoProObjectIdentifiers.gostR3410_2001_CryptoPro_C);
        SubjectPublicKeyInfoFactory.cryptoProOids.add(CryptoProObjectIdentifiers.gostR3410_2001_CryptoPro_XchA);
        SubjectPublicKeyInfoFactory.cryptoProOids.add(CryptoProObjectIdentifiers.gostR3410_2001_CryptoPro_XchB);
    }
}
