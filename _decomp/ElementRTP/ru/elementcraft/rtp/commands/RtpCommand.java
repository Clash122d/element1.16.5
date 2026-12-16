// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.rtp.commands;

import java.util.function.BiConsumer;
import kotlin.jvm.functions.Function2;
import kotlin.Unit;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import org.bukkit.block.BlockFace;
import java.util.NoSuchElementException;
import kotlin.ranges.RangesKt;
import kotlin.collections.ArraysKt;
import java.util.List;
import org.bukkit.block.Block;
import kotlin.collections.CollectionsKt;
import kotlin.random.Random;
import java.util.Collection;
import ru.elementcraft.commons.universal.util.IntRange;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.ParticleData;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleEffect;
import org.bukkit.util.Vector;
import org.bukkit.Sound;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.DurationFormat;
import net.kyori.adventure.text.Component;
import org.bukkit.event.Event;
import ru.elementcraft.rtp.events.PlayerRTPEvent;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.DurationFormats;
import ru.elementcraft.commons.universal.ExtensionsKt;
import java.time.temporal.ChronoUnit;
import org.bukkit.Location;
import kotlin.jvm.functions.Function0;
import ru.elementcraft.rtp.configuration.WorldRanges;
import ru.elementcraft.commons.paper.configuration.PaperCommonsConfigurationProvider;
import ru.elementcraft.commons.paper.configuration.PaperCommonsConfiguration;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.Bukkit;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import java.time.Duration;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.rtp.RTPType;
import org.bukkit.entity.Player;
import org.bukkit.World;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSet;
import kotlin.Lazy;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.commons.paper.concurrent.BukkitThread;
import org.slf4j.Logger;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.bukkit.Server;
import ru.elementcraft.commons.paper.world.BukkitTaskManager;
import ru.elementcraft.rtp.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.rtp.service.CooldownService;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;

@Route(name = "rtp")
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000¸\u0001
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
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
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001BO\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u001a\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020)2\b\b\u0001\u0010*\u001a\u00020+H\u0007J\u0010\u0010,\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u0010\u0010-\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u001a\u0010.\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\b\u0001\u0010.\u001a\u00020\u0016H\u0007J\u000e\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u001dJl\u00102\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u0010.\u001a\u00020\u00162\b\b\u0002\u00107\u001a\u0002002\u000e\u00108\u001a
                                                   \u0012\u0006\u0012\u0004\u0018\u00010:092\u0014\b\u0002\u0010;\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u0002000<2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020>0<H\u0002J \u0010?\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010@\u001a\u00020:2\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010C\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020GH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00168BX\u0082\u0084\u0002¢\u0006\f
                                                   \u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R!\u0010\u001b\u001a\u0015\u0012\f\u0012
                                                    \u001e*\u0004\u0018\u00010\u001d0\u001d0\u001c¢\u0006\u0002\b\u001fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010 \u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010"¨\u0006H""" }, d2 = { "Lru/elementcraft/rtp/commands/RtpCommand;", "", "cooldownService", "Lru/elementcraft/rtp/service/CooldownService;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/rtp/configuration/Configuration;", "bukkitTaskManager", "Lru/elementcraft/commons/paper/world/BukkitTaskManager;", "server", "Lorg/bukkit/Server;", "worldGuardPlugin", "Lcom/sk89q/worldguard/bukkit/WorldGuardPlugin;", "logger", "Lorg/slf4j/Logger;", "bukkitThread", "Lru/elementcraft/commons/paper/concurrent/BukkitThread;", "plugin", "Lorg/bukkit/plugin/Plugin;", "<init>", "(Lru/elementcraft/rtp/service/CooldownService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/paper/world/BukkitTaskManager;Lorg/bukkit/Server;Lcom/sk89q/worldguard/bukkit/WorldGuardPlugin;Lorg/slf4j/Logger;Lru/elementcraft/commons/paper/concurrent/BukkitThread;Lorg/bukkit/plugin/Plugin;)V", "mainWorld", "Lorg/bukkit/World;", "getMainWorld", "()Lorg/bukkit/World;", "mainWorld$delegate", "Lkotlin/Lazy;", "pendingTeleports", "Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectSet;", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "Lorg/jetbrains/annotations/NotNull;", "config", "getConfig", "()Lru/elementcraft/rtp/configuration/Configuration;", "def", "", "player", "Lorg/bukkit/entity/Player;", "portal", "sender", "Lorg/bukkit/command/CommandSender;", "playerName", "", "far", "near", "world", "hasPendingTeleport", "", "playerUUID", "makeRtp", "rtpType", "Lru/elementcraft/rtp/RTPType;", "cooldown", "Ljava/time/Duration;", "bypassTeleportHandler", "generator", "Lkotlin/Function0;", "Lorg/bukkit/Location;", "validator", "Lkotlin/Function1;", "message", "Lnet/kyori/adventure/text/ComponentLike;", "playSound", "location", "sound", "Lorg/bukkit/Sound;", "spawnParticle", "getVecCircle", "Lorg/bukkit/util/Vector;", "index", "", "element-rtp" })
@SourceDebugExtension({ """
                        SMAP
                        RtpCommand.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 RtpCommand.kt
                        ru/elementcraft/rtp/commands/RtpCommand
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 3 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,329:1
                        774#2:330
                        865#2:331
                        1755#2,3:332
                        1755#2,3:335
                        866#2:338
                        1863#2,2:339
                        1755#2,3:341
                        1755#2,3:344
                        1#3:347
                        *S KotlinDebug
                        *F
                        + 1 RtpCommand.kt
                        ru/elementcraft/rtp/commands/RtpCommand
                        *L
                        111#1:330
                        111#1:331
                        114#1:332,3
                        115#1:335,3
                        111#1:338
                        313#1:339,2
                        123#1:341,3
                        124#1:344,3
                        *E
                        """ })
