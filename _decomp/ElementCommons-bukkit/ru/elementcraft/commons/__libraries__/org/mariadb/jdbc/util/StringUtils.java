// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util;

public final class StringUtils
{
    private static final char[] hexArray;
    
    public static String byteArrayToHexString(final byte[] bytes) {
        return (bytes != null) ? getHex(bytes) : "";
    }
    
    private static String getHex(final byte[] raw) {
        final StringBuilder hex = new StringBuilder(2 * raw.length);
        for (final byte b : raw) {
            hex.append(StringUtils.hexArray[(b & 0xF0) >> 4]).append(StringUtils.hexArray[b & 0xF]);
        }
        return hex.toString();
    }
    
    static {
        hexArray = "0123456789ABCDEF".toCharArray();
    }
}
