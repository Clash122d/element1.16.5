// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.io;

import java.net.HttpURLConnection;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.FileChannel;
import java.nio.file.StandardOpenOption;
import java.nio.file.OpenOption;
import java.nio.channels.Channels;
import java.io.File;
import java.nio.charset.Charset;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.regex.Matcher;
import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import java.net.UnknownHostException;
import java.net.InetAddress;
import java.util.regex.Pattern;

public class NetUtil
{
    public static final String LOCAL_HOST = "localhost";
    public static final String LOCAL_IP = "127.0.0.1";
    public static final String DEFAULT_MASK = "255.255.255.0";
    public static final int INT_VALUE_127_0_0_1 = 2130706433;
    private static final Pattern ip4RegExp;
    
    public static String resolveIpAddress(final String hostname) {
        try {
            InetAddress netAddress;
            if (hostname == null || hostname.equalsIgnoreCase("localhost")) {
                netAddress = InetAddress.getLocalHost();
            }
            else {
                netAddress = InetAddress.getByName(hostname);
            }
            return netAddress.getHostAddress();
        }
        catch (final UnknownHostException ignore) {
            return null;
        }
    }
    
    public static int getIpAsInt(final String ipAddress) {
        int ipIntValue = 0;
        final String[] splitc;
        final String[] tokens = splitc = StringUtil.splitc(ipAddress, '.');
        for (final String token : splitc) {
            if (ipIntValue > 0) {
                ipIntValue <<= 8;
            }
            ipIntValue += Integer.parseInt(token);
        }
        return ipIntValue;
    }
    
    public static int getMaskAsInt(String mask) {
        if (!validateIPv4(mask)) {
            mask = "255.255.255.0";
        }
        return getIpAsInt(mask);
    }
    
    public static boolean isSocketAccessAllowed(final int localIp, final int socketIp, final int mask) {
        boolean _retVal = false;
        if (socketIp == 2130706433 || (localIp & mask) == (socketIp & mask)) {
            _retVal = true;
        }
        return _retVal;
    }
    
    public static boolean validateIPv4(final String input) {
        final Matcher m = NetUtil.ip4RegExp.matcher(input + '.');
        return m.matches();
    }
    
    public static String resolveHostName(final byte[] ip) {
        try {
            final InetAddress address = InetAddress.getByAddress(ip);
            return address.getHostName();
        }
        catch (final UnknownHostException ignore) {
            return null;
        }
    }
    
    public static byte[] downloadBytes(final String url) throws IOException {
        try (final InputStream inputStream = new URL(url).openStream()) {
            return IOUtil.readBytes(inputStream);
        }
    }
    
    public static String downloadString(final String url, final Charset encoding) throws IOException {
        try (final InputStream inputStream = new URL(url).openStream()) {
            return new String(IOUtil.readChars(inputStream, encoding));
        }
    }
    
    public static String downloadString(final String url) throws IOException {
        try (final InputStream inputStream = new URL(url).openStream()) {
            return new String(IOUtil.readChars(inputStream));
        }
    }
    
    public static void downloadFile(final String url, final File file) throws IOException {
        try (final InputStream inputStream = new URL(url).openStream();
             final ReadableByteChannel rbc = Channels.newChannel(inputStream);
             final FileChannel fileChannel = FileChannel.open(file.toPath(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE)) {
            fileChannel.transferFrom(rbc, 0L, Long.MAX_VALUE);
        }
    }
    
    public static long getRemoteFileSize(final String url) throws IOException {
        HttpURLConnection connection = null;
        try {
            connection = (HttpURLConnection)new URL(url).openConnection();
            return connection.getContentLengthLong();
        }
        finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
    
    static {
        ip4RegExp = Pattern.compile("^((?:1?[1-9]?\\d|2(?:[0-4]\\d|5[0-5]))\\.){4}$");
    }
}
