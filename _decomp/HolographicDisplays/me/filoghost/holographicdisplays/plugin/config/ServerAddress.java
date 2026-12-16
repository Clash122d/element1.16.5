// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.config;

public class ServerAddress
{
    private final String name;
    private final String ip;
    private final int port;
    
    public ServerAddress(final String name, final String ip, final int port) {
        this.name = name;
        this.ip = ip;
        this.port = port;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getAddress() {
        return this.ip;
    }
    
    public int getPort() {
        return this.port;
    }
    
    @Override
    public String toString() {
        return this.name + " (" + this.ip + ":" + this.port + ")";
    }
}
