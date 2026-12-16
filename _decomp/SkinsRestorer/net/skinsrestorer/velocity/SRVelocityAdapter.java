// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.velocity;

import com.velocitypowered.api.command.CommandMeta;
import com.velocitypowered.api.command.Command;
import com.velocitypowered.api.command.CommandInvocation;
import java.util.concurrent.CompletableFuture;
import net.skinsrestorer.shared.commands.library.CommandUtils;
import com.velocitypowered.api.command.RawCommand;
import net.skinsrestorer.shared.commands.library.SRRegisterPayload;
import net.skinsrestorer.shared.subjects.SRProxyPlayer;
import net.skinsrestorer.shared.subjects.SRCommandSender;
import java.util.stream.Stream;
import java.util.function.Function;
import java.util.Objects;
import net.skinsrestorer.velocity.wrapper.WrapperVelocity;
import java.util.Collection;
import com.velocitypowered.api.util.GameProfile;
import com.velocitypowered.api.proxy.Player;
import net.skinsrestorer.api.property.SkinProperty;
import java.util.Optional;
import net.skinsrestorer.shared.subjects.SRPlayer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.skinsrestorer.shared.info.PluginInfo;
import java.util.List;
import net.skinsrestorer.shared.info.Platform;
import com.velocitypowered.api.event.EventHandler;
import net.skinsrestorer.velocity.listener.ForceAliveListener;
import com.velocitypowered.api.event.PostOrder;
import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import java.util.concurrent.TimeUnit;
import java.io.InputStream;
import net.skinsrestorer.shadow.bstats.velocity.Metrics;
import net.skinsrestorer.shadow.javax.inject.Inject;
import com.velocitypowered.api.proxy.ProxyServer;
import net.skinsrestorer.shadow.injector.Injector;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.plugin.PluginContainer;
import net.skinsrestorer.shared.plugin.SRProxyAdapter;

public final class SRVelocityAdapter implements SRProxyAdapter<PluginContainer, CommandSource>
{
    final Injector injector;
    final SRVelocityBootstrap pluginInstance;
    final ProxyServer proxy;
    
    @Inject
    public SRVelocityAdapter(final Injector injector, final SRVelocityBootstrap pluginInstance, final ProxyServer proxy) {
        this.injector = injector;
        this.pluginInstance = pluginInstance;
        this.proxy = proxy;
    }
    
    @Override
    public Object createMetricsInstance() {
        final Metrics.Factory metricsFactory = (Metrics.Factory)this.injector.getSingleton(com.google.inject.Injector.class).getInstance((Class)Metrics.Factory.class);
        return metricsFactory.make(this.pluginInstance, 10606);
    }
    
    @Override
    public boolean isPluginEnabled(final String pluginName) {
        return this.proxy.getPluginManager().getPlugin(pluginName).isPresent();
    }
    
    @Override
    public InputStream getResource(final String resource) {
        return this.getClass().getClassLoader().getResourceAsStream(resource);
    }
    
    @Override
    public void runAsync(final Runnable runnable) {
        this.proxy.getScheduler().buildTask((Object)this.pluginInstance, runnable).schedule();
    }
    
    @Override
    public void runRepeatAsync(final Runnable runnable, final int delay, final int interval, final TimeUnit timeUnit) {
        this.proxy.getScheduler().buildTask((Object)this.pluginInstance, runnable).delay((long)delay, timeUnit).repeat((long)interval, timeUnit).schedule();
    }
    
    @Override
    public void extendLifeTime(final PluginContainer plugin, final Object object) {
        this.proxy.getEventManager().register((Object)plugin, (Class)ProxyShutdownEvent.class, PostOrder.LAST, (EventHandler)new ForceAliveListener(object));
    }
    
    @Override
    public boolean supportsDefaultPermissions() {
        return true;
    }
    
    @Override
    public String getPlatformVersion() {
        return this.proxy.getVersion().getVersion();
    }
    
    @Override
    public String getPlatformName() {
        return this.proxy.getVersion().getName();
    }
    
    @Override
    public String getPlatformVendor() {
        return this.proxy.getVersion().getVendor();
    }
    
    @Override
    public Platform getPlatform() {
        return Platform.VELOCITY;
    }
    
