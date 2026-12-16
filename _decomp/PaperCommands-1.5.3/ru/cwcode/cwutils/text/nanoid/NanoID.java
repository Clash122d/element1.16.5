// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.text.nanoid;

import java.util.Random;
import java.security.SecureRandom;

public class NanoID
{
    public static final SecureRandom DEFAULT_NUMBER_GENERATOR;
    public static final char[] DEFAULT_ALPHABET;
    public static final int DEFAULT_SIZE = 21;
    
    private NanoID() {
    }
    
    public static String randomNanoId() {
        return randomNanoId(NanoID.DEFAULT_NUMBER_GENERATOR, NanoID.DEFAULT_ALPHABET, 21);
    }
    
    public static String randomNanoId(final int size) {
        return randomNanoId(NanoID.DEFAULT_NUMBER_GENERATOR, NanoID.DEFAULT_ALPHABET, size);
    }
    
    public static String randomNanoId(final Random random, final char[] alphabet, final int size) {
        if (random == null) {
            throw new IllegalArgumentException("random cannot be null.");
        }
        if (alphabet == null) {
            throw new IllegalArgumentException("alphabet cannot be null.");
        }
        if (alphabet.length == 0 || alphabet.length >= 256) {
            throw new IllegalArgumentException("alphabet must contain between 1 and 255 symbols.");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("size must be greater than zero.");
        }
        final int mask = (2 << (int)Math.floor(Math.log(alphabet.length - 1) / Math.log(2.0))) - 1;
        final int step = (int)Math.ceil(1.6 * mask * size / alphabet.length);
        final StringBuilder idBuilder = new StringBuilder();
    Block_7:
        while (true) {
            final byte[] bytes = new byte[step];
            random.nextBytes(bytes);
            for (int i = 0; i < step; ++i) {
                final int alphabetIndex = bytes[i] & mask;
                if (alphabetIndex < alphabet.length) {
                    idBuilder.append(alphabet[alphabetIndex]);
                    if (idBuilder.length() == size) {
                        break Block_7;
                    }
                }
            }
        }
        return idBuilder.toString();
    }
    
    static {
        DEFAULT_NUMBER_GENERATOR = new SecureRandom();
        DEFAULT_ALPHABET = "_-0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    }
}
