// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport.decrypt;

import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.util.Arrays;

class SecretHash
{
    private final byte[] secretHash;
    
    public SecretHash(final byte[] secret, final byte[] hash) throws Exception {
        this.secretHash = this.sha512(this.concat(new byte[][] { secret, hash }));
    }
    
    public byte[] key() {
        return Arrays.copyOfRange(this.secretHash, 0, 32);
    }
    
    public byte[] iv() {
        return Arrays.copyOfRange(this.secretHash, 32, 48);
    }
    
    private byte[] sha512(final byte[] string) throws NoSuchAlgorithmException {
        final MessageDigest md = MessageDigest.getInstance("SHA-512");
        return md.digest(string);
    }
    
    private byte[] concat(final byte[]... arrays) {
        int length = 0;
        for (final byte[] array : arrays) {
            length += array.length;
        }
        final byte[] result = new byte[length];
        int pos = 0;
        for (final byte[] array3 : arrays) {
            final byte[] array2 = array3;
            for (final byte element : array3) {
                result[pos] = element;
                ++pos;
            }
        }
        return result;
    }
}
