// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.authentication.standard;

import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.message.server.AuthSwitchPacket;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Reader;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import net.skinsrestorer.shadow.mariadb.Configuration;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import net.skinsrestorer.shadow.mariadb.plugin.AuthenticationPlugin;

public class NativePasswordPlugin implements AuthenticationPlugin
{
    public static final String TYPE = "mysql_native_password";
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
            throw new RuntimeException("Could not use SHA-1, failing", e);
        }
    }
    
    @Override
    public String type() {
        return "mysql_native_password";
    }
    
    @Override
    public void initialize(final String authenticationData, final byte[] seed, final Configuration conf) {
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
}
