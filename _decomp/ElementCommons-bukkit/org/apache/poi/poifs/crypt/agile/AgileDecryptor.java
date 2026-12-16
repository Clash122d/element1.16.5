// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.crypt.agile;

import org.apache.poi.poifs.crypt.ChunkedCipherInputStream;
import java.security.spec.AlgorithmParameterSpec;
import org.apache.poi.poifs.crypt.EncryptionHeader;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import org.apache.poi.util.LittleEndian;
import java.security.Key;
import org.apache.poi.poifs.crypt.EncryptionInfo;
import java.io.IOException;
import org.apache.poi.poifs.filesystem.DocumentInputStream;
import java.io.InputStream;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.crypt.HashAlgorithm;
import org.apache.poi.poifs.crypt.ChainingMode;
import org.apache.poi.EncryptedDocumentException;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import org.apache.poi.poifs.crypt.CipherAlgorithm;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.apache.poi.poifs.crypt.CryptoFunctions;
import java.nio.ByteBuffer;
import org.apache.poi.poifs.crypt.Decryptor;

public class AgileDecryptor extends Decryptor
{
    static final byte[] kVerifierInputBlock;
    static final byte[] kHashedVerifierBlock;
    static final byte[] kCryptoKeyBlock;
    static final byte[] kIntegrityKeyBlock;
    static final byte[] kIntegrityValueBlock;
    private long _length;
    
    protected AgileDecryptor() {
        this._length = -1L;
    }
    
    protected AgileDecryptor(final AgileDecryptor other) {
        super(other);
        this._length = -1L;
        this._length = other._length;
    }
    
    private static byte[] longToBytes(final long l) {
        return ByteBuffer.allocate(8).putLong(l).array();
    }
    
    @Override
    public boolean verifyPassword(final String password) throws GeneralSecurityException {
        final AgileEncryptionVerifier ver = (AgileEncryptionVerifier)this.getEncryptionInfo().getVerifier();
        final AgileEncryptionHeader header = (AgileEncryptionHeader)this.getEncryptionInfo().getHeader();
        final int blockSize = header.getBlockSize();
        final byte[] pwHash = CryptoFunctions.hashPassword(password, ver.getHashAlgorithm(), ver.getSalt(), ver.getSpinCount());
        final byte[] verfierInputEnc = hashInput(ver, pwHash, AgileDecryptor.kVerifierInputBlock, ver.getEncryptedVerifier(), 2);
        this.setVerifier(verfierInputEnc);
        final MessageDigest hashMD = CryptoFunctions.getMessageDigest(ver.getHashAlgorithm());
        final byte[] verifierHash = hashMD.digest(verfierInputEnc);
        byte[] verifierHashDec = hashInput(ver, pwHash, AgileDecryptor.kHashedVerifierBlock, ver.getEncryptedVerifierHash(), 2);
        verifierHashDec = CryptoFunctions.getBlock0(verifierHashDec, ver.getHashAlgorithm().hashSize);
        byte[] keyspec = hashInput(ver, pwHash, AgileDecryptor.kCryptoKeyBlock, ver.getEncryptedKey(), 2);
        keyspec = CryptoFunctions.getBlock0(keyspec, header.getKeySize() / 8);
        final SecretKeySpec secretKey = new SecretKeySpec(keyspec, header.getCipherAlgorithm().jceId);
        byte[] vec = CryptoFunctions.generateIv(header.getHashAlgorithm(), header.getKeySalt(), AgileDecryptor.kIntegrityKeyBlock, blockSize);
        final CipherAlgorithm cipherAlgo = header.getCipherAlgorithm();
        Cipher cipher = CryptoFunctions.getCipher(secretKey, cipherAlgo, header.getChainingMode(), vec, 2);
        byte[] hmacKey = cipher.doFinal(header.getEncryptedHmacKey());
        hmacKey = CryptoFunctions.getBlock0(hmacKey, header.getHashAlgorithm().hashSize);
        vec = CryptoFunctions.generateIv(header.getHashAlgorithm(), header.getKeySalt(), AgileDecryptor.kIntegrityValueBlock, blockSize);
        cipher = CryptoFunctions.getCipher(secretKey, cipherAlgo, ver.getChainingMode(), vec, 2);
        byte[] hmacValue = cipher.doFinal(header.getEncryptedHmacValue());
        hmacValue = CryptoFunctions.getBlock0(hmacValue, header.getHashAlgorithm().hashSize);
        if (Arrays.equals(verifierHashDec, verifierHash)) {
            this.setSecretKey(secretKey);
            this.setIntegrityHmacKey(hmacKey);
            this.setIntegrityHmacValue(hmacValue);
            return true;
        }
        return false;
    }
    
