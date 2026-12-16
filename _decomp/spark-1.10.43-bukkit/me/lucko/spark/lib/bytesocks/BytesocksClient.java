// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.bytesocks;

import java.util.concurrent.CompletableFuture;

public interface BytesocksClient
{
    Socket createAndConnect(final Listener p0) throws Exception;
    
    Socket connect(final String p0, final Listener p1) throws Exception;
    
    public interface Listener
    {
        default void onOpen() {
        }
        
        default void onError(final Throwable error) {
        }
        
        default void onText(final CharSequence data) {
        }
        
        default void onClose(final int statusCode, final String reason) {
        }
    }
    
    public interface Socket
    {
        String getChannelId();
        
        boolean isOpen();
        
        CompletableFuture<?> send(final CharSequence p0);
        
        void close(final int p0, final String p1);
    }
}
