// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.SslMode;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client.AuthMoreRawPacket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.security.Key;
import javax.crypto.Cipher;
import java.util.Arrays;
import java.security.spec.KeySpec;
import java.security.KeyFactory;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.io.IOException;
import java.sql.SQLException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.PublicKey;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.AuthSwitchPacket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.AuthenticationPlugin;

public class CachingSha2PasswordPlugin implements AuthenticationPlugin
{
    public static final String TYPE = "caching_sha2_password";
    private String authenticationData;
    private byte[] seed;
    private Configuration conf;
    private HostAddress hostAddress;
    
    public CachingSha2PasswordPlugin(final String authenticationData, final byte[] seed, final Configuration conf, final HostAddress hostAddress) {
        this.authenticationData = authenticationData;
        this.seed = seed;
        this.conf = conf;
        this.hostAddress = hostAddress;
    }
    
    public static byte[] sha256encryptPassword(final CharSequence password, final byte[] seed) {
        if (password == null) {
            return new byte[0];
        }
        final byte[] truncatedSeed = AuthSwitchPacket.getTruncatedSeed(seed);
        try {
            final MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            final byte[] bytePwd = password.toString().getBytes(StandardCharsets.UTF_8);
            final byte[] stage1 = messageDigest.digest(bytePwd);
            messageDigest.reset();
            final byte[] stage2 = messageDigest.digest(stage1);
            messageDigest.reset();
            messageDigest.update(stage2);
            messageDigest.update(truncatedSeed);
            final byte[] digest = messageDigest.digest();
            final byte[] returnBytes = new byte[digest.length];
            for (int i = 0; i < digest.length; ++i) {
                returnBytes[i] = (byte)(stage1[i] ^ digest[i]);
            }
            return returnBytes;
        }
        catch (final NoSuchAlgorithmException e) {
            throw new IllegalStateException("Could not use SHA-256, failing", e);
        }
    }
    
    public static PublicKey readPublicKeyFromFile(final String serverRsaPublicKeyFile) throws SQLException {
        byte[] keyBytes;
        try {
            keyBytes = Files.readAllBytes(Paths.get(serverRsaPublicKeyFile, new String[0]));
        }
        catch (final IOException ex) {
            throw new SQLException("Could not read server RSA public key from file : serverRsaPublicKeyFile=" + serverRsaPublicKeyFile, "S1009", ex);
        }
        return generatePublicKey(keyBytes);
    }
    
    public static PublicKey generatePublicKey(final byte[] publicKeyBytes) throws SQLException {
        try {
            final String publicKey = new String(publicKeyBytes, StandardCharsets.US_ASCII).replaceAll("(-+BEGIN PUBLIC KEY-+\\r?\\n|\\n?-+END PUBLIC KEY-+\\r?\\n?)", "");
            final byte[] keyBytes = Base64.getMimeDecoder().decode(publicKey);
            final X509EncodedKeySpec spec = new X509EncodedKeySpec(keyBytes);
            final KeyFactory kf = KeyFactory.getInstance("RSA");
            return kf.generatePublic(spec);
        }
        catch (final Exception ex) {
            throw new SQLException("Could read server RSA public key: " + ex.getMessage(), "S1009", ex);
        }
    }
    
    public static byte[] encrypt(final PublicKey publicKey, final String password, final byte[] seed) throws SQLException {
        final byte[] correctedSeed = Arrays.copyOfRange(seed, 0, seed.length - 1);
        final byte[] bytePwd = password.getBytes(StandardCharsets.UTF_8);
        final byte[] nullFinishedPwd = Arrays.copyOf(bytePwd, bytePwd.length + 1);
        final byte[] xorBytes = new byte[nullFinishedPwd.length];
        final int seedLength = correctedSeed.length;
        for (int i = 0; i < xorBytes.length; ++i) {
            xorBytes[i] = (byte)(nullFinishedPwd[i] ^ correctedSeed[i % seedLength]);
        }
        try {
            final Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-1AndMGF1Padding");
            cipher.init(1, publicKey);
            return cipher.doFinal(xorBytes);
        }
        catch (final Exception ex) {
            throw new SQLException("Error encoding password with public key : " + ex.getMessage(), "S1009", ex);
        }
    }
    
    public void initialize(final String authenticationData, final byte[] seed, final Configuration conf, final HostAddress hostAddress) {
        this.seed = seed;
        this.authenticationData = authenticationData;
        this.conf = conf;
        this.hostAddress = hostAddress;
    }
    
    @Override
    public ReadableByteBuf process(final Writer out, final Reader in, final Context context) throws IOException, SQLException {
        final byte[] fastCryptPwd = sha256encryptPassword(this.authenticationData, this.seed);
        new AuthMoreRawPacket(fastCryptPwd).encode(out, context);
        ReadableByteBuf buf = in.readReusablePacket();
        switch (buf.getByte()) {
            case -1:
            case 0: {
                return buf;
            }
            default: {
                final byte[] authResult = new byte[buf.readIntLengthEncodedNotNull()];
                buf.readBytes(authResult);
                switch (authResult[0]) {
                    case 3: {
                        return in.readReusablePacket();
                    }
                    case 4: {
                        final SslMode sslMode = (this.hostAddress.sslMode == null) ? this.conf.sslMode() : this.hostAddress.sslMode;
                        if (sslMode != SslMode.DISABLE) {
                            final byte[] bytePwd = this.authenticationData.getBytes();
                            final byte[] nullEndedValue = new byte[bytePwd.length + 1];
                            System.arraycopy(bytePwd, 0, nullEndedValue, 0, bytePwd.length);
                            new AuthMoreRawPacket(nullEndedValue).encode(out, context);
                            out.flush();
                        }
                        else {
                            PublicKey publicKey = null;
                            if (this.conf.serverRsaPublicKeyFile() != null) {
                                if (this.conf.serverRsaPublicKeyFile().contains("BEGIN PUBLIC KEY")) {
                                    publicKey = generatePublicKey(this.conf.serverRsaPublicKeyFile().getBytes());
                                }
                                else {
                                    publicKey = readPublicKeyFromFile(this.conf.serverRsaPublicKeyFile());
                                }
                            }
                            else {
                                if (!this.conf.allowPublicKeyRetrieval()) {
                                    throw new SQLException("RSA public key is not available client side (option serverRsaPublicKeyFile not set)", "S1009");
                                }
                                out.writeByte(2);
                                out.flush();
                                buf = in.readReusablePacket();
                                switch (buf.getByte(0)) {
                                    case -2:
                                    case -1: {
                                        return buf;
                                    }
                                    default: {
                                        buf.skip();
                                        final byte[] authMoreData = new byte[buf.readableBytes()];
                                        buf.readBytes(authMoreData);
                                        publicKey = generatePublicKey(authMoreData);
                                        break;
                                    }
                                }
                            }
                            final byte[] cipherBytes = encrypt(publicKey, this.authenticationData, this.seed);
                            out.writeBytes(cipherBytes);
                            out.flush();
                        }
                        return in.readReusablePacket();
                    }
                    default: {
                        throw new SQLException("Protocol exchange error. Expect login success or RSA login request message", "S1009");
                    }
                }
                break;
            }
        }
    }
}
