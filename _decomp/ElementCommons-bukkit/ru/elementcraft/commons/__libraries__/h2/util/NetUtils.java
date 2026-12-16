// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.net.Inet6Address;
import java.net.BindException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.net.UnknownHostException;
import java.net.ServerSocket;
import java.net.SocketAddress;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import java.net.InetSocketAddress;
import ru.elementcraft.commons.__libraries__.h2.security.CipherFactory;
import java.io.IOException;
import java.net.Socket;
import java.net.InetAddress;

public class NetUtils
{
    private static final int CACHE_MILLIS = 1000;
    private static InetAddress cachedBindAddress;
    private static String cachedLocalAddress;
    private static long cachedLocalAddressTime;
    
    private NetUtils() {
    }
    
    public static Socket createLoopbackSocket(final int n, final boolean b) throws IOException {
        final String localAddress = getLocalAddress();
        try {
            return createSocket(localAddress, n, b);
        }
        catch (final IOException ex) {
            try {
                return createSocket("localhost", n, b);
            }
            catch (final IOException ex2) {
                throw ex;
            }
        }
    }
    
    public static Socket createSocket(final String s, final int n, final boolean b) throws IOException {
        return createSocket(s, n, b, 0);
    }
    
    public static Socket createSocket(String substring, final int n, final boolean b, final int n2) throws IOException {
        int intValue = n;
        final int index = substring.indexOf(58, substring.startsWith("[") ? substring.indexOf(93) : 0);
        if (index >= 0) {
            intValue = Integer.decode(substring.substring(index + 1));
            substring = substring.substring(0, index);
        }
        return createSocket(InetAddress.getByName(substring), intValue, b, n2);
    }
    
    public static Socket createSocket(final InetAddress inetAddress, final int n, final boolean b) throws IOException {
        return createSocket(inetAddress, n, b, 0);
    }
    
    public static Socket createSocket(final InetAddress addr, final int port, final boolean b, final int soTimeout) throws IOException {
        final long nanoTime = System.nanoTime();
        int n = 0;
        while (true) {
            try {
                if (b) {
                    return CipherFactory.createSocket(addr, port);
                }
                final Socket socket = new Socket();
                socket.setSoTimeout(soTimeout);
                socket.connect(new InetSocketAddress(addr, port), SysProperties.SOCKET_CONNECT_TIMEOUT);
                return socket;
            }
            catch (final IOException ex) {
                if (System.nanoTime() - nanoTime >= SysProperties.SOCKET_CONNECT_TIMEOUT * 1000000L) {
                    throw ex;
                }
                if (n >= SysProperties.SOCKET_CONNECT_RETRY) {
                    throw ex;
                }
                try {
                    Thread.sleep(Math.min(256, n * n));
                }
                catch (final InterruptedException ex2) {}
                ++n;
                continue;
            }
            break;
        }
    }
    
    public static ServerSocket createServerSocket(final int n, final boolean b) {
        try {
            return createServerSocketTry(n, b);
        }
        catch (final Exception ex) {
            return createServerSocketTry(n, b);
        }
    }
    
    private static InetAddress getBindAddress() throws UnknownHostException {
        final String bind_ADDRESS = SysProperties.BIND_ADDRESS;
        if (bind_ADDRESS == null || bind_ADDRESS.isEmpty()) {
            return null;
        }
        synchronized (NetUtils.class) {
            if (NetUtils.cachedBindAddress == null) {
                NetUtils.cachedBindAddress = InetAddress.getByName(bind_ADDRESS);
            }
        }
        return NetUtils.cachedBindAddress;
    }
    
    private static ServerSocket createServerSocketTry(final int n, final boolean b) {
        try {
            final InetAddress bindAddress = getBindAddress();
            if (b) {
                return CipherFactory.createServerSocket(n, bindAddress);
            }
            if (bindAddress == null) {
                return new ServerSocket(n);
            }
            return new ServerSocket(n, 0, bindAddress);
        }
        catch (final BindException ex) {
            throw DbException.get(90061, ex, Integer.toString(n), ex.toString());
        }
        catch (final IOException ex2) {
            throw DbException.convertIOException(ex2, "port: " + n + " ssl: " + b);
        }
    }
    
