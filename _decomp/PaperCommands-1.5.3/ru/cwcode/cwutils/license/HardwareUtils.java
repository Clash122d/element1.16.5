// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.license;

import java.util.Iterator;
import java.net.SocketException;
import java.net.NetworkInterface;
import org.bukkit.Bukkit;

public class HardwareUtils
{
    public static boolean checkHwid(final String hwid) {
        return getHwidString().equals(hwid);
    }
    
    public static String getHwidString() {
        return String.join("{*}", System.getenv("COMPUTERNAME"), String.valueOf(Runtime.getRuntime().availableProcessors()), System.getProperty("os.name"), System.getProperty("os.build"), System.getProperty("os.arch"), System.getProperty("user.name"), System.getenv("BASEBOARD_PRODUCT"), System.getenv("BASEBOARD_SERIALNUMBER"), Bukkit.getServer().getIp(), getMacAddresses());
    }
    
    public static String getMacAddresses() {
        try {
            final StringBuilder builder = new StringBuilder("[");
            final Iterator<NetworkInterface> it = NetworkInterface.getNetworkInterfaces().asIterator();
            while (it.hasNext()) {
                final String str = formatMacAddress(it.next().getHardwareAddress());
                if (str == null) {
                    continue;
                }
                builder.append(str).append(", ");
            }
            if (builder.length() > 2) {
                builder.delete(builder.length() - 2, builder.length());
            }
            return builder.append("]").toString();
        }
        catch (final SocketException e) {
            return null;
        }
    }
    
    private static String formatMacAddress(final byte[] macAddressBytes) {
        if (macAddressBytes == null) {
            return null;
        }
        final StringBuilder macAddressBuilder = new StringBuilder();
        for (int macAddressByteIndex = 0; macAddressByteIndex < macAddressBytes.length; ++macAddressByteIndex) {
            final String macAddressHexByte = String.format("%02X", macAddressBytes[macAddressByteIndex]);
            macAddressBuilder.append(macAddressHexByte);
            if (macAddressByteIndex != macAddressBytes.length - 1) {
                macAddressBuilder.append(":");
            }
        }
        return macAddressBuilder.toString();
    }
}
