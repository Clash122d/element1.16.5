// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.controller;

import kotlin.text.StringsKt;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;
import kotlin.LazyKt;
import ru.elementcraft.clans.model.exception.NoSuchClanWarQueryException;
import ru.elementcraft.clans.model.exception.NoClanWithSuchIdException;
import net.kyori.adventure.text.TextComponent;
import java.util.Iterator;
import ru.elementcraft.clans.model.MemberRole;
import ru.elementcraft.clans.model.entity.ClanData;
import ru.elementcraft.clans.model.exception.ClanWarTargetClanHasTooFewOnlineWarriorsException;
import kotlin.collections.CollectionsKt;
import ru.elementcraft.clans.model.entity.PlayerData;
import ru.elementcraft.clans.model.exception.CallerIsTargetSelfClanException;
import ru.elementcraft.clans.model.exception.NoSuchClanException;
import ru.elementcraft.clans.model.exception.ClanWarQueryCooldownException;
import ru.elementcraft.clans.model.exception.CallerClanAlreadySentQueryException;
import net.kyori.adventure.text.Component;
import ru.elementcraft.clans.model.exception.NoPermissionException;
import ru.elementcraft.clans.model.MemberPermission;
import ru.elementcraft.clans.model.exception.CallerNotInClanException;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;
import kotlin.collections.ArraysKt;
import java.util.Collection;
import ru.elementcraft.commons.paper.itemstorage.ItemBox;
import java.util.function.Consumer;
import ru.elementcraft.elementarenaregen.ElementArenaRegen;
import ru.elementcraft.clans.model.exception.WarNotActiveException;
import ru.elementcraft.clans.model.result.RejectQueryResult;
import ru.elementcraft.clans.model.exception.WarArenaNotReadyException;
import kotlin.Unit;
import ru.elementcraft.clans.model.result.AcceptQueryResult;
import ru.elementcraft.elementarenaregen.states.WaitingState;
import org.bukkit.entity.Player;
import java.time.temporal.TemporalAmount;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.clans.model.exception.WarAlreadyActiveException;
import ru.elementcraft.clans.model.exception.NoBukkitPermissionException;
import org.bukkit.Bukkit;
import ru.elementcraft.clans.model.result.SendQueryResult;
import java.util.UUID;
import me.lucko.helper.scheduler.builder.TaskBuilder;
import org.bukkit.event.player.PlayerInteractEvent;
import me.lucko.helper.Events;
import ru.elementcraft.clans.model.event.ClanDisbandEvent;
import ru.elementcraft.commons.paper.ExtensionsKt;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.Duration;
import me.lucko.helper.Schedulers;
import me.lucko.helper.terminable.TerminableConsumer;
import ru.elementcraft.elementarenaregen.blocks.BlockPosition;
import me.lucko.helper.serialize.BlockRegion;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.elementarenaregen.region.Zone;
import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSet;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.clans.model.war.WarProcess;
import org.slf4j.Logger;
import ru.elementcraft.clans.assistedinject.WarProcessFactory;
import org.bukkit.Server;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import ru.elementcraft.clans.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Provider;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Singleton;
import me.lucko.helper.terminable.module.TerminableModule;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000²\u0001
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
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
                                                   \u0002\b	
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\b
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001IBS\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\b\u0012\f\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0016J\u0006\u00102\u001a\u00020/J\u0016\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208J\u0016\u00109\u001a\u00020/2\u0006\u00105\u001a\u0002062\u0006\u0010:\u001a\u00020&J\u0016\u0010;\u001a\u00020<2\u0006\u00105\u001a\u0002062\u0006\u0010:\u001a\u00020&J\u000e\u0010=\u001a\u00020/2\u0006\u0010>\u001a\u00020?J\u000e\u0010@\u001a\u00020/2\u0006\u0010>\u001a\u00020?J\u000e\u0010A\u001a\u00020/2\u0006\u0010>\u001a\u00020?J\u000e\u0010B\u001a\u00020/2\u0006\u0010>\u001a\u00020?J\u000e\u0010C\u001a\u00020D2\u0006\u0010>\u001a\u00020?J\u0016\u0010E\u001a\u00020/2\u0006\u0010F\u001a\u00020&2\u0006\u0010G\u001a\u00020'J\b\u0010H\u001a\u00020/H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0014\u001a\u00020	8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002
                                                   \u0000R)\u0010\u001e\u001a\u001d\u0012\u0014\u0012\u0012 !*\b\u0018\u00010 R\u00020\u00000 R\u00020\u00000\u001f¢\u0006\u0002\b"X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010#\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001a\u0010$\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%X\u0082\u000e¢\u0006\u0002
                                                   \u0000R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002
                                                   \u0000R\u0019\u0010*\u001a
                                                    !*\u0004\u0018\u00010+0+8F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006J""" }, d2 = { "Lru/elementcraft/clans/controller/ClanWarController;", "Lme/lucko/helper/terminable/module/TerminableModule;", "dataService", "Lru/elementcraft/clans/controller/DataService;", "clanController", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "Lru/elementcraft/clans/controller/ClanController;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/Configuration;", "messagesProvider", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "server", "Lorg/bukkit/Server;", "warProcessFactory", "Lru/elementcraft/clans/assistedinject/WarProcessFactory;", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lru/elementcraft/clans/controller/DataService;Ljakarta/inject/Provider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/Server;Lru/elementcraft/clans/assistedinject/WarProcessFactory;Lorg/slf4j/Logger;)V", "config", "getConfig", "()Lru/elementcraft/clans/configuration/Configuration;", "messages", "getMessages", "()Lru/elementcraft/clans/configuration/MessagesConfiguration;", "currentWar", "Lru/elementcraft/clans/model/war/WarProcess;", "currentWarLock", "", "activeQueries", "Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectSet;", "Lru/elementcraft/clans/controller/ClanWarController$ActiveQuery;", "kotlin.jvm.PlatformType", "Lorg/jetbrains/annotations/NotNull;", "activeQueriesLock", "queryCooldownsEndDates", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Ljava/time/Instant;", "arena", "Lru/elementcraft/elementarenaregen/region/Zone;", "arenaRegion", "Lme/lucko/helper/serialize/BlockRegion;", "getArenaRegion", "()Lme/lucko/helper/serialize/BlockRegion;", "setup", "", "consumer", "Lme/lucko/helper/terminable/TerminableConsumer;", "reload", "sendQuery", "Lru/elementcraft/clans/model/result/SendQueryResult;", "callerUuid", "Ljava/util/UUID;", "clanName", "", "acceptQuery", "senderClanId", "rejectQuery", "Lru/elementcraft/clans/model/result/RejectQueryResult;", "join", "player", "Lorg/bukkit/entity/Player;", "toggleSpectating", "markReady", "markUnready", "isWarMember", "", "addQueryCooldown", "clanId", "expiryDate", "registerArena", "ActiveQuery", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        ClanWarController.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ClanWarController.kt
                        ru/elementcraft/clans/controller/ClanWarController
                        + 2 _Sequences.kt
                        kotlin/sequences/SequencesKt___SequencesKt
                        + 3 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 4 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,387:1
                        1317#2,2:388
                        1#3:390
                        1782#4,4:391
                        *S KotlinDebug
                        *F
                        + 1 ClanWarController.kt
                        ru/elementcraft/clans/controller/ClanWarController
                        *L
                        106#1:388,2
                        173#1:391,4
                        *E
                        """ })
