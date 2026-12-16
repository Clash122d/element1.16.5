// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver;

import ru.elementcraft.commons.__libraries__.litecommands.bukkit.tools.BukkitPlayerArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.shopgiver.services.CustomItemService;
import ru.elementcraft.shopgiver.tasks.TotemUpdateTask;
import ru.elementcraft.shopgiver.listeners.UniqueItemListener;
import ru.elementcraft.shopgiver.listeners.TotemListener;
import ru.elementcraft.shopgiver.listeners.ScrollListener;
import ru.elementcraft.shopgiver.listeners.PlayerListener;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.SpiGUI;
import ru.elementcraft.shopgiver.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.shopgiver.commands.EsgCommand;
import org.bukkit.Server;
import org.bukkit.event.Listener;
import ru.elementcraft.commons.universal.bootstrap.EntryPoint;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Modules;
import ru.elementcraft.commons.paper.modules.PaperModule;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.commons.universal.bootstrap.modules.EntryPointModule;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import ru.elementcraft.commons.universal.bootstrap.Bootstrap;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.paper.PaperPlugin;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0014
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004\u0018\u0000 \b2\u00020\u0001:\u0003\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006	""" }, d2 = { "Lru/elementcraft/shopgiver/Main;", "Lru/elementcraft/commons/paper/PaperPlugin;", "<init>", "()V", "createBootstrap", "Lru/elementcraft/commons/universal/bootstrap/Bootstrap;", "PluginEntryPoint", "API", "Companion", "element-shop-giver" })
public final class Main extends PaperPlugin
{
    @NotNull
    public static final Companion Companion;
    public static API api;
    
    @NotNull
    protected Bootstrap createBootstrap() {
        return new Bootstrap(new Module[] { Modules.override(new Module[] { (Module)new EntryPointModule((Class)PluginEntryPoint.class), (Module)new PaperModule((Plugin)this) }).with(new Module[] { (Module)new Main$createBootstrap.Main$createBootstrap$1() }) });
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000b
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0006
                                                       \u0002\u0010\u0002
                                                       \u0000\u0018\u00002\u00020\u00012\u00020\u0002Bo\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010	\u001a\b\u0012\u0004\u0012\u00020\u000b0
                                                       \u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010!\u001a\u00020"H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010	\u001a\b\u0012\u0004\u0012\u00020\u000b0
                                                       X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010\u001e\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006#""" }, d2 = { "Lru/elementcraft/shopgiver/Main$PluginEntryPoint;", "Lru/elementcraft/commons/universal/bootstrap/EntryPoint;", "Lorg/bukkit/event/Listener;", "server", "Lorg/bukkit/Server;", "esgCommand", "Lru/elementcraft/shopgiver/commands/EsgCommand;", "plugin", "Lorg/bukkit/plugin/Plugin;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/shopgiver/configuration/Configuration;", "spiGUI", "Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/SpiGUI;", "playerListener", "Lru/elementcraft/shopgiver/listeners/PlayerListener;", "scrollListener", "Lru/elementcraft/shopgiver/listeners/ScrollListener;", "totemListener", "Lru/elementcraft/shopgiver/listeners/TotemListener;", "uniqueItemListener", "Lru/elementcraft/shopgiver/listeners/UniqueItemListener;", "totemUpdateTask", "Lru/elementcraft/shopgiver/tasks/TotemUpdateTask;", "customItemService", "Lru/elementcraft/shopgiver/services/CustomItemService;", "api", "Lru/elementcraft/shopgiver/Main$API;", "<init>", "(Lorg/bukkit/Server;Lru/elementcraft/shopgiver/commands/EsgCommand;Lorg/bukkit/plugin/Plugin;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lcom/samjakob/spigui/SpiGUI;Lru/elementcraft/shopgiver/listeners/PlayerListener;Lru/elementcraft/shopgiver/listeners/ScrollListener;Lru/elementcraft/shopgiver/listeners/TotemListener;Lru/elementcraft/shopgiver/listeners/UniqueItemListener;Lru/elementcraft/shopgiver/tasks/TotemUpdateTask;Lru/elementcraft/shopgiver/services/CustomItemService;Lru/elementcraft/shopgiver/Main$API;)V", "config", "getConfig", "()Lru/elementcraft/shopgiver/configuration/Configuration;", "enable", "", "element-shop-giver" })
    public static final class PluginEntryPoint implements EntryPoint, Listener
    {
        @NotNull
        private final Server server;
        @NotNull
        private final EsgCommand esgCommand;
        @NotNull
        private final Plugin plugin;
        @NotNull
        private final ConfigurationProvider<Configuration> configurationProvider;
        @NotNull
        private final SpiGUI spiGUI;
        @NotNull
        private final PlayerListener playerListener;
        @NotNull
        private final ScrollListener scrollListener;
        @NotNull
        private final TotemListener totemListener;
        @NotNull
        private final UniqueItemListener uniqueItemListener;
        @NotNull
        private final TotemUpdateTask totemUpdateTask;
        @NotNull
        private final CustomItemService customItemService;
        @NotNull
        private final API api;
        
        @Inject
        public PluginEntryPoint(@NotNull final Server server, @NotNull final EsgCommand esgCommand, @NotNull final Plugin plugin, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final SpiGUI spiGUI, @NotNull final PlayerListener playerListener, @NotNull final ScrollListener scrollListener, @NotNull final TotemListener totemListener, @NotNull final UniqueItemListener uniqueItemListener, @NotNull final TotemUpdateTask totemUpdateTask, @NotNull final CustomItemService customItemService, @NotNull final API api) {
            Intrinsics.checkNotNullParameter((Object)server, "server");
            Intrinsics.checkNotNullParameter((Object)esgCommand, "esgCommand");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
            Intrinsics.checkNotNullParameter((Object)spiGUI, "spiGUI");
            Intrinsics.checkNotNullParameter((Object)playerListener, "playerListener");
            Intrinsics.checkNotNullParameter((Object)scrollListener, "scrollListener");
            Intrinsics.checkNotNullParameter((Object)totemListener, "totemListener");
            Intrinsics.checkNotNullParameter((Object)uniqueItemListener, "uniqueItemListener");
            Intrinsics.checkNotNullParameter((Object)totemUpdateTask, "totemUpdateTask");
            Intrinsics.checkNotNullParameter((Object)customItemService, "customItemService");
            Intrinsics.checkNotNullParameter((Object)api, "api");
            this.server = server;
            this.esgCommand = esgCommand;
            this.plugin = plugin;
            this.configurationProvider = configurationProvider;
            this.spiGUI = spiGUI;
            this.playerListener = playerListener;
            this.scrollListener = scrollListener;
            this.totemListener = totemListener;
            this.uniqueItemListener = uniqueItemListener;
            this.totemUpdateTask = totemUpdateTask;
            this.customItemService = customItemService;
            this.api = api;
        }
        
        private final Configuration getConfig() {
            return (Configuration)this.configurationProvider.get();
        }
        
        public void enable() {
            Main.Companion.setApi(this.api);
            this.getConfig();
            this.server.getPluginManager().registerEvents((Listener)this.playerListener, this.plugin);
            this.server.getPluginManager().registerEvents((Listener)this.scrollListener, this.plugin);
            this.server.getPluginManager().registerEvents((Listener)this.totemListener, this.plugin);
            this.server.getPluginManager().registerEvents((Listener)this.uniqueItemListener, this.plugin);
            this.totemUpdateTask.runTaskTimer(this.plugin, 20L, 20L);
            LiteBukkitFactory.builder(this.server, this.plugin.getName()).commandInstance(new Object[] { this.esgCommand }).argument((Class)Player.class, (OneArgument)new BukkitPlayerArgument(this.server, (Object)"\u0418\u0433\u0440\u043e\u043a \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d")).register();
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u001c
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b	\u0010
                                                       R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000b\u0010\f¨\u0006""" }, d2 = { "Lru/elementcraft/shopgiver/Main$API;", "", "customItemService", "Lru/elementcraft/shopgiver/services/CustomItemService;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/shopgiver/configuration/Configuration;", "<init>", "(Lru/elementcraft/shopgiver/services/CustomItemService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "getCustomItemService", "()Lru/elementcraft/shopgiver/services/CustomItemService;", "getConfigurationProvider", "()Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "element-shop-giver" })
    public static final class API
    {
        @NotNull
        private final CustomItemService customItemService;
        @NotNull
        private final ConfigurationProvider<Configuration> configurationProvider;
        
        @Inject
        public API(@NotNull final CustomItemService customItemService, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
            Intrinsics.checkNotNullParameter((Object)customItemService, "customItemService");
            Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
            this.customItemService = customItemService;
            this.configurationProvider = configurationProvider;
        }
        
        @NotNull
        public final CustomItemService getCustomItemService() {
            return this.customItemService;
        }
        
        @NotNull
        public final ConfigurationProvider<Configuration> getConfigurationProvider() {
            return this.configurationProvider;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0014
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e
                                                       \u0000\u001a\u0004\b\u0006\u0010\u0007"\u0004\b\b\u0010	¨\u0006
                                                       """ }, d2 = { "Lru/elementcraft/shopgiver/Main$Companion;", "", "<init>", "()V", "api", "Lru/elementcraft/shopgiver/Main$API;", "getApi", "()Lru/elementcraft/shopgiver/Main$API;", "setApi", "(Lru/elementcraft/shopgiver/Main$API;)V", "element-shop-giver" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final API getApi() {
            final API api = Main.api;
            if (api != null) {
                return api;
            }
            Intrinsics.throwUninitializedPropertyAccessException("api");
            return null;
        }
        
        public final void setApi(@NotNull final API <set-?>) {
            Intrinsics.checkNotNullParameter((Object)<set-?>, "<set-?>");
            Main.api = <set-?>;
        }
    }
}
