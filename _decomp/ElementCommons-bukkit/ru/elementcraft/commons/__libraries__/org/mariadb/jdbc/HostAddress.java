// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc;

import java.util.Objects;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.HaMode;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.SslMode;

public class HostAddress
{
    public final String host;
    public final int port;
    public final String pipe;
    public final SslMode sslMode;
    public final String localSocket;
    public Boolean primary;
    private Long threadsConnected;
    private Long threadConnectedTimeout;
    
    private HostAddress(final String host, final int port, final Boolean primary, final String pipe, final String localSocket, final SslMode sslMode) {
        this.host = host;
        this.port = port;
        this.primary = primary;
        this.pipe = pipe;
        this.localSocket = localSocket;
        this.sslMode = sslMode;
    }
    
    public static HostAddress from(final String host, final int port) {
        return new HostAddress(host, port, null, null, null, null);
    }
    
    public static HostAddress pipe(final String pipe) {
        return new HostAddress(null, 3306, null, pipe, null, null);
    }
    
    public static HostAddress localSocket(final String localSocket) {
        return new HostAddress(null, 3306, null, null, localSocket, null);
    }
    
    public static HostAddress from(final String host, final int port, final boolean primary) {
        return new HostAddress(host, port, primary, null, null, null);
    }
    
    public static HostAddress from(final String host, final int port, final String sslMode) {
        return new HostAddress(host, port, null, null, null, (sslMode == null) ? null : SslMode.from(sslMode));
    }
    
    public static HostAddress from(final String host, final int port, final boolean primary, final String sslMode) {
        return new HostAddress(host, port, primary, null, null, (sslMode == null) ? null : SslMode.from(sslMode));
    }
    
    public static List<HostAddress> parse(final String spec, final HaMode haMode) throws SQLException {
        if ("".equals(spec)) {
            return new ArrayList<HostAddress>(0);
        }
        final String[] tokens = spec.trim().split(",");
        final int size = tokens.length;
        final List<HostAddress> arr = new ArrayList<HostAddress>(size);
        for (int i = 0; i < tokens.length; ++i) {
            final String token = tokens[i];
            if (token.startsWith("address=")) {
                arr.add(parseParameterHostAddress(token, haMode, i == 0));
            }
            else {
                arr.add(parseSimpleHostAddress(token, haMode, i == 0));
            }
        }
        return arr;
    }
    
    private static HostAddress parseSimpleHostAddress(final String str, final HaMode haMode, final boolean first) throws SQLException {
        int port = 3306;
        String host;
        if (str.charAt(0) == '[') {
            final int ind = str.indexOf(93);
            host = str.substring(1, ind);
            if (ind != str.length() - 1 && str.charAt(ind + 1) == ':') {
                port = getPort(str.substring(ind + 2));
            }
        }
        else if (str.contains(":")) {
            final String[] hostPort = str.split(":");
            host = hostPort[0];
            port = getPort(hostPort[1]);
        }
        else {
            host = str;
        }
        final boolean primary = haMode != HaMode.REPLICATION || first;
        return new HostAddress(host, port, primary, null, null, null);
    }
    
    private static int getPort(final String portString) throws SQLException {
        try {
            return Integer.parseInt(portString);
        }
        catch (final NumberFormatException nfe) {
            throw new SQLException("Incorrect port value : " + portString);
        }
    }
    
    private static HostAddress parseParameterHostAddress(final String str, final HaMode haMode, final boolean first) throws SQLException {
        String host = null;
        int port = 3306;
        String sslMode = null;
        String pipe = null;
        String localsocket = null;
        Boolean primary = null;
        final String[] array = str.replace(" ", "").split("(?=\\()|(?<=\\))");
        for (int i = 1; i < array.length; ++i) {
            final String[] token = array[i].replace("(", "").replace(")", "").trim().split("=");
            if (token.length != 2) {
                throw new IllegalArgumentException("Invalid connection URL, expected key=value pairs, found " + array[i]);
            }
            final String key = token[0].toLowerCase();
            final String value = token[1].toLowerCase();
            final String s = key;
            switch (s) {
                case "host": {
                    host = value.replace("[", "").replace("]", "");
                    break;
                }
                case "localsocket": {
                    localsocket = token[1];
                    break;
                }
                case "pipe": {
                    pipe = token[1];
                    break;
                }
                case "port": {
                    port = getPort(value);
                    break;
                }
                case "sslmode": {
                    sslMode = token[1];
                    break;
                }
                case "type": {
                    if ("master".equalsIgnoreCase(value) || "primary".equalsIgnoreCase(value)) {
                        primary = true;
                        break;
                    }
                    if ("slave".equalsIgnoreCase(value) || "replica".equalsIgnoreCase(value)) {
                        primary = false;
                        break;
                    }
                    throw new SQLException(String.format("Wrong type value %s (possible value primary/replica)", array[i]));
                }
            }
        }
        if (primary == null) {
            primary = (haMode != HaMode.REPLICATION || first);
        }
        return new HostAddress(host, port, primary, pipe, localsocket, (sslMode == null) ? null : SslMode.from(sslMode));
    }
    
    @Override
    public String toString() {
        if (this.pipe != null) {
            return String.format("address=(pipe=%s)", this.pipe);
        }
        if (this.localSocket != null) {
            return String.format("address=(localSocket=%s)", this.localSocket);
        }
        if (this.sslMode == null && this.primary != Boolean.FALSE) {
            return (this.port != 3306) ? (this.host + ":" + this.port) : this.host;
        }
        return String.format("address=(host=%s)%s%s%s", this.host, (this.port != 3306) ? ("(port=" + this.port + ")") : "", (this.sslMode != null) ? ("(sslMode=" + this.sslMode.getValue() + ")") : "", (this.primary != null) ? ("(type=" + (this.primary ? "primary)" : "replica)")) : "");
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final HostAddress that = (HostAddress)o;
        return this.port == that.port && Objects.equals(this.host, that.host) && Objects.equals(this.primary, that.primary);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.host, this.port, this.primary);
    }
    
    public Long getThreadsConnected() {
        return this.threadsConnected;
    }
    
    public void setThreadsConnected(final long threadsConnected) {
        this.threadsConnected = threadsConnected;
        this.threadConnectedTimeout = System.currentTimeMillis() + 180000L;
    }
    
    public void forceThreadsConnected(final long threadsConnected, final long threadConnectedTimeout) {
        this.threadsConnected = threadsConnected;
        this.threadConnectedTimeout = threadConnectedTimeout;
    }
    
    public HostAddress withPipe(final String pipe) {
        return new HostAddress(this.host, this.port, this.primary, pipe, this.localSocket, this.sslMode);
    }
    
    public HostAddress withLocalSocket(final String localSocket) {
        return new HostAddress(this.host, this.port, this.primary, this.pipe, localSocket, this.sslMode);
    }
    
    public HostAddress withPort(final int port) {
        return new HostAddress(this.host, port, this.primary, this.pipe, this.localSocket, this.sslMode);
    }
    
    public Long getThreadConnectedTimeout() {
        return this.threadConnectedTimeout;
    }
}