    public static boolean isLocalAddress(final Socket socket) throws UnknownHostException {
        final InetAddress inetAddress = socket.getInetAddress();
        if (inetAddress.isLoopbackAddress()) {
            return true;
        }
        final InetAddress[] allByName = InetAddress.getAllByName(InetAddress.getLocalHost().getHostAddress());
        for (int length = allByName.length, i = 0; i < length; ++i) {
            if (inetAddress.equals(allByName[i])) {
                return true;
            }
        }
        return false;
    }
    
    public static ServerSocket closeSilently(final ServerSocket serverSocket) {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            }
            catch (final IOException ex) {}
        }
        return null;
    }
    
    public static synchronized String getLocalAddress() {
        final long nanoTime = System.nanoTime();
        if (NetUtils.cachedLocalAddress != null && nanoTime - NetUtils.cachedLocalAddressTime < 1000000000L) {
            return NetUtils.cachedLocalAddress;
        }
        InetAddress inetAddress = null;
        boolean b = false;
        try {
            inetAddress = getBindAddress();
            if (inetAddress == null) {
                b = true;
            }
        }
        catch (final UnknownHostException ex) {}
        if (b) {
            try {
                inetAddress = InetAddress.getLocalHost();
            }
            catch (final UnknownHostException ex2) {
                throw DbException.convert(ex2);
            }
        }
        String s;
        if (inetAddress == null) {
            s = "localhost";
        }
        else {
            s = inetAddress.getHostAddress();
            if (inetAddress instanceof Inet6Address) {
                if (s.indexOf(37) >= 0) {
                    s = "localhost";
                }
                else if (s.indexOf(58) >= 0 && !s.startsWith("[")) {
                    s = "[" + s + "]";
                }
            }
        }
        if (s.equals("127.0.0.1")) {
            s = "localhost";
        }
        NetUtils.cachedLocalAddress = s;
        NetUtils.cachedLocalAddressTime = nanoTime;
        return s;
    }
    
    public static String getHostName(final String host) {
        try {
            return InetAddress.getByName(host).getHostName();
        }
        catch (final Exception ex) {
            return "unknown";
        }
    }
    
    public static StringBuilder ipToShortForm(StringBuilder sb, final byte[] array, final boolean b) {
        switch (array.length) {
            case 4: {
                if (sb == null) {
                    sb = new StringBuilder(15);
                }
                sb.append(array[0] & 0xFF).append('.').append(array[1] & 0xFF).append('.').append(array[2] & 0xFF).append('.').append(array[3] & 0xFF);
                break;
            }
            case 16: {
                final short[] array2 = new short[8];
                int n = 0;
                int n2 = 0;
                int n3 = 0;
                int i = 0;
                int n4 = 0;
                while (i < 8) {
                    if ((array2[i] = (short)((array[n4++] & 0xFF) << 8 | (array[n4++] & 0xFF))) == 0) {
                        if (++n3 > n2) {
                            n2 = n3;
                            n = i - n3 + 1;
                        }
                    }
                    else {
                        n3 = 0;
                    }
                    ++i;
                }
                if (sb == null) {
                    sb = new StringBuilder(b ? 41 : 39);
                }
                if (b) {
                    sb.append('[');
                }
                int n5;
                if (n2 > 1) {
                    for (int j = 0; j < n; ++j) {
                        sb.append(Integer.toHexString(array2[j] & 0xFFFF)).append(':');
                    }
                    if (n == 0) {
                        sb.append(':');
                    }
                    sb.append(':');
                    n5 = n + n2;
                }
                else {
                    n5 = 0;
                }
                for (int k = n5; k < 8; ++k) {
                    sb.append(Integer.toHexString(array2[k] & 0xFFFF));
                    if (k < 7) {
                        sb.append(':');
                    }
                }
                if (b) {
                    sb.append(']');
                    break;
                }
                break;
            }
            default: {
                StringUtils.convertBytesToHex(sb, array);
                break;
            }
        }
        return sb;
    }
}
