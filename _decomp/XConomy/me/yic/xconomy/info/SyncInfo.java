// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.info;

import java.util.Random;

public class SyncInfo
{
    public static final String syncversion = "2.22";
    public static final String server_key;
    
    public static String getRandomString(final int length) {
        final String str = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        final Random random = new Random();
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; ++i) {
            final int number = random.nextInt(62);
            sb.append(str.charAt(number));
        }
        return sb.toString();
    }
    
    static {
        server_key = getRandomString(15);
    }
}
