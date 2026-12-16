// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.encryption;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import java.io.ByteArrayInputStream;
import java.util.Arrays;
import org.apache.pdfbox.util.Charsets;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSString;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.pdfbox.io.IOUtils;
import javax.crypto.CipherInputStream;
import javax.crypto.Cipher;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.io.OutputStream;
import java.io.InputStream;
import org.apache.pdfbox.cos.COSArray;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.util.Map;
import java.util.Collections;
import java.util.IdentityHashMap;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import java.util.Set;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public abstract class SecurityHandler
{
    private static final Log LOG;
    private static final int DEFAULT_KEY_LENGTH = 40;
    private static final byte[] AES_SALT;
    protected int keyLength;
    protected byte[] encryptionKey;
    private final RC4Cipher rc4;
    private boolean decryptMetadata;
    private SecureRandom customSecureRandom;
    private final Set<COSBase> objects;
    private boolean useAES;
    private ProtectionPolicy protectionPolicy;
    private AccessPermission currentAccessPermission;
    private COSName streamFilterName;
    private COSName stringFilterName;
    
    public SecurityHandler() {
        this.keyLength = 40;
        this.rc4 = new RC4Cipher();
        this.objects = Collections.newSetFromMap(new IdentityHashMap<COSBase, Boolean>());
        this.protectionPolicy = null;
        this.currentAccessPermission = null;
    }
    
    protected void setDecryptMetadata(final boolean decryptMetadata) {
        this.decryptMetadata = decryptMetadata;
    }
    
    protected void setStringFilterName(final COSName stringFilterName) {
        this.stringFilterName = stringFilterName;
    }
    
    protected void setStreamFilterName(final COSName streamFilterName) {
        this.streamFilterName = streamFilterName;
    }
    
    public void setCustomSecureRandom(final SecureRandom customSecureRandom) {
        this.customSecureRandom = customSecureRandom;
    }
    
    public abstract void prepareDocumentForEncryption(final PDDocument p0) throws IOException;
    
    public abstract void prepareForDecryption(final PDEncryption p0, final COSArray p1, final DecryptionMaterial p2) throws IOException;
    
    private void encryptData(final long objectNumber, final long genNumber, final InputStream data, final OutputStream output, final boolean decrypt) throws IOException {
        if (this.useAES && this.encryptionKey.length == 32) {
            this.encryptDataAES256(data, output, decrypt);
        }
        else {
            final byte[] finalKey = this.calcFinalKey(objectNumber, genNumber);
            if (this.useAES) {
                this.encryptDataAESother(finalKey, data, output, decrypt);
            }
            else {
                this.encryptDataRC4(finalKey, data, output);
            }
        }
        output.flush();
    }
    
    private byte[] calcFinalKey(final long objectNumber, final long genNumber) {
        final byte[] newKey = new byte[this.encryptionKey.length + 5];
        System.arraycopy(this.encryptionKey, 0, newKey, 0, this.encryptionKey.length);
        newKey[newKey.length - 5] = (byte)(objectNumber & 0xFFL);
        newKey[newKey.length - 4] = (byte)(objectNumber >> 8 & 0xFFL);
        newKey[newKey.length - 3] = (byte)(objectNumber >> 16 & 0xFFL);
        newKey[newKey.length - 2] = (byte)(genNumber & 0xFFL);
        newKey[newKey.length - 1] = (byte)(genNumber >> 8 & 0xFFL);
        final MessageDigest md = MessageDigests.getMD5();
        md.update(newKey);
        if (this.useAES) {
            md.update(SecurityHandler.AES_SALT);
        }
        final byte[] digestedKey = md.digest();
        final int length = Math.min(newKey.length, 16);
        final byte[] finalKey = new byte[length];
        System.arraycopy(digestedKey, 0, finalKey, 0, length);
        return finalKey;
    }
    
    protected void encryptDataRC4(final byte[] finalKey, final InputStream input, final OutputStream output) throws IOException {
        this.rc4.setKey(finalKey);
        this.rc4.write(input, output);
    }
    
    protected void encryptDataRC4(final byte[] finalKey, final byte[] input, final OutputStream output) throws IOException {
        this.rc4.setKey(finalKey);
        this.rc4.write(input, output);
    }
    
    private void encryptDataAESother(final byte[] finalKey, final InputStream data, final OutputStream output, final boolean decrypt) throws IOException {
        final byte[] iv = new byte[16];
        if (!this.prepareAESInitializationVector(decrypt, iv, data, output)) {
            return;
        }
        try {
            final Cipher decryptCipher = this.createCipher(finalKey, iv, decrypt);
            final byte[] buffer = new byte[256];
            int n;
            while ((n = data.read(buffer)) != -1) {
                final byte[] dst = decryptCipher.update(buffer, 0, n);
                if (dst != null) {
                    output.write(dst);
                }
            }
            output.write(decryptCipher.doFinal());
        }
        catch (final GeneralSecurityException e) {
            throw new IOException(e);
        }
    }
    
    private void encryptDataAES256(final InputStream data, final OutputStream output, final boolean decrypt) throws IOException {
        final byte[] iv = new byte[16];
        if (!this.prepareAESInitializationVector(decrypt, iv, data, output)) {
            return;
        }
        Cipher cipher;
        try {
            cipher = this.createCipher(this.encryptionKey, iv, decrypt);
        }
        catch (final GeneralSecurityException e) {
            throw new IOException(e);
        }
        final CipherInputStream cis = new CipherInputStream(data, cipher);
        try {
            IOUtils.copy(cis, output);
        }
        catch (final IOException exception) {
            if (!(exception.getCause() instanceof GeneralSecurityException)) {
                throw exception;
            }
            SecurityHandler.LOG.debug("A GeneralSecurityException occurred when decrypting some stream data", exception);
        }
        finally {
            cis.close();
        }
    }
    
    private Cipher createCipher(final byte[] key, final byte[] iv, final boolean decrypt) throws GeneralSecurityException {
        final Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        final Key keySpec = new SecretKeySpec(key, "AES");
        final IvParameterSpec ips = new IvParameterSpec(iv);
        cipher.init(decrypt ? 2 : 1, keySpec, ips);
        return cipher;
    }
    
    private boolean prepareAESInitializationVector(final boolean decrypt, final byte[] iv, final InputStream data, final OutputStream output) throws IOException {
        if (decrypt) {
            final int ivSize = (int)IOUtils.populateBuffer(data, iv);
            if (ivSize == -1) {
                return false;
            }
            if (ivSize != iv.length) {
                throw new IOException("AES initialization vector not fully read: only " + ivSize + " bytes read instead of " + iv.length);
            }
        }
        else {
            final SecureRandom rnd = this.getSecureRandom();
            rnd.nextBytes(iv);
            output.write(iv);
        }
        return true;
    }
    
    private SecureRandom getSecureRandom() {
        if (this.customSecureRandom != null) {
            return this.customSecureRandom;
        }
        return new SecureRandom();
    }
    
    public void decrypt(final COSBase obj, final long objNum, final long genNum) throws IOException {
        if (!(obj instanceof COSString) && !(obj instanceof COSDictionary) && !(obj instanceof COSArray)) {
            return;
        }
        if (obj instanceof COSString) {
            if (this.objects.contains(obj)) {
                return;
            }
            this.objects.add(obj);
            this.decryptString((COSString)obj, objNum, genNum);
        }
        else if (obj instanceof COSStream) {
            if (this.objects.contains(obj)) {
                return;
            }
            this.objects.add(obj);
            this.decryptStream((COSStream)obj, objNum, genNum);
        }
        else if (obj instanceof COSDictionary) {
            this.decryptDictionary((COSDictionary)obj, objNum, genNum);
        }
        else if (obj instanceof COSArray) {
            this.decryptArray((COSArray)obj, objNum, genNum);
        }
    }
    
    public void decryptStream(final COSStream stream, final long objNum, final long genNum) throws IOException {
        if (COSName.IDENTITY.equals(this.streamFilterName)) {
            return;
        }
        final COSBase type = stream.getCOSName(COSName.TYPE);
        if (!this.decryptMetadata && COSName.METADATA.equals(type)) {
            return;
        }
        if (COSName.XREF.equals(type)) {
            return;
        }
        if (COSName.METADATA.equals(type)) {
            final InputStream is = stream.createRawInputStream();
            final byte[] buf = new byte[10];
            IOUtils.populateBuffer(is, buf);
            is.close();
            if (Arrays.equals(buf, "<?xpacket ".getBytes(Charsets.ISO_8859_1))) {
                SecurityHandler.LOG.warn("Metadata is not encrypted, but was expected to be");
                SecurityHandler.LOG.warn("Read PDF specification about EncryptMetadata (default value: true)");
                return;
            }
        }
        this.decryptDictionary(stream, objNum, genNum);
        final byte[] encrypted = IOUtils.toByteArray(stream.createRawInputStream());
        final ByteArrayInputStream encryptedStream = new ByteArrayInputStream(encrypted);
        final OutputStream output = stream.createRawOutputStream();
        try {
            this.encryptData(objNum, genNum, encryptedStream, output, true);
        }
        finally {
            output.close();
        }
    }
    
    public void encryptStream(final COSStream stream, final long objNum, final int genNum) throws IOException {
        final byte[] rawData = IOUtils.toByteArray(stream.createRawInputStream());
        final ByteArrayInputStream encryptedStream = new ByteArrayInputStream(rawData);
        final OutputStream output = stream.createRawOutputStream();
        try {
            this.encryptData(objNum, genNum, encryptedStream, output, false);
        }
        finally {
            output.close();
        }
    }
    
    private void decryptDictionary(final COSDictionary dictionary, final long objNum, final long genNum) throws IOException {
        if (dictionary.getItem(COSName.CF) != null) {
            return;
        }
        final COSBase type = dictionary.getDictionaryObject(COSName.TYPE);
        final boolean isSignature = COSName.SIG.equals(type) || COSName.DOC_TIME_STAMP.equals(type) || (dictionary.getDictionaryObject(COSName.CONTENTS) instanceof COSString && dictionary.getDictionaryObject(COSName.BYTERANGE) instanceof COSArray);
        for (final Map.Entry<COSName, COSBase> entry : dictionary.entrySet()) {
            if (isSignature && COSName.CONTENTS.equals(entry.getKey())) {
                continue;
            }
            final COSBase value = entry.getValue();
            if (!(value instanceof COSString) && !(value instanceof COSArray) && !(value instanceof COSDictionary)) {
                continue;
            }
            this.decrypt(value, objNum, genNum);
        }
    }
    
    private void decryptString(final COSString string, final long objNum, final long genNum) throws IOException {
        if (COSName.IDENTITY.equals(this.stringFilterName)) {
            return;
        }
        final ByteArrayInputStream data = new ByteArrayInputStream(string.getBytes());
        final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        try {
            this.encryptData(objNum, genNum, data, outputStream, true);
            string.setValue(outputStream.toByteArray());
        }
        catch (final IOException ex) {
            SecurityHandler.LOG.error("Failed to decrypt COSString of length " + string.getBytes().length + " in object " + objNum + ": " + ex.getMessage());
        }
    }
    
    public void encryptString(final COSString string, final long objNum, final int genNum) throws IOException {
        final ByteArrayInputStream data = new ByteArrayInputStream(string.getBytes());
        final ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        this.encryptData(objNum, genNum, data, buffer, false);
        string.setValue(buffer.toByteArray());
    }
    
    private void decryptArray(final COSArray array, final long objNum, final long genNum) throws IOException {
        for (int i = 0; i < array.size(); ++i) {
            this.decrypt(array.get(i), objNum, genNum);
        }
    }
    
    public int getKeyLength() {
        return this.keyLength;
    }
    
    public void setKeyLength(final int keyLen) {
        this.keyLength = keyLen;
    }
    
    public void setCurrentAccessPermission(final AccessPermission currentAccessPermission) {
        this.currentAccessPermission = currentAccessPermission;
    }
    
    public AccessPermission getCurrentAccessPermission() {
        return this.currentAccessPermission;
    }
    
    public boolean isAES() {
        return this.useAES;
    }
    
    public void setAES(final boolean aesValue) {
        this.useAES = aesValue;
    }
    
    public boolean hasProtectionPolicy() {
        return this.protectionPolicy != null;
    }
    
    protected ProtectionPolicy getProtectionPolicy() {
        return this.protectionPolicy;
    }
    
    protected void setProtectionPolicy(final ProtectionPolicy protectionPolicy) {
        this.protectionPolicy = protectionPolicy;
    }
    
    public byte[] getEncryptionKey() {
        return this.encryptionKey;
    }
    
    public void setEncryptionKey(final byte[] encryptionKey) {
        this.encryptionKey = encryptionKey;
    }
    
    protected int computeVersionNumber() {
        if (this.keyLength == 40) {
            return 1;
        }
        if (this.keyLength == 128 && this.protectionPolicy.isPreferAES()) {
            return 4;
        }
        if (this.keyLength == 256) {
            return 5;
        }
        return 2;
    }
    
    static {
        LOG = LogFactory.getLog(SecurityHandler.class);
        AES_SALT = new byte[] { 115, 65, 108, 84 };
    }
}
