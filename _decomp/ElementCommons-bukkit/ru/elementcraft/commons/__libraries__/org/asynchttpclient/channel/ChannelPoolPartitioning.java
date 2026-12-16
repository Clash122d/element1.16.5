// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyType;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;

public interface ChannelPoolPartitioning
{
    Object getPartitionKey(final Uri p0, final String p1, final ProxyServer p2);
    
    public enum PerHostChannelPoolPartitioning implements ChannelPoolPartitioning
    {
        INSTANCE;
        
        @Override
        public Object getPartitionKey(final Uri uri, final String virtualHost, final ProxyServer proxyServer) {
            final String targetHostBaseUrl = uri.getBaseUrl();
            if (proxyServer != null) {
                return new CompositePartitionKey(targetHostBaseUrl, virtualHost, proxyServer.getHost(), (uri.isSecured() && proxyServer.getProxyType() == ProxyType.HTTP) ? proxyServer.getSecuredPort() : proxyServer.getPort(), proxyServer.getProxyType());
            }
            if (virtualHost == null) {
                return targetHostBaseUrl;
            }
            return new CompositePartitionKey(targetHostBaseUrl, virtualHost, null, 0, null);
        }
    }
    
    public static class CompositePartitionKey
    {
        private final String targetHostBaseUrl;
        private final String virtualHost;
        private final String proxyHost;
        private final int proxyPort;
        private final ProxyType proxyType;
        
        CompositePartitionKey(final String targetHostBaseUrl, final String virtualHost, final String proxyHost, final int proxyPort, final ProxyType proxyType) {
            this.targetHostBaseUrl = targetHostBaseUrl;
            this.virtualHost = virtualHost;
            this.proxyHost = proxyHost;
            this.proxyPort = proxyPort;
            this.proxyType = proxyType;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final CompositePartitionKey that = (CompositePartitionKey)o;
            if (this.proxyPort != that.proxyPort) {
                return false;
            }
            Label_0075: {
                if (this.targetHostBaseUrl != null) {
                    if (this.targetHostBaseUrl.equals(that.targetHostBaseUrl)) {
                        break Label_0075;
                    }
                }
                else if (that.targetHostBaseUrl == null) {
                    break Label_0075;
                }
                return false;
            }
            Label_0108: {
                if (this.virtualHost != null) {
                    if (this.virtualHost.equals(that.virtualHost)) {
                        break Label_0108;
                    }
                }
                else if (that.virtualHost == null) {
                    break Label_0108;
                }
                return false;
            }
            if (this.proxyHost != null) {
                if (this.proxyHost.equals(that.proxyHost)) {
                    return this.proxyType == that.proxyType;
                }
            }
            else if (that.proxyHost == null) {
                return this.proxyType == that.proxyType;
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            int result = (this.targetHostBaseUrl != null) ? this.targetHostBaseUrl.hashCode() : 0;
            result = 31 * result + ((this.virtualHost != null) ? this.virtualHost.hashCode() : 0);
            result = 31 * result + ((this.proxyHost != null) ? this.proxyHost.hashCode() : 0);
            result = 31 * result + this.proxyPort;
            result = 31 * result + ((this.proxyType != null) ? this.proxyType.hashCode() : 0);
            return result;
        }
        
        @Override
        public String toString() {
            return "CompositePartitionKey(targetHostBaseUrl=" + this.targetHostBaseUrl + ", virtualHost=" + this.virtualHost + ", proxyHost=" + this.proxyHost + ", proxyPort=" + this.proxyPort + ", proxyType=" + this.proxyType;
        }
    }
}
