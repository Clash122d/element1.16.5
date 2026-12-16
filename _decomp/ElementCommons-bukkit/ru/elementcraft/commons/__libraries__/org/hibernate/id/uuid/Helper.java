// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.uuid;

import java.net.InetAddress;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.BytesHelper;

public final class Helper
{
    private static final byte[] ADDRESS_BYTES;
    private static final int ADDRESS_INT;
    private static final String ADDRESS_HEX_STRING;
    private static final byte[] JVM_IDENTIFIER_BYTES;
    private static final int JVM_IDENTIFIER_INT;
    private static final String JVM_IDENTIFIER_HEX_STRING;
    private static short counter;
    
    private Helper() {
    }
    
    public static byte[] getAddressBytes() {
        return Helper.ADDRESS_BYTES;
    }
    
    public static int getAddressInt() {
        return Helper.ADDRESS_INT;
    }
    
    public static String getAddressHexString() {
        return Helper.ADDRESS_HEX_STRING;
    }
    
    public static byte[] getJvmIdentifierBytes() {
        return Helper.JVM_IDENTIFIER_BYTES;
    }
    
    public static int getJvmIdentifierInt() {
        return Helper.JVM_IDENTIFIER_INT;
    }
    
    public static String getJvmIdentifierHexString() {
        return Helper.JVM_IDENTIFIER_HEX_STRING;
    }
    
    public static short getCountShort() {
        synchronized (Helper.class) {
            if (Helper.counter < 0) {
                Helper.counter = 0;
            }
            final short counter = Helper.counter;
            Helper.counter = (short)(counter + 1);
            return counter;
        }
    }
    
    public static byte[] getCountBytes() {
        return BytesHelper.fromShort(getCountShort());
    }
    
    public static String format(final int value) {
        final String formatted = Integer.toHexString(value);
        final StringBuilder buf = new StringBuilder("00000000");
        buf.replace(8 - formatted.length(), 8, formatted);
        return buf.toString();
    }
    
    public static String format(final short value) {
        final String formatted = Integer.toHexString(value);
        final StringBuilder buf = new StringBuilder("0000");
        buf.replace(4 - formatted.length(), 4, formatted);
        return buf.toString();
    }
    
    static {
        byte[] address;
        try {
            address = InetAddress.getLocalHost().getAddress();
        }
        catch (final Exception e) {
            address = new byte[4];
        }
        ADDRESS_BYTES = address;
        ADDRESS_INT = BytesHelper.toInt(Helper.ADDRESS_BYTES);
        ADDRESS_HEX_STRING = format(Helper.ADDRESS_INT);
        JVM_IDENTIFIER_INT = (int)(System.currentTimeMillis() >>> 8);
        JVM_IDENTIFIER_BYTES = BytesHelper.fromInt(Helper.JVM_IDENTIFIER_INT);
        JVM_IDENTIFIER_HEX_STRING = format(Helper.JVM_IDENTIFIER_INT);
        Helper.counter = 0;
    }
}
