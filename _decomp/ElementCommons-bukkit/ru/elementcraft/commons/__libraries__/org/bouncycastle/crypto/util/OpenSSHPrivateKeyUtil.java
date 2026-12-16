// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X9ECParameters;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.nist.NISTNamedCurves;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Strings;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECDomainParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECNamedDomainParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.ECNamedCurveTable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.sec.ECPrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1TaggedObject;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.RSAPrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.BigIntegers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DSAParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CryptoServicesRegistrar;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Integer;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DSAPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public class OpenSSHPrivateKeyUtil
{
    static final byte[] AUTH_MAGIC;
    
    private OpenSSHPrivateKeyUtil() {
    }
    
    public static byte[] encodePrivateKey(final AsymmetricKeyParameter asymmetricKeyParameter) throws IOException {
        if (asymmetricKeyParameter == null) {
            throw new IllegalArgumentException("param is null");
        }
        if (asymmetricKeyParameter instanceof RSAPrivateCrtKeyParameters) {
            return PrivateKeyInfoFactory.createPrivateKeyInfo(asymmetricKeyParameter).parsePrivateKey().toASN1Primitive().getEncoded();
        }
        if (asymmetricKeyParameter instanceof ECPrivateKeyParameters) {
            return PrivateKeyInfoFactory.createPrivateKeyInfo(asymmetricKeyParameter).parsePrivateKey().toASN1Primitive().getEncoded();
        }
        if (asymmetricKeyParameter instanceof DSAPrivateKeyParameters) {
            final DSAPrivateKeyParameters dsaPrivateKeyParameters = (DSAPrivateKeyParameters)asymmetricKeyParameter;
            final DSAParameters parameters = dsaPrivateKeyParameters.getParameters();
            final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
            asn1EncodableVector.add(new ASN1Integer(0L));
            asn1EncodableVector.add(new ASN1Integer(parameters.getP()));
            asn1EncodableVector.add(new ASN1Integer(parameters.getQ()));
            asn1EncodableVector.add(new ASN1Integer(parameters.getG()));
            asn1EncodableVector.add(new ASN1Integer(parameters.getG().modPow(dsaPrivateKeyParameters.getX(), parameters.getP())));
            asn1EncodableVector.add(new ASN1Integer(dsaPrivateKeyParameters.getX()));
            try {
                return new DERSequence(asn1EncodableVector).getEncoded();
            }
            catch (final Exception ex) {
                throw new IllegalStateException("unable to encode DSAPrivateKeyParameters " + ex.getMessage());
            }
        }
        if (asymmetricKeyParameter instanceof Ed25519PrivateKeyParameters) {
            final Ed25519PublicKeyParameters generatePublicKey = ((Ed25519PrivateKeyParameters)asymmetricKeyParameter).generatePublicKey();
            final SSHBuilder sshBuilder = new SSHBuilder();
            sshBuilder.writeBytes(OpenSSHPrivateKeyUtil.AUTH_MAGIC);
            sshBuilder.writeString("none");
            sshBuilder.writeString("none");
            sshBuilder.writeString("");
            sshBuilder.u32(1);
            sshBuilder.writeBlock(OpenSSHPublicKeyUtil.encodePublicKey(generatePublicKey));
            final SSHBuilder sshBuilder2 = new SSHBuilder();
            final int nextInt = CryptoServicesRegistrar.getSecureRandom().nextInt();
            sshBuilder2.u32(nextInt);
            sshBuilder2.u32(nextInt);
            sshBuilder2.writeString("ssh-ed25519");
            final byte[] encoded = generatePublicKey.getEncoded();
            sshBuilder2.writeBlock(encoded);
            sshBuilder2.writeBlock(Arrays.concatenate(((Ed25519PrivateKeyParameters)asymmetricKeyParameter).getEncoded(), encoded));
            sshBuilder2.writeString("");
            sshBuilder.writeBlock(sshBuilder2.getPaddedBytes());
            return sshBuilder.getBytes();
        }
        throw new IllegalArgumentException("unable to convert " + asymmetricKeyParameter.getClass().getName() + " to openssh private key");
    }
    
    public static AsymmetricKeyParameter parsePrivateKeyBlob(final byte[] array) {
        AsymmetricKeyParameter asymmetricKeyParameter = null;
        if (array[0] == 48) {
            final ASN1Sequence instance = ASN1Sequence.getInstance(array);
            if (instance.size() == 6) {
                if (allIntegers(instance) && ((ASN1Integer)instance.getObjectAt(0)).getPositiveValue().equals(BigIntegers.ZERO)) {
                    asymmetricKeyParameter = new DSAPrivateKeyParameters(((ASN1Integer)instance.getObjectAt(5)).getPositiveValue(), new DSAParameters(((ASN1Integer)instance.getObjectAt(1)).getPositiveValue(), ((ASN1Integer)instance.getObjectAt(2)).getPositiveValue(), ((ASN1Integer)instance.getObjectAt(3)).getPositiveValue()));
                }
            }
            else if (instance.size() == 9) {
                if (allIntegers(instance) && ((ASN1Integer)instance.getObjectAt(0)).getPositiveValue().equals(BigIntegers.ZERO)) {
                    final RSAPrivateKey instance2 = RSAPrivateKey.getInstance(instance);
                    asymmetricKeyParameter = new RSAPrivateCrtKeyParameters(instance2.getModulus(), instance2.getPublicExponent(), instance2.getPrivateExponent(), instance2.getPrime1(), instance2.getPrime2(), instance2.getExponent1(), instance2.getExponent2(), instance2.getCoefficient());
                }
            }
            else if (instance.size() == 4 && instance.getObjectAt(3) instanceof ASN1TaggedObject && instance.getObjectAt(2) instanceof ASN1TaggedObject) {
                final ECPrivateKey instance3 = ECPrivateKey.getInstance(instance);
                final ASN1ObjectIdentifier asn1ObjectIdentifier = (ASN1ObjectIdentifier)instance3.getParameters();
                asymmetricKeyParameter = new ECPrivateKeyParameters(instance3.getKey(), new ECNamedDomainParameters(asn1ObjectIdentifier, ECNamedCurveTable.getByOID(asn1ObjectIdentifier)));
            }
        }
        else {
            final SSHBuffer sshBuffer = new SSHBuffer(OpenSSHPrivateKeyUtil.AUTH_MAGIC, array);
            if (!"none".equals(sshBuffer.readString())) {
                throw new IllegalStateException("encrypted keys not supported");
            }
            sshBuffer.skipBlock();
            sshBuffer.skipBlock();
            if (sshBuffer.readU32() != 1) {
                throw new IllegalStateException("multiple keys not supported");
            }
            OpenSSHPublicKeyUtil.parsePublicKey(sshBuffer.readBlock());
            final byte[] paddedBlock = sshBuffer.readPaddedBlock();
            if (sshBuffer.hasRemaining()) {
                throw new IllegalArgumentException("decoded key has trailing data");
            }
            final SSHBuffer sshBuffer2 = new SSHBuffer(paddedBlock);
            if (sshBuffer2.readU32() != sshBuffer2.readU32()) {
                throw new IllegalStateException("private key check values are not the same");
            }
            final String string = sshBuffer2.readString();
            if ("ssh-ed25519".equals(string)) {
                sshBuffer2.readBlock();
                final byte[] block = sshBuffer2.readBlock();
                if (block.length != 64) {
                    throw new IllegalStateException("private key value of wrong length");
                }
                asymmetricKeyParameter = new Ed25519PrivateKeyParameters(block, 0);
            }
            else if (string.startsWith("ecdsa")) {
                final ASN1ObjectIdentifier byName = SSHNamedCurves.getByName(Strings.fromByteArray(sshBuffer2.readBlock()));
                if (byName == null) {
                    throw new IllegalStateException("OID not found for: " + string);
                }
                final X9ECParameters byOID = NISTNamedCurves.getByOID(byName);
                if (byOID == null) {
                    throw new IllegalStateException("Curve not found for: " + byName);
                }
                sshBuffer2.readBlock();
                asymmetricKeyParameter = new ECPrivateKeyParameters(new BigInteger(1, sshBuffer2.readBlock()), new ECNamedDomainParameters(byName, byOID));
            }
            sshBuffer2.skipBlock();
            if (sshBuffer2.hasRemaining()) {
                throw new IllegalArgumentException("private key block has trailing data");
            }
        }
        if (asymmetricKeyParameter == null) {
            throw new IllegalArgumentException("unable to parse key");
        }
        return asymmetricKeyParameter;
    }
    
    private static boolean allIntegers(final ASN1Sequence asn1Sequence) {
        for (int i = 0; i < asn1Sequence.size(); ++i) {
            if (!(asn1Sequence.getObjectAt(i) instanceof ASN1Integer)) {
                return false;
            }
        }
        return true;
    }
    
    static {
        AUTH_MAGIC = Strings.toByteArray("openssh-key-v1\u0000");
    }
}
