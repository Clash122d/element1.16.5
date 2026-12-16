// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy;

public enum ProxyType
{
    HTTP(true), 
    SOCKS_V4(false), 
    SOCKS_V5(false);
    
    private final boolean http;
    
    private ProxyType(final boolean http) {
        this.http = http;
    }
    
    public boolean isHttp() {
        return this.http;
    }
    
    public boolean isSocks() {
        return !this.isHttp();
    }
}
