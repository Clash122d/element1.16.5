// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.login;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.Key;
import javax.crypto.spec.SecretKeySpec;
import javax.crypto.Mac;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.util.Date;
import java.util.Set;
import java.util.TreeSet;
import java.net.URI;

public class CheckTelegramAuth
{
    private final String botToken;
    private final String dataCheck;
    private final String hash;
    private final long authDate;
    
    public static CheckTelegramAuth fromUrl(final String botToken, final String authUrl) {
        return new CheckTelegramAuth(botToken, URI.create(authUrl).getQuery());
    }
    
    private CheckTelegramAuth(final String botToken, final String authQueryParams) {
        String hash = null;
        long authDate = 0L;
        final String[] params = authQueryParams.split("&");
        final Set<String> set = new TreeSet<String>();
        for (final String p : params) {
            if (p.startsWith("hash=")) {
                hash = p.substring(5);
            }
            else {
                set.add(p);
            }
            if (p.startsWith("auth_date=")) {
                authDate = Long.parseLong(p.substring(10));
            }
        }
        this.hash = hash;
        this.authDate = authDate;
        this.dataCheck = String.join("\n", set);
        this.botToken = botToken;
    }
    
    public Date authDate() {
        return new Date(this.authDate * 1000L);
    }
    
    public boolean isFromTelegram() throws Exception {
        final byte[] secret = sha256(this.botToken.getBytes());
        final String result = hmacSha256(secret, this.dataCheck);
        return result.equals(this.hash);
    }
    
    private static byte[] sha256(final byte[] string) throws NoSuchAlgorithmException {
        final MessageDigest md = MessageDigest.getInstance("SHA-256");
        return md.digest(string);
    }
    
    private static String hmacSha256(final byte[] key, final String data) throws NoSuchAlgorithmException, InvalidKeyException {
        final Mac hmacSha256 = Mac.getInstance("HmacSHA256");
        final SecretKeySpec secret_key = new SecretKeySpec(key, "HmacSHA256");
        hmacSha256.init(secret_key);
        final byte[] result = hmacSha256.doFinal(data.getBytes());
        return hex(result);
    }
    
    private static String hex(final byte[] str) {
        return String.format("%040x", new BigInteger(1, str));
    }
}