public final class ClanWarController implements TerminableModule
{
    @NotNull
    private final DataService dataService;
    @NotNull
    private final Provider<ClanController> clanController;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final ConfigurationProvider<MessagesConfiguration> messagesProvider;
    @NotNull
    private final Server server;
    @NotNull
    private final WarProcessFactory warProcessFactory;
    @NotNull
    private final Logger logger;
    @Nullable
    private WarProcess currentWar;
    @NotNull
    private Object currentWarLock;
    @NotNull
    private final ObjectSet<ActiveQuery> activeQueries;
    @NotNull
    private final Object activeQueriesLock;
    @NotNull
    private ConcurrentHashMap<Integer, Instant> queryCooldownsEndDates;
    private Zone arena;
    
    @Inject
    public ClanWarController(@NotNull final DataService dataService, @NotNull final Provider<ClanController> clanController, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ConfigurationProvider<MessagesConfiguration> messagesProvider, @NotNull final Server server, @NotNull final WarProcessFactory warProcessFactory, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)dataService, "dataService");
        Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)messagesProvider, "messagesProvider");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)warProcessFactory, "warProcessFactory");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        this.dataService = dataService;
        this.clanController = clanController;
        this.configurationProvider = configurationProvider;
        this.messagesProvider = messagesProvider;
        this.server = server;
        this.warProcessFactory = warProcessFactory;
        this.logger = logger;
        this.currentWarLock = new Object();
        final ObjectSet create = FastSet.objects.create();
        Intrinsics.checkNotNullExpressionValue((Object)create, "create(...)");
        this.activeQueries = (ObjectSet<ActiveQuery>)create;
        this.activeQueriesLock = new Object();
        this.queryCooldownsEndDates = new ConcurrentHashMap<Integer, Instant>();
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    private final MessagesConfiguration getMessages() {
        return (MessagesConfiguration)this.messagesProvider.get();
    }
    
    public final BlockRegion getArenaRegion() {
        Zone arena;
        if ((arena = this.arena) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arena");
            arena = null;
        }
        final BlockPosition min = arena.getMin();
        Zone arena2;
        if ((arena2 = this.arena) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arena");
            arena2 = null;
        }
        final me.lucko.helper.serialize.BlockPosition lucko = min.toLucko(arena2.getWorld());
        Zone arena3;
        if ((arena3 = this.arena) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arena");
            arena3 = null;
        }
        final BlockPosition max = arena3.getMax();
        Zone arena4;
        if ((arena4 = this.arena) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arena");
            arena4 = null;
        }
        return BlockRegion.of(lucko, max.toLucko(arena4.getWorld()));
    }
    
    public void setup(@NotNull final TerminableConsumer consumer) {
        Intrinsics.checkNotNullParameter((Object)consumer, "consumer");
        this.registerArena();
        final TaskBuilder.ThreadContextual async = Schedulers.builder().async();
        Intrinsics.checkNotNullExpressionValue((Object)async, "async(...)");
        final Duration.Companion companion = Duration.Companion;
        final long duration = DurationKt.toDuration(5, DurationUnit.SECONDS);
        final java.time.Duration ofSeconds = java.time.Duration.ofSeconds(Duration.getInWholeSeconds-impl(duration), Duration.getNanosecondsComponent-impl(duration));
        Intrinsics.checkNotNullExpressionValue((Object)ofSeconds, "toComponents-impl(...)");
        ExtensionsKt.every(async, ofSeconds).run(ClanWarController::setup$lambda$6).bindWith(consumer);
        Events.subscribe((Class)ClanDisbandEvent.class).handler(ClanWarController::setup$lambda$11).bindWith(consumer);
        Events.subscribe((Class)PlayerInteractEvent.class).handler(ClanWarController::setup$lambda$15).bindWith(consumer);
        consumer.bind((AutoCloseable)ClanWarController::setup$lambda$16);
    }
    
    public final void reload() {
        this.registerArena();
    }
    
    @NotNull
    public final SendQueryResult sendQuery(@NotNull final UUID callerUuid, @NotNull final String clanName) {
        Intrinsics.checkNotNullParameter((Object)callerUuid, "callerUuid");
        Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
        ExtensionsKt.asyncOnly();
        final Player player = Bukkit.getPlayer(callerUuid);
        if (player != null) {
            final boolean it = player.hasPermission("clanwar.query");
            final int n = 0;
            if (!it) {
                throw new NoBukkitPermissionException();
            }
        }
        synchronized (this.currentWarLock) {
            final int n2 = 0;
            if (this.currentWar != null) {
                throw new WarAlreadyActiveException();
            }
            final SendQueryResult result = this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends SendQueryResult>)ClanWarController::sendQuery$lambda$26$lambda$24);
            this.queryCooldownsEndDates.put(result.getCallerClanId(), Instant.now().plus((TemporalAmount)this.getConfig().getWars().getQuerySendCooldown()));
            final int callerClanId = result.getCallerClanId();
            final int targetClanId = result.getTargetClanId();
            final Instant plus = Instant.now().plus((TemporalAmount)this.getConfig().getWars().getQueryMaxIdleTime());
            Intrinsics.checkNotNullExpressionValue((Object)plus, "plus(...)");
            final ActiveQuery query = new ActiveQuery(callerClanId, targetClanId, plus);
            query.sendReminder();
            synchronized (this.activeQueriesLock) {
                final int n3 = 0;
                this.activeQueries.add((Object)query);
            }
            return result;
        }
    }
    
    public final void acceptQuery(@NotNull final UUID callerUuid, final int senderClanId) {
        Intrinsics.checkNotNullParameter((Object)callerUuid, "callerUuid");
        ExtensionsKt.asyncOnly();
        synchronized (this.currentWarLock) {
            final int n = 0;
            if (this.currentWar != null) {
                throw new WarAlreadyActiveException();
            }
            Zone arena;
            if ((arena = this.arena) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("arena");
                arena = null;
            }
            if (arena.isLoaded()) {
                Zone arena2;
                if ((arena2 = this.arena) == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("arena");
                    arena2 = null;
                }
                if (arena2.getZoneState() instanceof WaitingState) {
                    final AcceptQueryResult result = this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends AcceptQueryResult>)ClanWarController::acceptQuery$lambda$32$lambda$30);
                    this.currentWar = this.warProcessFactory.create(result.getCallerClanId(), result.getTargetClanId());
                    final WarProcess currentWar = this.currentWar;
                    Intrinsics.checkNotNull((Object)currentWar);
                    currentWar.start();
                    synchronized (this.activeQueriesLock) {
                        final int n2 = 0;
                        this.activeQueries.clear();
                        final Unit instance = Unit.INSTANCE;
                    }
                    final Unit instance2 = Unit.INSTANCE;
                    return;
                }
            }
            throw new WarArenaNotReadyException();
        }
    }
    
    @NotNull
    public final RejectQueryResult rejectQuery(@NotNull final UUID callerUuid, final int senderClanId) {
        Intrinsics.checkNotNullParameter((Object)callerUuid, "callerUuid");
        ExtensionsKt.asyncOnly();
        final RejectQueryResult result = this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends RejectQueryResult>)ClanWarController::rejectQuery$lambda$36);
        return result;
    }
    
    public final void join(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        ExtensionsKt.asyncOnly();
        synchronized (this.currentWarLock) {
            final int n = 0;
            if (this.currentWar == null) {
                throw new WarNotActiveException();
            }
            final WarProcess currentWar = this.currentWar;
            Intrinsics.checkNotNull((Object)currentWar);
            currentWar.join(player);
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    public final void toggleSpectating(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        ExtensionsKt.asyncOnly();
        synchronized (this.currentWarLock) {
            final int n = 0;
            if (this.currentWar == null) {
                throw new WarNotActiveException();
            }
            final WarProcess currentWar = this.currentWar;
            Intrinsics.checkNotNull((Object)currentWar);
            currentWar.toggleSpectating(player);
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    public final void markReady(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        ExtensionsKt.asyncOnly();
        synchronized (this.currentWarLock) {
            final int n = 0;
            if (this.currentWar == null) {
                throw new WarNotActiveException();
            }
            final WarProcess currentWar = this.currentWar;
            Intrinsics.checkNotNull((Object)currentWar);
            currentWar.markReady(player);
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    public final void markUnready(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        ExtensionsKt.asyncOnly();
        synchronized (this.currentWarLock) {
            final int n = 0;
            if (this.currentWar == null) {
                throw new WarNotActiveException();
            }
            final WarProcess currentWar = this.currentWar;
            Intrinsics.checkNotNull((Object)currentWar);
            currentWar.markUnready(player);
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    public final boolean isWarMember(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        synchronized (this.currentWarLock) {
            final int n = 0;
            final WarProcess currentWar = this.currentWar;
            return currentWar != null && currentWar.isWarMember(player);
        }
    }
    
    public final void addQueryCooldown(final int clanId, @NotNull final Instant expiryDate) {
        Intrinsics.checkNotNullParameter((Object)expiryDate, "expiryDate");
        this.queryCooldownsEndDates.put(clanId, expiryDate);
    }
    
    private final void registerArena() {
        this.arena = ElementArenaRegen.getInstance().getZoneManager().registerZone(this.getConfig().getWars().getArenaName());
        Zone arena;
        if ((arena = this.arena) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arena");
            arena = null;
        }
        arena.load().thenAccept((Consumer)ClanWarController::registerArena$lambda$43);
    }
    
    private static final boolean setup$lambda$6$lambda$5$lambda$1(final Instant $now, final ActiveQuery it) {
        return it.getEndDate().compareTo($now) < 0;
    }
    
    private static final boolean setup$lambda$6$lambda$5$lambda$2(final Function1 $tmp0, final Object p0) {
        return (boolean)$tmp0.invoke(p0);
    }
    
    private static final boolean setup$lambda$6$lambda$5$lambda$3(final ClanWarController this$0, final Instant $now, final ActiveQuery it) {
        return it.getLastReminderSendDate().plus((TemporalAmount)this$0.getConfig().getWars().getQueryReminderPeriod()).compareTo($now) < 0;
    }
    
    private static final void setup$lambda$6(final ClanWarController this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: astore_1        /* now */
        //     4: aload_0         /* this$0 */
        //     5: getfield        ru/elementcraft/clans/controller/ClanWarController.currentWarLock:Ljava/lang/Object;
        //     8: astore_2       
        //     9: aload_2        
        //    10: monitorenter   
        //    11: nop            
        //    12: iconst_0       
        //    13: istore_3        /* $i$a$-synchronized-ClanWarController$setup$1$1 */
        //    14: aload_0         /* this$0 */
        //    15: getfield        ru/elementcraft/clans/controller/ClanWarController.currentWar:Lru/elementcraft/clans/model/war/WarProcess;
        //    18: dup            
        //    19: ifnull          36
        //    22: invokevirtual   ru/elementcraft/clans/model/war/WarProcess.getActive:()Z
        //    25: ifne            32
        //    28: iconst_1       
        //    29: goto            38
        //    32: iconst_0       
        //    33: goto            38
        //    36: pop            
        //    37: iconst_0       
        //    38: ifeq            64
        //    41: aload_0         /* this$0 */
        //    42: aconst_null    
        //    43: putfield        ru/elementcraft/clans/controller/ClanWarController.currentWar:Lru/elementcraft/clans/model/war/WarProcess;
        //    46: aload_0         /* this$0 */
        //    47: getfield        ru/elementcraft/clans/controller/ClanWarController.arena:Lru/elementcraft/elementarenaregen/region/Zone;
        //    50: dup            
        //    51: ifnonnull       61
        //    54: pop            
        //    55: ldc             "arena"
        //    57: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //    60: aconst_null    
        //    61: invokevirtual   ru/elementcraft/elementarenaregen/region/Zone.scheduleRegen:()V
        //    64: nop            
        //    65: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //    68: astore_3       
        //    69: aload_2        
        //    70: monitorexit    
        //    71: goto            81
        //    74: astore          4
        //    76: aload_2        
        //    77: monitorexit    
        //    78: aload           4
        //    80: athrow         
        //    81: aload_0         /* this$0 */
        //    82: getfield        ru/elementcraft/clans/controller/ClanWarController.activeQueriesLock:Ljava/lang/Object;
        //    85: astore_2       
        //    86: aload_2        
        //    87: monitorenter   
        //    88: nop            
        //    89: iconst_0       
        //    90: istore_3        /* $i$a$-synchronized-ClanWarController$setup$1$2 */
        //    91: aload_0         /* this$0 */
        //    92: getfield        ru/elementcraft/clans/controller/ClanWarController.activeQueries:Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectSet;
        //    95: aload_1         /* now */
        //    96: invokedynamic   BootstrapMethod #11, invoke:(Ljava/time/Instant;)Lkotlin/jvm/functions/Function1;
        //   101: invokedynamic   BootstrapMethod #12, test:(Lkotlin/jvm/functions/Function1;)Ljava/util/function/Predicate;
        //   106: invokeinterface ru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectSet.removeIf:(Ljava/util/function/Predicate;)Z
        //   111: pop            
        //   112: aload_0         /* this$0 */
        //   113: getfield        ru/elementcraft/clans/controller/ClanWarController.activeQueries:Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectSet;
        //   116: checkcast       Ljava/lang/Iterable;
        //   119: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //   122: aload_0         /* this$0 */
        //   123: aload_1         /* now */
        //   124: invokedynamic   BootstrapMethod #13, invoke:(Lru/elementcraft/clans/controller/ClanWarController;Ljava/time/Instant;)Lkotlin/jvm/functions/Function1;
        //   129: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //   132: astore          4
        //   134: nop            
        //   135: iconst_0       
        //   136: istore          $i$f$forEach
        //   138: aload           $this$forEach$iv
        //   140: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //   145: astore          6
        //   147: aload           6
        //   149: invokeinterface java/util/Iterator.hasNext:()Z
        //   154: ifeq            185
        //   157: aload           6
        //   159: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   164: astore          element$iv
        //   166: aload           element$iv
        //   168: checkcast       Lru/elementcraft/clans/controller/ClanWarController$ActiveQuery;
        //   171: astore          it
        //   173: iconst_0       
        //   174: istore          $i$a$-forEach-ClanWarController$setup$1$2$3
        //   176: aload           it
        //   178: invokevirtual   ru/elementcraft/clans/controller/ClanWarController$ActiveQuery.sendReminder:()V
        //   181: nop            
        //   182: goto            147
        //   185: nop            
        //   186: nop            
        //   187: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   190: astore_3       
        //   191: aload_2        
        //   192: monitorexit    
        //   193: goto            203
        //   196: astore          4
        //   198: aload_2        
        //   199: monitorexit    
        //   200: aload           4
        //   202: athrow         
        //   203: return         
        //    MethodParameters:
        //  Name    Flags      
        //  ------  ---------
        //  this$0  SYNTHETIC
        //    StackMapTable: 00 0B FE 00 20 07 01 C2 07 00 04 01 43 07 02 1F 41 01 56 07 00 D2 02 FF 00 09 00 03 07 00 02 07 01 C2 07 00 04 00 01 07 01 F0 FC 00 06 07 02 27 FF 00 41 00 07 07 00 02 07 01 C2 07 00 04 01 07 02 CC 01 07 02 D2 00 00 25 FF 00 0A 00 03 07 00 02 07 01 C2 07 00 04 00 01 07 01 F0 FF 00 06 00 07 07 00 02 07 01 C2 07 00 04 07 02 27 07 02 CC 01 07 02 D2 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  11     69     74     81     Any
        //  74     76     74     81     Any
        //  88     191    196    203    Any
        //  196    198    196    203    Any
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
    
    private static final boolean setup$lambda$10$lambda$9$lambda$7(final ClanDisbandEvent $event, final ActiveQuery it) {
        return it.getToId() == $event.getClanId() || it.getFromId() == $event.getClanId();
    }
    
    private static final boolean setup$lambda$10$lambda$9$lambda$8(final Function1 $tmp0, final Object p0) {
        return (boolean)$tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$10(final ClanWarController this$0, final ClanDisbandEvent event) {
        synchronized (this$0.activeQueriesLock) {
            final int n = 0;
            this$0.activeQueries.removeIf(ClanWarController::setup$lambda$10$lambda$9$lambda$8);
            final Unit instance = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$11(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$14(final PlayerInteractEvent event) {
        final ItemStack item = event.getItem();
        if (item != null) {
            final ItemStack it = item;
            final int n = 0;
            final ItemStack itemStack = ExtensionsKt.isValid(it) ? it : null;
            if (itemStack != null) {
                final ItemStack it2 = itemStack;
                final int n2 = 0;
                final ItemStack[] items2 = ItemBox.Companion.getItemsFrom("clanWarRewardBox", it2);
                if (items2 != null) {
                    final ItemStack[] items = items2;
                    final PlayerInventory inventory = event.getPlayer().getInventory();
                    final ItemStack item2 = event.getItem();
                    Intrinsics.checkNotNull((Object)item2);
                    inventory.remove(item2);
                    final Player player = event.getPlayer();
                    Intrinsics.checkNotNullExpressionValue((Object)player, "getPlayer(...)");
                    ExtensionsKt.addOrDropItems(player, (Collection)ArraysKt.toList((Object[])items));
                    event.setUseItemInHand(Event.Result.DENY);
                    return Unit.INSTANCE;
                }
            }
        }
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$15(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final void setup$lambda$16(final ClanWarController this$0) {
        final WarProcess currentWar = this$0.currentWar;
        if (currentWar != null) {
            currentWar.forceStop();
        }
    }
    
    private static final SendQueryResult sendQuery$lambda$26$lambda$24(final UUID $callerUuid, final ClanWarController this$0, final String $clanName, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final PlayerData playerData = $this$read.player($callerUuid);
        final ClanData clan2 = playerData.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final MemberPermission permission = MemberPermission.WAR_CONTROL;
        final MemberRole role = playerData.getRole();
        if (role == null || !role.hasPermission(permission)) {
            throw new NoPermissionException(permission);
        }
        Label_0255: {
            synchronized (this$0.activeQueriesLock) {
                final int n = 0;
                while (true) {
                    for (final Object next : (Iterable)this$0.activeQueries) {
                        final ActiveQuery it = (ActiveQuery)next;
                        final int n2 = 0;
                        final int fromId = it.getFromId();
                        final Integer id = clan.getId();
                        boolean b = false;
                        Label_0170: {
                            if (id != null) {
                                if (fromId == id) {
                                    b = true;
                                    break Label_0170;
                                }
                            }
                            b = false;
                        }
                        if (b) {
                            final ActiveQuery activeQuery = (ActiveQuery)next;
                            final ActiveQuery activeQuery2 = activeQuery;
                            if (activeQuery2 != null) {
                                final ActiveQuery exitingQuery = activeQuery2;
                                final int n3 = 0;
                                final ClanData clanById = $this$read.clanById(exitingQuery.getToId());
                                Component displayName;
                                if (clanById == null || (displayName = clanById.getDisplayName()) == null) {
                                    final TextComponent text = Component.text("?");
                                    Intrinsics.checkNotNullExpressionValue((Object)text, "text(...)");
                                    displayName = (Component)text;
                                }
                                throw new CallerClanAlreadySentQueryException(displayName);
                            }
                            break Label_0255;
                        }
                    }
                    final ActiveQuery activeQuery = null;
                    continue;
                }
            }
        }
        final Instant instant = this$0.queryCooldownsEndDates.get(clan.getId());
        if (instant != null) {
            final Instant it2 = instant;
            final int n4 = 0;
            final Instant instant2 = (it2.compareTo(Instant.now()) > 0) ? it2 : null;
            if (instant2 != null) {
                final Instant endDate = instant2;
                final int n5 = 0;
                throw new ClanWarQueryCooldownException(endDate);
            }
        }
        final ClanData clanByName = $this$read.clanByName($clanName);
        if (clanByName == null) {
            throw new NoSuchClanException($clanName);
        }
        final ClanData targetClan = clanByName;
        if (Intrinsics.areEqual((Object)clan, (Object)targetClan)) {
            throw new CallerIsTargetSelfClanException();
        }
        final Iterable $this$count$iv = targetClan.getPlayers();
        final int $i$f$count = 0;
        int n6;
        if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
            n6 = 0;
        }
        else {
            int count$iv = 0;
            for (final Object element$iv : $this$count$iv) {
                final PlayerData it3 = (PlayerData)element$iv;
                final int n7 = 0;
                final MemberRole role2 = it3.getRole();
                Intrinsics.checkNotNull((Object)role2);
                boolean b2 = false;
                Label_0506: {
                    if (role2.hasPermission(MemberPermission.WAR_CONTROL)) {
                        final Server server = this$0.server;
                        final UUID uuid = it3.getUuid();
                        Intrinsics.checkNotNull((Object)uuid);
                        if (server.getPlayer(uuid) != null) {
                            b2 = true;
                            break Label_0506;
                        }
                    }
                    b2 = false;
                }
                if (b2 && ++count$iv < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            n6 = count$iv;
        }
        final int onlineWarriorsCount = n6;
        if (onlineWarriorsCount < this$0.getConfig().getWars().getMinTeamSize()) {
            final Component displayName2 = targetClan.getDisplayName();
            Intrinsics.checkNotNull((Object)displayName2);
            throw new ClanWarTargetClanHasTooFewOnlineWarriorsException(displayName2, onlineWarriorsCount, this$0.getConfig().getWars().getMinTeamSize());
        }
        final Integer id2 = clan.getId();
        Intrinsics.checkNotNull((Object)id2);
        final int intValue = id2;
        final Integer id3 = targetClan.getId();
        Intrinsics.checkNotNull((Object)id3);
        final int intValue2 = id3;
        final Component displayName3 = targetClan.getDisplayName();
        Intrinsics.checkNotNull((Object)displayName3);
        return new SendQueryResult(intValue, intValue2, displayName3);
    }
    
    private static final boolean acceptQuery$lambda$32$lambda$30$lambda$29$lambda$27(final ClanData $clan, final int $senderClanId, final ActiveQuery it) {
        final int toId = it.getToId();
        final Integer id = $clan.getId();
        if (id != null) {
            if (toId == id && it.getFromId() == $senderClanId) {
                return true;
            }
        }
        return false;
    }
    
    private static final boolean acceptQuery$lambda$32$lambda$30$lambda$29$lambda$28(final Function1 $tmp0, final Object p0) {
        return (boolean)$tmp0.invoke(p0);
    }
    
    private static final AcceptQueryResult acceptQuery$lambda$32$lambda$30(final UUID $callerUuid, final int $senderClanId, final ClanWarController this$0, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final PlayerData playerData = $this$read.player($callerUuid);
        final ClanData clan2 = playerData.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final MemberPermission permission = MemberPermission.WAR_CONTROL;
        final MemberRole role = playerData.getRole();
        if (role == null || !role.hasPermission(permission)) {
            throw new NoPermissionException(permission);
        }
        final ClanData clanById = $this$read.clanById($senderClanId);
        if (clanById == null) {
            throw new NoClanWithSuchIdException();
        }
        final ClanData targetClan = clanById;
        synchronized (this$0.activeQueriesLock) {
            final int n = 0;
            if (!this$0.activeQueries.removeIf(ClanWarController::acceptQuery$lambda$32$lambda$30$lambda$29$lambda$28)) {
                throw new NoSuchClanWarQueryException();
            }
            final Unit instance = Unit.INSTANCE;
        }
        final Integer id = clan.getId();
        Intrinsics.checkNotNull((Object)id);
        final int intValue = id;
        final Component displayName = clan.getDisplayName();
        Intrinsics.checkNotNull((Object)displayName);
        final Integer id2 = targetClan.getId();
        Intrinsics.checkNotNull((Object)id2);
        final int intValue2 = id2;
        final Component displayName2 = targetClan.getDisplayName();
        Intrinsics.checkNotNull((Object)displayName2);
        return new AcceptQueryResult(intValue, displayName, intValue2, displayName2);
    }
    
    private static final boolean rejectQuery$lambda$36$lambda$35$lambda$33(final ClanData $clan, final int $senderClanId, final ActiveQuery it) {
        final int toId = it.getToId();
        final Integer id = $clan.getId();
        if (id != null) {
            if (toId == id && it.getFromId() == $senderClanId) {
                return true;
            }
        }
        return false;
    }
    
    private static final boolean rejectQuery$lambda$36$lambda$35$lambda$34(final Function1 $tmp0, final Object p0) {
        return (boolean)$tmp0.invoke(p0);
    }
    
    private static final RejectQueryResult rejectQuery$lambda$36(final UUID $callerUuid, final int $senderClanId, final ClanWarController this$0, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final PlayerData playerData = $this$read.player($callerUuid);
        final ClanData clan2 = playerData.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final MemberPermission permission = MemberPermission.WAR_CONTROL;
        final MemberRole role = playerData.getRole();
        if (role == null || !role.hasPermission(permission)) {
            throw new NoPermissionException(permission);
        }
        final ClanData clanById = $this$read.clanById($senderClanId);
        if (clanById == null) {
            throw new NoClanWithSuchIdException();
        }
        final ClanData targetClan = clanById;
        synchronized (this$0.activeQueriesLock) {
            final int n = 0;
            if (!this$0.activeQueries.removeIf(ClanWarController::rejectQuery$lambda$36$lambda$35$lambda$34)) {
                throw new NoSuchClanWarQueryException();
            }
            final Unit instance = Unit.INSTANCE;
        }
        final Component displayName = clan.getDisplayName();
        Intrinsics.checkNotNull((Object)displayName);
        final Component displayName2 = targetClan.getDisplayName();
        Intrinsics.checkNotNull((Object)displayName2);
        return new RejectQueryResult(displayName, displayName2);
    }
    
    private static final Unit registerArena$lambda$42(final ClanWarController this$0, final Boolean it) {
        if (Intrinsics.areEqual((Object)it, (Object)false)) {
            this$0.logger.error("ElementArenaRegen couldn't load arena with name " + this$0.getConfig().getWars().getArenaName());
            return Unit.INSTANCE;
        }
        Zone arena;
        if ((arena = this$0.arena) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arena");
            arena = null;
        }
        arena.scheduleRegen();
        return Unit.INSTANCE;
    }
    
    private static final void registerArena$lambda$43(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    public static final /* synthetic */ Provider access$getClanController$p(final ClanWarController $this) {
        return $this.clanController;
    }
    
    public static final /* synthetic */ DataService access$getDataService$p(final ClanWarController $this) {
        return $this.dataService;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000*
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u000b
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0011\u001a\u00020\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b	\u0010
                                                       R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000b\u0010
                                                       R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b
                                                       \u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006@BX\u0086.¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u0013²\u0006
                                                       \u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006
                                                       \u0010\u0016\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006
                                                       \u0010\u0017\u001a\u00020\u0015X\u008a\u0084\u0002""" }, d2 = { "Lru/elementcraft/clans/controller/ClanWarController$ActiveQuery;", "", "fromId", "", "toId", "endDate", "Ljava/time/Instant;", "<init>", "(Lru/elementcraft/clans/controller/ClanWarController;IILjava/time/Instant;)V", "getFromId", "()I", "getToId", "getEndDate", "()Ljava/time/Instant;", "value", "lastReminderSendDate", "getLastReminderSendDate", "sendReminder", "", "element-clans", "senderClanDisplayName", "Lnet/kyori/adventure/text/Component;", "playerMessage", "warriorMessage" })
    private final class ActiveQuery
    {
        private final int fromId;
        private final int toId;
        @NotNull
        private final Instant endDate;
        private Instant lastReminderSendDate;
        
        public ActiveQuery(final int fromId, @NotNull final int toId, final Instant endDate) {
            Intrinsics.checkNotNullParameter((Object)endDate, "endDate");
            this.fromId = fromId;
            this.toId = toId;
            this.endDate = endDate;
        }
        
        public final int getFromId() {
            return this.fromId;
        }
        
        public final int getToId() {
            return this.toId;
        }
        
        @NotNull
        public final Instant getEndDate() {
            return this.endDate;
        }
        
        @NotNull
        public final Instant getLastReminderSendDate() {
            final Instant lastReminderSendDate = this.lastReminderSendDate;
            if (lastReminderSendDate != null) {
                return lastReminderSendDate;
            }
            Intrinsics.throwUninitializedPropertyAccessException("lastReminderSendDate");
            return null;
        }
        
        public final void sendReminder() {
            ExtensionsKt.asyncOnly();
            this.lastReminderSendDate = Instant.now();
            final Lazy senderClanDisplayName$delegate = LazyKt.lazy(ActiveQuery::sendReminder$lambda$1);
            final Lazy playerMessage$delegate = LazyKt.lazy(ActiveQuery::sendReminder$lambda$3);
            final Lazy warriorMessage$delegate = LazyKt.lazy(ActiveQuery::sendReminder$lambda$5);
            ((ClanController)ClanWarController.access$getClanController$p(ClanWarController.this).get()).forEachOnlineMember(this.toId, (Function2<? super PlayerData, ? super Player, Unit>)ActiveQuery::sendReminder$lambda$7);
        }
        
        private static final Component sendReminder$lambda$1$lambda$0(final ActiveQuery this$0, final DataService.ReadSession $this$read) {
            Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
            final ClanData clanById = $this$read.clanById(this$0.fromId);
            return (clanById != null) ? clanById.getDisplayName() : null;
        }
        
        private static final Component sendReminder$lambda$1(final ClanWarController this$0, final ActiveQuery this$1) {
            Component component;
            if ((component = ClanWarController.access$getDataService$p(this$0).read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends Component>)ActiveQuery::sendReminder$lambda$1$lambda$0)) == null) {
                final TextComponent text = Component.text("?");
                Intrinsics.checkNotNullExpressionValue((Object)text, "text(...)");
                component = (Component)text;
            }
            return component;
        }
        
        private static final Component sendReminder$lambda$2(final Lazy<? extends Component> $senderClanDisplayName$delegate) {
            return (Component)$senderClanDisplayName$delegate.getValue();
        }
        
        private static final Component sendReminder$lambda$3(final ClanWarController this$0, final Lazy $senderClanDisplayName$delegate) {
            return ExtensionsKt.parseMiniMessage$default(this$0.getMessages().getWarQueryReminderWarrior(), new TagResolver[] { (TagResolver)Placeholder.component("name", (ComponentLike)sendReminder$lambda$2()) }, (MiniMessage)null, 2, (Object)null);
        }
        
        private static final Component sendReminder$lambda$4(final Lazy<? extends Component> $playerMessage$delegate) {
            return (Component)$playerMessage$delegate.getValue();
        }
        
        private static final Component sendReminder$lambda$5(final ClanWarController this$0, final ActiveQuery this$1, final Lazy $senderClanDisplayName$delegate) {
            return ExtensionsKt.parseMiniMessage$default(StringsKt.replace$default(this$0.getMessages().getWarQueryReminderWarrior(), "%clan_id%", String.valueOf(this$1.fromId), false, 4, (Object)null), new TagResolver[] { (TagResolver)Placeholder.component("name", (ComponentLike)sendReminder$lambda$2()) }, (MiniMessage)null, 2, (Object)null);
        }
        
        private static final Component sendReminder$lambda$6(final Lazy<? extends Component> $warriorMessage$delegate) {
            return (Component)$warriorMessage$delegate.getValue();
        }
        
        private static final Unit sendReminder$lambda$7(final Lazy $warriorMessage$delegate, final Lazy $playerMessage$delegate, final PlayerData data, final Player player) {
            Intrinsics.checkNotNullParameter((Object)data, "data");
            Intrinsics.checkNotNullParameter((Object)player, "player");
            final MemberRole role = data.getRole();
            Intrinsics.checkNotNull((Object)role);
            player.sendMessage(role.hasPermission(MemberPermission.WAR_CONTROL) ? sendReminder$lambda$6() : sendReminder$lambda$4());
            return Unit.INSTANCE;
        }
    }
}
