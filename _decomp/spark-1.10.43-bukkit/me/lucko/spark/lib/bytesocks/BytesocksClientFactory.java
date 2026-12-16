// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.bytesocks;

public class BytesocksClientFactory
{
    private static final boolean SUPPORTED;
    
    private BytesocksClientFactory() {
        throw new AssertionError();
    }
    
    public static boolean isSupported() {
        return BytesocksClientFactory.SUPPORTED;
    }
    
    public static BytesocksClient newClient(final String host, final String userAgent) {
        return BytesocksClientFactory.SUPPORTED ? new BytesocksClientImpl(host, userAgent) : null;
    }
    
    static {
        boolean supported;
        try {
            supported = BytesocksClientImpl.isSupported();
        }
        catch (final UnsupportedClassVersionError e) {
            supported = false;
        }
        SUPPORTED = supported;
    }
}
