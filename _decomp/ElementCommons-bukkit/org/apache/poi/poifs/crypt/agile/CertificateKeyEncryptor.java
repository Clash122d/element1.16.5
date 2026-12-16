// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.crypt.agile;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.apache.poi.EncryptedDocumentException;
import org.w3c.dom.Element;

public class CertificateKeyEncryptor
{
    private byte[] encryptedKeyValue;
    private byte[] x509Certificate;
    private byte[] certVerifier;
    
    public CertificateKeyEncryptor(final Element certificateKey) {
        if (certificateKey == null) {
            throw new EncryptedDocumentException("Unable to parse encryption descriptor");
        }
        this.encryptedKeyValue = EncryptionDocument.getBinAttr(certificateKey, "encryptedKeyValue");
        this.x509Certificate = EncryptionDocument.getBinAttr(certificateKey, "X509Certificate");
        this.certVerifier = EncryptionDocument.getBinAttr(certificateKey, "certVerifier");
    }
    
    void write(final Element encryption) {
        final Document doc = encryption.getOwnerDocument();
        final Element keyEncryptor = (Element)encryption.appendChild(doc.createElement("keyEncryptor"));
        keyEncryptor.setAttribute("uri", "http://schemas.microsoft.com/office/2006/keyEncryptor/certificate");
        final Element encryptedKey = (Element)keyEncryptor.appendChild(doc.createElement("c:encryptedKey"));
        EncryptionDocument.setBinAttr(encryptedKey, "encryptedKeyValue", this.encryptedKeyValue);
        EncryptionDocument.setBinAttr(encryptedKey, "x509Certificate", this.x509Certificate);
        EncryptionDocument.setBinAttr(encryptedKey, "certVerifier", this.certVerifier);
    }
    
    public byte[] getEncryptedKeyValue() {
        return this.encryptedKeyValue;
    }
    
    public void setEncryptedKeyValue(final byte[] encryptedKeyValue) {
        this.encryptedKeyValue = encryptedKeyValue;
    }
    
    public byte[] getX509Certificate() {
        return this.x509Certificate;
    }
    
    public void setX509Certificate(final byte[] x509Certificate) {
        this.x509Certificate = x509Certificate;
    }
    
    public byte[] getCertVerifier() {
        return this.certVerifier;
    }
    
    public void setCertVerifier(final byte[] certVerifier) {
        this.certVerifier = certVerifier;
    }
}