    @Override
    public List<PluginInfo> getPlugins() {
        return this.proxy.getPluginManager().getPlugins().stream().map(p -> new PluginInfo(p.getInstance().isPresent(), p.getDescription().getName().orElseGet(() -> p.getDescription().getId()), p.getDescription().getVersion().orElse("Unknown"), "N/A", p.getDescription().getAuthors().toArray(new String[0]))).collect((Collector<? super Object, ?, List<PluginInfo>>)Collectors.toList());
    }
    
    @Override
    public Optional<SkinProperty> getSkinProperty(final SRPlayer player) {
        final List<GameProfile.Property> prop = player.getAs(Player.class).getGameProfileProperties();
        return prop.stream().filter(p -> p.getName().equals("textures")).map(p -> SkinProperty.of(p.getValue(), p.getSignature())).findFirst();
    }
    
    @Override
    public Collection<SRPlayer> getOnlinePlayers() {
        final WrapperVelocity wrapper = this.injector.getSingleton(WrapperVelocity.class);
        final Stream stream = this.proxy.getAllPlayers().stream();
        final WrapperVelocity obj = wrapper;
        Objects.requireNonNull(obj);
        return (Collection<SRPlayer>)stream.map(obj::player).collect(Collectors.toList());
    }
    
    @Override
    public SRCommandSender convertPlatformSender(final CommandSource sender) {
        return this.injector.getSingleton(WrapperVelocity.class).commandSender(sender);
    }
    
    @Override
    public Class<CommandSource> getPlatformSenderClass() {
        return CommandSource.class;
    }
    
    @Override
    public Optional<SRProxyPlayer> getPlayer(final String name) {
        final Optional player = this.proxy.getPlayer(name);
        final WrapperVelocity obj = this.injector.getSingleton(WrapperVelocity.class);
        Objects.requireNonNull(obj);
        return player.map(obj::player);
    }
    
    @Override
    public void registerCommand(final SRRegisterPayload<CommandSource> payload) {
        final CommandMeta meta = this.proxy.getCommandManager().metaBuilder(payload.meta().rootName()).plugin((Object)this.pluginInstance).aliases(payload.meta().aliases()).build();
        final WrapperVelocity wrapper = this.injector.getSingleton(WrapperVelocity.class);
        this.proxy.getCommandManager().register(meta, (Command)new RawCommand() {
            public void execute(final RawCommand.Invocation invocation) {
                payload.executor().execute(wrapper.commandSender(invocation.source()), CommandUtils.joinCommand(invocation.alias(), (String)invocation.arguments(), false));
            }
            
            public CompletableFuture<List<String>> suggestAsync(final RawCommand.Invocation invocation) {
                return payload.executor().tabComplete(wrapper.commandSender(invocation.source()), CommandUtils.joinCommand(invocation.alias(), (String)invocation.arguments(), true));
            }
            
            public boolean hasPermission(final RawCommand.Invocation invocation) {
                return payload.executor().hasPermission(wrapper.commandSender(invocation.source()));
            }
        });
    }
    
    public Injector injector() {
        return this.injector;
    }
    
    public SRVelocityBootstrap pluginInstance() {
        return this.pluginInstance;
    }
    
    public ProxyServer proxy() {
        return this.proxy;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SRVelocityAdapter)) {
            return false;
        }
        final SRVelocityAdapter srVelocityAdapter = (SRVelocityAdapter)o;
        return Objects.equals(this.injector, srVelocityAdapter.injector) && Objects.equals(this.pluginInstance, srVelocityAdapter.pluginInstance) && Objects.equals(this.proxy, srVelocityAdapter.proxy);
    }
    
    @Override
    public int hashCode() {
        return ((0 * 31 + Objects.hashCode(this.injector)) * 31 + Objects.hashCode(this.pluginInstance)) * 31 + Objects.hashCode(this.proxy);
    }
    
    @Override
    public String toString() {
        return String.format("%s[injector=%s, pluginInstance=%s, proxy=%s]", this.getClass().getSimpleName(), Objects.toString(this.injector), Objects.toString(this.pluginInstance), Objects.toString(this.proxy));
    }
}
