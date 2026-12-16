// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.platform.bungeecord;

import net.md_5.bungee.api.event.PlayerDisconnectEvent;
import net.md_5.bungee.event.EventHandler;
import net.md_5.bungee.api.event.PostLoginEvent;
import net.skinsrestorer.shadow.kyori.adventure.platform.AudienceProvider;
import java.util.function.Function;
import net.skinsrestorer.shadow.kyori.adventure.translation.GlobalTranslator;
import net.skinsrestorer.shadow.kyori.adventure.identity.Identity;
import java.lang.reflect.Field;
import java.util.HashMap;
import net.skinsrestorer.shadow.kyori.adventure.text.serializer.bungeecord.BungeeComponentSerializer;
import net.skinsrestorer.shadow.google.gson.Gson;
import net.skinsrestorer.shadow.kyori.adventure.platform.facet.Knob;
import java.util.Locale;
import java.util.logging.Level;
import net.skinsrestorer.shadow.kyori.adventure.platform.facet.FacetAudience;
import net.skinsrestorer.shadow.kyori.adventure.text.flattener.ComponentFlattener;
import java.util.Collection;
import java.util.Collections;
import net.md_5.bungee.api.ProxyServer;
import net.skinsrestorer.shadow.kyori.adventure.audience.Audience;
import java.util.Iterator;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Listener;
import java.util.Objects;
import net.skinsrestorer.shadow.kyori.adventure.pointer.Pointered;
import net.skinsrestorer.shadow.kyori.adventure.text.renderer.ComponentRenderer;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.md_5.bungee.api.plugin.Plugin;
import java.util.Map;
import net.md_5.bungee.api.CommandSender;
import net.skinsrestorer.shadow.kyori.adventure.platform.facet.FacetAudienceProvider;

final class BungeeAudiencesImpl extends FacetAudienceProvider<CommandSender, BungeeAudience> implements BungeeAudiences
{
    private static final Map<String, BungeeAudiences> INSTANCES;
    private final Plugin plugin;
    private final Listener listener;
    
    @NotNull
    static BungeeAudiences instanceFor(@NotNull final Plugin plugin) {
        return builder(plugin).build();
    }
    
    @NotNull
    static Builder builder(@NotNull final Plugin plugin) {
        return new Builder(plugin);
    }
    
    BungeeAudiencesImpl(final Plugin plugin, @NotNull final ComponentRenderer<Pointered> componentRenderer) {
        super(componentRenderer);
        this.plugin = Objects.requireNonNull(plugin, "plugin");
        this.listener = new Listener();
        this.plugin.getProxy().getPluginManager().registerListener(this.plugin, (net.md_5.bungee.api.plugin.Listener)this.listener);
        final CommandSender console = this.plugin.getProxy().getConsole();
        ((FacetAudienceProvider<CommandSender, A>)this).addViewer(console);
        for (final ProxiedPlayer player : this.plugin.getProxy().getPlayers()) {
            ((FacetAudienceProvider<CommandSender, A>)this).addViewer((CommandSender)player);
        }
    }
    
    @NotNull
    @Override
    public Audience sender(@NotNull final CommandSender sender) {
        if (sender instanceof ProxiedPlayer) {
            return this.player((ProxiedPlayer)sender);
        }
        if (ProxyServer.getInstance().getConsole().equals(sender)) {
            return this.console();
        }
        return this.createAudience(Collections.singletonList(sender));
    }
    
    @NotNull
    @Override
    public Audience player(@NotNull final ProxiedPlayer player) {
        return this.player(player.getUniqueId());
    }
    
    @NotNull
    @Override
    protected BungeeAudience createAudience(@NotNull final Collection<CommandSender> viewers) {
        return new BungeeAudience(this, viewers);
    }
    
    @NotNull
    @Override
    public ComponentFlattener flattener() {
        return BungeeFacet.FLATTENER;
    }
    
    @Override
    public void close() {
        BungeeAudiencesImpl.INSTANCES.remove(this.plugin.getDescription().getName());
        this.plugin.getProxy().getPluginManager().unregisterListener((net.md_5.bungee.api.plugin.Listener)this.listener);
        super.close();
    }
    
    static {
        Knob.OUT = (message -> ProxyServer.getInstance().getLogger().log(Level.INFO, message));
        final Throwable error;
        Knob.ERR = ((message, error) -> ProxyServer.getInstance().getLogger().log(Level.WARNING, message, error));
        try {
            final Field gsonField = ProxyServer.getInstance().getClass().getDeclaredField("gson");
            gsonField.setAccessible(true);
            final Gson gson = (Gson)gsonField.get(ProxyServer.getInstance());
            BungeeComponentSerializer.inject(gson);
        }
        catch (final Throwable error) {
            Knob.logError(error, "Failed to inject ProxyServer gson", new Object[0]);
        }
        INSTANCES = Collections.synchronizedMap(new HashMap<String, BungeeAudiences>(4));
    }
    
    static final class Builder implements BungeeAudiences.Builder
    {
        @NotNull
        private final Plugin plugin;
        private ComponentRenderer<Pointered> componentRenderer;
        
        Builder(@NotNull final Plugin plugin) {
            this.plugin = Objects.requireNonNull(plugin, "plugin");
            ((AudienceProvider.Builder<AudienceProvider, AudienceProvider.Builder>)this).componentRenderer(ptr -> ptr.getOrDefault(Identity.LOCALE, BungeeAudiencesImpl.DEFAULT_LOCALE), (ComponentRenderer<Locale>)GlobalTranslator.renderer());
        }
        
        @NotNull
        @Override
        public Builder componentRenderer(@NotNull final ComponentRenderer<Pointered> componentRenderer) {
            this.componentRenderer = Objects.requireNonNull(componentRenderer, "component renderer");
            return this;
        }
        
        @Override
        public BungeeAudiences.Builder partition(@NotNull final Function<Pointered, ?> partitionFunction) {
            Objects.requireNonNull(partitionFunction, "partitionFunction");
            return this;
        }
        
        @NotNull
        @Override
        public BungeeAudiences build() {
            return BungeeAudiencesImpl.INSTANCES.computeIfAbsent(this.plugin.getDescription().getName(), name -> new BungeeAudiencesImpl(this.plugin, this.componentRenderer));
        }
    }
    
    public final class Listener implements net.md_5.bungee.api.plugin.Listener
    {
        @EventHandler(priority = Byte.MIN_VALUE)
        public void onLogin(final PostLoginEvent event) {
            ((FacetAudienceProvider<CommandSender, A>)BungeeAudiencesImpl.this).addViewer((CommandSender)event.getPlayer());
        }
        
        @EventHandler(priority = Byte.MAX_VALUE)
        public void onDisconnect(final PlayerDisconnectEvent event) {
            ((FacetAudienceProvider<CommandSender, A>)BungeeAudiencesImpl.this).removeViewer((CommandSender)event.getPlayer());
        }
    }
}
