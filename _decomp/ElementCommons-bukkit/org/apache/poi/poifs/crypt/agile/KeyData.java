// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.crypt.agile;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.apache.poi.EncryptedDocumentException;
import org.w3c.dom.Element;
import org.apache.poi.poifs.crypt.HashAlgorithm;
import org.apache.poi.poifs.crypt.ChainingMode;
import org.apache.poi.poifs.crypt.CipherAlgorithm;

public class KeyData
{
    private Integer saltSize;
    private Integer blockSize;
    private Integer keyBits;
    private Integer hashSize;
    private CipherAlgorithm cipherAlgorithm;
    private ChainingMode cipherChaining;
    private HashAlgorithm hashAlgorithm;
    private byte[] saltValue;
    
    public KeyData() {
    }
    
    public KeyData(final Element parent) {
        final Element keyData = EncryptionDocument.getTag(parent, "http://schemas.microsoft.com/office/2006/encryption", "keyData");
        if (keyData == null) {
            throw new EncryptedDocumentException("Unable to parse encryption descriptor");
        }
        this.saltSize = EncryptionDocument.getIntAttr(keyData, "saltSize");
        this.blockSize = EncryptionDocument.getIntAttr(keyData, "blockSize");
        this.keyBits = EncryptionDocument.getIntAttr(keyData, "keyBits");
        this.hashSize = EncryptionDocument.getIntAttr(keyData, "hashSize");
        this.cipherAlgorithm = CipherAlgorithm.fromXmlId(keyData.getAttribute("cipherAlgorithm"), this.keyBits);
        this.cipherChaining = ChainingMode.fromXmlId(keyData.getAttribute("cipherChaining"));
        this.hashAlgorithm = HashAlgorithm.fromEcmaId(keyData.getAttribute("hashAlgorithm"));
        if (this.cipherAlgorithm == null || this.cipherChaining == null || this.hashAlgorithm == null) {
            throw new EncryptedDocumentException("Cipher algorithm, chaining mode or hash algorithm was null");
        }
        this.saltValue = EncryptionDocument.getBinAttr(keyData, "saltValue");
    }
    
    void write(final Element encryption) {
        final Document doc = encryption.getOwnerDocument();
        final Element keyData = (Element)encryption.appendChild(doc.createElement("keyData"));
        EncryptionDocument.setIntAttr(keyData, "saltSize", this.saltSize);
        EncryptionDocument.setIntAttr(keyData, "blockSize", this.blockSize);
        EncryptionDocument.setIntAttr(keyData, "keyBits", this.keyBits);
        EncryptionDocument.setIntAttr(keyData, "hashSize", this.hashSize);
        EncryptionDocument.setAttr(keyData, "cipherAlgorithm", (this.cipherAlgorithm == null) ? null : this.cipherAlgorithm.xmlId);
        EncryptionDocument.setAttr(keyData, "cipherChaining", (this.cipherChaining == null) ? null : this.cipherChaining.xmlId);
        EncryptionDocument.setAttr(keyData, "hashAlgorithm", (this.hashAlgorithm == null) ? null : this.hashAlgorithm.ecmaString);
        EncryptionDocument.setBinAttr(keyData, "saltValue", this.saltValue);
    }
    
    public Integer getSaltSize() {
        return this.saltSize;
    }
    
    public void setSaltSize(final Integer saltSize) {
        this.saltSize = saltSize;
    }
    
    public Integer getBlockSize() {
        return this.blockSize;
    }
    
    public void setBlockSize(final Integer blockSize) {
        this.blockSize = blockSize;
    }
    
    public Integer getKeyBits() {
        return this.keyBits;
    }
    
    public void setKeyBits(final Integer keyBits) {
        this.keyBits = keyBits;
    }
    
    public Integer getHashSize() {
        return this.hashSize;
    }
    
    public void setHashSize(final Integer hashSize) {
        this.hashSize = hashSize;
    }
    
    public CipherAlgorithm getCipherAlgorithm() {
        return this.cipherAlgorithm;
    }
    
    public void setCipherAlgorithm(final CipherAlgorithm cipherAlgorithm) {
        this.cipherAlgorithm = cipherAlgorithm;
    }
    
    public ChainingMode getCipherChaining() {
        return this.cipherChaining;
    }
    
    public void setCipherChaining(final ChainingMode cipherChaining) {
        this.cipherChaining = cipherChaining;
    }
    
    public HashAlgorithm getHashAlgorithm() {
        return this.hashAlgorithm;
    }
    
    public void setHashAlgorithm(final HashAlgorithm hashAlgorithm) {
        this.hashAlgorithm = hashAlgorithm;
    }
    
    public byte[] getSaltValue() {
        return this.saltValue;
    }
    
    public void setSaltValue(final byte[] saltValue) {
        this.saltValue = (byte[])((saltValue == null) ? null : ((byte[])saltValue.clone()));
    }
}
