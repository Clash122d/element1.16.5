// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.blockstocmd;

import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.text.StringsKt;
import org.bukkit.command.CommandSender;
import ru.elementcraft.blockstocmd.configuration.CommandConfiguration;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import ru.elementcraft.commons.paper.location.BlockLocation;
import java.util.Iterator;
import ru.elementcraft.blockstocmd.configuration.ClickableBlockConfiguration;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.player.PlayerInteractEvent;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Location;
import java.util.UUID;
import kotlin.Pair;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSet;
import ru.elementcraft.blockstocmd.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.Server;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import org.bukkit.event.Listener;
import ru.elementcraft.commons.universal.bootstrap.EntryPoint;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Modules;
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
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/blockstocmd/Main;", "Lru/elementcraft/commons/paper/PaperPlugin;", "<init>", "()V", "createBootstrap", "Lru/elementcraft/commons/universal/bootstrap/Bootstrap;", "PluginEntryPoint", "element-blocks-to-cmd" })
public final class Main extends PaperPlugin
{
    @NotNull
    protected Bootstrap createBootstrap() {
        return new Bootstrap(new Module[] { Modules.override(new Module[] { (Module)new EntryPointModule((Class)PluginEntryPoint.class), (Module)new PaperModule((Plugin)this) }).with(new Module[] { (Module)new Main$createBootstrap.Main$createBootstrap$1() }) });
    }
    
    @Singleton
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0004
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\b¢\u0006\u0004\b
                                                       \u0010\u000bJ\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u0018\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\bX\u0082\u0004¢\u0006\u0002
                                                       \u0000R9\u0010\f\u001a-\u0012$\u0012"\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010 \u0011*\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e0\u000e0\r¢\u0006\u0002\b\u0012X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010\u0013\u001a\u00020	8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006!""" }, d2 = { "Lru/elementcraft/blockstocmd/Main$PluginEntryPoint;", "Lru/elementcraft/commons/universal/bootstrap/EntryPoint;", "Lorg/bukkit/event/Listener;", "server", "Lorg/bukkit/Server;", "plugin", "Lorg/bukkit/plugin/Plugin;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/blockstocmd/configuration/Configuration;", "<init>", "(Lorg/bukkit/Server;Lorg/bukkit/plugin/Plugin;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "clicks", "Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectSet;", "Lkotlin/Pair;", "Ljava/util/UUID;", "Lorg/bukkit/Location;", "kotlin.jvm.PlatformType", "Lorg/jetbrains/annotations/NotNull;", "config", "getConfig", "()Lru/elementcraft/blockstocmd/configuration/Configuration;", "enable", "", "disable", "onClick", "event", "Lorg/bukkit/event/player/PlayerInteractEvent;", "execute", "player", "Lorg/bukkit/entity/Player;", "block", "Lru/elementcraft/blockstocmd/configuration/ClickableBlockConfiguration;", "element-blocks-to-cmd" })
    @SourceDebugExtension({ """
                            SMAP
                            Main.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 Main.kt
                            ru/elementcraft/blockstocmd/Main$PluginEntryPoint
                            + 2 fake.kt
                            kotlin/jvm/internal/FakeKt
                            + 3 _Collections.kt
                            kotlin/collections/CollectionsKt___CollectionsKt
                            *L
                            1#1,102:1
                            1#2:103
                            1863#3,2:104
                            1863#3,2:106
                            *S KotlinDebug
                            *F
                            + 1 Main.kt
                            ru/elementcraft/blockstocmd/Main$PluginEntryPoint
                            *L
                            91#1:104,2
                            98#1:106,2
                            *E
                            """ })
    public static final class PluginEntryPoint implements EntryPoint, Listener
    {
        @NotNull
        private final Server server;
        @NotNull
        private final Plugin plugin;
        @NotNull
        private final ConfigurationProvider<Configuration> configurationProvider;
        @NotNull
        private final ObjectSet<Pair<UUID, Location>> clicks;
        
        @Inject
        public PluginEntryPoint(@NotNull final Server server, @NotNull final Plugin plugin, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
            Intrinsics.checkNotNullParameter((Object)server, "server");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
            this.server = server;
            this.plugin = plugin;
            this.configurationProvider = configurationProvider;
            final ObjectSet create = FastSet.objects.create();
            Intrinsics.checkNotNullExpressionValue((Object)create, "create(...)");
            this.clicks = (ObjectSet<Pair<UUID, Location>>)create;
        }
        
        private final Configuration getConfig() {
            return (Configuration)this.configurationProvider.get();
        }
        
        public void enable() {
            this.getConfig();
            this.server.getPluginManager().registerEvents((Listener)this, this.plugin);
        }
        
        public void disable() {
        }
        
        @EventHandler
        public final void onClick(@NotNull final PlayerInteractEvent event) {
            Intrinsics.checkNotNullParameter((Object)event, "event");
            if (event.getHand() != EquipmentSlot.HAND) {
                return;
            }
            if (!event.hasBlock()) {
                return;
            }
            while (true) {
                for (final Object next : this.getConfig().getBlocks()) {
                    final ClickableBlockConfiguration it = (ClickableBlockConfiguration)next;
                    final int n = 0;
                    final BlockLocation location = it.getLocation();
                    final Block clickedBlock = event.getClickedBlock();
                    if (Intrinsics.areEqual((Object)location, (Object)((clickedBlock != null) ? clickedBlock.getLocation() : null))) {
                        final ClickableBlockConfiguration clickableBlockConfiguration = (ClickableBlockConfiguration)next;
                        final ClickableBlockConfiguration clickableBlockConfiguration2 = clickableBlockConfiguration;
                        if (clickableBlockConfiguration2 != null) {
                            final ClickableBlockConfiguration it2 = clickableBlockConfiguration2;
                            final int n2 = 0;
                            final Player player = event.getPlayer();
                            Intrinsics.checkNotNullExpressionValue((Object)player, "getPlayer(...)");
                            this.execute(player, it2);
                        }
                        return;
                    }
                }
                final ClickableBlockConfiguration clickableBlockConfiguration = null;
                continue;
            }
        }
        
        private final void execute(final Player player, final ClickableBlockConfiguration block) {
            if (block.getClickableJustOnce()) {
                final Pair click = new Pair((Object)player.getUniqueId(), (Object)block.getLocation());
                if (!this.clicks.add((Object)click)) {
                    player.sendMessage((ComponentLike)this.getConfig().getMessages().getAlreadyClicked());
                    return;
                }
            }
            Iterable $this$forEach$iv = block.getCommands();
            int $i$f$forEach = 0;
            for (final Object element$iv : $this$forEach$iv) {
                final CommandConfiguration it = (CommandConfiguration)element$iv;
                final int n = 0;
                final Server server = this.server;
                Object consoleSender;
                if (it.getRunAsConsole()) {
                    Intrinsics.checkNotNullExpressionValue(consoleSender = this.server.getConsoleSender(), "getConsoleSender(...)");
                }
                else {
                    consoleSender = player;
                }
                final CommandSender commandSender = (CommandSender)consoleSender;
                final String command = it.getCommand();
                final String s = "{player}";
                final String name = player.getName();
                Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
                server.dispatchCommand(commandSender, StringsKt.replace$default(command, s, name, false, 4, (Object)null));
            }
            $this$forEach$iv = block.getMessages();
            $i$f$forEach = 0;
            for (final Object element$iv : $this$forEach$iv) {
                final ComponentWrapper it2 = (ComponentWrapper)element$iv;
                final int n2 = 0;
                player.sendMessage((ComponentLike)it2);
            }
        }
    }
}
