// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.net.UnknownHostException;
import java.net.InetAddress;

public final class NetworkConnectionInfo
{
    private final String server;
    private final byte[] clientAddr;
    private final int clientPort;
    private final String clientInfo;
    
    public NetworkConnectionInfo(final String s, final String host, final int n) throws UnknownHostException {
        this(s, InetAddress.getByName(host).getAddress(), n, null);
    }
    
    public NetworkConnectionInfo(final String server, final byte[] clientAddr, final int clientPort, final String clientInfo) {
        this.server = server;
        this.clientAddr = clientAddr;
        this.clientPort = clientPort;
        this.clientInfo = clientInfo;
    }
    
    public String getServer() {
        return this.server;
    }
    
    public byte[] getClientAddr() {
        return this.clientAddr;
    }
    
    public int getClientPort() {
        return this.clientPort;
    }
    
    public String getClientInfo() {
        return this.clientInfo;
    }
    
    public String getClient() {
        return NetUtils.ipToShortForm(new StringBuilder(), this.clientAddr, true).append(':').append(this.clientPort).toString();
    }
}