    protected static int getNextBlockSize(final int inputLen, final int blockSize) {
        return (int)Math.ceil(inputLen / (double)blockSize) * blockSize;
    }
    
    static byte[] hashInput(final AgileEncryptionVerifier ver, final byte[] pwHash, final byte[] blockKey, byte[] inputKey, final int cipherMode) {
        final CipherAlgorithm cipherAlgo = ver.getCipherAlgorithm();
        final ChainingMode chainMode = ver.getChainingMode();
        final int keySize = ver.getKeySize() / 8;
        final int blockSize = ver.getBlockSize();
        final HashAlgorithm hashAlgo = ver.getHashAlgorithm();
        final byte[] intermedKey = CryptoFunctions.generateKey(pwHash, hashAlgo, blockKey, keySize);
        final SecretKey skey = new SecretKeySpec(intermedKey, cipherAlgo.jceId);
        final byte[] iv = CryptoFunctions.generateIv(hashAlgo, ver.getSalt(), null, blockSize);
        final Cipher cipher = CryptoFunctions.getCipher(skey, cipherAlgo, chainMode, iv, cipherMode);
        try {
            inputKey = CryptoFunctions.getBlock0(inputKey, getNextBlockSize(inputKey.length, blockSize));
            final byte[] hashFinal = cipher.doFinal(inputKey);
            return hashFinal;
        }
        catch (final GeneralSecurityException e) {
            throw new EncryptedDocumentException(e);
        }
    }
    
    @Override
    public InputStream getDataStream(final DirectoryNode dir) throws IOException, GeneralSecurityException {
        final DocumentInputStream dis = dir.createDocumentInputStream("EncryptedPackage");
        this._length = dis.readLong();
        return new AgileCipherInputStream(dis, this._length);
    }
    
    @Override
    public long getLength() {
        if (this._length == -1L) {
            throw new IllegalStateException("EcmaDecryptor.getDataStream() was not called");
        }
        return this._length;
    }
    
    protected static Cipher initCipherForBlock(Cipher existing, final int block, final boolean lastChunk, final EncryptionInfo encryptionInfo, final SecretKey skey, final int encryptionMode) throws GeneralSecurityException {
        final EncryptionHeader header = encryptionInfo.getHeader();
        final String padding = lastChunk ? "PKCS5Padding" : "NoPadding";
        if (existing == null || !existing.getAlgorithm().endsWith(padding)) {
            existing = CryptoFunctions.getCipher(skey, header.getCipherAlgorithm(), header.getChainingMode(), header.getKeySalt(), encryptionMode, padding);
        }
        final byte[] blockKey = new byte[4];
        LittleEndian.putInt(blockKey, 0, block);
        final byte[] iv = CryptoFunctions.generateIv(header.getHashAlgorithm(), header.getKeySalt(), blockKey, header.getBlockSize());
        AlgorithmParameterSpec aps;
        if (header.getCipherAlgorithm() == CipherAlgorithm.rc2) {
            aps = new RC2ParameterSpec(skey.getEncoded().length * 8, iv);
        }
        else {
            aps = new IvParameterSpec(iv);
        }
        existing.init(encryptionMode, skey, aps);
        return existing;
    }
    
    @Override
    public AgileDecryptor copy() {
        return new AgileDecryptor(this);
    }
    
    static {
        kVerifierInputBlock = longToBytes(-96877461722390919L);
        kHashedVerifierBlock = longToBytes(-2906493647876705202L);
        kCryptoKeyBlock = longToBytes(1472127217842311382L);
        kIntegrityKeyBlock = longToBytes(6895764199477731830L);
        kIntegrityValueBlock = longToBytes(-6888397455483960269L);
    }
    
    private class AgileCipherInputStream extends ChunkedCipherInputStream
    {
        public AgileCipherInputStream(final DocumentInputStream stream, final long size) throws GeneralSecurityException {
            super(stream, size, 4096);
        }
        
        @Override
        protected Cipher initCipherForBlock(final Cipher cipher, final int block) throws GeneralSecurityException {
            return AgileDecryptor.initCipherForBlock(cipher, block, false, AgileDecryptor.this.getEncryptionInfo(), AgileDecryptor.this.getSecretKey(), 2);
        }
    }
}
