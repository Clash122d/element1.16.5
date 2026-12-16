// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.plugin;

import net.skinsrestorer.shared.utils.Tristate;
import net.skinsrestorer.api.property.SkinProperty;
import java.util.Optional;
import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shared.info.PluginInfo;
import java.util.List;
import net.skinsrestorer.shared.info.Platform;
import java.util.concurrent.TimeUnit;
import java.io.InputStream;
import net.skinsrestorer.shared.commands.library.CommandPlatform;

public interface SRPlatformAdapter<P, C> extends CommandPlatform<C>
{
    InputStream getResource(final String resource);
    
    void runAsync(final Runnable runnable);
    
    void runRepeatAsync(final Runnable runnable, final int delay, final int interval, final TimeUnit timeUnit);
    
    boolean isPluginEnabled(final String pluginName);
    
    String getPlatformVersion();
    
    String getPlatformName();
    
    String getPlatformVendor();
    
    Platform getPlatform();
    
    List<PluginInfo> getPlugins();
    
    Optional<SkinProperty> getSkinProperty(final SRPlayer player);
    
    Object createMetricsInstance();
    
    void extendLifeTime(final P plugin, final Object object);
    
    default Tristate getMetricsState() {
        return Tristate.TRUE;
    }
    
    boolean supportsDefaultPermissions();
    
    default void shutdownCleanup() {
    }
}
