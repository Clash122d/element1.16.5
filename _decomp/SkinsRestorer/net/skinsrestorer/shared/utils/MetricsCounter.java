// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.utils;

import net.skinsrestorer.shadow.javax.inject.Inject;
import java.util.EnumMap;
import net.skinsrestorer.shared.plugin.SRServerPlugin;
import net.skinsrestorer.shared.config.DatabaseConfig;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Map;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shadow.injector.Injector;

public class MetricsCounter
{
    final Injector injector;
    final SettingsManager settingsManager;
    final Map<Service, AtomicInteger> map;
    
    public String usesMySQL() {
        return String.valueOf(this.settingsManager.getProperty(DatabaseConfig.MYSQL_ENABLED));
    }
    
    public String isProxyMode() {
        final SRServerPlugin serverPlugin = this.injector.getIfAvailable(SRServerPlugin.class);
        if (serverPlugin == null) {
            return null;
        }
        return String.valueOf(serverPlugin.isProxyMode());
    }
    
    public void increment(final Service service) {
        this.getOrCreate(service).incrementAndGet();
    }
    
    public int collect(final Service service) {
        return this.getOrCreate(service).getAndSet(0);
    }
    
    AtomicInteger getOrCreate(final Service service) {
        return this.map.computeIfAbsent(service, k -> new AtomicInteger());
    }
    
    @Inject
    public MetricsCounter(final Injector injector, final SettingsManager settingsManager) {
        this.map = new EnumMap<Service, AtomicInteger>(Service.class);
        this.injector = injector;
        this.settingsManager = settingsManager;
    }
    
    public enum Service
    {
        MINE_SKIN, 
        MINE_TOOLS, 
        MOJANG, 
        ECLIPSE_UUID, 
        ECLIPSE_PROFILE;
        
        static {
            $VALUES = new Service[] { Service.MINE_SKIN, Service.MINE_TOOLS, Service.MOJANG, Service.ECLIPSE_UUID, Service.ECLIPSE_PROFILE };
        }
    }
}
