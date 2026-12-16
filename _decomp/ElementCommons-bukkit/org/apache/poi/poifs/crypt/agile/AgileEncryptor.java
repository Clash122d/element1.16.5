// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.crypt.agile;

import org.apache.poi.poifs.crypt.EncryptionInfo;
import org.apache.poi.poifs.filesystem.DirectoryEntry;
import org.apache.poi.poifs.crypt.DataSpaceMapUtils;
import org.apache.poi.poifs.crypt.ChunkedCipherOutputStream;
import javax.xml.transform.Transformer;
import org.w3c.dom.Document;
import javax.xml.transform.TransformerException;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Node;
import javax.xml.transform.dom.DOMSource;
import org.apache.poi.util.XMLHelper;
import org.apache.poi.util.LittleEndianByteArrayOutputStream;
import java.io.InputStream;
import javax.crypto.Mac;
import org.apache.poi.poifs.crypt.HashAlgorithm;
import java.io.FileInputStream;
import org.apache.poi.util.LittleEndian;
import java.security.Key;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import java.security.MessageDigest;
import java.security.GeneralSecurityException;
import org.apache.poi.EncryptedDocumentException;
import javax.crypto.spec.SecretKeySpec;
import org.apache.poi.poifs.crypt.CryptoFunctions;
import java.util.Random;
import org.apache.poi.util.IOUtils;
import java.security.SecureRandom;
import org.apache.poi.poifs.crypt.Encryptor;

public class AgileEncryptor extends Encryptor
{
    private static final int MAX_RECORD_LENGTH = 1000000;
    private byte[] integritySalt;
    private byte[] pwHash;
    
    protected AgileEncryptor() {
    }
    
    protected AgileEncryptor(final AgileEncryptor other) {
        super(other);
        this.integritySalt = (byte[])((other.integritySalt == null) ? null : ((byte[])other.integritySalt.clone()));
        this.pwHash = (byte[])((other.pwHash == null) ? null : ((byte[])other.pwHash.clone()));
    }
    
    @Override
    public void confirmPassword(final String password) {
        final Random r = new SecureRandom();
        final AgileEncryptionHeader header = (AgileEncryptionHeader)this.getEncryptionInfo().getHeader();
        final int blockSize = header.getBlockSize();
        final int keySize = header.getKeySize() / 8;
        final int hashSize = header.getHashAlgorithm().hashSize;
        final byte[] newVerifierSalt = IOUtils.safelyAllocate(blockSize, 1000000);
        final byte[] newVerifier = IOUtils.safelyAllocate(blockSize, 1000000);
        final byte[] newKeySalt = IOUtils.safelyAllocate(blockSize, 1000000);
        final byte[] newKeySpec = IOUtils.safelyAllocate(keySize, 1000000);
        final byte[] newIntegritySalt = IOUtils.safelyAllocate(hashSize, 1000000);
        r.nextBytes(newVerifierSalt);
        r.nextBytes(newVerifier);
        r.nextBytes(newKeySalt);
        r.nextBytes(newKeySpec);
        r.nextBytes(newIntegritySalt);
        this.confirmPassword(password, newKeySpec, newKeySalt, newVerifierSalt, newVerifier, newIntegritySalt);
    }
    
