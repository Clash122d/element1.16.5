// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.config;

import com.earth2me.essentials.libs.configurate.ConfigurateException;
import java.util.logging.Level;
import com.earth2me.essentials.Essentials;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;
import java.util.concurrent.atomic.AtomicInteger;
import com.earth2me.essentials.libs.configurate.CommentedConfigurationNode;
import com.earth2me.essentials.libs.configurate.yaml.YamlConfigurationLoader;

public class ConfigurationSaveTask implements Runnable
{
    private final YamlConfigurationLoader loader;
    private final CommentedConfigurationNode node;
    private final AtomicInteger pendingWrites;
    
    public ConfigurationSaveTask(final YamlConfigurationLoader loader, final CommentedConfigurationNode node, final AtomicInteger pendingWrites) {
        this.loader = loader;
        this.node = node;
        this.pendingWrites = pendingWrites;
    }
    
    @Override
    public void run() {
        synchronized (this.loader) {
            if (this.pendingWrites.get() > 1) {
                this.pendingWrites.decrementAndGet();
            }
            try {
                this.loader.save(this.node);
            }
            catch (final ConfigurateException e) {
                Essentials.getWrappedLogger().log(Level.SEVERE, e.getMessage(), e);
            }
            finally {
                this.pendingWrites.decrementAndGet();
            }
        }
    }
}
