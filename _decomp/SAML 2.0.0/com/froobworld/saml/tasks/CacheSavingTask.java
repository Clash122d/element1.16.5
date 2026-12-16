// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.tasks;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import com.froobworld.saml.Saml;

public class CacheSavingTask implements Runnable
{
    private Saml saml;
    
    public CacheSavingTask(final Saml saml) {
        this.saml = saml;
        if (saml.getFrozenChunkCache() != null) {
            Bukkit.getScheduler().scheduleSyncRepeatingTask((Plugin)saml, (Runnable)this, 6000L, 6000L);
        }
    }
    
    @Override
    public void run() {
        if (this.saml.getFrozenChunkCache().hasUnsavedChanges()) {
            this.saml.getFrozenChunkCache().saveToFile();
        }
    }
}
