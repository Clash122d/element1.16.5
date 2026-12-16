// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.warps;

import java.util.UUID;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.__libraries__.litecommands.schematic.Schematic;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.bukkit.command.CommandSender;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;
import ru.elementcraft.warps.repository.entity.WarpData;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.tools.BukkitOnlyPlayerContextual;
import ru.elementcraft.commons.__libraries__.litecommands.contextual.Contextual;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.warps.commands.WarpMyListCommand;
import ru.elementcraft.warps.commands.WarpCommand;
import ru.elementcraft.warps.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.warps.commands.ListWarpCommand;
import ru.elementcraft.warps.commands.InfoWarpCommand;
import ru.elementcraft.warps.commands.argument.WarpDataArgument;
import ru.elementcraft.warps.commands.DelWarpCommand;
import ru.elementcraft.warps.commands.SetWarpCommand;
import ru.elementcraft.warps.repository.WarpRepository;
import org.bukkit.Server;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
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
                                                   \u0002\b\u0004\u0018\u0000 \b2\u00020\u0001:\u0003\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006	""" }, d2 = { "Lru/elementcraft/warps/Main;", "Lru/elementcraft/commons/paper/PaperPlugin;", "<init>", "()V", "createBootstrap", "Lru/elementcraft/commons/universal/bootstrap/Bootstrap;", "PluginEntryPoint", "API", "Companion", "element-warps" })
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
    
    @Singleton
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000`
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
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0006
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001Bo\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	\u0012\u0006\u0010
                                                       \u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010 \u001a\u00020!H\u0016J\b\u0010"\u001a\u00020!H\u0016J\b\u0010#\u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\b\u001a\u00020	X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010
                                                       \u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010\u001d\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006$""" }, d2 = { "Lru/elementcraft/warps/Main$PluginEntryPoint;", "Lru/elementcraft/commons/universal/bootstrap/EntryPoint;", "server", "Lorg/bukkit/Server;", "plugin", "Lorg/bukkit/plugin/Plugin;", "warpRepository", "Lru/elementcraft/warps/repository/WarpRepository;", "setWarpCommand", "Lru/elementcraft/warps/commands/SetWarpCommand;", "delWarpCommand", "Lru/elementcraft/warps/commands/DelWarpCommand;", "warpDataArgument", "Lru/elementcraft/warps/commands/argument/WarpDataArgument;", "infoWarpCommand", "Lru/elementcraft/warps/commands/InfoWarpCommand;", "listWarpCommand", "Lru/elementcraft/warps/commands/ListWarpCommand;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/warps/configuration/Configuration;", "warpCommand", "Lru/elementcraft/warps/commands/WarpCommand;", "warpMyListCommand", "Lru/elementcraft/warps/commands/WarpMyListCommand;", "api", "Lru/elementcraft/warps/Main$API;", "<init>", "(Lorg/bukkit/Server;Lorg/bukkit/plugin/Plugin;Lru/elementcraft/warps/repository/WarpRepository;Lru/elementcraft/warps/commands/SetWarpCommand;Lru/elementcraft/warps/commands/DelWarpCommand;Lru/elementcraft/warps/commands/argument/WarpDataArgument;Lru/elementcraft/warps/commands/InfoWarpCommand;Lru/elementcraft/warps/commands/ListWarpCommand;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/warps/commands/WarpCommand;Lru/elementcraft/warps/commands/WarpMyListCommand;Lru/elementcraft/warps/Main$API;)V", "config", "getConfig", "()Lru/elementcraft/warps/configuration/Configuration;", "enable", "", "disable", "registerCommands", "element-warps" })
    public static final class PluginEntryPoint implements EntryPoint
    {
        @NotNull
        private final Server server;
        @NotNull
        private final Plugin plugin;
        @NotNull
        private final WarpRepository warpRepository;
        @NotNull
        private final SetWarpCommand setWarpCommand;
        @NotNull
        private final DelWarpCommand delWarpCommand;
        @NotNull
        private final WarpDataArgument warpDataArgument;
        @NotNull
        private final InfoWarpCommand infoWarpCommand;
        @NotNull
        private final ListWarpCommand listWarpCommand;
        @NotNull
        private final ConfigurationProvider<Configuration> configurationProvider;
        @NotNull
        private final WarpCommand warpCommand;
        @NotNull
        private final WarpMyListCommand warpMyListCommand;
        @NotNull
        private final API api;
        
        @Inject
        public PluginEntryPoint(@NotNull final Server server, @NotNull final Plugin plugin, @NotNull final WarpRepository warpRepository, @NotNull final SetWarpCommand setWarpCommand, @NotNull final DelWarpCommand delWarpCommand, @NotNull final WarpDataArgument warpDataArgument, @NotNull final InfoWarpCommand infoWarpCommand, @NotNull final ListWarpCommand listWarpCommand, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final WarpCommand warpCommand, @NotNull final WarpMyListCommand warpMyListCommand, @NotNull final API api) {
            Intrinsics.checkNotNullParameter((Object)server, "server");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)warpRepository, "warpRepository");
            Intrinsics.checkNotNullParameter((Object)setWarpCommand, "setWarpCommand");
            Intrinsics.checkNotNullParameter((Object)delWarpCommand, "delWarpCommand");
            Intrinsics.checkNotNullParameter((Object)warpDataArgument, "warpDataArgument");
            Intrinsics.checkNotNullParameter((Object)infoWarpCommand, "infoWarpCommand");
            Intrinsics.checkNotNullParameter((Object)listWarpCommand, "listWarpCommand");
            Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
            Intrinsics.checkNotNullParameter((Object)warpCommand, "warpCommand");
            Intrinsics.checkNotNullParameter((Object)warpMyListCommand, "warpMyListCommand");
            Intrinsics.checkNotNullParameter((Object)api, "api");
            this.server = server;
            this.plugin = plugin;
            this.warpRepository = warpRepository;
            this.setWarpCommand = setWarpCommand;
            this.delWarpCommand = delWarpCommand;
            this.warpDataArgument = warpDataArgument;
            this.infoWarpCommand = infoWarpCommand;
            this.listWarpCommand = listWarpCommand;
            this.configurationProvider = configurationProvider;
            this.warpCommand = warpCommand;
            this.warpMyListCommand = warpMyListCommand;
            this.api = api;
        }
        
        private final Configuration getConfig() {
            return (Configuration)this.configurationProvider.get();
        }
        
        public void enable() {
            Main.Companion.setApi(this.api);
            this.warpRepository.setup();
            this.registerCommands();
        }
        
        public void disable() {
            this.warpRepository.destroy();
        }
        
        private final void registerCommands() {
            LiteBukkitFactory.builder(this.server, this.plugin.getName()).commandInstance(new Object[] { this.setWarpCommand, this.delWarpCommand, this.infoWarpCommand, this.listWarpCommand, this.warpCommand, this.warpMyListCommand }).contextualBind((Class)Player.class, (Contextual)new BukkitOnlyPlayerContextual((Object)"&c\u042d\u0442\u0430 \u043a\u043e\u043c\u0430\u043d\u0434\u0430 \u0442\u043e\u043b\u044c\u043a\u043e \u0434\u043b\u044f \u0438\u0433\u0440\u043e\u043a\u043e\u0432")).argument((Class)WarpData.class, (OneArgument)this.warpDataArgument).resultHandler((Class)ComponentLike.class, PluginEntryPoint::registerCommands$lambda$0).permissionHandler(PluginEntryPoint::registerCommands$lambda$1).invalidUsageHandler(PluginEntryPoint::registerCommands$lambda$3).register();
        }
        
        private static final void registerCommands$lambda$0(final CommandSender sender, final LiteInvocation <unused var>, final ComponentLike component) {
            sender.sendMessage(component);
        }
        
        private static final void registerCommands$lambda$1(final PluginEntryPoint this$0, final CommandSender sender, final LiteInvocation <unused var>, final RequiredPermissions <unused var>) {
            sender.sendMessage((ComponentLike)this$0.getConfig().getMessageNoPermission());
        }
        
        private static final void registerCommands$lambda$3(final PluginEntryPoint this$0, final CommandSender sender, final LiteInvocation invocation, final Schematic schematic) {
            final ComponentWrapper componentWrapper = this$0.getConfig().getCommandUsages().get(invocation.name());
            if (componentWrapper == null) {
                final PluginEntryPoint $this$registerCommands_u24lambda_u243_u24lambda_u242 = this$0;
                final int n = 0;
                sender.sendMessage(schematic.first());
                return;
            }
            final ComponentWrapper usage = componentWrapper;
            sender.sendMessage((ComponentLike)usage);
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u001e
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0004
                                                       \u0002\u0010	
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010	\u001a\u00020
                                                       R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006\u000b""" }, d2 = { "Lru/elementcraft/warps/Main$API;", "", "warpRepository", "Lru/elementcraft/warps/repository/WarpRepository;", "<init>", "(Lru/elementcraft/warps/repository/WarpRepository;)V", "getWarpsRepository", "getWarpsCount", "", "playerUUID", "Ljava/util/UUID;", "element-warps" })
    public static final class API
    {
        @NotNull
        private final WarpRepository warpRepository;
        
        @Inject
        public API(@NotNull final WarpRepository warpRepository) {
            Intrinsics.checkNotNullParameter((Object)warpRepository, "warpRepository");
            this.warpRepository = warpRepository;
        }
        
        @NotNull
        public final WarpRepository getWarpsRepository() {
            return this.warpRepository;
        }
        
        public final long getWarpsCount(@NotNull final UUID playerUUID) {
            Intrinsics.checkNotNullParameter((Object)playerUUID, "playerUUID");
            return this.warpRepository.countWarpsByOwner(playerUUID);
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
                                                       """ }, d2 = { "Lru/elementcraft/warps/Main$Companion;", "", "<init>", "()V", "api", "Lru/elementcraft/warps/Main$API;", "getApi", "()Lru/elementcraft/warps/Main$API;", "setApi", "(Lru/elementcraft/warps/Main$API;)V", "element-warps" })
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
