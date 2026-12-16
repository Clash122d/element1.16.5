// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.tasks;

import java.util.List;
import com.froobworld.saml.FrozenChunkCache;
import java.util.ArrayList;
import org.bukkit.util.FileUtil;
import java.io.File;
import com.froobworld.saml.Saml;

public class CheckCacheStartupTask implements Runnable
{
    private Saml saml;
    
    public CheckCacheStartupTask(final Saml saml) {
        this.saml = saml;
        this.run();
    }
    
    @Override
    public void run() {
        final File chunkCacheDirectory = new File(this.saml.getDataFolder(), "frozen-chunks");
        final File chunkCacheFile = new File(this.saml.getDataFolder(), ".chunk-cache");
        if (chunkCacheFile.exists()) {
            if (this.saml.getSamlConfig().getBoolean("unfreeze-on-shutdown") && this.saml.getSamlConfig().getBoolean("unfreeze-on-unload")) {
                Saml.logger().info("There is an old chunk cache file. Perhaps the server didn't shut down correctly?");
            }
            if (!chunkCacheDirectory.exists()) {
                chunkCacheDirectory.mkdirs();
            }
            FileUtil.copy(chunkCacheFile, new File(chunkCacheDirectory, System.currentTimeMillis() + ""));
            chunkCacheFile.delete();
        }
        if (this.saml.getSamlConfig().getBoolean("unfreeze-cached-chunks-on-startup") && chunkCacheDirectory.exists() && chunkCacheDirectory.listFiles().length > 0) {
            Saml.logger().info("We will now start unfreezing chunks from the old cache files.");
            final List<FrozenChunkCache> frozenChunkCaches = new ArrayList<FrozenChunkCache>();
            for (final File file : chunkCacheDirectory.listFiles()) {
                frozenChunkCaches.add(new FrozenChunkCache(file, this.saml, true));
            }
            new UnfreezeChunksTask(frozenChunkCaches, this.saml);
        }
    }
}
