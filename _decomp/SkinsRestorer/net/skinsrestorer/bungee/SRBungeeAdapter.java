// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bungee;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.md_5.bungee.api.plugin.Command;
import net.skinsrestorer.bungee.command.SRBungeeCommand;
import net.skinsrestorer.shared.commands.library.SRRegisterPayload;
import net.skinsrestorer.shared.subjects.SRProxyPlayer;
import net.skinsrestorer.shared.subjects.SRCommandSender;
import java.util.stream.Stream;
import java.util.function.Function;
import java.util.Objects;
import net.skinsrestorer.bungee.wrapper.WrapperBungee;
import java.util.Collection;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.skinsrestorer.api.property.SkinProperty;
import java.util.Optional;
import net.skinsrestorer.shared.subjects.SRPlayer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.skinsrestorer.shared.info.PluginInfo;
import java.util.List;
import net.skinsrestorer.shared.info.Platform;
import net.md_5.bungee.api.plugin.Listener;
import net.skinsrestorer.bungee.listeners.ForceAliveListener;
import java.util.concurrent.TimeUnit;
import java.io.InputStream;
import net.skinsrestorer.shadow.bstats.bungeecord.Metrics;
import net.skinsrestorer.shadow.kyori.adventure.platform.bungeecord.BungeeAudiences;
import net.md_5.bungee.api.ProxyServer;
import net.skinsrestorer.shadow.injector.Injector;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Plugin;
import net.skinsrestorer.shared.plugin.SRProxyAdapter;

public class SRBungeeAdapter implements SRProxyAdapter<Plugin, CommandSender>
{
    private final Injector injector;
    private final ProxyServer proxy;
    private final Plugin pluginInstance;
    private final BungeeAudiences adventure;
    
    @Override
    public Object createMetricsInstance() {
        return new Metrics(this.pluginInstance, 1686);
    }
    
    @Override
    public boolean isPluginEnabled(final String pluginName) {
        return this.proxy.getPluginManager().getPlugin(pluginName) != null;
    }
    
    @Override
    public InputStream getResource(final String resource) {
        return this.getClass().getClassLoader().getResourceAsStream(resource);
    }
    
    @Override
    public void runAsync(final Runnable runnable) {
        this.proxy.getScheduler().runAsync(this.pluginInstance, runnable);
    }
    
    @Override
    public void runRepeatAsync(final Runnable runnable, final int delay, final int interval, final TimeUnit timeUnit) {
        this.proxy.getScheduler().schedule(this.pluginInstance, runnable, (long)delay, (long)interval, timeUnit);
    }
    
    @Override
    public void extendLifeTime(final Plugin plugin, final Object object) {
        this.proxy.getPluginManager().registerListener(plugin, (Listener)new ForceAliveListener(object));
    }
    
    @Override
    public boolean supportsDefaultPermissions() {
        return false;
    }
    
    @Override
    public String getPlatformVersion() {
        return this.proxy.getVersion();
    }
    
    @Override
    public String getPlatformName() {
        return this.proxy.getName();
    }
    
    @Override
    public String getPlatformVendor() {
        return "N/A";
    }
    
    @Override
    public Platform getPlatform() {
        return Platform.BUNGEE_CORD;
    }
    
    @Override
    public List<PluginInfo> getPlugins() {
        return this.proxy.getPluginManager().getPlugins().stream().map(p -> {
            new PluginInfo(true, p.getDescription().getName(), p.getDescription().getVersion(), p.getDescription().getMain(), new String[] { p.getDescription().getAuthor() });
            return;
        }).collect((Collector<? super Object, ?, List<PluginInfo>>)Collectors.toList());
    }
    
    @Override
    public Optional<SkinProperty> getSkinProperty(final SRPlayer player) {
        return SkinApplierBungee.getApplyAdapter().getSkinProperty(player.getAs(ProxiedPlayer.class));
    }
    
    @Override
    public Collection<SRPlayer> getOnlinePlayers() {
        final WrapperBungee wrapper = this.injector.getSingleton(WrapperBungee.class);
        final Stream stream = this.proxy.getPlayers().stream();
        final WrapperBungee obj = wrapper;
        Objects.requireNonNull(obj);
        return (Collection<SRPlayer>)stream.map(obj::player).collect(Collectors.toList());
    }
    
    @Override
    public SRCommandSender convertPlatformSender(final CommandSender sender) {
        return this.injector.getSingleton(WrapperBungee.class).commandSender(sender);
    }
    
    @Override
    public Class<CommandSender> getPlatformSenderClass() {
        return CommandSender.class;
    }
    
    @Override
    public Optional<SRProxyPlayer> getPlayer(final String name) {
        return Optional.ofNullable(this.proxy.getPlayer(name)).map(p -> this.injector.getSingleton(WrapperBungee.class).player(p));
    }
    
    @Override
    public void registerCommand(final SRRegisterPayload<CommandSender> payload) {
        this.proxy.getPluginManager().registerCommand(this.pluginInstance, (Command)new SRBungeeCommand(payload, this.injector.getSingleton(WrapperBungee.class)));
    }
    
    @Inject
    public SRBungeeAdapter(final Injector injector, final ProxyServer proxy, final Plugin pluginInstance, final BungeeAudiences adventure) {
        this.injector = injector;
        this.proxy = proxy;
        this.pluginInstance = pluginInstance;
        this.adventure = adventure;
    }
    
    public Plugin getPluginInstance() {
        return this.pluginInstance;
    }
    
    public BungeeAudiences getAdventure() {
        return this.adventure;
    }
}