public final class RtpCommand
{
    @NotNull
    private final CooldownService cooldownService;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final BukkitTaskManager bukkitTaskManager;
    @NotNull
    private final Server server;
    @NotNull
    private final WorldGuardPlugin worldGuardPlugin;
    @NotNull
    private final Logger logger;
    @NotNull
    private final BukkitThread bukkitThread;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Lazy mainWorld$delegate;
    @NotNull
    private final ObjectSet<UUID> pendingTeleports;
    
    @Inject
    public RtpCommand(@NotNull final CooldownService cooldownService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final BukkitTaskManager bukkitTaskManager, @NotNull final Server server, @NotNull final WorldGuardPlugin worldGuardPlugin, @NotNull final Logger logger, @NotNull final BukkitThread bukkitThread, @NotNull final Plugin plugin) {
        Intrinsics.checkNotNullParameter((Object)cooldownService, "cooldownService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)bukkitTaskManager, "bukkitTaskManager");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)worldGuardPlugin, "worldGuardPlugin");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)bukkitThread, "bukkitThread");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        this.cooldownService = cooldownService;
        this.configurationProvider = configurationProvider;
        this.bukkitTaskManager = bukkitTaskManager;
        this.server = server;
        this.worldGuardPlugin = worldGuardPlugin;
        this.logger = logger;
        this.bukkitThread = bukkitThread;
        this.plugin = plugin;
        this.mainWorld$delegate = LazyKt.lazy(RtpCommand::mainWorld_delegate$lambda$0);
        final ObjectSet build = FastSet.objects.builder((Class)UUID.class).threadsafe().build();
        Intrinsics.checkNotNullExpressionValue((Object)build, "build(...)");
        this.pendingTeleports = (ObjectSet<UUID>)build;
    }
    
    private final World getMainWorld() {
        return (World)this.mainWorld$delegate.getValue();
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    @Permission({ "ElementRTP.rtpdef" })
    @Async
    @Execute(max = 0)
    public final void def(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final RTPType def = RTPType.DEF;
        final Duration cooldown = this.getConfig().getRtps().getDef().getCooldown();
        final World mainWorld = this.getMainWorld();
        Intrinsics.checkNotNull((Object)mainWorld);
        makeRtp$default(this, player, def, cooldown, mainWorld, false, RtpCommand::def$lambda$1, null, RtpCommand::def$lambda$2, 64, null);
    }
    
    @Permission({ "ElementRTP.admin" })
    @Async
    @Execute(route = "portal")
    public final void portal(@NotNull final CommandSender sender, @Arg @NotNull final String playerName) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
        final Player player = Bukkit.getPlayer(playerName);
        if (player != null) {
            final Player $this$portal_u24lambda_u245 = player;
            final int n = 0;
            final Player player2 = $this$portal_u24lambda_u245;
            final RTPType portal = RTPType.PORTAL;
            final Duration cooldown = this.getConfig().getRtps().getPortal().getCooldown();
            final World mainWorld = this.getMainWorld();
            Intrinsics.checkNotNull((Object)mainWorld);
            makeRtp$default(this, player2, portal, cooldown, mainWorld, true, RtpCommand::portal$lambda$5$lambda$3, null, RtpCommand::portal$lambda$5$lambda$4, 64, null);
        }
    }
    
    @Permission({ "ElementRTP.rtpfar" })
    @Async
    @Execute(route = "far", max = 0)
    public final void far(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final RTPType far = RTPType.FAR;
        final Duration cooldown = this.getConfig().getRtps().getFar().getCooldown();
        final World mainWorld = this.getMainWorld();
        Intrinsics.checkNotNull((Object)mainWorld);
        makeRtp$default(this, player, far, cooldown, mainWorld, false, RtpCommand::far$lambda$6, null, RtpCommand::far$lambda$7, 64, null);
    }
    
    @Permission({ "ElementRTP.rtpnear" })
    @Async
    @Execute(route = "near", max = 0)
    public final void near(@NotNull final Player player) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "player"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        ru/elementcraft/rtp/commands/RtpCommand.server:Lorg/bukkit/Server;
        //    10: invokeinterface org/bukkit/Server.getOnlinePlayers:()Ljava/util/Collection;
        //    15: dup            
        //    16: ldc_w           "getOnlinePlayers(...)"
        //    19: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    22: checkcast       Ljava/lang/Iterable;
        //    25: astore_3        /* $this$filter$iv */
        //    26: iconst_0       
        //    27: istore          $i$f$filter
        //    29: aload_3         /* $this$filter$iv */
        //    30: astore          5
        //    32: new             Ljava/util/ArrayList;
        //    35: dup            
        //    36: invokespecial   java/util/ArrayList.<init>:()V
        //    39: checkcast       Ljava/util/Collection;
        //    42: astore          destination$iv$iv
        //    44: iconst_0       
        //    45: istore          $i$f$filterTo
        //    47: aload           $this$filterTo$iv$iv
        //    49: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    54: astore          8
        //    56: aload           8
        //    58: invokeinterface java/util/Iterator.hasNext:()Z
        //    63: ifeq            355
        //    66: aload           8
        //    68: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    73: astore          element$iv$iv
        //    75: aload           element$iv$iv
        //    77: checkcast       Lorg/bukkit/entity/Player;
        //    80: astore          it
        //    82: iconst_0       
        //    83: istore          $i$a$-filter-RtpCommand$near$otherPlayers$1
        //    85: aload           it
        //    87: aload_1         /* player */
        //    88: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    91: ifne            338
        //    94: aload           it
        //    96: invokeinterface org/bukkit/entity/Player.getLocation:()Lorg/bukkit/Location;
        //   101: invokevirtual   org/bukkit/Location.getWorld:()Lorg/bukkit/World;
        //   104: aload_0         /* this */
        //   105: invokespecial   ru/elementcraft/rtp/commands/RtpCommand.getMainWorld:()Lorg/bukkit/World;
        //   108: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   111: ifeq            338
        //   114: aload_0         /* this */
        //   115: invokespecial   ru/elementcraft/rtp/commands/RtpCommand.getConfig:()Lru/elementcraft/rtp/configuration/Configuration;
        //   118: invokevirtual   ru/elementcraft/rtp/configuration/Configuration.getRtps:()Lru/elementcraft/rtp/configuration/RTPs;
        //   121: invokevirtual   ru/elementcraft/rtp/configuration/RTPs.getNear:()Lru/elementcraft/rtp/configuration/NearRTP;
        //   124: invokevirtual   ru/elementcraft/rtp/configuration/NearRTP.getXRanges:()Ljava/util/Set;
        //   127: checkcast       Ljava/lang/Iterable;
        //   130: astore          $this$any$iv
        //   132: iconst_0       
        //   133: istore          $i$f$any
        //   135: aload           $this$any$iv
        //   137: instanceof      Ljava/util/Collection;
        //   140: ifeq            160
        //   143: aload           $this$any$iv
        //   145: checkcast       Ljava/util/Collection;
        //   148: invokeinterface java/util/Collection.isEmpty:()Z
        //   153: ifeq            160
        //   156: iconst_0       
        //   157: goto            221
        //   160: aload           $this$any$iv
        //   162: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   167: astore          14
        //   169: aload           14
        //   171: invokeinterface java/util/Iterator.hasNext:()Z
        //   176: ifeq            220
        //   179: aload           14
        //   181: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   186: astore          element$iv
        //   188: aload           element$iv
        //   190: checkcast       Lru/elementcraft/commons/universal/util/IntRange;
        //   193: astore          range
        //   195: iconst_0       
        //   196: istore          $i$a$-any-RtpCommand$near$otherPlayers$1$1
        //   198: aload           range
        //   200: aload           it
        //   202: invokeinterface org/bukkit/entity/Player.getLocation:()Lorg/bukkit/Location;
        //   207: invokevirtual   org/bukkit/Location.getBlockX:()I
        //   210: invokevirtual   ru/elementcraft/commons/universal/util/IntRange.inside:(I)Z
        //   213: ifeq            169
        //   216: iconst_1       
        //   217: goto            221
        //   220: iconst_0       
        //   221: ifeq            338
        //   224: aload_0         /* this */
        //   225: invokespecial   ru/elementcraft/rtp/commands/RtpCommand.getConfig:()Lru/elementcraft/rtp/configuration/Configuration;
        //   228: invokevirtual   ru/elementcraft/rtp/configuration/Configuration.getRtps:()Lru/elementcraft/rtp/configuration/RTPs;
        //   231: invokevirtual   ru/elementcraft/rtp/configuration/RTPs.getNear:()Lru/elementcraft/rtp/configuration/NearRTP;
        //   234: invokevirtual   ru/elementcraft/rtp/configuration/NearRTP.getZRanges:()Ljava/util/Set;
        //   237: checkcast       Ljava/lang/Iterable;
        //   240: astore          $this$any$iv
        //   242: iconst_0       
        //   243: istore          $i$f$any
        //   245: aload           $this$any$iv
        //   247: instanceof      Ljava/util/Collection;
        //   250: ifeq            270
        //   253: aload           $this$any$iv
        //   255: checkcast       Ljava/util/Collection;
        //   258: invokeinterface java/util/Collection.isEmpty:()Z
        //   263: ifeq            270
        //   266: iconst_0       
        //   267: goto            331
        //   270: aload           $this$any$iv
        //   272: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   277: astore          14
        //   279: aload           14
        //   281: invokeinterface java/util/Iterator.hasNext:()Z
        //   286: ifeq            330
        //   289: aload           14
        //   291: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   296: astore          element$iv
        //   298: aload           element$iv
        //   300: checkcast       Lru/elementcraft/commons/universal/util/IntRange;
        //   303: astore          range
        //   305: iconst_0       
        //   306: istore          $i$a$-any-RtpCommand$near$otherPlayers$1$2
        //   308: aload           range
        //   310: aload           it
        //   312: invokeinterface org/bukkit/entity/Player.getLocation:()Lorg/bukkit/Location;
        //   317: invokevirtual   org/bukkit/Location.getBlockZ:()I
        //   320: invokevirtual   ru/elementcraft/commons/universal/util/IntRange.inside:(I)Z
        //   323: ifeq            279
        //   326: iconst_1       
        //   327: goto            331
        //   330: iconst_0       
        //   331: ifeq            338
        //   334: iconst_1       
        //   335: goto            339
        //   338: iconst_0       
        //   339: ifeq            56
        //   342: aload           destination$iv$iv
        //   344: aload           element$iv$iv
        //   346: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   351: pop            
        //   352: goto            56
        //   355: aload           destination$iv$iv
        //   357: checkcast       Ljava/util/List;
        //   360: nop            
        //   361: astore_2        /* otherPlayers */
        //   362: aload_0         /* this */
        //   363: aload_1         /* player */
        //   364: getstatic       ru/elementcraft/rtp/RTPType.NEAR:Lru/elementcraft/rtp/RTPType;
        //   367: aload_0         /* this */
        //   368: invokespecial   ru/elementcraft/rtp/commands/RtpCommand.getConfig:()Lru/elementcraft/rtp/configuration/Configuration;
        //   371: invokevirtual   ru/elementcraft/rtp/configuration/Configuration.getRtps:()Lru/elementcraft/rtp/configuration/RTPs;
        //   374: invokevirtual   ru/elementcraft/rtp/configuration/RTPs.getNear:()Lru/elementcraft/rtp/configuration/NearRTP;
        //   377: invokevirtual   ru/elementcraft/rtp/configuration/NearRTP.getCooldown:()Ljava/time/Duration;
        //   380: aload_0         /* this */
        //   381: invokespecial   ru/elementcraft/rtp/commands/RtpCommand.getMainWorld:()Lorg/bukkit/World;
        //   384: dup            
        //   385: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   388: iconst_0       
        //   389: aload_0         /* this */
        //   390: aload_2         /* otherPlayers */
        //   391: invokedynamic   BootstrapMethod #7, invoke:(Lru/elementcraft/rtp/commands/RtpCommand;Ljava/util/List;)Lkotlin/jvm/functions/Function0;
        //   396: aconst_null    
        //   397: aload_0         /* this */
        //   398: aload_2         /* otherPlayers */
        //   399: invokedynamic   BootstrapMethod #8, invoke:(Lru/elementcraft/rtp/commands/RtpCommand;Ljava/util/List;)Lkotlin/jvm/functions/Function1;
        //   404: bipush          64
        //   406: aconst_null    
        //   407: invokestatic    ru/elementcraft/rtp/commands/RtpCommand.makeRtp$default:(Lru/elementcraft/rtp/commands/RtpCommand;Lorg/bukkit/entity/Player;Lru/elementcraft/rtp/RTPType;Ljava/time/Duration;Lorg/bukkit/World;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //   410: return         
        //    MethodParameters:
        //  Name    Flags  
        //  ------  -----
        //  player  
        //    StackMapTable: 00 0C FF 00 38 00 09 07 00 02 07 01 3B 00 07 01 5B 01 07 01 5B 07 01 60 01 07 01 66 00 00 FF 00 67 00 0E 07 00 02 07 01 3B 00 07 01 5B 01 07 01 5B 07 01 60 01 07 01 66 07 00 04 07 01 3B 01 07 01 5B 01 00 00 FC 00 08 07 01 66 32 FF 00 00 00 0E 07 00 02 07 01 3B 00 07 01 5B 01 07 01 5B 07 01 60 01 07 01 66 07 00 04 07 01 3B 01 07 01 5B 01 00 01 01 30 FC 00 08 07 01 66 32 FF 00 00 00 0E 07 00 02 07 01 3B 00 07 01 5B 01 07 01 5B 07 01 60 01 07 01 66 07 00 04 07 01 3B 01 07 01 5B 01 00 01 01 F9 00 06 40 01 F8 00 0F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Async
    @Execute(route = "world", min = 1, max = 1)
    public final void world(@NotNull final Player player, @Arg @NotNull final World world) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)world, "world");
        if (!player.hasPermission("ElementRTP.rtpworld." + world.getName())) {
            player.sendMessage((ComponentLike)((PaperCommonsConfiguration)PaperCommonsConfigurationProvider.Companion.getInstance().get()).getCommandHandler().getMessages().getNoPermission());
            return;
        }
        final WorldRanges worldRanges = this.getConfig().getRtps().getWorld().getRanges().get(world.getName());
        if (worldRanges == null) {
            return;
        }
        final WorldRanges worldConfig = worldRanges;
        makeRtp$default(this, player, RTPType.WORLD, this.getConfig().getRtps().getWorld().getCooldown(), world, false, RtpCommand::world$lambda$26, null, RtpCommand::world$lambda$27, 64, null);
    }
    
    public final boolean hasPendingTeleport(@NotNull final UUID playerUUID) {
        Intrinsics.checkNotNullParameter((Object)playerUUID, "playerUUID");
        return this.pendingTeleports.contains((Object)playerUUID);
    }
    
    private final void makeRtp(final Player player, final RTPType rtpType, final Duration cooldown, final World world, final boolean bypassTeleportHandler, final Function0<? extends Location> generator, final Function1<? super Location, Boolean> validator, final Function1<? super Location, ? extends ComponentLike> message) {
        if (this.pendingTeleports.contains((Object)player.getUniqueId())) {
            return;
        }
        final Duration remainingTime = this.cooldownService.remainingTime(player, rtpType);
        if (remainingTime != null) {
            final Component append = this.getConfig().getMessages().getPrefix().getComponent().append((ComponentLike)this.getConfig().getMessages().getCooldown());
            Intrinsics.checkNotNullExpressionValue((Object)append, "append(...)");
            final ComponentLike componentLike = (ComponentLike)append;
            final String s = "{duration}";
            final Duration truncate$default = ExtensionsKt.truncate$default(remainingTime, ChronoUnit.SECONDS, false, 2, (Object)null);
            final DurationFormat mediumLengthRussian = DurationFormats.mediumLengthRussian();
            Intrinsics.checkNotNullExpressionValue((Object)mediumLengthRussian, "mediumLengthRussian(...)");
            player.sendMessage(AdventureExtensionsKt.replace(componentLike, s, ExtensionsKt.format(truncate$default, mediumLengthRussian)));
            return;
        }
        final Runnable futureTask = RtpCommand::makeRtp$lambda$34;
        final PlayerRTPEvent event = new PlayerRTPEvent(player, rtpType, futureTask, bypassTeleportHandler);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        event.getFutureTask().run();
    }
    
    static /* synthetic */ void makeRtp$default(final RtpCommand rtpCommand, final Player player, final RTPType rtpType, final Duration cooldown, final World world, boolean bypassTeleportHandler, final Function0 generator, Function1 validator, final Function1 message, final int n, final Object o) {
        if ((n & 0x10) != 0x0) {
            bypassTeleportHandler = false;
        }
        if ((n & 0x40) != 0x0) {
            validator = RtpCommand::makeRtp$lambda$28;
        }
        rtpCommand.makeRtp(player, rtpType, cooldown, world, bypassTeleportHandler, (Function0<? extends Location>)generator, (Function1<? super Location, Boolean>)validator, (Function1<? super Location, ? extends ComponentLike>)message);
    }
    
    private final void playSound(final Player player, final Location location, final Sound sound) {
        if (this.getConfig().getSounds().getEnabled()) {
            player.playSound(location, sound, 1.0f, 0.7f);
        }
    }
    
    private final void spawnParticle(final Player player) {
        if (this.getConfig().getParticles().getEnabled()) {
            final Location add = player.getLocation().add(new Vector(0, 1, 0));
            Intrinsics.checkNotNullExpressionValue((Object)add, "add(...)");
            final Location loc = add;
            for (int index = 1; index < 16; ++index) {
                final Vector vec = this.getVecCircle(index);
                final Iterable $this$forEach$iv = this.getConfig().getParticles().getTypes();
                final int $i$f$forEach = 0;
                for (final Object element$iv : $this$forEach$iv) {
                    final ParticleEffect it = (ParticleEffect)element$iv;
                    final int n = 0;
                    it.display(loc.clone().add(vec), vec, 1.5f, 0, (ParticleData)null, new Player[] { player });
                }
            }
        }
    }
    
    private final Vector getVecCircle(final int index) {
        final double p1 = index * 3.141592653589793 / 8;
        final double p2 = (index - 1) * 3.141592653589793 / 8;
        final int radius = 3;
        final double x1 = Math.cos(p1) * radius;
        final double x2 = Math.cos(p2) * radius;
        final double z1 = Math.sin(p1) * radius;
        final double z2 = Math.sin(p2) * radius;
        return new Vector(x2 - x1, 0.0, z2 - z1);
    }
    
    private static final World mainWorld_delegate$lambda$0(final RtpCommand this$0) {
        return this$0.server.getWorld("world");
    }
    
    private static final Location def$lambda$1(final RtpCommand this$0) {
        final World mainWorld = this$0.getMainWorld();
        if (mainWorld != null) {
            final Block highestBlock = mainWorld.getHighestBlockAt(((IntRange)CollectionsKt.random((Collection)this$0.getConfig().getRtps().getDef().getXRanges(), (Random)Random.Default)).random(), ((IntRange)CollectionsKt.random((Collection)this$0.getConfig().getRtps().getDef().getZRanges(), (Random)Random.Default)).random());
            if (highestBlock != null) {
                return highestBlock.getLocation();
            }
        }
        return null;
    }
    
    private static final ComponentLike def$lambda$2(final RtpCommand this$0, final Location it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return (ComponentLike)this$0.getConfig().getRtps().getDef().getMessage();
    }
    
    private static final Location portal$lambda$5$lambda$3(final RtpCommand this$0) {
        final World mainWorld = this$0.getMainWorld();
        if (mainWorld != null) {
            final Block highestBlock = mainWorld.getHighestBlockAt(((IntRange)CollectionsKt.random((Collection)this$0.getConfig().getRtps().getPortal().getXRanges(), (Random)Random.Default)).random(), ((IntRange)CollectionsKt.random((Collection)this$0.getConfig().getRtps().getPortal().getZRanges(), (Random)Random.Default)).random());
            if (highestBlock != null) {
                return highestBlock.getLocation();
            }
        }
        return null;
    }
    
    private static final ComponentLike portal$lambda$5$lambda$4(final RtpCommand this$0, final Location it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return (ComponentLike)this$0.getConfig().getRtps().getPortal().getMessage();
    }
    
    private static final Location far$lambda$6(final RtpCommand this$0) {
        final World mainWorld = this$0.getMainWorld();
        if (mainWorld != null) {
            final Block highestBlock = mainWorld.getHighestBlockAt(((IntRange)CollectionsKt.random((Collection)this$0.getConfig().getRtps().getFar().getXRanges(), (Random)Random.Default)).random(), ((IntRange)CollectionsKt.random((Collection)this$0.getConfig().getRtps().getFar().getZRanges(), (Random)Random.Default)).random());
            if (highestBlock != null) {
                return highestBlock.getLocation();
            }
        }
        return null;
    }
    
    private static final ComponentLike far$lambda$7(final RtpCommand this$0, final Location it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return (ComponentLike)this$0.getConfig().getRtps().getFar().getMessage();
    }
    
    private static final Location near$lambda$18(final RtpCommand this$0, final List $otherPlayers) {
        final IntRange distance = this$0.getConfig().getRtps().getNear().getDistance();
        while (true) {
            for (final Object next : CollectionsKt.shuffled((Iterable)$otherPlayers)) {
                final Player it = (Player)next;
                final int n = 0;
                boolean b3 = false;
                Label_0319: {
                    if (it.isOnline() && Intrinsics.areEqual((Object)it.getLocation().getWorld(), (Object)this$0.getMainWorld())) {
                        Iterable $this$any$iv = this$0.getConfig().getRtps().getNear().getXRanges();
                        int $i$f$any = 0;
                        boolean b = false;
                        Label_0201: {
                            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                                b = false;
                            }
                            else {
                                for (final Object element$iv : $this$any$iv) {
                                    final IntRange range = (IntRange)element$iv;
                                    final int n2 = 0;
                                    if (range.inside(it.getLocation().getBlockX())) {
                                        b = true;
                                        break Label_0201;
                                    }
                                }
                                b = false;
                            }
                        }
                        if (b) {
                            $this$any$iv = this$0.getConfig().getRtps().getNear().getZRanges();
                            $i$f$any = 0;
                            boolean b2 = false;
                            Label_0311: {
                                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                                    b2 = false;
                                }
                                else {
                                    for (final Object element$iv : $this$any$iv) {
                                        final IntRange range = (IntRange)element$iv;
                                        final int n3 = 0;
                                        if (range.inside(it.getLocation().getBlockZ())) {
                                            b2 = true;
                                            break Label_0311;
                                        }
                                    }
                                    b2 = false;
                                }
                            }
                            if (b2) {
                                b3 = true;
                                break Label_0319;
                            }
                        }
                    }
                    b3 = false;
                }
                if (b3) {
                    final Player player = (Player)next;
                    final Player player2 = player;
                    if (player2 != null) {
                        final Location location = player2.getLocation();
                        if (location != null) {
                            final Location $this$near_u24lambda_u2418_u24lambda_u2416;
                            final Location location2 = $this$near_u24lambda_u2418_u24lambda_u2416 = location;
                            final int n4 = 0;
                            final double distanceHalf = ArraysKt.average(new int[] { distance.getMin(), distance.getMax() });
                            double it2 = RangesKt.coerceAtMost((double)distance.random(), distanceHalf);
                            final int n5 = 0;
                            $this$near_u24lambda_u2418_u24lambda_u2416.setX($this$near_u24lambda_u2418_u24lambda_u2416.getX() + (Random.Default.nextBoolean() ? it2 : (-it2)));
                            it2 = RangesKt.coerceAtMost((double)distance.random(), distanceHalf);
                            final int n6 = 0;
                            $this$near_u24lambda_u2418_u24lambda_u2416.setZ($this$near_u24lambda_u2418_u24lambda_u2416.getZ() + (Random.Default.nextBoolean() ? it2 : (-it2)));
                            final Location it3 = location2;
                            final int n7 = 0;
                            final Block highestBlock = it3.getWorld().getHighestBlockAt(it3);
                            if (highestBlock != null) {
                                return highestBlock.getLocation();
                            }
                        }
                    }
                    return null;
                }
            }
            final Player player = null;
            continue;
        }
    }
    
    private static final ComponentLike near$lambda$20(final RtpCommand this$0, final List $otherPlayers, final Location it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        final ComponentLike componentLike = (ComponentLike)this$0.getConfig().getRtps().getNear().getMessage();
        final String s = "%distance%";
        final Iterable iterable = $otherPlayers;
        final String s2 = s;
        final ComponentLike componentLike2 = componentLike;
        final Iterator iterator = iterable.iterator();
        if (!iterator.hasNext()) {
            throw new NoSuchElementException();
        }
        final Player player = (Player)iterator.next();
        final int n = 0;
        double a = player.getLocation().distance(it);
        while (iterator.hasNext()) {
            final Player player2 = (Player)iterator.next();
            final int n2 = 0;
            a = Math.min(a, player2.getLocation().distance(it));
        }
        return (ComponentLike)AdventureExtensionsKt.replace(componentLike2, s2, String.valueOf((int)a));
    }
    
    private static final Location world$lambda$26(final World $world, final WorldRanges $worldConfig, final RtpCommand this$0) {
        Location location = null;
        Label_0629: {
            switch (WhenMappings.$EnumSwitchMapping$0[$world.getEnvironment().ordinal()]) {
                case 1: {
                    final int x = ((IntRange)CollectionsKt.random((Collection)$worldConfig.getXRanges(), (Random)Random.Default)).random();
                    final int z = ((IntRange)CollectionsKt.random((Collection)$worldConfig.getZRanges(), (Random)Random.Default)).random();
                    while (true) {
                        for (final Object next : (Iterable)new kotlin.ranges.IntRange(1, 126)) {
                            final int it = ((Number)next).intValue();
                            final int n = 0;
                            if ($world.getBlockAt(x, it, z).getType().isAir() && $world.getBlockAt(x, it + 1, z).getType().isAir()) {
                                final Number n2 = (Number)next;
                                final Integer n3 = (Integer)n2;
                                if (n3 != null) {
                                    final int it2 = n3.intValue();
                                    final int n4 = 0;
                                    location = new Location($world, (double)x, (double)it2, (double)z);
                                    break Label_0629;
                                }
                                location = new Location($world, (double)x, 64.0, (double)z);
                                break Label_0629;
                            }
                        }
                        final Number n2 = null;
                        continue;
                    }
                }
                case 2: {
                    final int x = ((IntRange)CollectionsKt.random((Collection)$worldConfig.getXRanges(), (Random)Random.Default)).random();
                    final int z = ((IntRange)CollectionsKt.random((Collection)$worldConfig.getZRanges(), (Random)Random.Default)).random();
                    while (true) {
                        for (final Object next2 : (Iterable)new kotlin.ranges.IntRange(40, 100)) {
                            int y = ((Number)next2).intValue();
                            final int n5 = 0;
                            if ($world.getBlockAt(x, y, z).getType().isSolid() && $world.getBlockAt(x, y + 1, z).getType().isAir()) {
                                final Number n6 = (Number)next2;
                                final Integer n7 = (Integer)n6;
                                final Integer n8;
                                final Integer safeY = n8 = ((n7 != null) ? Integer.valueOf(n7 + 1) : null);
                                if (n8 != null) {
                                    final int it2 = n8.intValue();
                                    final int n9 = 0;
                                    location = new Location($world, (double)x, (double)it2, (double)z);
                                    break Label_0629;
                                }
                                final RtpCommand $this$world_u24lambda_u2426_u24lambda_u2425 = this$0;
                                final int n10 = 0;
                                final Block highestBlock2 = $world.getHighestBlockAt(x, z);
                                Intrinsics.checkNotNullExpressionValue((Object)highestBlock2, "getHighestBlockAt(...)");
                                final Block highestBlock = highestBlock2;
                                y = ((highestBlock.getY() >= 40 && highestBlock.getType().isSolid()) ? (highestBlock.getY() + 1) : 64);
                                location = new Location($world, (double)x, (double)y, (double)z);
                                break Label_0629;
                            }
                        }
                        final Number n6 = null;
                        continue;
                    }
                }
                default: {
                    location = $world.getHighestBlockAt(((IntRange)CollectionsKt.random((Collection)$worldConfig.getXRanges(), (Random)Random.Default)).random(), ((IntRange)CollectionsKt.random((Collection)$worldConfig.getZRanges(), (Random)Random.Default)).random()).getLocation();
                    break;
                }
            }
        }
        return location;
    }
    
    private static final ComponentLike world$lambda$27(final RtpCommand this$0, final Location it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return (ComponentLike)this$0.getConfig().getRtps().getWorld().getMessage();
    }
    
    private static final boolean makeRtp$lambda$28(final Location it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return true;
    }
    
    private static final Location makeRtp$lambda$34$lambda$29(final Function0 $generator, final RtpCommand this$0, final Function1 $validator, final World $world) {
        final Location location2 = (Location)$generator.invoke();
        if (location2 == null) {
            return null;
        }
        final Location location = location2;
        final Block block2 = location.getBlock();
        Intrinsics.checkNotNullExpressionValue((Object)block2, "getBlock(...)");
        final Block block = block2;
        if (this$0.getConfig().getBlockBlacklist().contains(block.getRelative(BlockFace.DOWN).getType())) {
            return null;
        }
        if (!(boolean)$validator.invoke((Object)location)) {
            return null;
        }
        final RegionManager value = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt($world));
        Intrinsics.checkNotNull((Object)value);
        if (value.getApplicableRegions(BlockVector3.at(location.getX(), location.getY(), location.getZ())).size() > 0) {
            return null;
        }
        return location;
    }
    
    private static final void makeRtp$lambda$34$lambda$32$lambda$30(final RtpCommand this$0, final Player $player) {
        final Location location = $player.getLocation();
        Intrinsics.checkNotNullExpressionValue((Object)location, "getLocation(...)");
        this$0.playSound($player, location, this$0.getConfig().getSounds().getAfter());
        this$0.spawnParticle($player);
    }
    
    private static final Unit makeRtp$lambda$34$lambda$32(final RtpCommand this$0, final Player $player, final Function1 $message, final RTPType $rtpType, final Duration $cooldown, final Location location, final Throwable error) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/rtp/commands/RtpCommand.pendingTeleports:Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectSet;
        //     4: checkcast       Ljava/util/Collection;
        //     7: aload_1         /* $player */
        //     8: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //    13: invokeinterface java/util/Collection.remove:(Ljava/lang/Object;)Z
        //    18: pop            
        //    19: aload_1         /* $player */
        //    20: invokeinterface org/bukkit/entity/Player.isOnline:()Z
        //    25: ifne            32
        //    28: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //    31: areturn        
        //    32: aload_0         /* this$0 */
        //    33: getfield        ru/elementcraft/rtp/commands/RtpCommand.server:Lorg/bukkit/Server;
        //    36: invokeinterface org/bukkit/Server.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //    41: aload_0         /* this$0 */
        //    42: getfield        ru/elementcraft/rtp/commands/RtpCommand.plugin:Lorg/bukkit/plugin/Plugin;
        //    45: aload_0         /* this$0 */
        //    46: aload_1         /* $player */
        //    47: invokedynamic   BootstrapMethod #14, run:(Lru/elementcraft/rtp/commands/RtpCommand;Lorg/bukkit/entity/Player;)Ljava/lang/Runnable;
        //    52: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //    57: pop            
        //    58: aload           error
        //    60: ifnull          111
        //    63: aload_1         /* $player */
        //    64: aload_0         /* this$0 */
        //    65: invokespecial   ru/elementcraft/rtp/commands/RtpCommand.getConfig:()Lru/elementcraft/rtp/configuration/Configuration;
        //    68: invokevirtual   ru/elementcraft/rtp/configuration/Configuration.getTitles:()Lru/elementcraft/rtp/configuration/Titles;
        //    71: invokevirtual   ru/elementcraft/rtp/configuration/Titles.getError:()Lru/elementcraft/commons/paper/configuration/configurate/type/LegacyTitleConfiguration;
        //    74: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.sendTitle:(Lorg/bukkit/entity/Player;Lru/elementcraft/commons/paper/configuration/configurate/type/LegacyTitleConfiguration;)V
        //    77: aload           error
        //    79: instanceof      Lru/elementcraft/commons/paper/world/task/SyncIterationTask$TooMuchTriesException;
        //    82: ifne            107
        //    85: aload           error
        //    87: instanceof      Ljava/util/concurrent/CancellationException;
        //    90: ifne            107
        //    93: aload_0         /* this$0 */
        //    94: getfield        ru/elementcraft/rtp/commands/RtpCommand.logger:Lorg/slf4j/Logger;
        //    97: ldc_w           ""
        //   100: aload           error
        //   102: invokeinterface org/slf4j/Logger.error:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //   107: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   110: areturn        
        //   111: aload           location
        //   113: ldc2_w          0.5
        //   116: dconst_1       
        //   117: ldc2_w          0.5
        //   120: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //   123: pop            
        //   124: aload_1         /* $player */
        //   125: aload           location
        //   127: astore          7
        //   129: aload           7
        //   131: astore          8
        //   133: astore          10
        //   135: iconst_0       
        //   136: istore          $i$a$-also-RtpCommand$makeRtp$futureTask$1$2$2
        //   138: aload           it
        //   140: aload_1         /* $player */
        //   141: invokeinterface org/bukkit/entity/Player.getLocation:()Lorg/bukkit/Location;
        //   146: invokevirtual   org/bukkit/Location.getPitch:()F
        //   149: invokevirtual   org/bukkit/Location.setPitch:(F)V
        //   152: aload           it
        //   154: aload_1         /* $player */
        //   155: invokeinterface org/bukkit/entity/Player.getLocation:()Lorg/bukkit/Location;
        //   160: invokevirtual   org/bukkit/Location.getYaw:()F
        //   163: invokevirtual   org/bukkit/Location.setYaw:(F)V
        //   166: nop            
        //   167: aload           10
        //   169: aload           7
        //   171: invokeinterface org/bukkit/entity/Player.teleport:(Lorg/bukkit/Location;)Z
        //   176: pop            
        //   177: aload_1         /* $player */
        //   178: aload_0         /* this$0 */
        //   179: invokespecial   ru/elementcraft/rtp/commands/RtpCommand.getConfig:()Lru/elementcraft/rtp/configuration/Configuration;
        //   182: invokevirtual   ru/elementcraft/rtp/configuration/Configuration.getTitles:()Lru/elementcraft/rtp/configuration/Titles;
        //   185: invokevirtual   ru/elementcraft/rtp/configuration/Titles.getAfter:()Lru/elementcraft/commons/paper/configuration/configurate/type/LegacyTitleConfiguration;
        //   188: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.sendTitle:(Lorg/bukkit/entity/Player;Lru/elementcraft/commons/paper/configuration/configurate/type/LegacyTitleConfiguration;)V
        //   191: aload_1         /* $player */
        //   192: aload_0         /* this$0 */
        //   193: invokespecial   ru/elementcraft/rtp/commands/RtpCommand.getConfig:()Lru/elementcraft/rtp/configuration/Configuration;
        //   196: invokevirtual   ru/elementcraft/rtp/configuration/Configuration.getMessages:()Lru/elementcraft/rtp/configuration/Messages;
        //   199: invokevirtual   ru/elementcraft/rtp/configuration/Messages.getPrefix:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   202: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper.getComponent:()Lnet/kyori/adventure/text/Component;
        //   205: aload_2         /* $message */
        //   206: aload           location
        //   208: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   211: aload           location
        //   213: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   218: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   221: ldc_w           "%x%"
        //   224: aload           location
        //   226: invokevirtual   org/bukkit/Location.getBlockX:()I
        //   229: invokestatic    java/lang/String.valueOf:(I)Ljava/lang/String;
        //   232: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   235: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   238: ldc_w           "%y%"
        //   241: aload           location
        //   243: invokevirtual   org/bukkit/Location.getBlockY:()I
        //   246: invokestatic    java/lang/String.valueOf:(I)Ljava/lang/String;
        //   249: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   252: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   255: ldc_w           "%z%"
        //   258: aload           location
        //   260: invokevirtual   org/bukkit/Location.getBlockZ:()I
        //   263: invokestatic    java/lang/String.valueOf:(I)Ljava/lang/String;
        //   266: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   269: invokeinterface net/kyori/adventure/text/Component.append:(Lnet/kyori/adventure/text/Component;)Lnet/kyori/adventure/text/Component;
        //   274: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/Component;)V
        //   279: aload_1         /* $player */
        //   280: ldc_w           "ElementRTP.bypass"
        //   283: invokeinterface org/bukkit/entity/Player.hasPermission:(Ljava/lang/String;)Z
        //   288: ifne            302
        //   291: aload_0         /* this$0 */
        //   292: getfield        ru/elementcraft/rtp/commands/RtpCommand.cooldownService:Lru/elementcraft/rtp/service/CooldownService;
        //   295: aload_1         /* $player */
        //   296: aload_3         /* $rtpType */
        //   297: aload           $cooldown
        //   299: invokevirtual   ru/elementcraft/rtp/service/CooldownService.addCooldown:(Lorg/bukkit/entity/Player;Lru/elementcraft/rtp/RTPType;Ljava/time/Duration;)V
        //   302: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   305: areturn        
        //    MethodParameters:
        //  Name       Flags      
        //  ---------  ---------
        //  this$0     SYNTHETIC
        //  $player    SYNTHETIC
        //  $message   SYNTHETIC
        //  $rtpType   SYNTHETIC
        //  $cooldown  SYNTHETIC
        //  location   
        //  error      
        //    StackMapTable: 00 04 20 FB 00 4A 03 FF 00 BE 00 0B 07 00 02 07 01 3B 07 03 C0 07 00 EA 07 02 66 07 01 76 07 04 67 07 01 76 07 01 76 01 07 01 3B 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final void makeRtp$lambda$34$lambda$33(final Function2 $tmp0, final Object p0, final Object p1) {
        $tmp0.invoke(p0, p1);
    }
    
    private static final void makeRtp$lambda$34(final RtpCommand this$0, final Player $player, final Function0 $generator, final Function1 $validator, final World $world, final Function1 $message, final RTPType $rtpType, final Duration $cooldown) {
        ((Collection)this$0.pendingTeleports).add($player.getUniqueId());
        ru.elementcraft.commons.paper.ExtensionsKt.sendTitle($player, this$0.getConfig().getTitles().getBefore());
        final Location location = $player.getLocation();
        Intrinsics.checkNotNullExpressionValue((Object)location, "getLocation(...)");
        this$0.playSound($player, location, this$0.getConfig().getSounds().getBefore());
        final BukkitTaskManager bukkitTaskManager = this$0.bukkitTaskManager;
        final int triesPerTick = this$0.getConfig().getTriesPerTick();
        final Duration ofSeconds = Duration.ofSeconds(10L);
        Intrinsics.checkNotNullExpressionValue((Object)ofSeconds, "ofSeconds(...)");
        bukkitTaskManager.syncIteration(triesPerTick, ofSeconds, RtpCommand::makeRtp$lambda$34$lambda$29).run().whenCompleteAsync((BiConsumer)RtpCommand::makeRtp$lambda$34$lambda$33, this$0.bukkitThread.asExecutor());
    }
}
