// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.crmf;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Strings;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Certificate;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.io.Streams;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.crmf.EncryptedValue;

public class EncryptedValueParser
{
    private EncryptedValue value;
    private EncryptedValuePadder padder;
    
    public EncryptedValueParser(final EncryptedValue value) {
        this.value = value;
    }
    
    public EncryptedValueParser(final EncryptedValue value, final EncryptedValuePadder padder) {
        this.value = value;
        this.padder = padder;
    }
    
    public AlgorithmIdentifier getIntendedAlg() {
        return this.value.getIntendedAlg();
    }
    
    private byte[] decryptValue(final ValueDecryptorGenerator valueDecryptorGenerator) throws CRMFException {
        if (this.value.getValueHint() != null) {
            throw new UnsupportedOperationException();
        }
        final InputStream inputStream = valueDecryptorGenerator.getValueDecryptor(this.value.getKeyAlg(), this.value.getSymmAlg(), this.value.getEncSymmKey().getBytes()).getInputStream(new ByteArrayInputStream(this.value.getEncValue().getBytes()));
        try {
            final byte[] all = Streams.readAll(inputStream);
            if (this.padder != null) {
                return this.padder.getUnpaddedData(all);
            }
            return all;
        }
        catch (final IOException ex) {
            throw new CRMFException("Cannot parse decrypted data: " + ex.getMessage(), ex);
        }
    }
    
    public X509CertificateHolder readCertificateHolder(final ValueDecryptorGenerator valueDecryptorGenerator) throws CRMFException {
        return new X509CertificateHolder(Certificate.getInstance(this.decryptValue(valueDecryptorGenerator)));
    }
    
    public PrivateKeyInfo readPrivateKeyInfo(final ValueDecryptorGenerator valueDecryptorGenerator) throws CRMFException {
        return PrivateKeyInfo.getInstance(this.decryptValue(valueDecryptorGenerator));
    }
    
    public char[] readPassphrase(final ValueDecryptorGenerator valueDecryptorGenerator) throws CRMFException {
        return Strings.fromUTF8ByteArray(this.decryptValue(valueDecryptorGenerator)).toCharArray();
    }
}
