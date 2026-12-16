// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport.decrypt;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import ru.elementcraft.commons.__libraries__.telegrambot.passport.Credentials;

public class Decrypt
{
    public static Credentials decryptCredentials(final String privateKey, final String data, final String hash, final String secret) throws Exception {
        final byte[] s = base64(secret);
        final byte[] encryptedSecret = RsaOaep.decrypt(privateKey, s);
        final byte[] h = base64(hash);
        final SecretHash secretHash = new SecretHash(encryptedSecret, h);
        final byte[] d = base64(data);
        final byte[] encryptedData = decryptAes256Cbc(secretHash.key(), secretHash.iv(), d);
        final String credStr = new String(encryptedData);
        return new Gson().fromJson(credStr, Credentials.class);
    }
    
    public static String decryptData(final String data, final String dataHash, final String secret) throws Exception {
        final byte[] d = base64(data);
        final byte[] encryptedData = decryptFile(d, dataHash, secret);
        return new String(encryptedData);
    }
    
    public static byte[] decryptFile(final byte[] data, final String fileHash, final String secret) throws Exception {
        final SecretHash secretHash = new SecretHash(base64(secret), base64(fileHash));
        return decryptAes256Cbc(secretHash.key(), secretHash.iv(), data);
    }
    
    private static byte[] decryptAes256Cbc(final byte[] key, final byte[] iv, final byte[] data) throws Exception {
        byte[] encryptedData = new Aes256Cbc(key, iv).decrypt(data);
        final int padding = encryptedData[0] & 0xFF;
        encryptedData = Arrays.copyOfRange(encryptedData, padding, encryptedData.length);
        return encryptedData;
    }
    
    private static byte[] base64(final String str) {
        return Base64.decode(str, 0);
    }
}