    @Override
    public void confirmPassword(final String password, final byte[] keySpec, final byte[] keySalt, final byte[] verifier, final byte[] verifierSalt, final byte[] integritySalt) {
        final AgileEncryptionVerifier ver = (AgileEncryptionVerifier)this.getEncryptionInfo().getVerifier();
        final AgileEncryptionHeader header = (AgileEncryptionHeader)this.getEncryptionInfo().getHeader();
        ver.setSalt(verifierSalt);
        header.setKeySalt(keySalt);
        final int blockSize = header.getBlockSize();
        this.pwHash = CryptoFunctions.hashPassword(password, ver.getHashAlgorithm(), verifierSalt, ver.getSpinCount());
        final byte[] encryptedVerifier = AgileDecryptor.hashInput(ver, this.pwHash, AgileDecryptor.kVerifierInputBlock, verifier, 1);
        ver.setEncryptedVerifier(encryptedVerifier);
        final MessageDigest hashMD = CryptoFunctions.getMessageDigest(ver.getHashAlgorithm());
        final byte[] hashedVerifier = hashMD.digest(verifier);
        final byte[] encryptedVerifierHash = AgileDecryptor.hashInput(ver, this.pwHash, AgileDecryptor.kHashedVerifierBlock, hashedVerifier, 1);
        ver.setEncryptedVerifierHash(encryptedVerifierHash);
        final byte[] encryptedKey = AgileDecryptor.hashInput(ver, this.pwHash, AgileDecryptor.kCryptoKeyBlock, keySpec, 1);
        ver.setEncryptedKey(encryptedKey);
        final SecretKey secretKey = new SecretKeySpec(keySpec, header.getCipherAlgorithm().jceId);
        this.setSecretKey(secretKey);
        this.integritySalt = integritySalt.clone();
        try {
            final byte[] vec = CryptoFunctions.generateIv(header.getHashAlgorithm(), header.getKeySalt(), AgileDecryptor.kIntegrityKeyBlock, header.getBlockSize());
            final Cipher cipher = CryptoFunctions.getCipher(secretKey, header.getCipherAlgorithm(), header.getChainingMode(), vec, 1);
            final byte[] hmacKey = CryptoFunctions.getBlock0(this.integritySalt, AgileDecryptor.getNextBlockSize(this.integritySalt.length, blockSize));
            final byte[] encryptedHmacKey = cipher.doFinal(hmacKey);
            header.setEncryptedHmacKey(encryptedHmacKey);
        }
        catch (final GeneralSecurityException e) {
            throw new EncryptedDocumentException(e);
        }
    }
    
    @Override
    public OutputStream getDataStream(final DirectoryNode dir) throws IOException, GeneralSecurityException {
        return new AgileCipherOutputStream(dir);
    }
    
    protected void updateIntegrityHMAC(final File tmpFile, final int oleStreamSize) throws GeneralSecurityException, IOException {
        final AgileEncryptionHeader header = (AgileEncryptionHeader)this.getEncryptionInfo().getHeader();
        final int blockSize = header.getBlockSize();
        final HashAlgorithm hashAlgo = header.getHashAlgorithm();
        final Mac integrityMD = CryptoFunctions.getMac(hashAlgo);
        final byte[] hmacKey = CryptoFunctions.getBlock0(this.integritySalt, AgileDecryptor.getNextBlockSize(this.integritySalt.length, blockSize));
        integrityMD.init(new SecretKeySpec(hmacKey, hashAlgo.jceHmacId));
        final byte[] buf = new byte[1024];
        LittleEndian.putLong(buf, 0, oleStreamSize);
        integrityMD.update(buf, 0, 8);
        try (final InputStream fis = new FileInputStream(tmpFile)) {
            int readBytes;
            while ((readBytes = fis.read(buf)) != -1) {
                integrityMD.update(buf, 0, readBytes);
            }
        }
        final byte[] hmacValue = integrityMD.doFinal();
        final byte[] hmacValueFilled = CryptoFunctions.getBlock0(hmacValue, AgileDecryptor.getNextBlockSize(hmacValue.length, blockSize));
        final byte[] iv = CryptoFunctions.generateIv(header.getHashAlgorithm(), header.getKeySalt(), AgileDecryptor.kIntegrityValueBlock, blockSize);
        final Cipher cipher = CryptoFunctions.getCipher(this.getSecretKey(), header.getCipherAlgorithm(), header.getChainingMode(), iv, 1);
        final byte[] encryptedHmacValue = cipher.doFinal(hmacValueFilled);
        header.setEncryptedHmacValue(encryptedHmacValue);
    }
    
