// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.watcher;

import java.util.function.Consumer;
import java.util.function.Predicate;
import org.bukkit.block.BlockState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bukkit.block.Block;
import org.bukkit.block.ShulkerBox;
import ru.elementcraft.commons.paper.area.Area;
import ru.elementcraft.commons.universal.ExtensionsKt;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.Duration;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.comets.factory.assisted.simple.CometBossBarUpdaterThreadFactory;
import ru.elementcraft.comets.factory.assisted.simple.CometNotificationThreadFactory;
import ru.elementcraft.comets.factory.assisted.simple.CometHologramHandlerFactory;
import ru.elementcraft.comets.factory.assisted.simple.CometPlayerRestrictHandlerFactory;
import ru.elementcraft.comets.factory.assisted.simple.CometDamageHandlerFactory;
import ru.elementcraft.comets.factory.assisted.simple.CometUpdaterThreadFactory;
import ru.elementcraft.comets.factory.assisted.simple.CometLiquidProtectionHandlerFactory;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import ru.elementcraft.comets.watcher.handler.CometLiquidProtectionHandler;
import java.util.TimerTask;
import ru.elementcraft.comets.watcher.handler.CometHologramHandler;
import ru.elementcraft.comets.watcher.handler.CometPlayerRestrictHandler;
import ru.elementcraft.comets.watcher.handler.CometDamageHandler;
import org.bukkit.Server;
import org.slf4j.Logger;
import ru.elementcraft.commons.paper.concurrent.BukkitThread;
import ru.elementcraft.comets.factory.assisted.simple.RegenerationTargetFactory;
import ru.elementcraft.comets.regeneration.WorldRegenerationService;
import ru.elementcraft.comets.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import java.util.Timer;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.comets.comet.Comet;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u009a\u0001
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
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
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B\u0089\u0001\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020 ¢\u0006\u0004\b!\u0010"J\u0006\u00103\u001a\u000204J\u0006\u00105\u001a\u000204J\b\u00106\u001a\u000204H\u0002J\u0010\u00107\u001a\u0002042\u0006\u00108\u001a\u000209H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b#\u0010$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0011\u0010%\u001a\u00020&¢\u0006\b
                                                   \u0000\u001a\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010/\u001a\u00020.X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u00100\u001a\u00020.X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006:""" }, d2 = { "Lru/elementcraft/comets/watcher/CometWatchSession;", "", "comet", "Lru/elementcraft/comets/comet/Comet;", "timer", "Ljava/util/Timer;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/comets/configuration/Configuration;", "worldRegenerationService", "Lru/elementcraft/comets/regeneration/WorldRegenerationService;", "regenerationTargetFactory", "Lru/elementcraft/comets/factory/assisted/simple/RegenerationTargetFactory;", "bukkitThread", "Lru/elementcraft/commons/paper/concurrent/BukkitThread;", "logger", "Lorg/slf4j/Logger;", "server", "Lorg/bukkit/Server;", "cometLiquidProtectionHandlerFactory", "Lru/elementcraft/comets/factory/assisted/simple/CometLiquidProtectionHandlerFactory;", "cometUpdaterThreadFactory", "Lru/elementcraft/comets/factory/assisted/simple/CometUpdaterThreadFactory;", "cometDamageHandlerFactory", "Lru/elementcraft/comets/factory/assisted/simple/CometDamageHandlerFactory;", "cometPlayerRestrictHandlerFactory", "Lru/elementcraft/comets/factory/assisted/simple/CometPlayerRestrictHandlerFactory;", "cometHologramHandlerFactory", "Lru/elementcraft/comets/factory/assisted/simple/CometHologramHandlerFactory;", "cometNotificationThreadFactory", "Lru/elementcraft/comets/factory/assisted/simple/CometNotificationThreadFactory;", "cometBossBarUpdaterThreadFactory", "Lru/elementcraft/comets/factory/assisted/simple/CometBossBarUpdaterThreadFactory;", "<init>", "(Lru/elementcraft/comets/comet/Comet;Ljava/util/Timer;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/comets/regeneration/WorldRegenerationService;Lru/elementcraft/comets/factory/assisted/simple/RegenerationTargetFactory;Lru/elementcraft/commons/paper/concurrent/BukkitThread;Lorg/slf4j/Logger;Lorg/bukkit/Server;Lru/elementcraft/comets/factory/assisted/simple/CometLiquidProtectionHandlerFactory;Lru/elementcraft/comets/factory/assisted/simple/CometUpdaterThreadFactory;Lru/elementcraft/comets/factory/assisted/simple/CometDamageHandlerFactory;Lru/elementcraft/comets/factory/assisted/simple/CometPlayerRestrictHandlerFactory;Lru/elementcraft/comets/factory/assisted/simple/CometHologramHandlerFactory;Lru/elementcraft/comets/factory/assisted/simple/CometNotificationThreadFactory;Lru/elementcraft/comets/factory/assisted/simple/CometBossBarUpdaterThreadFactory;)V", "getComet", "()Lru/elementcraft/comets/comet/Comet;", "cometDamageHandler", "Lru/elementcraft/comets/watcher/handler/CometDamageHandler;", "getCometDamageHandler", "()Lru/elementcraft/comets/watcher/handler/CometDamageHandler;", "cometPlayerRestrictHandler", "Lru/elementcraft/comets/watcher/handler/CometPlayerRestrictHandler;", "cometHologramHandler", "Lru/elementcraft/comets/watcher/handler/CometHologramHandler;", "cometUpdaterThread", "Ljava/util/TimerTask;", "cometNotificationThread", "cometBossBarUpdaterThread", "cometLiquidProtectionHandler", "Lru/elementcraft/comets/watcher/handler/CometLiquidProtectionHandler;", "start", "", "remove", "fillLoot", "fillWithItems", "shulkerBox", "Lorg/bukkit/block/ShulkerBox;", "element-comets" })
@SourceDebugExtension({ """
                        SMAP
                        CometWatchSession.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 CometWatchSession.kt
                        ru/elementcraft/comets/watcher/CometWatchSession
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 3 ItemBuilder.kt
                        ru/elementcraft/commons/paper/ItemBuilder$Companion
                        *L
                        1#1,120:1
                        1863#2:121
                        1864#2:123
                        37#3:122
                        *S KotlinDebug
                        *F
                        + 1 CometWatchSession.kt
                        ru/elementcraft/comets/watcher/CometWatchSession
                        *L
                        104#1:121
                        104#1:123
                        110#1:122
                        *E
                        """ })
public final class CometWatchSession
{
    @NotNull
    private final Comet comet;
    @NotNull
    private final Timer timer;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final WorldRegenerationService worldRegenerationService;
    @NotNull
    private final RegenerationTargetFactory regenerationTargetFactory;
    @NotNull
    private final BukkitThread bukkitThread;
    @NotNull
    private final Logger logger;
    @NotNull
    private final Server server;
    @NotNull
    private final CometDamageHandler cometDamageHandler;
    @NotNull
    private final CometPlayerRestrictHandler cometPlayerRestrictHandler;
    @NotNull
    private final CometHologramHandler cometHologramHandler;
    @NotNull
    private final TimerTask cometUpdaterThread;
    @NotNull
    private final TimerTask cometNotificationThread;
    @NotNull
    private final TimerTask cometBossBarUpdaterThread;
    @NotNull
    private final CometLiquidProtectionHandler cometLiquidProtectionHandler;
    
    @Inject
    public CometWatchSession(@Assisted @NotNull final Comet comet, @NotNull final Timer timer, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final WorldRegenerationService worldRegenerationService, @NotNull final RegenerationTargetFactory regenerationTargetFactory, @NotNull final BukkitThread bukkitThread, @NotNull final Logger logger, @NotNull final Server server, @NotNull final CometLiquidProtectionHandlerFactory cometLiquidProtectionHandlerFactory, @NotNull final CometUpdaterThreadFactory cometUpdaterThreadFactory, @NotNull final CometDamageHandlerFactory cometDamageHandlerFactory, @NotNull final CometPlayerRestrictHandlerFactory cometPlayerRestrictHandlerFactory, @NotNull final CometHologramHandlerFactory cometHologramHandlerFactory, @NotNull final CometNotificationThreadFactory cometNotificationThreadFactory, @NotNull final CometBossBarUpdaterThreadFactory cometBossBarUpdaterThreadFactory) {
        Intrinsics.checkNotNullParameter((Object)comet, "comet");
        Intrinsics.checkNotNullParameter((Object)timer, "timer");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)worldRegenerationService, "worldRegenerationService");
        Intrinsics.checkNotNullParameter((Object)regenerationTargetFactory, "regenerationTargetFactory");
        Intrinsics.checkNotNullParameter((Object)bukkitThread, "bukkitThread");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)cometLiquidProtectionHandlerFactory, "cometLiquidProtectionHandlerFactory");
        Intrinsics.checkNotNullParameter((Object)cometUpdaterThreadFactory, "cometUpdaterThreadFactory");
        Intrinsics.checkNotNullParameter((Object)cometDamageHandlerFactory, "cometDamageHandlerFactory");
        Intrinsics.checkNotNullParameter((Object)cometPlayerRestrictHandlerFactory, "cometPlayerRestrictHandlerFactory");
        Intrinsics.checkNotNullParameter((Object)cometHologramHandlerFactory, "cometHologramHandlerFactory");
        Intrinsics.checkNotNullParameter((Object)cometNotificationThreadFactory, "cometNotificationThreadFactory");
        Intrinsics.checkNotNullParameter((Object)cometBossBarUpdaterThreadFactory, "cometBossBarUpdaterThreadFactory");
        this.comet = comet;
        this.timer = timer;
        this.configurationProvider = configurationProvider;
        this.worldRegenerationService = worldRegenerationService;
        this.regenerationTargetFactory = regenerationTargetFactory;
        this.bukkitThread = bukkitThread;
        this.logger = logger;
        this.server = server;
        this.cometDamageHandler = cometDamageHandlerFactory.create(this.comet);
        this.cometPlayerRestrictHandler = cometPlayerRestrictHandlerFactory.create(this.comet);
        this.cometHologramHandler = cometHologramHandlerFactory.create(this.comet);
        this.cometUpdaterThread = cometUpdaterThreadFactory.create(this, this.cometDamageHandler).wrap();
        this.cometNotificationThread = cometNotificationThreadFactory.create(this.comet).wrap();
        this.cometBossBarUpdaterThread = cometBossBarUpdaterThreadFactory.create(this.comet).wrap();
        this.cometLiquidProtectionHandler = cometLiquidProtectionHandlerFactory.create(this.comet);
    }
    
    @NotNull
    public final Comet getComet() {
        return this.comet;
    }
    
    @NotNull
    public final CometDamageHandler getCometDamageHandler() {
        return this.cometDamageHandler;
    }
    
    public final void start() {
        this.cometDamageHandler.start();
        this.cometPlayerRestrictHandler.start();
        this.cometHologramHandler.create();
        this.cometLiquidProtectionHandler.start();
        final Timer timer = this.timer;
        final TimerTask cometUpdaterThread = this.cometUpdaterThread;
        final long n = 0L;
        final Duration.Companion companion = Duration.Companion;
        ExtensionsKt.schedule-VTINZ0E$default(timer, cometUpdaterThread, n, DurationKt.toDuration(1, DurationUnit.SECONDS), 2, (Object)null);
        final Timer timer2 = this.timer;
        final TimerTask cometBossBarUpdaterThread = this.cometBossBarUpdaterThread;
        final long n2 = 0L;
        final Duration.Companion companion2 = Duration.Companion;
        ExtensionsKt.schedule-VTINZ0E$default(timer2, cometBossBarUpdaterThread, n2, DurationKt.toDuration(1, DurationUnit.SECONDS), 2, (Object)null);
        ExtensionsKt.schedule$default(this.timer, this.cometNotificationThread, (java.time.Duration)null, ((Configuration)this.configurationProvider.get()).getCometNotificationInterval(), 2, (Object)null);
    }
    
    public final void remove() {
        this.cometUpdaterThread.cancel();
        this.cometNotificationThread.cancel();
        this.cometBossBarUpdaterThread.cancel();
        this.cometDamageHandler.stop();
        this.cometPlayerRestrictHandler.stop();
        this.cometHologramHandler.remove();
        this.cometLiquidProtectionHandler.stop();
        this.worldRegenerationService.registerTask(this.regenerationTargetFactory.create(this.comet.getRegenerationData().getBlocks(), this.comet.getRegenerationData().getArea(), new Area(this.comet.getCraterCenter(), 150, 256, 150)));
        this.logger.debug("Comet at {} got removed", (Object)this.comet.getCraterCenter());
        if (!this.server.isStopping()) {
            this.fillLoot();
        }
    }
    
    private final void fillLoot() {
        final Area area = new Area(this.comet.getCraterCenter(), 20, 5, 20);
        this.bukkitThread.execute(CometWatchSession::fillLoot$lambda$4);
    }
    
    private final void fillWithItems(final ShulkerBox shulkerBox) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: invokevirtual   ru/elementcraft/commons/universal/util/RandomUtil$Companion.engine:()Ljava/util/concurrent/ThreadLocalRandom;
        //     6: checkcast       Ljava/util/Random;
        //     9: invokestatic    kotlin/random/PlatformRandomKt.asKotlinRandom:(Ljava/util/Random;)Lkotlin/random/Random;
        //    12: astore_2        /* random */
        //    13: new             Lkotlin/ranges/IntRange;
        //    16: dup            
        //    17: iconst_0       
        //    18: aload_1         /* shulkerBox */
        //    19: invokeinterface org/bukkit/block/ShulkerBox.getInventory:()Lorg/bukkit/inventory/Inventory;
        //    24: invokeinterface org/bukkit/inventory/Inventory.getSize:()I
        //    29: iconst_1       
        //    30: isub           
        //    31: invokespecial   kotlin/ranges/IntRange.<init>:(II)V
        //    34: checkcast       Ljava/lang/Iterable;
        //    37: getstatic       ru/elementcraft/commons/__libraries__/io/github/blackbaroness/fastutilextender/common/set/FastSet.ints:Lru/elementcraft/commons/__libraries__/io/github/blackbaroness/fastutilextender/common/set/factory/primitive/impl/IntSetFactory;
        //    40: invokevirtual   ru/elementcraft/commons/__libraries__/io/github/blackbaroness/fastutilextender/common/set/factory/primitive/impl/IntSetFactory.create:()Ljava/util/Set;
        //    43: dup            
        //    44: ldc_w           "create(...)"
        //    47: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    50: checkcast       Ljava/util/Collection;
        //    53: invokestatic    kotlin/collections/CollectionsKt.toCollection:(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/Collection;
        //    56: dup            
        //    57: ldc_w           "toCollection(...)"
        //    60: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    63: checkcast       Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/ints/IntSet;
        //    66: astore_3        /* emptySlots */
        //    67: aload_0         /* this */
        //    68: getfield        ru/elementcraft/comets/watcher/CometWatchSession.comet:Lru/elementcraft/comets/comet/Comet;
        //    71: invokevirtual   ru/elementcraft/comets/comet/Comet.getConfig:()Lru/elementcraft/comets/configuration/CometConfiguration;
        //    74: invokevirtual   ru/elementcraft/comets/configuration/CometConfiguration.getLoot:()Ljava/util/Set;
        //    77: checkcast       Ljava/lang/Iterable;
        //    80: astore          $this$forEach$iv
        //    82: iconst_0       
        //    83: istore          $i$f$forEach
        //    85: aload           $this$forEach$iv
        //    87: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    92: astore          6
        //    94: aload           6
        //    96: invokeinterface java/util/Iterator.hasNext:()Z
        //   101: ifeq            292
        //   104: aload           6
        //   106: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   111: astore          element$iv
        //   113: aload           element$iv
        //   115: checkcast       Lru/elementcraft/comets/configuration/LootConfiguration;
        //   118: astore          it
        //   120: iconst_0       
        //   121: istore          $i$a$-forEach-CometWatchSession$fillWithItems$1
        //   123: getstatic       ru/elementcraft/commons/universal/util/RandomUtil.Companion:Lru/elementcraft/commons/universal/util/RandomUtil$Companion;
        //   126: aload           it
        //   128: invokevirtual   ru/elementcraft/comets/configuration/LootConfiguration.getChance:()I
        //   131: invokevirtual   ru/elementcraft/commons/universal/util/RandomUtil$Companion.lucky:(I)Z
        //   134: ifeq            288
        //   137: aload_3         /* emptySlots */
        //   138: checkcast       Ljava/util/Collection;
        //   141: aload_2         /* random */
        //   142: invokestatic    kotlin/collections/CollectionsKt.randomOrNull:(Ljava/util/Collection;Lkotlin/random/Random;)Ljava/lang/Object;
        //   145: checkcast       Ljava/lang/Integer;
        //   148: dup            
        //   149: ifnull          158
        //   152: invokevirtual   java/lang/Integer.intValue:()I
        //   155: goto            162
        //   158: pop            
        //   159: goto            288
        //   162: istore          slot
        //   164: aload_3         /* emptySlots */
        //   165: iload           slot
        //   167: invokeinterface ru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/ints/IntSet.remove:(I)Z
        //   172: pop            
        //   173: aload_1         /* shulkerBox */
        //   174: invokeinterface org/bukkit/block/ShulkerBox.getSnapshotInventory:()Lorg/bukkit/inventory/Inventory;
        //   179: iload           slot
        //   181: getstatic       ru/elementcraft/commons/paper/ItemBuilder.Companion:Lru/elementcraft/commons/paper/ItemBuilder$Companion;
        //   184: astore          11
        //   186: aload_0         /* this */
        //   187: getfield        ru/elementcraft/comets/watcher/CometWatchSession.server:Lorg/bukkit/Server;
        //   190: astore          server$iv
        //   192: iconst_0       
        //   193: istore          $i$f$build
        //   195: new             Lru/elementcraft/commons/paper/ItemBuilder;
        //   198: dup            
        //   199: aconst_null    
        //   200: iconst_0       
        //   201: aconst_null    
        //   202: aconst_null    
        //   203: aconst_null    
        //   204: aconst_null    
        //   205: aconst_null    
        //   206: aconst_null    
        //   207: aconst_null    
        //   208: aconst_null    
        //   209: sipush          1023
        //   212: aconst_null    
        //   213: invokespecial   ru/elementcraft/commons/paper/ItemBuilder.<init>:(Lorg/bukkit/Material;ILnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/Short;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Collection;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   216: astore          14
        //   218: aload           14
        //   220: astore          15
        //   222: istore          16
        //   224: astore          17
        //   226: iconst_0       
        //   227: istore          $i$a$-build-CometWatchSession$fillWithItems$1$1
        //   229: aload           $this$fillWithItems_u24lambda_u246_u24lambda_u245
        //   231: aload           it
        //   233: invokevirtual   ru/elementcraft/comets/configuration/LootConfiguration.getMaterial:()Lorg/bukkit/Material;
        //   236: invokevirtual   ru/elementcraft/commons/paper/ItemBuilder.setMaterial:(Lorg/bukkit/Material;)V
        //   239: aload           $this$fillWithItems_u24lambda_u246_u24lambda_u245
        //   241: aload           it
        //   243: invokevirtual   ru/elementcraft/comets/configuration/LootConfiguration.getAmount:()Lru/elementcraft/commons/universal/util/IntRange;
        //   246: invokevirtual   ru/elementcraft/commons/universal/util/IntRange.random:()I
        //   249: invokevirtual   ru/elementcraft/commons/paper/ItemBuilder.setAmount:(I)V
        //   252: aload           $this$fillWithItems_u24lambda_u246_u24lambda_u245
        //   254: invokevirtual   ru/elementcraft/commons/paper/ItemBuilder.getEnchantments:()Ljava/util/Map;
        //   257: aload           it
        //   259: invokevirtual   ru/elementcraft/comets/configuration/LootConfiguration.getEnchantments:()Ljava/util/Map;
        //   262: invokeinterface java/util/Map.putAll:(Ljava/util/Map;)V
        //   267: nop            
        //   268: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   271: astore          19
        //   273: aload           17
        //   275: iload           16
        //   277: aload           14
        //   279: invokevirtual   ru/elementcraft/commons/paper/ItemBuilder.build:()Lorg/bukkit/inventory/ItemStack;
        //   282: invokeinterface org/bukkit/inventory/Inventory.setItem:(ILorg/bukkit/inventory/ItemStack;)V
        //   287: nop            
        //   288: nop            
        //   289: goto            94
        //   292: nop            
        //   293: aload_1         /* shulkerBox */
        //   294: iconst_1       
        //   295: iconst_0       
        //   296: invokeinterface org/bukkit/block/ShulkerBox.update:(ZZ)Z
        //   301: pop            
        //   302: return         
        //    MethodParameters:
        //  Name        Flags  
        //  ----------  -----
        //  shulkerBox  
        //    StackMapTable: 00 05 FF 00 5E 00 07 07 00 02 07 01 68 07 01 A2 07 01 93 07 01 77 01 07 01 A4 00 00 FF 00 3F 00 0A 07 00 02 07 01 68 07 01 A2 07 01 93 07 01 77 01 07 01 A4 07 00 04 07 01 AC 01 00 01 07 01 B9 43 01 FB 00 7D F8 00 03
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
    
    private static final boolean fillLoot$lambda$4$lambda$0(final Block it) {
        return it.getState() instanceof ShulkerBox;
    }
    
    private static final boolean fillLoot$lambda$4$lambda$1(final Function1 $tmp0, final Object p0) {
        return (boolean)$tmp0.invoke(p0);
    }
    
    private static final Unit fillLoot$lambda$4$lambda$2(final CometWatchSession this$0, final Block block) {
        Intrinsics.checkNotNullParameter((Object)block, "block");
        final BlockState state = block.getState();
        Intrinsics.checkNotNull((Object)state, "null cannot be cast to non-null type org.bukkit.block.ShulkerBox");
        this$0.fillWithItems((ShulkerBox)state);
        return Unit.INSTANCE;
    }
    
    private static final void fillLoot$lambda$4$lambda$3(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit fillLoot$lambda$4(final Area $area, final CometWatchSession this$0) {
        $area.blocksInside().filter(CometWatchSession::fillLoot$lambda$4$lambda$1).findAny().ifPresent(CometWatchSession::fillLoot$lambda$4$lambda$3);
        return Unit.INSTANCE;
    }
}
