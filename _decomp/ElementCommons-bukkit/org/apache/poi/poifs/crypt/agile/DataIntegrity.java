// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.crypt.agile;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.apache.poi.EncryptedDocumentException;
import org.w3c.dom.Element;

public class DataIntegrity
{
    private byte[] encryptedHmacKey;
    private byte[] encryptedHmacValue;
    
    public DataIntegrity() {
    }
    
    public DataIntegrity(final Element parent) {
        final Element dataIntegrity = EncryptionDocument.getTag(parent, "http://schemas.microsoft.com/office/2006/encryption", "dataIntegrity");
        if (dataIntegrity == null) {
            throw new EncryptedDocumentException("Unable to parse encryption descriptor");
        }
        this.encryptedHmacKey = EncryptionDocument.getBinAttr(dataIntegrity, "encryptedHmacKey");
        this.encryptedHmacValue = EncryptionDocument.getBinAttr(dataIntegrity, "encryptedHmacValue");
    }
    
    void write(final Element encryption) {
        final Document doc = encryption.getOwnerDocument();
        final Element dataIntegrity = (Element)encryption.appendChild(doc.createElement("dataIntegrity"));
        EncryptionDocument.setBinAttr(dataIntegrity, "encryptedHmacKey", this.encryptedHmacKey);
        EncryptionDocument.setBinAttr(dataIntegrity, "encryptedHmacValue", this.encryptedHmacValue);
    }
    
    public byte[] getEncryptedHmacKey() {
        return this.encryptedHmacKey;
    }
    
    public void setEncryptedHmacKey(final byte[] encryptedHmacKey) {
        this.encryptedHmacKey = encryptedHmacKey;
    }
    
    public byte[] getEncryptedHmacValue() {
        return this.encryptedHmacValue;
    }
    
    public void setEncryptedHmacValue(final byte[] encryptedHmacValue) {
        this.encryptedHmacValue = encryptedHmacValue;
    }
}
