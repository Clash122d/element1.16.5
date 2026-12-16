// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.tasks;

import com.froobworld.saml.FrozenChunkCache;
import com.froobworld.saml.Saml;

public class HandleCacheOnShutdownTask implements Runnable
{
    private Saml saml;
    
    public HandleCacheOnShutdownTask(final Saml saml) {
        this.saml = saml;
    }
    
    @Override
    public void run() {
        final FrozenChunkCache frozenChunkCache = this.saml.getFrozenChunkCache();
        if (frozenChunkCache != null) {
            if (frozenChunkCache.shouldSaveOnExit()) {
                frozenChunkCache.saveToFile();
                Saml.logger().info("The frozen chunk cache file has been saved.");
            }
            else {
                frozenChunkCache.deleteCacheFile();
                Saml.logger().info("The frozen chunk cache file has been deleted. All chunks should have been accounted for.");
            }
        }
    }
}
