// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Credential;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.PrivateKey;
import javax.crypto.SecretKey;
import java.security.SignatureException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.spec.InvalidKeySpecException;
import java.security.SecureRandom;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.KeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.NoSuchProviderException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.KeyFactory;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.AuthenticationPlugin;

public class ParsecPasswordPlugin implements AuthenticationPlugin
{
    private static byte[] pkcs8Ed25519header;
    private String authenticationData;
    private byte[] seed;
    private byte[] hash;
    
    public ParsecPasswordPlugin(final String authenticationData, final byte[] seed) {
        this.seed = seed;
        this.authenticationData = authenticationData;
    }
    
    @Override
    public ReadableByteBuf process(final Writer out, final Reader in, final Context context) throws SQLException, IOException {
        out.writeEmptyPacket();
        final ReadableByteBuf buf = in.readReusablePacket();
        byte firstByte = 0;
        int iterations = 100;
        if (buf.readableBytes() > 2) {
            firstByte = buf.readByte();
            iterations = buf.readByte();
        }
        if (firstByte != 80 || iterations > 3) {
            throw new SQLException("Wrong parsec authentication format", "S1009");
        }
        final byte[] salt = new byte[buf.readableBytes()];
        buf.readBytes(salt);
        final char[] password = (this.authenticationData == null) ? new char[0] : this.authenticationData.toCharArray();
        KeyFactory ed25519KeyFactory;
        Signature ed25519Signature;
        try {
            ed25519KeyFactory = KeyFactory.getInstance("Ed25519");
            ed25519Signature = Signature.getInstance("Ed25519");
        }
        catch (final NoSuchAlgorithmException e) {
            try {
                ed25519KeyFactory = KeyFactory.getInstance("Ed25519", "BC");
                ed25519Signature = Signature.getInstance("Ed25519", "BC");
            }
            catch (final NoSuchAlgorithmException | NoSuchProviderException ee) {
                throw new SQLException("Parsec authentication not available. Either use Java 15+ or add BouncyCastle dependency", e);
            }
        }
        try {
            final PBEKeySpec spec = new PBEKeySpec(password, salt, 1024 << iterations, 256);
            final SecretKey key = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA512").generateSecret(spec);
            final byte[] derivedKey = key.getEncoded();
            final PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(this.combineArray(ParsecPasswordPlugin.pkcs8Ed25519header, derivedKey));
            final PrivateKey privateKey = ed25519KeyFactory.generatePrivate(keySpec);
            final byte[] rawPublicKey = ParsecPasswordPluginTool.process(derivedKey);
            this.hash = this.combineArray(this.combineArray(new byte[] { 80, (byte)iterations }, salt), rawPublicKey);
            final byte[] clientScramble = new byte[32];
            SecureRandom.getInstanceStrong().nextBytes(clientScramble);
            ed25519Signature.initSign(privateKey);
            ed25519Signature.update(this.combineArray(this.seed, clientScramble));
            final byte[] signature = ed25519Signature.sign();
            out.writeBytes(clientScramble);
            out.writeBytes(signature);
            out.flush();
            return in.readReusablePacket();
        }
        catch (final NoSuchAlgorithmException | InvalidKeySpecException | InvalidKeyException | InvalidAlgorithmParameterException | SignatureException e2) {
            throw new SQLException("Error during parsec authentication", e2);
        }
    }
    
    @Override
    public boolean isMitMProof() {
        return true;
    }
    
    @Override
    public byte[] hash(final Credential credential) {
        return this.hash;
    }
    
    private byte[] combineArray(final byte[] arr1, final byte[] arr2) {
        final byte[] combined = new byte[arr1.length + arr2.length];
        System.arraycopy(arr1, 0, combined, 0, arr1.length);
        System.arraycopy(arr2, 0, combined, arr1.length, arr2.length);
        return combined;
    }
    
    static {
        ParsecPasswordPlugin.pkcs8Ed25519header = new byte[] { 48, 46, 2, 1, 0, 48, 5, 6, 3, 43, 101, 112, 4, 34, 4, 32 };
    }
}
