// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.crmf;

import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERBitString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs.PKCS8EncryptedPrivateKeyInfoBuilder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Strings;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.crmf.EncryptedValue;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OutputEncryptor;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.KeyWrapper;

public class EncryptedValueBuilder
{
    private KeyWrapper wrapper;
    private OutputEncryptor encryptor;
    private EncryptedValuePadder padder;
    
    public EncryptedValueBuilder(final KeyWrapper keyWrapper, final OutputEncryptor outputEncryptor) {
        this(keyWrapper, outputEncryptor, null);
    }
    
    public EncryptedValueBuilder(final KeyWrapper wrapper, final OutputEncryptor encryptor, final EncryptedValuePadder padder) {
        this.wrapper = wrapper;
        this.encryptor = encryptor;
        this.padder = padder;
    }
    
    public EncryptedValue build(final char[] array) throws CRMFException {
        return this.encryptData(this.padData(Strings.toUTF8ByteArray(array)));
    }
    
    public EncryptedValue build(final X509CertificateHolder x509CertificateHolder) throws CRMFException {
        try {
            return this.encryptData(this.padData(x509CertificateHolder.getEncoded()));
        }
        catch (final IOException ex) {
            throw new CRMFException("cannot encode certificate: " + ex.getMessage(), ex);
        }
    }
    
    public EncryptedValue build(final PrivateKeyInfo privateKeyInfo) throws CRMFException {
        final PKCS8EncryptedPrivateKeyInfoBuilder pkcs8EncryptedPrivateKeyInfoBuilder = new PKCS8EncryptedPrivateKeyInfoBuilder(privateKeyInfo);
        final AlgorithmIdentifier privateKeyAlgorithm = privateKeyInfo.getPrivateKeyAlgorithm();
        final AlgorithmIdentifier algorithmIdentifier = this.encryptor.getAlgorithmIdentifier();
        try {
            return new EncryptedValue(privateKeyAlgorithm, algorithmIdentifier, new DERBitString(this.wrapper.generateWrappedKey(this.encryptor.getKey())), this.wrapper.getAlgorithmIdentifier(), null, new DERBitString(pkcs8EncryptedPrivateKeyInfoBuilder.build(this.encryptor).getEncryptedData()));
        }
        catch (final IllegalStateException ex) {
            throw new CRMFException("cannot encode key: " + ex.getMessage(), ex);
        }
        catch (final OperatorException ex2) {
            throw new CRMFException("cannot wrap key: " + ex2.getMessage(), ex2);
        }
    }
    
    private EncryptedValue encryptData(final byte[] b) throws CRMFException {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        final OutputStream outputStream = this.encryptor.getOutputStream(byteArrayOutputStream);
        try {
            outputStream.write(b);
            outputStream.close();
        }
        catch (final IOException ex) {
            throw new CRMFException("cannot process data: " + ex.getMessage(), ex);
        }
        final AlgorithmIdentifier algorithmIdentifier = null;
        final AlgorithmIdentifier algorithmIdentifier2 = this.encryptor.getAlgorithmIdentifier();
        DERBitString derBitString;
        try {
            this.wrapper.generateWrappedKey(this.encryptor.getKey());
            derBitString = new DERBitString(this.wrapper.generateWrappedKey(this.encryptor.getKey()));
        }
        catch (final OperatorException ex2) {
            throw new CRMFException("cannot wrap key: " + ex2.getMessage(), ex2);
        }
        return new EncryptedValue(algorithmIdentifier, algorithmIdentifier2, derBitString, this.wrapper.getAlgorithmIdentifier(), null, new DERBitString(byteArrayOutputStream.toByteArray()));
    }
    
    private byte[] padData(final byte[] array) {
        if (this.padder != null) {
            return this.padder.getPaddedData(array);
        }
        return array;
    }
}
