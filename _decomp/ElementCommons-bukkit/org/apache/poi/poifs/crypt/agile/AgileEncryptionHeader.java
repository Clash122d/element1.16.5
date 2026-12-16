// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.crypt.agile;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.poifs.crypt.HashAlgorithm;
import org.apache.poi.poifs.crypt.CipherAlgorithm;
import org.apache.poi.poifs.crypt.ChainingMode;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.poifs.crypt.EncryptionHeader;

public class AgileEncryptionHeader extends EncryptionHeader
{
    private byte[] encryptedHmacKey;
    private byte[] encryptedHmacValue;
    
    public AgileEncryptionHeader(final String descriptor) {
        this(AgileEncryptionInfoBuilder.parseDescriptor(descriptor));
    }
    
    public AgileEncryptionHeader(final AgileEncryptionHeader other) {
        super(other);
        this.encryptedHmacKey = (byte[])((other.encryptedHmacKey == null) ? null : ((byte[])other.encryptedHmacKey.clone()));
        this.encryptedHmacValue = (byte[])((other.encryptedHmacValue == null) ? null : ((byte[])other.encryptedHmacValue.clone()));
    }
    
    protected AgileEncryptionHeader(final EncryptionDocument ed) {
        KeyData keyData;
        try {
            keyData = ed.getKeyData();
            if (keyData == null) {
                throw new NullPointerException("keyData not set");
            }
        }
        catch (final Exception e) {
            throw new EncryptedDocumentException("Unable to parse keyData");
        }
        final int keyBits = keyData.getKeyBits();
        final CipherAlgorithm ca = keyData.getCipherAlgorithm();
        this.setCipherAlgorithm(ca);
        this.setCipherProvider(ca.provider);
        this.setKeySize(keyBits);
        this.setFlags(0);
        this.setSizeExtra(0);
        this.setCspName(null);
        this.setBlockSize(keyData.getBlockSize());
        this.setChainingMode(keyData.getCipherChaining());
        if (this.getChainingMode() != ChainingMode.cbc && this.getChainingMode() != ChainingMode.cfb) {
            throw new EncryptedDocumentException("Unsupported chaining mode - " + keyData.getCipherChaining());
        }
        final int hashSize = keyData.getHashSize();
        final HashAlgorithm ha = keyData.getHashAlgorithm();
        this.setHashAlgorithm(ha);
        if (this.getHashAlgorithm().hashSize != hashSize) {
            throw new EncryptedDocumentException("Unsupported hash algorithm: " + keyData.getHashAlgorithm() + " @ " + hashSize + " bytes");
        }
        final int saltLength = keyData.getSaltSize();
        this.setKeySalt(keyData.getSaltValue());
        if (this.getKeySalt().length != saltLength) {
            throw new EncryptedDocumentException("Invalid salt length");
        }
        final DataIntegrity di = ed.getDataIntegrity();
        this.setEncryptedHmacKey(di.getEncryptedHmacKey());
        this.setEncryptedHmacValue(di.getEncryptedHmacValue());
    }
    
    public AgileEncryptionHeader(final CipherAlgorithm algorithm, final HashAlgorithm hashAlgorithm, final int keyBits, final int blockSize, final ChainingMode chainingMode) {
        this.setCipherAlgorithm(algorithm);
        this.setHashAlgorithm(hashAlgorithm);
        this.setKeySize(keyBits);
        this.setBlockSize(blockSize);
        this.setChainingMode(chainingMode);
    }
    
    @Override
    public void setKeySalt(final byte[] salt) {
        if (salt == null || salt.length != this.getBlockSize()) {
            throw new EncryptedDocumentException("invalid verifier salt");
        }
        super.setKeySalt(salt);
    }
    
    public byte[] getEncryptedHmacKey() {
        return this.encryptedHmacKey;
    }
    
    protected void setEncryptedHmacKey(final byte[] encryptedHmacKey) {
        this.encryptedHmacKey = (byte[])((encryptedHmacKey == null) ? null : ((byte[])encryptedHmacKey.clone()));
    }
    
    public byte[] getEncryptedHmacValue() {
        return this.encryptedHmacValue;
    }
    
    protected void setEncryptedHmacValue(final byte[] encryptedHmacValue) {
        this.encryptedHmacValue = (byte[])((encryptedHmacValue == null) ? null : ((byte[])encryptedHmacValue.clone()));
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("base", () -> super.getGenericProperties(), "encryptedHmacKey", this::getEncryptedHmacKey, "encryptedHmacValue", this::getEncryptedHmacValue);
    }
    
    @Override
    public AgileEncryptionHeader copy() {
        return new AgileEncryptionHeader(this);
    }
}
