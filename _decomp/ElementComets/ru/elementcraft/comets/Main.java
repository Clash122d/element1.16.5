// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets;

import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.tools.BukkitOnlyPlayerContextual;
import ru.elementcraft.commons.__libraries__.litecommands.contextual.Contextual;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import ru.elementcraft.comets.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.comets.service.RegionBlockingService;
import org.bukkit.Server;
import java.util.Timer;
import ru.elementcraft.comets.watcher.CometWatcher;
import ru.elementcraft.comets.regeneration.WorldRegenerationService;
import ru.elementcraft.comets.service.CometSpawnScheduler;
import ru.elementcraft.comets.commands.CometCommand;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import ru.elementcraft.commons.universal.bootstrap.EntryPoint;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Modules;
import ru.elementcraft.commons.paper.modules.CommonsPaperAssistedInjectModule;
import ru.elementcraft.commons.universal.bootstrap.modules.AssistedInjectModule;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.comets.factory.assisted.simple.CometFactory;
import ru.elementcraft.commons.paper.modules.PaperModule;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.commons.universal.bootstrap.modules.EntryPointModule;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import ru.elementcraft.commons.universal.bootstrap.Bootstrap;
import kotlin.Metadata;
import ru.elementcraft.commons.paper.PaperPlugin;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0014
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/comets/Main;", "Lru/elementcraft/commons/paper/PaperPlugin;", "<init>", "()V", "createBootstrap", "Lru/elementcraft/commons/universal/bootstrap/Bootstrap;", "PluginEntryPoint", "element-comets" })
public final class Main extends PaperPlugin
{
    @NotNull
    protected Bootstrap createBootstrap() {
        final Module[] array = { null };
        final int n = 0;
        final Module[] array3;
        final Module[] array2 = array3 = new Module[] { (Module)new EntryPointModule((Class)PluginEntryPoint.class), (Module)new PaperModule((Plugin)this), null, null };
        final int n2 = 2;
        final String packageName = CometFactory.class.getPackageName();
        Intrinsics.checkNotNullExpressionValue((Object)packageName, "getPackageName(...)");
        final ClassLoader classLoader = this.getClassLoader();
        Intrinsics.checkNotNullExpressionValue((Object)classLoader, "getClassLoader(...)");
        array3[n2] = (Module)new AssistedInjectModule(packageName, classLoader);
        array2[3] = (Module)new CommonsPaperAssistedInjectModule();
        array[n] = Modules.override(array2).with(new Module[] { (Module)new Main$createBootstrap.Main$createBootstrap$1() });
        return new Bootstrap(array);
    }
    
    @Singleton
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000N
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
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BW\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	\u0012\u0006\u0010
                                                       \u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001a\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\b\u001a\u00020	X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010
                                                       \u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006\u001b""" }, d2 = { "Lru/elementcraft/comets/Main$PluginEntryPoint;", "Lru/elementcraft/commons/universal/bootstrap/EntryPoint;", "cometCommand", "Lru/elementcraft/comets/commands/CometCommand;", "cometSpawnScheduler", "Lru/elementcraft/comets/service/CometSpawnScheduler;", "worldRegenerationService", "Lru/elementcraft/comets/regeneration/WorldRegenerationService;", "cometWatcher", "Lru/elementcraft/comets/watcher/CometWatcher;", "timer", "Ljava/util/Timer;", "server", "Lorg/bukkit/Server;", "regionBlockingService", "Lru/elementcraft/comets/service/RegionBlockingService;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/comets/configuration/Configuration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "<init>", "(Lru/elementcraft/comets/commands/CometCommand;Lru/elementcraft/comets/service/CometSpawnScheduler;Lru/elementcraft/comets/regeneration/WorldRegenerationService;Lru/elementcraft/comets/watcher/CometWatcher;Ljava/util/Timer;Lorg/bukkit/Server;Lru/elementcraft/comets/service/RegionBlockingService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;)V", "enable", "", "disable", "setupCommands", "element-comets" })
    public static final class PluginEntryPoint implements EntryPoint
    {
        @NotNull
        private final CometCommand cometCommand;
        @NotNull
        private final CometSpawnScheduler cometSpawnScheduler;
        @NotNull
        private final WorldRegenerationService worldRegenerationService;
        @NotNull
        private final CometWatcher cometWatcher;
        @NotNull
        private final Timer timer;
        @NotNull
        private final Server server;
        @NotNull
        private final RegionBlockingService regionBlockingService;
        @NotNull
        private final ConfigurationProvider<Configuration> configurationProvider;
        @NotNull
        private final Plugin plugin;
        
        @Inject
        public PluginEntryPoint(@NotNull final CometCommand cometCommand, @NotNull final CometSpawnScheduler cometSpawnScheduler, @NotNull final WorldRegenerationService worldRegenerationService, @NotNull final CometWatcher cometWatcher, @NotNull final Timer timer, @NotNull final Server server, @NotNull final RegionBlockingService regionBlockingService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Plugin plugin) {
            Intrinsics.checkNotNullParameter((Object)cometCommand, "cometCommand");
            Intrinsics.checkNotNullParameter((Object)cometSpawnScheduler, "cometSpawnScheduler");
            Intrinsics.checkNotNullParameter((Object)worldRegenerationService, "worldRegenerationService");
            Intrinsics.checkNotNullParameter((Object)cometWatcher, "cometWatcher");
            Intrinsics.checkNotNullParameter((Object)timer, "timer");
            Intrinsics.checkNotNullParameter((Object)server, "server");
            Intrinsics.checkNotNullParameter((Object)regionBlockingService, "regionBlockingService");
            Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            this.cometCommand = cometCommand;
            this.cometSpawnScheduler = cometSpawnScheduler;
            this.worldRegenerationService = worldRegenerationService;
            this.cometWatcher = cometWatcher;
            this.timer = timer;
            this.server = server;
            this.regionBlockingService = regionBlockingService;
            this.configurationProvider = configurationProvider;
            this.plugin = plugin;
        }
        
        public void enable() {
            this.cometSpawnScheduler.setup();
            this.cometSpawnScheduler.schedule();
            this.worldRegenerationService.enable();
            this.regionBlockingService.setup();
            this.setupCommands();
        }
        
        public void disable() {
            this.server.getScheduler().cancelTasks(this.plugin);
            this.cometSpawnScheduler.destroy();
            if (CometWatcher.CometState.getState() != CometWatcher.State.COMET_NOT_EXISTS) {
                this.cometWatcher.destroyComet();
            }
            this.worldRegenerationService.disable();
            this.timer.cancel();
        }
        
        private final void setupCommands() {
            LiteBukkitFactory.builder(this.server, this.plugin.getName()).contextualBind((Class)Player.class, (Contextual)new BukkitOnlyPlayerContextual((Object)"&c\u042d\u0442\u0430 \u043a\u043e\u043c\u0430\u043d\u0434\u0430 \u0442\u043e\u043b\u044c\u043a\u043e \u0434\u043b\u044f \u0438\u0433\u0440\u043e\u043a\u043e\u0432!")).permissionHandler(PluginEntryPoint::setupCommands$lambda$0).commandInstance(new Object[] { this.cometCommand }).register();
        }
        
        private static final void setupCommands$lambda$0(final PluginEntryPoint this$0, final CommandSender sender, final LiteInvocation <unused var>, final RequiredPermissions <unused var>) {
            sender.sendMessage((ComponentLike)((Configuration)this$0.configurationProvider.get()).getMessages().getNoPermission());
        }
    }
}
