// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.io.Streams;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.InputDecryptorProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.EncryptedPrivateKeyInfo;

public class PKCS8EncryptedPrivateKeyInfo
{
    private EncryptedPrivateKeyInfo encryptedPrivateKeyInfo;
    
    private static EncryptedPrivateKeyInfo parseBytes(final byte[] array) throws IOException {
        try {
            return EncryptedPrivateKeyInfo.getInstance(ASN1Primitive.fromByteArray(array));
        }
        catch (final ClassCastException ex) {
            throw new PKCSIOException("malformed data: " + ex.getMessage(), ex);
        }
        catch (final IllegalArgumentException ex2) {
            throw new PKCSIOException("malformed data: " + ex2.getMessage(), ex2);
        }
    }
    
    public PKCS8EncryptedPrivateKeyInfo(final EncryptedPrivateKeyInfo encryptedPrivateKeyInfo) {
        this.encryptedPrivateKeyInfo = encryptedPrivateKeyInfo;
    }
    
    public PKCS8EncryptedPrivateKeyInfo(final byte[] array) throws IOException {
        this(parseBytes(array));
    }
    
    public AlgorithmIdentifier getEncryptionAlgorithm() {
        return this.encryptedPrivateKeyInfo.getEncryptionAlgorithm();
    }
    
    public byte[] getEncryptedData() {
        return this.encryptedPrivateKeyInfo.getEncryptedData();
    }
    
    public EncryptedPrivateKeyInfo toASN1Structure() {
        return this.encryptedPrivateKeyInfo;
    }
    
    public byte[] getEncoded() throws IOException {
        return this.encryptedPrivateKeyInfo.getEncoded();
    }
    
    public PrivateKeyInfo decryptPrivateKeyInfo(final InputDecryptorProvider inputDecryptorProvider) throws PKCSException {
        try {
            return PrivateKeyInfo.getInstance(Streams.readAll(inputDecryptorProvider.get(this.encryptedPrivateKeyInfo.getEncryptionAlgorithm()).getInputStream(new ByteArrayInputStream(this.encryptedPrivateKeyInfo.getEncryptedData()))));
        }
        catch (final Exception ex) {
            throw new PKCSException("unable to read encrypted data: " + ex.getMessage(), ex);
        }
    }
}
