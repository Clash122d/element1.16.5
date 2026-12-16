// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

public interface FailedNodeDetector
{
    void onConnectSuccessful();
    
    @Deprecated
    void onConnectFailed();
    
    default void onConnectFailed(final Throwable cause) {
        this.onConnectFailed();
    }
    
    void onPingSuccessful();
    
    @Deprecated
    void onPingFailed();
    
    default void onPingFailed(final Throwable cause) {
        this.onPingFailed();
    }
    
    void onCommandSuccessful();
    
    void onCommandFailed(final Throwable p0);
    
    boolean isNodeFailed();
}