    protected EncryptionDocument createEncryptionDocument() {
        final AgileEncryptionVerifier ver = (AgileEncryptionVerifier)this.getEncryptionInfo().getVerifier();
        final AgileEncryptionHeader header = (AgileEncryptionHeader)this.getEncryptionInfo().getHeader();
        final EncryptionDocument ed = new EncryptionDocument();
        final KeyData keyData = new KeyData();
        ed.setKeyData(keyData);
        final KeyEncryptor keyEnc = new KeyEncryptor();
        ed.getKeyEncryptors().add(keyEnc);
        final PasswordKeyEncryptor keyPass = new PasswordKeyEncryptor();
        keyEnc.setPasswordKeyEncryptor(keyPass);
        keyPass.setSpinCount(ver.getSpinCount());
        keyData.setSaltSize(header.getBlockSize());
        keyPass.setSaltSize(ver.getBlockSize());
        keyData.setBlockSize(header.getBlockSize());
        keyPass.setBlockSize(ver.getBlockSize());
        keyData.setKeyBits(header.getKeySize());
        keyPass.setKeyBits(ver.getKeySize());
        keyData.setHashSize(header.getHashAlgorithm().hashSize);
        keyPass.setHashSize(ver.getHashAlgorithm().hashSize);
        if (!header.getCipherAlgorithm().xmlId.equals(ver.getCipherAlgorithm().xmlId)) {
            throw new EncryptedDocumentException("Cipher algorithm of header and verifier have to match");
        }
        keyData.setCipherAlgorithm(header.getCipherAlgorithm());
        keyPass.setCipherAlgorithm(header.getCipherAlgorithm());
        keyData.setCipherChaining(header.getChainingMode());
        keyPass.setCipherChaining(header.getChainingMode());
        keyData.setHashAlgorithm(header.getHashAlgorithm());
        keyPass.setHashAlgorithm(ver.getHashAlgorithm());
        keyData.setSaltValue(header.getKeySalt());
        keyPass.setSaltValue(ver.getSalt());
        keyPass.setEncryptedVerifierHashInput(ver.getEncryptedVerifier());
        keyPass.setEncryptedVerifierHashValue(ver.getEncryptedVerifierHash());
        keyPass.setEncryptedKeyValue(ver.getEncryptedKey());
        final DataIntegrity hmacData = new DataIntegrity();
        ed.setDataIntegrity(hmacData);
        hmacData.setEncryptedHmacKey(header.getEncryptedHmacKey());
        hmacData.setEncryptedHmacValue(header.getEncryptedHmacValue());
        return ed;
    }
    
    protected void marshallEncryptionDocument(final EncryptionDocument ed, final LittleEndianByteArrayOutputStream os) {
        final Document doc = XMLHelper.newDocumentBuilder().newDocument();
        ed.write(doc);
        try {
            final Transformer trans = XMLHelper.newTransformer();
            trans.setOutputProperty("method", "xml");
            trans.setOutputProperty("encoding", "UTF-8");
            trans.setOutputProperty("indent", "no");
            trans.setOutputProperty("standalone", "yes");
            trans.transform(new DOMSource(doc), new StreamResult(os));
        }
        catch (final TransformerException e) {
            throw new EncryptedDocumentException("error marshalling encryption info document", e);
        }
    }
    
    @Override
    public AgileEncryptor copy() {
        return new AgileEncryptor(this);
    }
    
    private class AgileCipherOutputStream extends ChunkedCipherOutputStream
    {
        public AgileCipherOutputStream(final DirectoryNode dir) throws IOException, GeneralSecurityException {
            super(dir, 4096);
        }
        
        @Override
        protected Cipher initCipherForBlock(final Cipher existing, final int block, final boolean lastChunk) throws GeneralSecurityException {
            return AgileDecryptor.initCipherForBlock(existing, block, lastChunk, AgileEncryptor.this.getEncryptionInfo(), AgileEncryptor.this.getSecretKey(), 1);
        }
        
        @Override
        protected void calculateChecksum(final File fileOut, final int oleStreamSize) throws GeneralSecurityException, IOException {
            AgileEncryptor.this.updateIntegrityHMAC(fileOut, oleStreamSize);
        }
        
        @Override
        protected void createEncryptionInfoEntry(final DirectoryNode dir, final File tmpFile) throws IOException {
            DataSpaceMapUtils.addDefaultDataSpace(dir);
            DataSpaceMapUtils.createEncryptionEntry(dir, "EncryptionInfo", this::marshallEncryptionRecord);
        }
        
        private void marshallEncryptionRecord(final LittleEndianByteArrayOutputStream bos) {
            final EncryptionInfo info = AgileEncryptor.this.getEncryptionInfo();
            bos.writeShort(info.getVersionMajor());
            bos.writeShort(info.getVersionMinor());
            bos.writeInt(info.getEncryptionFlags());
            final EncryptionDocument ed = AgileEncryptor.this.createEncryptionDocument();
            AgileEncryptor.this.marshallEncryptionDocument(ed, bos);
        }
    }
}
