// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Credential;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.AuthSwitchPacket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.AuthenticationPlugin;

public class NativePasswordPlugin implements AuthenticationPlugin
{
    private String authenticationData;
    private byte[] seed;
    
    public static byte[] encryptPassword(final CharSequence password, final byte[] seed) {
        try {
            if (password == null) {
                return new byte[0];
            }
            final MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            final byte[] bytePwd = password.toString().getBytes(StandardCharsets.UTF_8);
            final byte[] stage1 = messageDigest.digest(bytePwd);
            messageDigest.reset();
            final byte[] stage2 = messageDigest.digest(stage1);
            messageDigest.reset();
            messageDigest.update(seed);
            messageDigest.update(stage2);
            final byte[] digest = messageDigest.digest();
            final byte[] returnBytes = new byte[digest.length];
            for (int i = 0; i < digest.length; ++i) {
                returnBytes[i] = (byte)(stage1[i] ^ digest[i]);
            }
            return returnBytes;
        }
        catch (final NoSuchAlgorithmException e) {
            throw new IllegalStateException("Could not use SHA-1, failing", e);
        }
    }
    
    public NativePasswordPlugin(final String authenticationData, final byte[] seed) {
        this.seed = seed;
        this.authenticationData = authenticationData;
    }
    
    @Override
    public ReadableByteBuf process(final Writer out, final Reader in, final Context context) throws IOException {
        if (this.authenticationData == null) {
            out.writeEmptyPacket();
        }
        else {
            final byte[] truncatedSeed = AuthSwitchPacket.getTruncatedSeed(this.seed);
            out.writeBytes(encryptPassword(this.authenticationData, truncatedSeed));
            out.flush();
        }
        return in.readReusablePacket();
    }
    
    @Override
    public boolean isMitMProof() {
        return true;
    }
    
    @Override
    public byte[] hash(final Credential credential) {
        try {
            final MessageDigest messageDigestSHA1 = MessageDigest.getInstance("SHA-1");
            final byte[] bytePwd = credential.getPassword().getBytes(StandardCharsets.UTF_8);
            final byte[] stage1 = messageDigestSHA1.digest(bytePwd);
            messageDigestSHA1.reset();
            final byte[] stage2 = messageDigestSHA1.digest(stage1);
            messageDigestSHA1.reset();
            return stage2;
        }
        catch (final NoSuchAlgorithmException e) {
            throw new IllegalStateException("Could not use SHA-1, failing", e);
        }
    }
}
