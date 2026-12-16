// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.crypt.agile;

import org.w3c.dom.NodeList;
import org.apache.poi.EncryptedDocumentException;
import org.w3c.dom.Element;

public class KeyEncryptor
{
    static final String PASS_NS = "http://schemas.microsoft.com/office/2006/keyEncryptor/password";
    static final String CERT_NS = "http://schemas.microsoft.com/office/2006/keyEncryptor/certificate";
    private PasswordKeyEncryptor passwordKeyEncryptor;
    private CertificateKeyEncryptor certificateKeyEncryptor;
    
    public KeyEncryptor() {
    }
    
    public KeyEncryptor(final Element keyEncryptor) {
        if (keyEncryptor == null) {
            throw new EncryptedDocumentException("Unable to parse encryption descriptor");
        }
        final NodeList nl = keyEncryptor.getElementsByTagNameNS("*", "encryptedKey");
        for (int i = 0; i < nl.getLength(); ++i) {
            final Element el = (Element)nl.item(i);
            final String nsUri = el.getNamespaceURI();
            if ("http://schemas.microsoft.com/office/2006/keyEncryptor/password".equals(nsUri)) {
                this.passwordKeyEncryptor = new PasswordKeyEncryptor(el);
            }
            else if ("http://schemas.microsoft.com/office/2006/keyEncryptor/certificate".equals(nsUri)) {
                this.certificateKeyEncryptor = new CertificateKeyEncryptor(el);
            }
        }
    }
    
    void write(final Element keyEncryptors) {
        if (this.passwordKeyEncryptor != null) {
            this.passwordKeyEncryptor.write(keyEncryptors);
        }
        else if (this.certificateKeyEncryptor != null) {
            this.certificateKeyEncryptor.write(keyEncryptors);
        }
    }
    
    public PasswordKeyEncryptor getPasswordKeyEncryptor() {
        return this.passwordKeyEncryptor;
    }
    
    public void setPasswordKeyEncryptor(final PasswordKeyEncryptor passwordKeyEncryptor) {
        this.passwordKeyEncryptor = passwordKeyEncryptor;
    }
    
    public CertificateKeyEncryptor getCertificateKeyEncryptor() {
        return this.certificateKeyEncryptor;
    }
    
    public void setCertificateKeyEncryptor(final CertificateKeyEncryptor certificateKeyEncryptor) {
        this.certificateKeyEncryptor = certificateKeyEncryptor;
    }
}
