// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.encryption;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.security.NoSuchAlgorithmException;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.security.MessageDigest;
import org.apache.pdfbox.cos.COSBase;
import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import java.security.SecureRandom;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.security.GeneralSecurityException;
import java.security.Key;
import javax.crypto.spec.SecretKeySpec;
import javax.crypto.Cipher;
import org.apache.pdfbox.cos.COSString;
import java.nio.charset.Charset;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.util.Charsets;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public final class StandardSecurityHandler extends SecurityHandler
{
    private static final Log LOG;
    public static final String FILTER = "Standard";
    public static final Class<?> PROTECTION_POLICY_CLASS;
    private static final byte[] ENCRYPT_PADDING;
    private static final String[] HASHES_2B;
    
    public StandardSecurityHandler() {
    }
    
    public StandardSecurityHandler(final StandardProtectionPolicy standardProtectionPolicy) {
        this.setProtectionPolicy(standardProtectionPolicy);
        this.setKeyLength(standardProtectionPolicy.getEncryptionKeyLength());
    }
    
    private int computeRevisionNumber(final int version) {
        final StandardProtectionPolicy protectionPolicy = (StandardProtectionPolicy)this.getProtectionPolicy();
        final AccessPermission permissions = protectionPolicy.getPermissions();
        if (version < 2 && !permissions.hasAnyRevision3PermissionSet()) {
            return 2;
        }
        if (version == 5) {
            return 6;
        }
        if (version == 4) {
            return 4;
        }
        if (version == 2 || version == 3 || permissions.hasAnyRevision3PermissionSet()) {
            return 3;
        }
        return 4;
    }
    
    @Override
    public void prepareForDecryption(final PDEncryption encryption, final COSArray documentIDArray, final DecryptionMaterial decryptionMaterial) throws IOException {
        if (!(decryptionMaterial instanceof StandardDecryptionMaterial)) {
            throw new IOException("Decryption material is not compatible with the document");
        }
        if (encryption.getVersion() >= 4) {
            this.setStreamFilterName(encryption.getStreamFilterName());
            this.setStringFilterName(encryption.getStreamFilterName());
        }
        this.setDecryptMetadata(encryption.isEncryptMetaData());
        final StandardDecryptionMaterial material = (StandardDecryptionMaterial)decryptionMaterial;
        String password = material.getPassword();
        if (password == null) {
            password = "";
        }
        final int dicPermissions = encryption.getPermissions();
        final int dicRevision = encryption.getRevision();
        final int dicLength = (encryption.getVersion() == 1) ? 5 : (encryption.getLength() / 8);
        final byte[] documentIDBytes = this.getDocumentIDBytes(documentIDArray);
        final boolean encryptMetadata = encryption.isEncryptMetaData();
        final byte[] userKey = encryption.getUserKey();
        final byte[] ownerKey = encryption.getOwnerKey();
        byte[] ue = null;
        byte[] oe = null;
        Charset passwordCharset = Charsets.ISO_8859_1;
        if (dicRevision == 6 || dicRevision == 5) {
            passwordCharset = Charsets.UTF_8;
            ue = encryption.getUserEncryptionKey();
            oe = encryption.getOwnerEncryptionKey();
        }
        if (dicRevision == 6) {
            password = SaslPrep.saslPrepQuery(password);
        }
        if (this.isOwnerPassword(password.getBytes(passwordCharset), userKey, ownerKey, dicPermissions, documentIDBytes, dicRevision, dicLength, encryptMetadata)) {
            final AccessPermission currentAccessPermission = AccessPermission.getOwnerAccessPermission();
            this.setCurrentAccessPermission(currentAccessPermission);
            byte[] computedPassword;
            if (dicRevision == 6 || dicRevision == 5) {
                computedPassword = password.getBytes(passwordCharset);
            }
            else {
                computedPassword = this.getUserPassword(password.getBytes(passwordCharset), ownerKey, dicRevision, dicLength);
            }
            this.setEncryptionKey(this.computeEncryptedKey(computedPassword, ownerKey, userKey, oe, ue, dicPermissions, documentIDBytes, dicRevision, dicLength, encryptMetadata, true));
        }
        else {
            if (!this.isUserPassword(password.getBytes(passwordCharset), userKey, ownerKey, dicPermissions, documentIDBytes, dicRevision, dicLength, encryptMetadata)) {
                throw new InvalidPasswordException("Cannot decrypt PDF, the password is incorrect");
            }
            final AccessPermission currentAccessPermission = new AccessPermission(dicPermissions);
            currentAccessPermission.setReadOnly();
            this.setCurrentAccessPermission(currentAccessPermission);
            this.setEncryptionKey(this.computeEncryptedKey(password.getBytes(passwordCharset), ownerKey, userKey, oe, ue, dicPermissions, documentIDBytes, dicRevision, dicLength, encryptMetadata, false));
        }
        if (dicRevision == 6 || dicRevision == 5) {
            this.validatePerms(encryption, dicPermissions, encryptMetadata);
        }
        if (encryption.getVersion() == 4 || encryption.getVersion() == 5) {
            final PDCryptFilterDictionary stdCryptFilterDictionary = encryption.getStdCryptFilterDictionary();
            if (stdCryptFilterDictionary != null) {
                final COSName cryptFilterMethod = stdCryptFilterDictionary.getCryptFilterMethod();
                this.setAES(COSName.AESV2.equals(cryptFilterMethod) || COSName.AESV3.equals(cryptFilterMethod));
            }
        }
    }
    
    private byte[] getDocumentIDBytes(final COSArray documentIDArray) {
        byte[] documentIDBytes;
        if (documentIDArray != null && documentIDArray.size() >= 1) {
            final COSString id = (COSString)documentIDArray.getObject(0);
            documentIDBytes = id.getBytes();
        }
        else {
            documentIDBytes = new byte[0];
        }
        return documentIDBytes;
    }
    
    private void validatePerms(final PDEncryption encryption, final int dicPermissions, final boolean encryptMetadata) throws IOException {
        try {
            final Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
            cipher.init(2, new SecretKeySpec(this.getEncryptionKey(), "AES"));
            final byte[] perms = cipher.doFinal(encryption.getPerms());
            if (perms[9] != 97 || perms[10] != 100 || perms[11] != 98) {
                StandardSecurityHandler.LOG.warn("Verification of permissions failed (constant)");
            }
            final int permsP = (perms[0] & 0xFF) | (perms[1] & 0xFF) << 8 | (perms[2] & 0xFF) << 16 | (perms[3] & 0xFF) << 24;
            if (permsP != dicPermissions) {
                StandardSecurityHandler.LOG.warn("Verification of permissions failed (" + String.format("%08X", permsP) + " != " + String.format("%08X", dicPermissions) + ")");
            }
            if ((encryptMetadata && perms[8] != 84) || (!encryptMetadata && perms[8] != 70)) {
                StandardSecurityHandler.LOG.warn("Verification of permissions failed (EncryptMetadata)");
            }
        }
        catch (final GeneralSecurityException e) {
            logIfStrongEncryptionMissing();
            throw new IOException(e);
        }
    }
    
    @Override
    public void prepareDocumentForEncryption(final PDDocument document) throws IOException {
        PDEncryption encryptionDictionary = document.getEncryption();
        if (encryptionDictionary == null) {
            encryptionDictionary = new PDEncryption();
        }
        final int version = this.computeVersionNumber();
        final int revision = this.computeRevisionNumber(version);
        encryptionDictionary.setFilter("Standard");
        encryptionDictionary.setVersion(version);
        if (version != 4 && version != 5) {
            encryptionDictionary.removeV45filters();
        }
        encryptionDictionary.setRevision(revision);
        encryptionDictionary.setLength(this.getKeyLength());
        final StandardProtectionPolicy protectionPolicy = (StandardProtectionPolicy)this.getProtectionPolicy();
        String ownerPassword = protectionPolicy.getOwnerPassword();
        String userPassword = protectionPolicy.getUserPassword();
        if (ownerPassword == null) {
            ownerPassword = "";
        }
        if (userPassword == null) {
            userPassword = "";
        }
        if (ownerPassword.isEmpty()) {
            ownerPassword = userPassword;
        }
        final int permissionInt = protectionPolicy.getPermissions().getPermissionBytes();
        encryptionDictionary.setPermissions(permissionInt);
        final int length = this.getKeyLength() / 8;
        if (revision == 6) {
            ownerPassword = SaslPrep.saslPrepStored(ownerPassword);
            userPassword = SaslPrep.saslPrepStored(userPassword);
            this.prepareEncryptionDictRev6(ownerPassword, userPassword, encryptionDictionary, permissionInt);
        }
        else {
            this.prepareEncryptionDictRev2345(ownerPassword, userPassword, encryptionDictionary, permissionInt, document, revision, length);
        }
        document.setEncryptionDictionary(encryptionDictionary);
        document.getDocument().setEncryptionDictionary(encryptionDictionary.getCOSObject());
    }
    
    private void prepareEncryptionDictRev6(final String ownerPassword, final String userPassword, final PDEncryption encryptionDictionary, final int permissionInt) throws IOException {
        try {
            final SecureRandom rnd = new SecureRandom();
            final Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
            this.setEncryptionKey(new byte[32]);
            rnd.nextBytes(this.getEncryptionKey());
            final byte[] userPasswordBytes = truncate127(userPassword.getBytes(Charsets.UTF_8));
            final byte[] userValidationSalt = new byte[8];
            final byte[] userKeySalt = new byte[8];
            rnd.nextBytes(userValidationSalt);
            rnd.nextBytes(userKeySalt);
            final byte[] hashU = computeHash2B(concat(userPasswordBytes, userValidationSalt), userPasswordBytes, null);
            final byte[] u = concat(hashU, userValidationSalt, userKeySalt);
            final byte[] hashUE = computeHash2B(concat(userPasswordBytes, userKeySalt), userPasswordBytes, null);
            cipher.init(1, new SecretKeySpec(hashUE, "AES"), new IvParameterSpec(new byte[16]));
            final byte[] ue = cipher.doFinal(this.getEncryptionKey());
            final byte[] ownerPasswordBytes = truncate127(ownerPassword.getBytes(Charsets.UTF_8));
            final byte[] ownerValidationSalt = new byte[8];
            final byte[] ownerKeySalt = new byte[8];
            rnd.nextBytes(ownerValidationSalt);
            rnd.nextBytes(ownerKeySalt);
            final byte[] hashO = computeHash2B(concat(ownerPasswordBytes, ownerValidationSalt, u), ownerPasswordBytes, u);
            final byte[] o = concat(hashO, ownerValidationSalt, ownerKeySalt);
            final byte[] hashOE = computeHash2B(concat(ownerPasswordBytes, ownerKeySalt, u), ownerPasswordBytes, u);
            cipher.init(1, new SecretKeySpec(hashOE, "AES"), new IvParameterSpec(new byte[16]));
            final byte[] oe = cipher.doFinal(this.getEncryptionKey());
            encryptionDictionary.setUserKey(u);
            encryptionDictionary.setUserEncryptionKey(ue);
            encryptionDictionary.setOwnerKey(o);
            encryptionDictionary.setOwnerEncryptionKey(oe);
            this.prepareEncryptionDictAES(encryptionDictionary, COSName.AESV3);
            final byte[] perms = { (byte)permissionInt, (byte)(permissionInt >>> 8), (byte)(permissionInt >>> 16), (byte)(permissionInt >>> 24), -1, -1, -1, -1, 84, 97, 100, 98, 0, 0, 0, 0 };
            for (int i = 12; i <= 15; ++i) {
                perms[i] = (byte)rnd.nextInt();
            }
            cipher.init(1, new SecretKeySpec(this.getEncryptionKey(), "AES"), new IvParameterSpec(new byte[16]));
            final byte[] permsEnc = cipher.doFinal(perms);
            encryptionDictionary.setPerms(permsEnc);
        }
        catch (final GeneralSecurityException e) {
            logIfStrongEncryptionMissing();
            throw new IOException(e);
        }
    }
    
    private void prepareEncryptionDictRev2345(final String ownerPassword, final String userPassword, final PDEncryption encryptionDictionary, final int permissionInt, final PDDocument document, final int revision, final int length) throws IOException {
        COSArray idArray = document.getDocument().getDocumentID();
        if (idArray == null || idArray.size() < 2) {
            final MessageDigest md = MessageDigests.getMD5();
            final BigInteger time = BigInteger.valueOf(System.currentTimeMillis());
            md.update(time.toByteArray());
            md.update(ownerPassword.getBytes(Charsets.ISO_8859_1));
            md.update(userPassword.getBytes(Charsets.ISO_8859_1));
            md.update(document.getDocument().toString().getBytes(Charsets.ISO_8859_1));
            final byte[] id = md.digest(this.toString().getBytes(Charsets.ISO_8859_1));
            final COSString idString = new COSString(id);
            idArray = new COSArray();
            idArray.add(idString);
            idArray.add(idString);
            document.getDocument().setDocumentID(idArray);
        }
        final COSString id2 = (COSString)idArray.getObject(0);
        final byte[] ownerBytes = this.computeOwnerPassword(ownerPassword.getBytes(Charsets.ISO_8859_1), userPassword.getBytes(Charsets.ISO_8859_1), revision, length);
        final byte[] userBytes = this.computeUserPassword(userPassword.getBytes(Charsets.ISO_8859_1), ownerBytes, permissionInt, id2.getBytes(), revision, length, true);
        this.setEncryptionKey(this.computeEncryptedKey(userPassword.getBytes(Charsets.ISO_8859_1), ownerBytes, null, null, null, permissionInt, id2.getBytes(), revision, length, true, false));
        encryptionDictionary.setOwnerKey(ownerBytes);
        encryptionDictionary.setUserKey(userBytes);
        if (revision == 4) {
            this.prepareEncryptionDictAES(encryptionDictionary, COSName.AESV2);
        }
    }
    
    private void prepareEncryptionDictAES(final PDEncryption encryptionDictionary, final COSName aesVName) {
        final PDCryptFilterDictionary cryptFilterDictionary = new PDCryptFilterDictionary();
        cryptFilterDictionary.setCryptFilterMethod(aesVName);
        cryptFilterDictionary.setLength(this.getKeyLength());
        encryptionDictionary.setStdCryptFilterDictionary(cryptFilterDictionary);
        encryptionDictionary.setStreamFilterName(COSName.STD_CF);
        encryptionDictionary.setStringFilterName(COSName.STD_CF);
        this.setAES(true);
    }
    
    public boolean isOwnerPassword(final byte[] ownerPassword, final byte[] user, final byte[] owner, final int permissions, final byte[] id, final int encRevision, final int keyLengthInBytes, final boolean encryptMetadata) throws IOException {
        if (encRevision == 6 || encRevision == 5) {
            final byte[] truncatedOwnerPassword = truncate127(ownerPassword);
            final byte[] oHash = new byte[32];
            final byte[] oValidationSalt = new byte[8];
            System.arraycopy(owner, 0, oHash, 0, 32);
            System.arraycopy(owner, 32, oValidationSalt, 0, 8);
            byte[] hash;
            if (encRevision == 5) {
                hash = computeSHA256(truncatedOwnerPassword, oValidationSalt, user);
            }
            else {
                hash = this.computeHash2A(truncatedOwnerPassword, oValidationSalt, user);
            }
            return Arrays.equals(hash, oHash);
        }
        final byte[] userPassword = this.getUserPassword(ownerPassword, owner, encRevision, keyLengthInBytes);
        return this.isUserPassword(userPassword, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);
    }
    
    public byte[] getUserPassword(final byte[] ownerPassword, final byte[] owner, final int encRevision, final int length) throws IOException {
        final ByteArrayOutputStream result = new ByteArrayOutputStream();
        final byte[] rc4Key = this.computeRC4key(ownerPassword, encRevision, length);
        if (encRevision == 2) {
            this.encryptDataRC4(rc4Key, owner, result);
        }
        else if (encRevision == 3 || encRevision == 4) {
            final byte[] iterationKey = new byte[rc4Key.length];
            byte[] otemp = new byte[owner.length];
            System.arraycopy(owner, 0, otemp, 0, owner.length);
            for (int i = 19; i >= 0; --i) {
                System.arraycopy(rc4Key, 0, iterationKey, 0, rc4Key.length);
                for (int j = 0; j < iterationKey.length; ++j) {
                    iterationKey[j] ^= (byte)i;
                }
                result.reset();
                this.encryptDataRC4(iterationKey, otemp, result);
                otemp = result.toByteArray();
            }
        }
        return result.toByteArray();
    }
    
    public byte[] computeEncryptedKey(final byte[] password, final byte[] o, final byte[] u, final byte[] oe, final byte[] ue, final int permissions, final byte[] id, final int encRevision, final int keyLengthInBytes, final boolean encryptMetadata, final boolean isOwnerPassword) throws IOException {
        if (encRevision == 6 || encRevision == 5) {
            return this.computeEncryptedKeyRev56(password, isOwnerPassword, o, u, oe, ue, encRevision);
        }
        return this.computeEncryptedKeyRev234(password, o, permissions, id, encryptMetadata, keyLengthInBytes, encRevision);
    }
    
    private byte[] computeEncryptedKeyRev234(final byte[] password, final byte[] o, final int permissions, final byte[] id, final boolean encryptMetadata, final int length, final int encRevision) {
        final byte[] padded = this.truncateOrPad(password);
        final MessageDigest md = MessageDigests.getMD5();
        md.update(padded);
        md.update(o);
        md.update((byte)permissions);
        md.update((byte)(permissions >>> 8));
        md.update((byte)(permissions >>> 16));
        md.update((byte)(permissions >>> 24));
        md.update(id);
        if (encRevision == 4 && !encryptMetadata) {
            md.update(new byte[] { -1, -1, -1, -1 });
        }
        byte[] digest = md.digest();
        if (encRevision == 3 || encRevision == 4) {
            for (int i = 0; i < 50; ++i) {
                md.update(digest, 0, length);
                digest = md.digest();
            }
        }
        final byte[] result = new byte[length];
        System.arraycopy(digest, 0, result, 0, length);
        return result;
    }
    
    private byte[] computeEncryptedKeyRev56(final byte[] password, final boolean isOwnerPassword, final byte[] o, final byte[] u, final byte[] oe, final byte[] ue, final int encRevision) throws IOException {
        byte[] hash;
        byte[] fileKeyEnc;
        if (isOwnerPassword) {
            final byte[] oKeySalt = new byte[8];
            System.arraycopy(o, 40, oKeySalt, 0, 8);
            if (encRevision == 5) {
                hash = computeSHA256(password, oKeySalt, u);
            }
            else {
                hash = this.computeHash2A(password, oKeySalt, u);
            }
            fileKeyEnc = oe;
        }
        else {
            final byte[] uKeySalt = new byte[8];
            System.arraycopy(u, 40, uKeySalt, 0, 8);
            if (encRevision == 5) {
                hash = computeSHA256(password, uKeySalt, null);
            }
            else {
                hash = this.computeHash2A(password, uKeySalt, null);
            }
            fileKeyEnc = ue;
        }
        try {
            final Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
            cipher.init(2, new SecretKeySpec(hash, "AES"), new IvParameterSpec(new byte[16]));
            return cipher.doFinal(fileKeyEnc);
        }
        catch (final GeneralSecurityException e) {
            logIfStrongEncryptionMissing();
            throw new IOException(e);
        }
    }
    
    public byte[] computeUserPassword(final byte[] password, final byte[] owner, final int permissions, final byte[] id, final int encRevision, final int keyLengthInBytes, final boolean encryptMetadata) throws IOException {
        final ByteArrayOutputStream result = new ByteArrayOutputStream();
        final byte[] encKey = this.computeEncryptedKey(password, owner, null, null, null, permissions, id, encRevision, keyLengthInBytes, encryptMetadata, true);
        if (encRevision == 2) {
            this.encryptDataRC4(encKey, StandardSecurityHandler.ENCRYPT_PADDING, result);
        }
        else if (encRevision == 3 || encRevision == 4) {
            final MessageDigest md = MessageDigests.getMD5();
            md.update(StandardSecurityHandler.ENCRYPT_PADDING);
            md.update(id);
            result.write(md.digest());
            final byte[] iterationKey = new byte[encKey.length];
            for (int i = 0; i < 20; ++i) {
                System.arraycopy(encKey, 0, iterationKey, 0, iterationKey.length);
                for (int j = 0; j < iterationKey.length; ++j) {
                    iterationKey[j] ^= (byte)i;
                }
                final ByteArrayInputStream input = new ByteArrayInputStream(result.toByteArray());
                result.reset();
                this.encryptDataRC4(iterationKey, input, result);
            }
            final byte[] finalResult = new byte[32];
            System.arraycopy(result.toByteArray(), 0, finalResult, 0, 16);
            System.arraycopy(StandardSecurityHandler.ENCRYPT_PADDING, 0, finalResult, 16, 16);
            result.reset();
            result.write(finalResult);
        }
        return result.toByteArray();
    }
    
    public byte[] computeOwnerPassword(final byte[] ownerPassword, final byte[] userPassword, final int encRevision, final int length) throws IOException {
        if (encRevision == 2 && length != 5) {
            throw new IOException("Expected length=5 actual=" + length);
        }
        final byte[] rc4Key = this.computeRC4key(ownerPassword, encRevision, length);
        final byte[] paddedUser = this.truncateOrPad(userPassword);
        final ByteArrayOutputStream encrypted = new ByteArrayOutputStream();
        this.encryptDataRC4(rc4Key, new ByteArrayInputStream(paddedUser), encrypted);
        if (encRevision == 3 || encRevision == 4) {
            final byte[] iterationKey = new byte[rc4Key.length];
            for (int i = 1; i < 20; ++i) {
                System.arraycopy(rc4Key, 0, iterationKey, 0, rc4Key.length);
                for (int j = 0; j < iterationKey.length; ++j) {
                    iterationKey[j] ^= (byte)i;
                }
                final ByteArrayInputStream input = new ByteArrayInputStream(encrypted.toByteArray());
                encrypted.reset();
                this.encryptDataRC4(iterationKey, input, encrypted);
            }
        }
        return encrypted.toByteArray();
    }
    
    private byte[] computeRC4key(final byte[] ownerPassword, final int encRevision, final int length) {
        final MessageDigest md = MessageDigests.getMD5();
        byte[] digest = md.digest(this.truncateOrPad(ownerPassword));
        if (encRevision == 3 || encRevision == 4) {
            for (int i = 0; i < 50; ++i) {
                md.update(digest, 0, length);
                digest = md.digest();
            }
        }
        final byte[] rc4Key = new byte[length];
        System.arraycopy(digest, 0, rc4Key, 0, length);
        return rc4Key;
    }
    
    private byte[] truncateOrPad(final byte[] password) {
        final byte[] padded = new byte[StandardSecurityHandler.ENCRYPT_PADDING.length];
        final int bytesBeforePad = Math.min(password.length, padded.length);
        System.arraycopy(password, 0, padded, 0, bytesBeforePad);
        System.arraycopy(StandardSecurityHandler.ENCRYPT_PADDING, 0, padded, bytesBeforePad, StandardSecurityHandler.ENCRYPT_PADDING.length - bytesBeforePad);
        return padded;
    }
    
    public boolean isUserPassword(final byte[] password, final byte[] user, final byte[] owner, final int permissions, final byte[] id, final int encRevision, final int keyLengthInBytes, final boolean encryptMetadata) throws IOException {
        switch (encRevision) {
            case 2:
            case 3:
            case 4: {
                return this.isUserPassword234(password, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);
            }
            case 5:
            case 6: {
                return this.isUserPassword56(password, user, encRevision);
            }
            default: {
                throw new IOException("Unknown Encryption Revision " + encRevision);
            }
        }
    }
    
    private boolean isUserPassword234(final byte[] password, final byte[] user, final byte[] owner, final int permissions, final byte[] id, final int encRevision, final int length, final boolean encryptMetadata) throws IOException {
        final byte[] passwordBytes = this.computeUserPassword(password, owner, permissions, id, encRevision, length, encryptMetadata);
        if (encRevision == 2) {
            return Arrays.equals(user, passwordBytes);
        }
        return Arrays.equals(Arrays.copyOf(user, 16), Arrays.copyOf(passwordBytes, 16));
    }
    
    private boolean isUserPassword56(final byte[] password, final byte[] user, final int encRevision) throws IOException {
        final byte[] truncatedPassword = truncate127(password);
        final byte[] uHash = new byte[32];
        final byte[] uValidationSalt = new byte[8];
        System.arraycopy(user, 0, uHash, 0, 32);
        System.arraycopy(user, 32, uValidationSalt, 0, 8);
        byte[] hash;
        if (encRevision == 5) {
            hash = computeSHA256(truncatedPassword, uValidationSalt, null);
        }
        else {
            hash = this.computeHash2A(truncatedPassword, uValidationSalt, null);
        }
        return Arrays.equals(hash, uHash);
    }
    
    public boolean isUserPassword(final String password, final byte[] user, final byte[] owner, final int permissions, final byte[] id, final int encRevision, final int keyLengthInBytes, final boolean encryptMetadata) throws IOException {
        if (encRevision == 6 || encRevision == 5) {
            return this.isUserPassword(password.getBytes(Charsets.UTF_8), user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);
        }
        return this.isUserPassword(password.getBytes(Charsets.ISO_8859_1), user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);
    }
    
    public boolean isOwnerPassword(final String password, final byte[] user, final byte[] owner, final int permissions, final byte[] id, final int encRevision, final int keyLengthInBytes, final boolean encryptMetadata) throws IOException {
        return this.isOwnerPassword(password.getBytes(Charsets.ISO_8859_1), user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);
    }
    
    private byte[] computeHash2A(final byte[] password, final byte[] salt, final byte[] u) throws IOException {
        byte[] userKey;
        if (u == null) {
            userKey = new byte[0];
        }
        else {
            if (u.length < 48) {
                throw new IOException("Bad U length");
            }
            if (u.length > 48) {
                userKey = new byte[48];
                System.arraycopy(u, 0, userKey, 0, 48);
            }
            else {
                userKey = u;
            }
        }
        final byte[] truncatedPassword = truncate127(password);
        final byte[] input = concat(truncatedPassword, salt, userKey);
        return computeHash2B(input, truncatedPassword, userKey);
    }
    
    private static byte[] computeHash2B(final byte[] input, final byte[] password, final byte[] userKey) throws IOException {
        try {
            MessageDigest md = MessageDigests.getSHA256();
            byte[] k = md.digest(input);
            byte[] e = null;
            for (int round = 0; round < 64 || (e[e.length - 1] & 0xFF) > round - 32; ++round) {
                byte[] k2;
                if (userKey != null && userKey.length >= 48) {
                    k2 = new byte[64 * (password.length + k.length + 48)];
                }
                else {
                    k2 = new byte[64 * (password.length + k.length)];
                }
                int pos = 0;
                for (int i = 0; i < 64; ++i) {
                    System.arraycopy(password, 0, k2, pos, password.length);
                    pos += password.length;
                    System.arraycopy(k, 0, k2, pos, k.length);
                    pos += k.length;
                    if (userKey != null && userKey.length >= 48) {
                        System.arraycopy(userKey, 0, k2, pos, 48);
                        pos += 48;
                    }
                }
                final byte[] kFirst = new byte[16];
                final byte[] kSecond = new byte[16];
                System.arraycopy(k, 0, kFirst, 0, 16);
                System.arraycopy(k, 16, kSecond, 0, 16);
                final Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
                final SecretKeySpec keySpec = new SecretKeySpec(kFirst, "AES");
                final IvParameterSpec ivSpec = new IvParameterSpec(kSecond);
                cipher.init(1, keySpec, ivSpec);
                e = cipher.doFinal(k2);
                final byte[] eFirst = new byte[16];
                System.arraycopy(e, 0, eFirst, 0, 16);
                final BigInteger bi = new BigInteger(1, eFirst);
                final BigInteger remainder = bi.mod(new BigInteger("3"));
                final String nextHash = StandardSecurityHandler.HASHES_2B[remainder.intValue()];
                md = MessageDigest.getInstance(nextHash);
                k = md.digest(e);
            }
            if (k.length > 32) {
                final byte[] kTrunc = new byte[32];
                System.arraycopy(k, 0, kTrunc, 0, 32);
                return kTrunc;
            }
            return k;
        }
        catch (final GeneralSecurityException e2) {
            logIfStrongEncryptionMissing();
            throw new IOException(e2);
        }
    }
    
    private static byte[] computeSHA256(final byte[] input, final byte[] password, final byte[] userKey) {
        final MessageDigest md = MessageDigests.getSHA256();
        md.update(input);
        md.update(password);
        return (userKey == null) ? md.digest() : md.digest(userKey);
    }
    
    private static byte[] concat(final byte[] a, final byte[] b) {
        final byte[] o = new byte[a.length + b.length];
        System.arraycopy(a, 0, o, 0, a.length);
        System.arraycopy(b, 0, o, a.length, b.length);
        return o;
    }
    
    private static byte[] concat(final byte[] a, final byte[] b, final byte[] c) {
        final byte[] o = new byte[a.length + b.length + c.length];
        System.arraycopy(a, 0, o, 0, a.length);
        System.arraycopy(b, 0, o, a.length, b.length);
        System.arraycopy(c, 0, o, a.length + b.length, c.length);
        return o;
    }
    
    private static byte[] truncate127(final byte[] in) {
        if (in.length <= 127) {
            return in;
        }
        final byte[] trunc = new byte[127];
        System.arraycopy(in, 0, trunc, 0, 127);
        return trunc;
    }
    
    private static void logIfStrongEncryptionMissing() {
        try {
            if (Cipher.getMaxAllowedKeyLength("AES") != Integer.MAX_VALUE) {
                StandardSecurityHandler.LOG.warn("JCE unlimited strength jurisdiction policy files are not installed");
            }
        }
        catch (final NoSuchAlgorithmException ex) {}
    }
    
    static {
        LOG = LogFactory.getLog(StandardSecurityHandler.class);
        PROTECTION_POLICY_CLASS = StandardProtectionPolicy.class;
        ENCRYPT_PADDING = new byte[] { 40, -65, 78, 94, 78, 117, -118, 65, 100, 0, 78, 86, -1, -6, 1, 8, 46, 46, 0, -74, -48, 104, 62, -128, 47, 12, -87, -2, 100, 83, 105, 122 };
        HASHES_2B = new String[] { "SHA-256", "SHA-384", "SHA-512" };
    }
}
