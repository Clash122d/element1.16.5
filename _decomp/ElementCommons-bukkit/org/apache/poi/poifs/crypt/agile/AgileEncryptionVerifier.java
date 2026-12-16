// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.crypt.agile;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.poifs.crypt.CipherAlgorithm;
import org.apache.poi.poifs.crypt.HashAlgorithm;
import java.util.Iterator;
import org.apache.poi.poifs.crypt.ChainingMode;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.poifs.crypt.EncryptionVerifier;

public class AgileEncryptionVerifier extends EncryptionVerifier
{
    private int keyBits;
    private int blockSize;
    
    public AgileEncryptionVerifier(final String descriptor) {
        this(AgileEncryptionInfoBuilder.parseDescriptor(descriptor));
    }
    
    protected AgileEncryptionVerifier(final EncryptionDocument ed) {
        this.keyBits = -1;
        this.blockSize = -1;
        PasswordKeyEncryptor keyData = null;
        for (final KeyEncryptor ke : ed.getKeyEncryptors()) {
            keyData = ke.getPasswordKeyEncryptor();
            if (keyData != null) {
                break;
            }
        }
        if (keyData == null) {
            throw new NullPointerException("encryptedKey not set");
        }
        this.setCipherAlgorithm(keyData.getCipherAlgorithm());
        this.setKeySize(keyData.getKeyBits());
        final int blockSize = keyData.getBlockSize();
        this.setBlockSize(blockSize);
        final int hashSize = keyData.getHashSize();
        final HashAlgorithm ha = keyData.getHashAlgorithm();
        this.setHashAlgorithm(ha);
        if (this.getHashAlgorithm().hashSize != hashSize) {
            throw new EncryptedDocumentException("Unsupported hash algorithm: " + keyData.getHashAlgorithm() + " @ " + hashSize + " bytes");
        }
        this.setSpinCount(keyData.getSpinCount());
        this.setEncryptedVerifier(keyData.getEncryptedVerifierHashInput());
        this.setSalt(keyData.getSaltValue());
        this.setEncryptedKey(keyData.getEncryptedKeyValue());
        this.setEncryptedVerifierHash(keyData.getEncryptedVerifierHashValue());
        final int saltSize = keyData.getSaltSize();
        if (saltSize != this.getSalt().length) {
            throw new EncryptedDocumentException("Invalid salt size");
        }
        this.setChainingMode(keyData.getCipherChaining());
        if (keyData.getCipherChaining() != ChainingMode.cbc && keyData.getCipherChaining() != ChainingMode.cfb) {
            throw new EncryptedDocumentException("Unsupported chaining mode - " + keyData.getCipherChaining());
        }
    }
    
    public AgileEncryptionVerifier(final CipherAlgorithm cipherAlgorithm, final HashAlgorithm hashAlgorithm, final int keyBits, final int blockSize, final ChainingMode chainingMode) {
        this.keyBits = -1;
        this.blockSize = -1;
        this.setCipherAlgorithm(cipherAlgorithm);
        this.setHashAlgorithm(hashAlgorithm);
        this.setChainingMode(chainingMode);
        this.setKeySize(keyBits);
        this.setBlockSize(blockSize);
        this.setSpinCount(100000);
    }
    
    public AgileEncryptionVerifier(final AgileEncryptionVerifier other) {
        super(other);
        this.keyBits = -1;
        this.blockSize = -1;
        this.keyBits = other.keyBits;
        this.blockSize = other.blockSize;
    }
    
    @Override
    public void setSalt(final byte[] salt) {
        if (salt == null || salt.length != this.getCipherAlgorithm().blockSize) {
            throw new EncryptedDocumentException("invalid verifier salt");
        }
        super.setSalt(salt);
    }
    
    @Override
    public void setEncryptedVerifier(final byte[] encryptedVerifier) {
        super.setEncryptedVerifier(encryptedVerifier);
    }
    
    @Override
    public void setEncryptedVerifierHash(final byte[] encryptedVerifierHash) {
        super.setEncryptedVerifierHash(encryptedVerifierHash);
    }
    
    @Override
    public void setEncryptedKey(final byte[] encryptedKey) {
        super.setEncryptedKey(encryptedKey);
    }
    
    @Override
    public AgileEncryptionVerifier copy() {
        return new AgileEncryptionVerifier(this);
    }
    
    public int getKeySize() {
        return this.keyBits;
    }
    
    public int getBlockSize() {
        return this.blockSize;
    }
    
    public void setKeySize(final int keyBits) {
        this.keyBits = keyBits;
        for (final int allowedBits : this.getCipherAlgorithm().allowedKeySize) {
            if (allowedBits == keyBits) {
                return;
            }
        }
        throw new EncryptedDocumentException("KeySize " + keyBits + " not allowed for cipher " + this.getCipherAlgorithm());
    }
    
    public void setBlockSize(final int blockSize) {
        this.blockSize = blockSize;
    }
    
    @Override
    public final void setCipherAlgorithm(final CipherAlgorithm cipherAlgorithm) {
        super.setCipherAlgorithm(cipherAlgorithm);
        if (cipherAlgorithm.allowedKeySize.length == 1) {
            this.setKeySize(cipherAlgorithm.defaultKeySize);
        }
    }
}
