// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.war.stage.impl;

import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.clans.model.MemberRole;
import ru.elementcraft.clans.model.entity.ClanData;
import ru.elementcraft.clans.model.exception.CallerClanNotWarMemberException;
import ru.elementcraft.clans.model.exception.NoPermissionException;
import ru.elementcraft.clans.model.MemberPermission;
import ru.elementcraft.clans.model.exception.CallerNotInClanException;
import kotlin.TuplesKt;
import ru.elementcraft.clans.model.entity.PlayerData;
import kotlin.jvm.functions.Function2;
import net.kyori.adventure.text.minimessage.tag.resolver.Formatter;
import ru.elementcraft.clans.model.exception.CallerClanWarTeamIsTooSmallException;
import ru.elementcraft.clans.model.exception.CallerNotWarMemberException;
import ru.elementcraft.clans.model.exception.WarOperationUnsupportedNowException;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import kotlin.reflect.KMutableProperty0;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.clans.model.exception.CallerIsWarMemberException;
import java.util.Collection;
import java.util.Iterator;
import kotlin.sequences.Sequence;
import kotlin.Unit;
import org.bukkit.entity.Player;
import kotlin.Pair;
import kotlin.sequences.SequencesKt;
import kotlin.collections.CollectionsKt;
import me.lucko.helper.scheduler.builder.TaskBuilder;
import eu.decentsoftware.holograms.api.DHAPI;
import java.util.UUID;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import ru.elementcraft.clans.model.event.PlayerQuitClanEvent;
import me.lucko.helper.Events;
import org.bukkit.event.player.PlayerQuitEvent;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import me.lucko.helper.terminable.TerminableConsumer;
import ru.elementcraft.commons.paper.ExtensionsKt;
import me.lucko.helper.Schedulers;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.ranges.RangesKt;
import java.time.temporal.Temporal;
import java.time.temporal.TemporalAmount;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.Duration;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import java.time.Instant;
import ru.elementcraft.commons.paper.configuration.configurate.type.BossBarConfiguration;
import ru.elementcraft.clans.model.war.WarMember;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSet;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import ru.elementcraft.commons.paper.SmartLifoCompositeTerminable;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.clans.assistedinject.FightWarProcessStageFactory;
import ru.elementcraft.clans.controller.ClanWarController;
import ru.elementcraft.clans.controller.DataService;
import ru.elementcraft.clans.view.ViewService;
import org.bukkit.Server;
import ru.elementcraft.clans.controller.ClanController;
import ru.elementcraft.clans.configuration.Configuration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.clans.model.war.stage.WarProcessStage;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u00c4\u0001
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002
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
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b
                                                   
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010	
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u000e
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001Bq\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020	0\u0006\u0012\u0006\u0010
                                                   \u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010>\u001a\u00020?H\u0016J\u0010\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020/H\u0016J\u0010\u0010B\u001a\u00020?2\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010E\u001a\u00020?2\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010F\u001a\u00020?2\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010G\u001a\u00020?2\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010H\u001a\u00020/2\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010I\u001a\u00020?2\u0006\u0010C\u001a\u00020DH\u0002J\b\u0010J\u001a\u00020?H\u0002J\b\u0010K\u001a\u00020?H\u0002J(\u0010L\u001a\u00020?2\u0006\u0010M\u001a\u00020\u00032\u0006\u0010N\u001a\u00020/2\u0006\u0010O\u001a\u00020/2\u0006\u0010P\u001a\u00020<H\u0002J\u0010\u0010Q\u001a\u00020?2\u0006\u0010R\u001a\u00020SH\u0002J\b\u0010T\u001a\u00020?H\u0002J\u0010\u0010U\u001a\u00020?2\u0006\u0010M\u001a\u00020\u0003H\u0002J0\u0010V\u001a\u00020?2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020/0X2\u0006\u0010Y\u001a\u00020/2\u0006\u0010M\u001a\u00020\u00032\b\u0010Z\u001a\u0004\u0018\u00010[H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020	0\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010
                                                   \u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002
                                                   \u0000R"\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b@RX\u0096\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010"\u001a\u00020	8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002
                                                   \u0000R!\u0010)\u001a\u0015\u0012\f\u0012
                                                    ,*\u0004\u0018\u00010+0+0*¢\u0006\u0002\b-X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002
                                                   \u0000R\u000e\u00100\u001a\u00020/X\u0082\u000e¢\u0006\u0002
                                                   \u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0016\u00105\u001a
                                                    ,*\u0004\u0018\u00010606X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0016\u00107\u001a
                                                    ,*\u0004\u0018\u00010606X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u00108\u001a\u000209X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010:\u001a\u00020/X\u0082\u000e¢\u0006\u0002
                                                   \u0000R\u000e\u0010;\u001a\u00020<X\u0082.¢\u0006\u0002
                                                   \u0000R\u000e\u0010=\u001a\u00020<X\u0082.¢\u0006\u0002
                                                   \u0000¨\u0006\""" }, d2 = { "Lru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage;", "Lru/elementcraft/clans/model/war/stage/WarProcessStage;", "redClanId", "", "blueClanId", "messagesConfiguration", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "configurationProvider", "Lru/elementcraft/clans/configuration/Configuration;", "clanController", "Lru/elementcraft/clans/controller/ClanController;", "server", "Lorg/bukkit/Server;", "viewService", "Lru/elementcraft/clans/view/ViewService;", "dataService", "Lru/elementcraft/clans/controller/DataService;", "clanWarController", "Lru/elementcraft/clans/controller/ClanWarController;", "fightWarProcessStageFactory", "Lru/elementcraft/clans/assistedinject/FightWarProcessStageFactory;", "logger", "Lorg/slf4j/Logger;", "<init>", "(IILru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/clans/controller/ClanController;Lorg/bukkit/Server;Lru/elementcraft/clans/view/ViewService;Lru/elementcraft/clans/controller/DataService;Lru/elementcraft/clans/controller/ClanWarController;Lru/elementcraft/clans/assistedinject/FightWarProcessStageFactory;Lorg/slf4j/Logger;)V", "value", "Lru/elementcraft/clans/model/war/stage/WarProcessStage$Result;", "result", "getResult", "()Lru/elementcraft/clans/model/war/stage/WarProcessStage$Result;", "messages", "getMessages", "()Lru/elementcraft/clans/configuration/MessagesConfiguration;", "config", "getConfig", "()Lru/elementcraft/clans/configuration/Configuration;", "compositeTerminable", "Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;", "membersLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "members", "Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectSet;", "Lru/elementcraft/clans/model/war/WarMember;", "kotlin.jvm.PlatformType", "Lorg/jetbrains/annotations/NotNull;", "redClanReady", "", "blueClanReady", "readyLock", "", "bossBar", "Lru/elementcraft/commons/paper/configuration/configurate/type/BossBarConfiguration$BossBarReference;", "startDate", "Ljava/time/Instant;", "timeoutDate", "maxSeconds", "", "timedOut", "redTeamHologram", "Leu/decentsoftware/holograms/api/holograms/Hologram;", "blueTeamHologram", "start", "", "stop", "force", "join", "player", "Lorg/bukkit/entity/Player;", "toggleSpectating", "markReady", "markUnready", "isWarMember", "quit", "updateTimeout", "updateHolograms", "updateHologram", "clanId", "isReady", "enemyIsReady", "hologram", "handleCommandExecution", "event", "Lorg/bukkit/event/player/PlayerCommandPreprocessEvent;", "sendReminders", "sendRemindersForClan", "changeReadyState", "property", "Lkotlin/reflect/KMutableProperty0;", "state", "sender", "Lorg/bukkit/command/CommandSender;", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        MatchmakingWarProcessStage.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 MatchmakingWarProcessStage.kt
                        ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage
                        + 2 _Sequences.kt
                        kotlin/sequences/SequencesKt___SequencesKt
                        + 3 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 4 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,338:1
                        1317#2,2:339
                        1755#3,3:341
                        1782#3,4:345
                        1755#3,3:349
                        1557#3:352
                        1628#3,2:353
                        1782#3,4:355
                        1782#3,4:359
                        1630#3:363
                        1755#3,3:364
                        1863#3,2:367
                        1755#3,3:369
                        1#4:344
                        *S KotlinDebug
                        *F
                        + 1 MatchmakingWarProcessStage.kt
                        ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage
                        *L
                        113#1:339,2
                        130#1:341,3
                        177#1:345,4
                        231#1:349,3
                        279#1:352
                        279#1:353,2
                        283#1:355,4
                        284#1:359,4
                        279#1:363
                        291#1:364,3
                        328#1:367,2
                        307#1:369,3
                        *E
                        """ })
public final class MatchmakingWarProcessStage implements WarProcessStage
{
    private final int redClanId;
    private final int blueClanId;
    @NotNull
    private final ConfigurationProvider<MessagesConfiguration> messagesConfiguration;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final ClanController clanController;
    @NotNull
    private final Server server;
    @NotNull
    private final ViewService viewService;
    @NotNull
    private final DataService dataService;
    @NotNull
    private final ClanWarController clanWarController;
    @NotNull
    private final FightWarProcessStageFactory fightWarProcessStageFactory;
    @Nullable
    private Result result;
    @NotNull
    private final SmartLifoCompositeTerminable compositeTerminable;
    @NotNull
    private final ReentrantReadWriteLock membersLock;
    @NotNull
    private final ObjectSet<WarMember> members;
    private boolean redClanReady;
    private boolean blueClanReady;
    @NotNull
    private final Object readyLock;
    @NotNull
    private final BossBarConfiguration.BossBarReference bossBar;
    private final Instant startDate;
    private final Instant timeoutDate;
    private final long maxSeconds;
    private boolean timedOut;
    private Hologram redTeamHologram;
    private Hologram blueTeamHologram;
    
    @Inject
    public MatchmakingWarProcessStage(@Assisted("firstClanId") final int redClanId, @Assisted("secondClanId") final int blueClanId, @NotNull final ConfigurationProvider<MessagesConfiguration> messagesConfiguration, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ClanController clanController, @NotNull final Server server, @NotNull final ViewService viewService, @NotNull final DataService dataService, @NotNull final ClanWarController clanWarController, @NotNull final FightWarProcessStageFactory fightWarProcessStageFactory, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)messagesConfiguration, "messagesConfiguration");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)viewService, "viewService");
        Intrinsics.checkNotNullParameter((Object)dataService, "dataService");
        Intrinsics.checkNotNullParameter((Object)clanWarController, "clanWarController");
        Intrinsics.checkNotNullParameter((Object)fightWarProcessStageFactory, "fightWarProcessStageFactory");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        this.redClanId = redClanId;
        this.blueClanId = blueClanId;
        this.messagesConfiguration = messagesConfiguration;
        this.configurationProvider = configurationProvider;
        this.clanController = clanController;
        this.server = server;
        this.viewService = viewService;
        this.dataService = dataService;
        this.clanWarController = clanWarController;
        this.fightWarProcessStageFactory = fightWarProcessStageFactory;
        this.compositeTerminable = new SmartLifoCompositeTerminable(logger, (Duration)null, 2, (DefaultConstructorMarker)null);
        this.membersLock = new ReentrantReadWriteLock();
        final ObjectSet create = FastSet.objects.create();
        Intrinsics.checkNotNullExpressionValue((Object)create, "create(...)");
        this.members = (ObjectSet<WarMember>)create;
        this.readyLock = new Object();
        this.bossBar = this.getConfig().getWars().getMatchmakingRemainingTimeBossBar().createBossBar(new TagResolver[0]);
        this.startDate = Instant.now();
        this.timeoutDate = this.startDate.plus((TemporalAmount)this.getConfig().getWars().getMatchmakingMaxDuration());
        this.maxSeconds = RangesKt.coerceAtLeast(java.time.Duration.between(this.startDate, this.timeoutDate).getSeconds(), 1L);
    }
    
    @Nullable
    @Override
    public Result getResult() {
        return this.result;
    }
    
    private final MessagesConfiguration getMessages() {
        return (MessagesConfiguration)this.messagesConfiguration.get();
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    @Override
    public void start() {
        final TaskBuilder.ThreadContextual async = Schedulers.builder().async();
        Intrinsics.checkNotNullExpressionValue((Object)async, "async(...)");
        ExtensionsKt.every(async, this.getConfig().getWars().getMatchmakingReminderPeriod()).run(MatchmakingWarProcessStage::start$lambda$0).bindWith((TerminableConsumer)this.compositeTerminable);
        final TaskBuilder.ThreadContextual async2 = Schedulers.builder().async();
        Intrinsics.checkNotNullExpressionValue((Object)async2, "async(...)");
        final Duration.Companion companion = Duration.Companion;
        final long duration = DurationKt.toDuration(1, DurationUnit.SECONDS);
        final java.time.Duration ofSeconds = java.time.Duration.ofSeconds(Duration.getInWholeSeconds-impl(duration), Duration.getNanosecondsComponent-impl(duration));
        Intrinsics.checkNotNullExpressionValue((Object)ofSeconds, "toComponents-impl(...)");
        ExtensionsKt.every(async2, ofSeconds).run(MatchmakingWarProcessStage::start$lambda$1).bindWith((TerminableConsumer)this.compositeTerminable);
        Events.subscribe((Class)PlayerQuitEvent.class).handler(MatchmakingWarProcessStage::start$lambda$3).bindWith((TerminableConsumer)this.compositeTerminable);
        Events.subscribe((Class)PlayerQuitClanEvent.class).handler(MatchmakingWarProcessStage::start$lambda$6).bindWith((TerminableConsumer)this.compositeTerminable);
        Events.subscribe((Class)PlayerCommandPreprocessEvent.class).handler(MatchmakingWarProcessStage::start$lambda$8).bindWith((TerminableConsumer)this.compositeTerminable);
        this.redTeamHologram = DHAPI.createHologram(UUID.randomUUID().toString(), this.getConfig().getWars().getRedTeamHologram().toLocation());
        this.blueTeamHologram = DHAPI.createHologram(UUID.randomUUID().toString(), this.getConfig().getWars().getBlueTeamHologram().toLocation());
    }
    
    @Override
    public void stop(final boolean force) {
        this.compositeTerminable.close();
        final ReentrantReadWriteLock.ReadLock lock = this.membersLock.readLock();
        lock.lock();
        try {
            final int n = 0;
            final Sequence $this$forEach$iv = SequencesKt.mapNotNull(CollectionsKt.asSequence((Iterable)this.members), MatchmakingWarProcessStage::stop$lambda$11$lambda$9);
            final int $i$f$forEach = 0;
            for (final Object element$iv : $this$forEach$iv) {
                final Pair it = (Pair)element$iv;
                final int n2 = 0;
                if (force || this.timedOut) {
                    ((WarMember)it.getFirst()).returnToSourceLocation();
                }
                final Player player = (Player)it.getSecond();
                if (player != null) {
                    player.hideBossBar(this.bossBar.getBar());
                }
            }
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        Hologram redTeamHologram;
        if ((redTeamHologram = this.redTeamHologram) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("redTeamHologram");
            redTeamHologram = null;
        }
        redTeamHologram.delete();
        Hologram blueTeamHologram;
        if ((blueTeamHologram = this.blueTeamHologram) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("blueTeamHologram");
            blueTeamHologram = null;
        }
        blueTeamHologram.delete();
    }
    
    @Override
    public void join(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final java.time.Duration between = java.time.Duration.between(Instant.now(), this.timeoutDate);
        Intrinsics.checkNotNullExpressionValue((Object)between, "between(...)");
        final java.time.Duration duration = between;
        final long plus-LRDsOJo = Duration.plus-LRDsOJo(DurationKt.toDuration(duration.getSeconds(), DurationUnit.SECONDS), DurationKt.toDuration(duration.getNano(), DurationUnit.NANOSECONDS));
        final Duration.Companion companion = Duration.Companion;
        if (Duration.compareTo-LRDsOJo(plus-LRDsOJo, DurationKt.toDuration(3, DurationUnit.SECONDS)) < 0) {
            player.sendMessage(this.getMessages().getWarMatchmakingYouCannotJustInLastSeconds());
            return;
        }
        final ReentrantReadWriteLock membersLock = this.membersLock;
        final ReentrantReadWriteLock.ReadLock lock = membersLock.readLock();
        final int n = (membersLock.getWriteHoldCount() == 0) ? membersLock.getReadHoldCount() : 0;
        for (int i = 0; i < n; ++i) {
            lock.unlock();
        }
        final ReentrantReadWriteLock.WriteLock writeLock = membersLock.writeLock();
        writeLock.lock();
        try {
            final int n2 = 0;
            final Iterable $this$any$iv = (Iterable)this.members;
            final int $i$f$any = 0;
            boolean b = false;
            Label_0244: {
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    b = false;
                }
                else {
                    for (final Object element$iv : $this$any$iv) {
                        final WarMember it = (WarMember)element$iv;
                        final int n3 = 0;
                        if (Intrinsics.areEqual((Object)it.getUuid(), (Object)player.getUniqueId())) {
                            b = true;
                            break Label_0244;
                        }
                    }
                    b = false;
                }
            }
            if (b) {
                throw new CallerIsWarMemberException();
            }
            final int clanId = this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends Number>)MatchmakingWarProcessStage::join$lambda$16$lambda$13).intValue();
            final UUID uniqueId = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            final int n4 = clanId;
            final Location location = player.getLocation();
            Intrinsics.checkNotNullExpressionValue((Object)location, "getLocation(...)");
            final WarMember member = new WarMember(uniqueId, player, n4, location, false, 16, null);
            this.members.add((Object)member);
            ExtensionsKt.runSync(MatchmakingWarProcessStage::join$lambda$16$lambda$14);
            synchronized (this.readyLock) {
                final int n5 = 0;
                this.changeReadyState((KMutableProperty0<Boolean>)new MatchmakingWarProcessStage$join$1$3.MatchmakingWarProcessStage$join$1$3$1((Object)this), false, this.redClanId, null);
                this.changeReadyState((KMutableProperty0<Boolean>)new MatchmakingWarProcessStage$join$1$3.MatchmakingWarProcessStage$join$1$3$2((Object)this), false, this.blueClanId, null);
                final Unit instance = Unit.INSTANCE;
            }
            this.updateHolograms();
            player.showBossBar(this.bossBar.getBar());
            final Unit instance2 = Unit.INSTANCE;
        }
        finally {
            for (int j = 0; j < n; ++j) {
                lock.lock();
            }
            writeLock.unlock();
        }
    }
    
    @Override
    public void toggleSpectating(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        throw new WarOperationUnsupportedNowException();
    }
    
    @Override
    public void markReady(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final ReentrantReadWriteLock.ReadLock lock = this.membersLock.readLock();
        lock.lock();
        try {
            final int n = 0;
            while (true) {
                for (final Object next : (Iterable)this.members) {
                    final WarMember it = (WarMember)next;
                    final int n2 = 0;
                    if (Intrinsics.areEqual((Object)it.getUuid(), (Object)player.getUniqueId())) {
                        final WarMember warMember = (WarMember)next;
                        final WarMember warMember2 = warMember;
                        if (warMember2 == null) {
                            throw new CallerNotWarMemberException();
                        }
                        final WarMember member = warMember2;
                        final Iterable $this$count$iv = (Iterable)this.members;
                        final int $i$f$count = 0;
                        int n3;
                        if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                            n3 = 0;
                        }
                        else {
                            int count$iv = 0;
                            for (final Object element$iv : $this$count$iv) {
                                final WarMember it2 = (WarMember)element$iv;
                                final int n4 = 0;
                                if (it2.getClanId() == member.getClanId() && ++count$iv < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                            n3 = count$iv;
                        }
                        final int teamSize = n3;
                        if (teamSize < this.getConfig().getWars().getMinTeamSize()) {
                            throw new CallerClanWarTeamIsTooSmallException(teamSize, this.getConfig().getWars().getMinTeamSize());
                        }
                        this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ?>)MatchmakingWarProcessStage::markReady$lambda$21$lambda$19);
                        synchronized (this.readyLock) {
                            final int n5 = 0;
                            this.changeReadyState((KMutableProperty0<Boolean>)((member.getClanId() == this.redClanId) ? new MatchmakingWarProcessStage$markReady$1$2.MatchmakingWarProcessStage$markReady$1$2$1((Object)this) : ((KMutableProperty0)new MatchmakingWarProcessStage$markReady$1$2.MatchmakingWarProcessStage$markReady$1$2$2((Object)this))), true, member.getClanId(), (CommandSender)player);
                            if (this.blueClanReady && this.redClanReady) {
                                final FightWarProcessStageFactory fightWarProcessStageFactory = this.fightWarProcessStageFactory;
                                final int redClanId = this.redClanId;
                                final int blueClanId = this.blueClanId;
                                final ObjectSet of = FastSet.objects.of((Collection)this.members);
                                Intrinsics.checkNotNullExpressionValue((Object)of, "of(...)");
                                this.result = new StartNewStageResult(fightWarProcessStageFactory.create(redClanId, blueClanId, (Collection<WarMember>)of));
                            }
                            final Unit instance = Unit.INSTANCE;
                        }
                        this.updateHolograms();
                        final Unit instance2 = Unit.INSTANCE;
                        return;
                    }
                }
                final WarMember warMember = null;
                continue;
            }
        }
        finally {
            lock.unlock();
        }
    }
    
    @Override
    public void markUnready(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final ReentrantReadWriteLock.ReadLock lock = this.membersLock.readLock();
        lock.lock();
        try {
            final int n = 0;
            while (true) {
                for (final Object next : (Iterable)this.members) {
                    final WarMember it = (WarMember)next;
                    final int n2 = 0;
                    if (Intrinsics.areEqual((Object)it.getUuid(), (Object)player.getUniqueId())) {
                        final WarMember warMember = (WarMember)next;
                        final WarMember warMember2 = warMember;
                        if (warMember2 == null) {
                            throw new CallerNotWarMemberException();
                        }
                        final WarMember member = warMember2;
                        this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ?>)MatchmakingWarProcessStage::markUnready$lambda$25$lambda$23);
                        synchronized (this.readyLock) {
                            final int n3 = 0;
                            this.changeReadyState((KMutableProperty0<Boolean>)((member.getClanId() == this.redClanId) ? new MatchmakingWarProcessStage$markUnready$1$2.MatchmakingWarProcessStage$markUnready$1$2$1((Object)this) : ((KMutableProperty0)new MatchmakingWarProcessStage$markUnready$1$2.MatchmakingWarProcessStage$markUnready$1$2$2((Object)this))), false, member.getClanId(), (CommandSender)player);
                            final Unit instance = Unit.INSTANCE;
                        }
                        this.updateHolograms();
                        final Unit instance2 = Unit.INSTANCE;
                        return;
                    }
                }
                final WarMember warMember = null;
                continue;
            }
        }
        finally {
            lock.unlock();
        }
    }
    
    @Override
    public boolean isWarMember(@NotNull final Player player) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "player"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: getfield        ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage.membersLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //    11: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //    14: astore_2       
        //    15: aload_2        
        //    16: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //    19: nop            
        //    20: iconst_0       
        //    21: istore_3        /* $i$a$-read-MatchmakingWarProcessStage$isWarMember$1 */
        //    22: aload_0         /* this */
        //    23: getfield        ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage.members:Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectSet;
        //    26: checkcast       Ljava/lang/Iterable;
        //    29: astore          $this$any$iv
        //    31: iconst_0       
        //    32: istore          $i$f$any
        //    34: aload           $this$any$iv
        //    36: instanceof      Ljava/util/Collection;
        //    39: ifeq            59
        //    42: aload           $this$any$iv
        //    44: checkcast       Ljava/util/Collection;
        //    47: invokeinterface java/util/Collection.isEmpty:()Z
        //    52: ifeq            59
        //    55: iconst_0       
        //    56: goto            119
        //    59: aload           $this$any$iv
        //    61: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    66: astore          6
        //    68: aload           6
        //    70: invokeinterface java/util/Iterator.hasNext:()Z
        //    75: ifeq            118
        //    78: aload           6
        //    80: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    85: astore          element$iv
        //    87: aload           element$iv
        //    89: checkcast       Lru/elementcraft/clans/model/war/WarMember;
        //    92: astore          it
        //    94: iconst_0       
        //    95: istore          $i$a$-any-MatchmakingWarProcessStage$isWarMember$1$1
        //    97: aload           it
        //    99: invokevirtual   ru/elementcraft/clans/model/war/WarMember.getUuid:()Ljava/util/UUID;
        //   102: aload_1         /* player */
        //   103: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   108: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   111: ifeq            68
        //   114: iconst_1       
        //   115: goto            119
        //   118: iconst_0       
        //   119: nop            
        //   120: istore_3        /* $i$a$-read-MatchmakingWarProcessStage$isWarMember$1 */
        //   121: aload_2        
        //   122: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //   125: iload_3        
        //   126: goto            138
        //   129: astore          4
        //   131: aload_2        
        //   132: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //   135: aload           4
        //   137: athrow         
        //   138: ireturn        
        //    MethodParameters:
        //  Name    Flags  
        //  ------  -----
        //  player  
        //    StackMapTable: 00 06 FF 00 3B 00 06 07 00 02 07 02 3E 07 02 05 01 07 02 0A 01 00 00 FC 00 08 07 02 26 31 FF 00 00 00 06 07 00 02 07 02 3E 07 02 05 01 07 02 0A 01 00 01 01 FF 00 09 00 03 07 00 02 07 02 3E 07 02 05 00 01 07 02 51 FF 00 08 00 06 07 00 02 07 02 3E 07 02 05 01 07 02 0A 01 00 01 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  19     121    129    138    Any
        //  129    131    129    138    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:581)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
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
    
    private final void quit(final Player player) {
        final ReentrantReadWriteLock membersLock = this.membersLock;
        final ReentrantReadWriteLock.ReadLock lock = membersLock.readLock();
        final int n = (membersLock.getWriteHoldCount() == 0) ? membersLock.getReadHoldCount() : 0;
        for (int i = 0; i < n; ++i) {
            lock.unlock();
        }
        final ReentrantReadWriteLock.WriteLock writeLock = membersLock.writeLock();
        writeLock.lock();
        try {
            final int n2 = 0;
            while (true) {
                for (final Object next : (Iterable)this.members) {
                    final WarMember it = (WarMember)next;
                    final int n3 = 0;
                    if (Intrinsics.areEqual((Object)it.getUuid(), (Object)player.getUniqueId())) {
                        final WarMember warMember2 = (WarMember)next;
                        final WarMember warMember3 = warMember2;
                        if (warMember3 == null) {
                            return;
                        }
                        final WarMember warMember = warMember3;
                        warMember.returnToSourceLocation();
                        this.members.remove((Object)warMember);
                        synchronized (this.readyLock) {
                            final int n4 = 0;
                            this.changeReadyState((KMutableProperty0<Boolean>)new MatchmakingWarProcessStage$quit$1$1.MatchmakingWarProcessStage$quit$1$1$1((Object)this), false, this.redClanId, null);
                            this.changeReadyState((KMutableProperty0<Boolean>)new MatchmakingWarProcessStage$quit$1$1.MatchmakingWarProcessStage$quit$1$1$2((Object)this), false, this.blueClanId, null);
                            final Unit instance = Unit.INSTANCE;
                        }
                        this.updateHolograms();
                        player.hideBossBar(this.bossBar.getBar());
                        final Unit instance2 = Unit.INSTANCE;
                        return;
                    }
                }
                final WarMember warMember2 = null;
                continue;
            }
        }
        finally {
            for (int j = 0; j < n; ++j) {
                lock.lock();
            }
            writeLock.unlock();
        }
    }
    
    private final void updateTimeout() {
        final long currentSeconds = RangesKt.coerceAtLeast(java.time.Duration.between(this.startDate, Instant.now()).getSeconds(), 1L);
        final long remainingSeconds = RangesKt.coerceAtLeast(this.maxSeconds - currentSeconds, 1L);
        this.bossBar.updateContent(new TagResolver[] { Formatter.number("seconds", (Number)remainingSeconds) });
        this.bossBar.updateProgressPercent((Number)remainingSeconds, (Number)this.maxSeconds);
        if (currentSeconds >= this.maxSeconds && this.getResult() == null) {
            this.result = new StopWarResult();
            this.timedOut = true;
            final Instant queryCooldownExpiryDate = Instant.now().plus((TemporalAmount)this.getConfig().getWars().getMatchmakingTimeoutCooldown());
            final ClanWarController clanWarController = this.clanWarController;
            final int blueClanId = this.blueClanId;
            Intrinsics.checkNotNull((Object)queryCooldownExpiryDate);
            clanWarController.addQueryCooldown(blueClanId, queryCooldownExpiryDate);
            this.clanWarController.addQueryCooldown(this.redClanId, queryCooldownExpiryDate);
        }
    }
    
    private final void updateHolograms() {
        final ReentrantReadWriteLock.ReadLock lock = this.membersLock.readLock();
        lock.lock();
        try {
            final int n = 0;
            synchronized (this.readyLock) {
                final int n2 = 0;
                final int redClanId = this.redClanId;
                final boolean redClanReady = this.redClanReady;
                final boolean blueClanReady = this.blueClanReady;
                Hologram redTeamHologram;
                if ((redTeamHologram = this.redTeamHologram) == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("redTeamHologram");
                    redTeamHologram = null;
                }
                this.updateHologram(redClanId, redClanReady, blueClanReady, redTeamHologram);
                final int blueClanId = this.blueClanId;
                final boolean blueClanReady2 = this.blueClanReady;
                final boolean redClanReady2 = this.redClanReady;
                Hologram blueTeamHologram;
                if ((blueTeamHologram = this.blueTeamHologram) == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("blueTeamHologram");
                    blueTeamHologram = null;
                }
                this.updateHologram(blueClanId, blueClanReady2, redClanReady2, blueTeamHologram);
                final Unit instance = Unit.INSTANCE;
            }
            final Unit instance2 = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
    }
    
    private final void updateHologram(final int clanId, final boolean isReady, final boolean enemyIsReady, final Hologram hologram) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: aload_0         /* this */
        //     3: invokespecial   ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage.getConfig:()Lru/elementcraft/clans/configuration/Configuration;
        //     6: invokevirtual   ru/elementcraft/clans/configuration/Configuration.getWars:()Lru/elementcraft/clans/configuration/Configuration$Wars;
        //     9: invokevirtual   ru/elementcraft/clans/configuration/Configuration$Wars.getHologramsContent:()Ljava/lang/String;
        //    12: checkcast       Ljava/lang/CharSequence;
        //    15: iconst_1       
        //    16: anewarray       Ljava/lang/String;
        //    19: astore          5
        //    21: aload           5
        //    23: iconst_0       
        //    24: ldc_w           "\n"
        //    27: aastore        
        //    28: aload           5
        //    30: iconst_0       
        //    31: iconst_0       
        //    32: bipush          6
        //    34: aconst_null    
        //    35: invokestatic    kotlin/text/StringsKt.split$default:(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List;
        //    38: checkcast       Ljava/lang/Iterable;
        //    41: astore          5
        //    43: astore          27
        //    45: iconst_0       
        //    46: istore          $i$f$map
        //    48: aload           $this$map$iv
        //    50: astore          7
        //    52: new             Ljava/util/ArrayList;
        //    55: dup            
        //    56: aload           $this$map$iv
        //    58: bipush          10
        //    60: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    63: invokespecial   java/util/ArrayList.<init>:(I)V
        //    66: checkcast       Ljava/util/Collection;
        //    69: astore          destination$iv$iv
        //    71: iconst_0       
        //    72: istore          $i$f$mapTo
        //    74: aload           $this$mapTo$iv$iv
        //    76: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    81: astore          10
        //    83: aload           10
        //    85: invokeinterface java/util/Iterator.hasNext:()Z
        //    90: ifeq            480
        //    93: aload           10
        //    95: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   100: astore          item$iv$iv
        //   102: aload           destination$iv$iv
        //   104: aload           item$iv$iv
        //   106: checkcast       Ljava/lang/String;
        //   109: astore          12
        //   111: astore          28
        //   113: iconst_0       
        //   114: istore          $i$a$-map-MatchmakingWarProcessStage$updateHologram$1
        //   116: aload           line
        //   118: iconst_4       
        //   119: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   122: astore          14
        //   124: aload           14
        //   126: iconst_0       
        //   127: ldc_w           "this_team_state"
        //   130: aload_0         /* this */
        //   131: getfield        ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage.viewService:Lru/elementcraft/clans/view/ViewService;
        //   134: iload_2         /* isReady */
        //   135: invokevirtual   ru/elementcraft/clans/view/ViewService.asTeamReadyLabel:(Z)Lnet/kyori/adventure/text/ComponentLike;
        //   138: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   141: aastore        
        //   142: aload           14
        //   144: iconst_1       
        //   145: ldc_w           "enemy_team_state"
        //   148: aload_0         /* this */
        //   149: getfield        ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage.viewService:Lru/elementcraft/clans/view/ViewService;
        //   152: iload_3         /* enemyIsReady */
        //   153: invokevirtual   ru/elementcraft/clans/view/ViewService.asTeamReadyLabel:(Z)Lnet/kyori/adventure/text/ComponentLike;
        //   156: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   159: aastore        
        //   160: aload           14
        //   162: iconst_2       
        //   163: ldc_w           "this_team_size"
        //   166: aload_0         /* this */
        //   167: getfield        ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage.members:Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectSet;
        //   170: checkcast       Ljava/lang/Iterable;
        //   173: astore          15
        //   175: astore          16
        //   177: istore          17
        //   179: astore          18
        //   181: astore          19
        //   183: iconst_0       
        //   184: istore          $i$f$count
        //   186: aload           $this$count$iv
        //   188: instanceof      Ljava/util/Collection;
        //   191: ifeq            211
        //   194: aload           $this$count$iv
        //   196: checkcast       Ljava/util/Collection;
        //   199: invokeinterface java/util/Collection.isEmpty:()Z
        //   204: ifeq            211
        //   207: iconst_0       
        //   208: goto            285
        //   211: iconst_0       
        //   212: istore          count$iv
        //   214: aload           $this$count$iv
        //   216: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   221: astore          22
        //   223: aload           22
        //   225: invokeinterface java/util/Iterator.hasNext:()Z
        //   230: ifeq            283
        //   233: aload           22
        //   235: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   240: astore          element$iv
        //   242: aload           element$iv
        //   244: checkcast       Lru/elementcraft/clans/model/war/WarMember;
        //   247: astore          it
        //   249: iconst_0       
        //   250: istore          $i$a$-count-MatchmakingWarProcessStage$updateHologram$1$1
        //   252: aload           it
        //   254: invokevirtual   ru/elementcraft/clans/model/war/WarMember.getClanId:()I
        //   257: iload_1         /* clanId */
        //   258: if_icmpne       265
        //   261: iconst_1       
        //   262: goto            266
        //   265: iconst_0       
        //   266: ifeq            223
        //   269: iinc            count$iv, 1
        //   272: iload           count$iv
        //   274: ifge            223
        //   277: invokestatic    kotlin/collections/CollectionsKt.throwCountOverflow:()V
        //   280: goto            223
        //   283: iload           count$iv
        //   285: istore          26
        //   287: aload           19
        //   289: aload           18
        //   291: iload           17
        //   293: aload           16
        //   295: iload           26
        //   297: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   300: checkcast       Ljava/lang/Number;
        //   303: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Formatter.number:(Ljava/lang/String;Ljava/lang/Number;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   306: aastore        
        //   307: aload           14
        //   309: iconst_3       
        //   310: ldc_w           "enemy_team_size"
        //   313: aload_0         /* this */
        //   314: getfield        ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage.members:Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectSet;
        //   317: checkcast       Ljava/lang/Iterable;
        //   320: astore          15
        //   322: astore          16
        //   324: istore          17
        //   326: astore          18
        //   328: astore          19
        //   330: iconst_0       
        //   331: istore          $i$f$count
        //   333: aload           $this$count$iv
        //   335: instanceof      Ljava/util/Collection;
        //   338: ifeq            358
        //   341: aload           $this$count$iv
        //   343: checkcast       Ljava/util/Collection;
        //   346: invokeinterface java/util/Collection.isEmpty:()Z
        //   351: ifeq            358
        //   354: iconst_0       
        //   355: goto            432
        //   358: iconst_0       
        //   359: istore          count$iv
        //   361: aload           $this$count$iv
        //   363: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   368: astore          22
        //   370: aload           22
        //   372: invokeinterface java/util/Iterator.hasNext:()Z
        //   377: ifeq            430
        //   380: aload           22
        //   382: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   387: astore          element$iv
        //   389: aload           element$iv
        //   391: checkcast       Lru/elementcraft/clans/model/war/WarMember;
        //   394: astore          it
        //   396: iconst_0       
        //   397: istore          $i$a$-count-MatchmakingWarProcessStage$updateHologram$1$2
        //   399: aload           it
        //   401: invokevirtual   ru/elementcraft/clans/model/war/WarMember.getClanId:()I
        //   404: iload_1         /* clanId */
        //   405: if_icmpeq       412
        //   408: iconst_1       
        //   409: goto            413
        //   412: iconst_0       
        //   413: ifeq            370
        //   416: iinc            count$iv, 1
        //   419: iload           count$iv
        //   421: ifge            370
        //   424: invokestatic    kotlin/collections/CollectionsKt.throwCountOverflow:()V
        //   427: goto            370
        //   430: iload           count$iv
        //   432: istore          26
        //   434: aload           19
        //   436: aload           18
        //   438: iload           17
        //   440: aload           16
        //   442: iload           26
        //   444: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   447: checkcast       Ljava/lang/Number;
        //   450: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Formatter.number:(Ljava/lang/String;Ljava/lang/Number;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   453: aastore        
        //   454: aload           14
        //   456: aconst_null    
        //   457: iconst_2       
        //   458: aconst_null    
        //   459: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   462: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   465: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.legacy:(Lnet/kyori/adventure/text/ComponentLike;)Ljava/lang/String;
        //   468: aload           28
        //   470: swap           
        //   471: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   476: pop            
        //   477: goto            83
        //   480: aload           destination$iv$iv
        //   482: checkcast       Ljava/util/List;
        //   485: nop            
        //   486: aload           27
        //   488: swap           
        //   489: invokestatic    eu/decentsoftware/holograms/api/DHAPI.setHologramLines:(Leu/decentsoftware/holograms/api/holograms/Hologram;Ljava/util/List;)V
        //   492: return         
        //    MethodParameters:
        //  Name          Flags  
        //  ------------  -----
        //  clanId        
        //  isReady       
        //  enemyIsReady  
        //  hologram      
        //    StackMapTable: 00 0E FF 00 53 00 1C 07 00 02 01 01 01 07 02 58 07 02 0A 01 07 02 0A 07 02 90 01 07 02 26 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 02 58 00 00 FF 00 7F 00 1D 07 00 02 01 01 01 07 02 58 07 02 0A 01 07 02 0A 07 02 90 01 07 02 26 07 00 04 07 03 6E 01 07 03 93 07 02 0A 07 03 6E 01 07 03 93 07 03 6E 01 00 00 00 00 00 00 07 02 58 07 02 90 00 00 FF 00 0B 00 1D 07 00 02 01 01 01 07 02 58 07 02 0A 01 07 02 0A 07 02 90 01 07 02 26 07 00 04 07 03 6E 01 07 03 93 07 02 0A 07 03 6E 01 07 03 93 07 03 6E 01 01 07 02 26 00 00 00 00 07 02 58 07 02 90 00 00 FF 00 29 00 1D 07 00 02 01 01 01 07 02 58 07 02 0A 01 07 02 0A 07 02 90 01 07 02 26 07 00 04 07 03 6E 01 07 03 93 07 02 0A 07 03 6E 01 07 03 93 07 03 6E 01 01 07 02 26 07 00 04 07 02 36 01 00 07 02 58 07 02 90 00 00 40 01 FF 00 10 00 1D 07 00 02 01 01 01 07 02 58 07 02 0A 01 07 02 0A 07 02 90 01 07 02 26 07 00 04 07 03 6E 01 07 03 93 07 02 0A 07 03 6E 01 07 03 93 07 03 6E 01 01 07 02 26 00 00 00 00 07 02 58 07 02 90 00 00 FF 00 01 00 1D 07 00 02 01 01 01 07 02 58 07 02 0A 01 07 02 0A 07 02 90 01 07 02 26 07 00 04 07 03 6E 01 07 03 93 07 02 0A 07 03 6E 01 07 03 93 07 03 6E 01 00 00 00 00 00 00 07 02 58 07 02 90 00 01 01 FF 00 48 00 1D 07 00 02 01 01 01 07 02 58 07 02 0A 01 07 02 0A 07 02 90 01 07 02 26 07 00 04 07 03 6E 01 07 03 93 07 02 0A 07 03 6E 01 07 03 93 07 03 6E 01 00 00 00 00 00 01 07 02 58 07 02 90 00 00 FF 00 0B 00 1D 07 00 02 01 01 01 07 02 58 07 02 0A 01 07 02 0A 07 02 90 01 07 02 26 07 00 04 07 03 6E 01 07 03 93 07 02 0A 07 03 6E 01 07 03 93 07 03 6E 01 01 07 02 26 00 00 00 01 07 02 58 07 02 90 00 00 FF 00 29 00 1D 07 00 02 01 01 01 07 02 58 07 02 0A 01 07 02 0A 07 02 90 01 07 02 26 07 00 04 07 03 6E 01 07 03 93 07 02 0A 07 03 6E 01 07 03 93 07 03 6E 01 01 07 02 26 07 00 04 07 02 36 01 01 07 02 58 07 02 90 00 00 40 01 FF 00 10 00 1D 07 00 02 01 01 01 07 02 58 07 02 0A 01 07 02 0A 07 02 90 01 07 02 26 07 00 04 07 03 6E 01 07 03 93 07 02 0A 07 03 6E 01 07 03 93 07 03 6E 01 01 07 02 26 00 00 00 01 07 02 58 07 02 90 00 00 FF 00 01 00 1D 07 00 02 01 01 01 07 02 58 07 02 0A 01 07 02 0A 07 02 90 01 07 02 26 07 00 04 07 03 6E 01 07 03 93 07 02 0A 07 03 6E 01 07 03 93 07 03 6E 01 00 00 00 00 00 01 07 02 58 07 02 90 00 01 01 FF 00 2F 00 1C 07 00 02 01 01 01 07 02 58 07 02 0A 01 07 02 0A 07 02 90 01 07 02 26 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 02 58 00 00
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
    
    private final void handleCommandExecution(final PlayerCommandPreprocessEvent event) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   org/bukkit/event/player/PlayerCommandPreprocessEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //     4: dup            
        //     5: ldc_w           "getPlayer(...)"
        //     8: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    11: astore_2        /* player */
        //    12: aload_0         /* this */
        //    13: invokespecial   ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage.getConfig:()Lru/elementcraft/clans/configuration/Configuration;
        //    16: invokevirtual   ru/elementcraft/clans/configuration/Configuration.getWars:()Lru/elementcraft/clans/configuration/Configuration$Wars;
        //    19: invokevirtual   ru/elementcraft/clans/configuration/Configuration$Wars.getBlockedCommands:()Ljava/util/Set;
        //    22: checkcast       Ljava/lang/Iterable;
        //    25: astore_3        /* $this$any$iv */
        //    26: iconst_0       
        //    27: istore          $i$f$any
        //    29: aload_3         /* $this$any$iv */
        //    30: instanceof      Ljava/util/Collection;
        //    33: ifeq            52
        //    36: aload_3         /* $this$any$iv */
        //    37: checkcast       Ljava/util/Collection;
        //    40: invokeinterface java/util/Collection.isEmpty:()Z
        //    45: ifeq            52
        //    48: iconst_0       
        //    49: goto            116
        //    52: aload_3         /* $this$any$iv */
        //    53: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    58: astore          5
        //    60: aload           5
        //    62: invokeinterface java/util/Iterator.hasNext:()Z
        //    67: ifeq            115
        //    70: aload           5
        //    72: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    77: astore          element$iv
        //    79: aload           element$iv
        //    81: checkcast       Ljava/lang/String;
        //    84: astore          it
        //    86: iconst_0       
        //    87: istore          $i$a$-any-MatchmakingWarProcessStage$handleCommandExecution$1
        //    89: aload_1         /* event */
        //    90: invokevirtual   org/bukkit/event/player/PlayerCommandPreprocessEvent.getMessage:()Ljava/lang/String;
        //    93: dup            
        //    94: ldc_w           "getMessage(...)"
        //    97: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   100: aload           it
        //   102: iconst_0       
        //   103: iconst_2       
        //   104: aconst_null    
        //   105: invokestatic    kotlin/text/StringsKt.startsWith$default:(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
        //   108: ifeq            60
        //   111: iconst_1       
        //   112: goto            116
        //   115: iconst_0       
        //   116: ifeq            281
        //   119: aload_0         /* this */
        //   120: getfield        ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage.membersLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //   123: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //   126: astore          4
        //   128: aload           4
        //   130: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //   133: nop            
        //   134: iconst_0       
        //   135: istore          $i$a$-read-MatchmakingWarProcessStage$handleCommandExecution$2
        //   137: aload_0         /* this */
        //   138: getfield        ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage.members:Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectSet;
        //   141: checkcast       Ljava/lang/Iterable;
        //   144: astore          $this$any$iv
        //   146: iconst_0       
        //   147: istore          $i$f$any
        //   149: aload           $this$any$iv
        //   151: instanceof      Ljava/util/Collection;
        //   154: ifeq            174
        //   157: aload           $this$any$iv
        //   159: checkcast       Ljava/util/Collection;
        //   162: invokeinterface java/util/Collection.isEmpty:()Z
        //   167: ifeq            174
        //   170: iconst_0       
        //   171: goto            234
        //   174: aload           $this$any$iv
        //   176: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   181: astore          8
        //   183: aload           8
        //   185: invokeinterface java/util/Iterator.hasNext:()Z
        //   190: ifeq            233
        //   193: aload           8
        //   195: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   200: astore          element$iv
        //   202: aload           element$iv
        //   204: checkcast       Lru/elementcraft/clans/model/war/WarMember;
        //   207: astore          it
        //   209: iconst_0       
        //   210: istore          $i$a$-any-MatchmakingWarProcessStage$handleCommandExecution$2$1
        //   212: aload           it
        //   214: invokevirtual   ru/elementcraft/clans/model/war/WarMember.getUuid:()Ljava/util/UUID;
        //   217: aload_2         /* player */
        //   218: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   223: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   226: ifeq            183
        //   229: iconst_1       
        //   230: goto            234
        //   233: iconst_0       
        //   234: nop            
        //   235: istore          null
        //   237: aload           4
        //   239: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //   242: iload           5
        //   244: goto            257
        //   247: astore          6
        //   249: aload           4
        //   251: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //   254: aload           6
        //   256: athrow         
        //   257: ifeq            281
        //   260: aload_1         /* event */
        //   261: iconst_1       
        //   262: invokevirtual   org/bukkit/event/player/PlayerCommandPreprocessEvent.setCancelled:(Z)V
        //   265: aload_2         /* player */
        //   266: aload_0         /* this */
        //   267: invokespecial   ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   270: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getErrors:()Lru/elementcraft/clans/configuration/MessagesConfiguration$Errors;
        //   273: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration$Errors.getCallerCannotRunThisCommandNow:()Ljava/lang/String;
        //   276: invokeinterface org/bukkit/entity/Player.sendMessage:(Ljava/lang/String;)V
        //   281: return         
        //    MethodParameters:
        //  Name   Flags  
        //  -----  -----
        //  event  
        //    StackMapTable: 00 0B FE 00 34 07 02 3E 07 02 0A 01 FC 00 07 07 02 26 36 FF 00 00 00 05 07 00 02 07 01 CD 07 02 3E 07 02 0A 01 00 01 01 FF 00 39 00 08 07 00 02 07 01 CD 07 02 3E 07 02 0A 07 02 05 01 07 02 0A 01 00 00 FC 00 08 07 02 26 31 FF 00 00 00 08 07 00 02 07 01 CD 07 02 3E 07 02 0A 07 02 05 01 07 02 0A 01 00 01 01 FF 00 0C 00 05 07 00 02 07 01 CD 07 02 3E 07 02 0A 07 02 05 00 01 07 02 51 FF 00 09 00 08 07 00 02 07 01 CD 07 02 3E 07 02 0A 07 02 05 01 07 02 0A 01 00 01 01 FF 00 17 00 04 07 00 02 07 01 CD 07 02 3E 07 02 0A 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  133    237    247    257    Any
        //  247    249    247    257    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:581)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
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
    
    private final void sendReminders() {
        if (!this.redClanReady) {
            this.sendRemindersForClan(this.redClanId);
        }
        if (!this.blueClanReady) {
            this.sendRemindersForClan(this.blueClanId);
        }
    }
    
    private final void sendRemindersForClan(final int clanId) {
        ExtensionsKt.asyncOnly();
        final ReentrantReadWriteLock.ReadLock lock = this.membersLock.readLock();
        lock.lock();
        try {
            final int n = 0;
            this.clanController.forEachOnlineMember(clanId, (Function2<? super PlayerData, ? super Player, Unit>)MatchmakingWarProcessStage::sendRemindersForClan$lambda$41$lambda$40);
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
    }
    
    private final void changeReadyState(final KMutableProperty0<Boolean> property, final boolean state, final int clanId, final CommandSender sender) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface kotlin/reflect/KMutableProperty0.get:()Ljava/lang/Object;
        //     6: checkcast       Ljava/lang/Boolean;
        //     9: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    12: iload_2         /* state */
        //    13: if_icmpeq       178
        //    16: aload_1         /* property */
        //    17: iload_2         /* state */
        //    18: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    21: invokeinterface kotlin/reflect/KMutableProperty0.set:(Ljava/lang/Object;)V
        //    26: aload_0         /* this */
        //    27: getfield        ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage.membersLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //    30: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //    33: astore          5
        //    35: aload           5
        //    37: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //    40: nop            
        //    41: iconst_0       
        //    42: istore          $i$a$-read-MatchmakingWarProcessStage$changeReadyState$1
        //    44: aload_0         /* this */
        //    45: getfield        ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage.members:Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectSet;
        //    48: checkcast       Ljava/lang/Iterable;
        //    51: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //    54: iload_3         /* clanId */
        //    55: invokedynamic   BootstrapMethod #14, invoke:(I)Lkotlin/jvm/functions/Function1;
        //    60: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    63: invokedynamic   BootstrapMethod #15, invoke:()Lkotlin/jvm/functions/Function1;
        //    68: invokestatic    kotlin/sequences/SequencesKt.map:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    71: invokestatic    kotlin/sequences/SequencesKt.toList:(Lkotlin/sequences/Sequence;)Ljava/util/List;
        //    74: checkcast       Ljava/lang/Iterable;
        //    77: astore          7
        //    79: nop            
        //    80: iconst_0       
        //    81: istore          $i$f$forEach
        //    83: aload           $this$forEach$iv
        //    85: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    90: astore          9
        //    92: aload           9
        //    94: invokeinterface java/util/Iterator.hasNext:()Z
        //    99: ifeq            153
        //   102: aload           9
        //   104: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   109: astore          element$iv
        //   111: aload           element$iv
        //   113: checkcast       Lorg/bukkit/entity/Player;
        //   116: astore          it
        //   118: iconst_0       
        //   119: istore          $i$a$-forEach-MatchmakingWarProcessStage$changeReadyState$1$3
        //   121: aload           it
        //   123: iload_2         /* state */
        //   124: ifeq            137
        //   127: aload_0         /* this */
        //   128: invokespecial   ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   131: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getWarYourTeamToggledReady:()Ljava/lang/String;
        //   134: goto            144
        //   137: aload_0         /* this */
        //   138: invokespecial   ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   141: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getWarYourTeamToggledNotReady:()Ljava/lang/String;
        //   144: invokeinterface org/bukkit/entity/Player.sendMessage:(Ljava/lang/String;)V
        //   149: nop            
        //   150: goto            92
        //   153: nop            
        //   154: nop            
        //   155: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   158: astore          6
        //   160: aload           5
        //   162: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //   165: goto            214
        //   168: astore          7
        //   170: aload           5
        //   172: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //   175: aload           7
        //   177: athrow         
        //   178: aload           sender
        //   180: dup            
        //   181: ifnull          213
        //   184: iload_2         /* state */
        //   185: ifeq            198
        //   188: aload_0         /* this */
        //   189: invokespecial   ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   192: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getWarYourTeamAlreadyReady:()Ljava/lang/String;
        //   195: goto            205
        //   198: aload_0         /* this */
        //   199: invokespecial   ru/elementcraft/clans/model/war/stage/impl/MatchmakingWarProcessStage.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   202: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getWarYourTeamAlreadyNotReady:()Ljava/lang/String;
        //   205: invokeinterface org/bukkit/command/CommandSender.sendMessage:(Ljava/lang/String;)V
        //   210: goto            214
        //   213: pop            
        //   214: return         
        //    Signature:
        //  (Lkotlin/reflect/KMutableProperty0<Ljava/lang/Boolean;>;ZILorg/bukkit/command/CommandSender;)V
        //    MethodParameters:
        //  Name      Flags  
        //  --------  -----
        //  property  
        //  state     
        //  clanId    
        //  sender    
        //    StackMapTable: 00 0A FF 00 5C 00 0A 07 00 02 07 02 D7 01 01 07 03 0A 07 02 05 01 07 02 0A 01 07 02 26 00 00 FF 00 2C 00 0D 07 00 02 07 02 D7 01 01 07 03 0A 07 02 05 01 07 02 0A 01 07 02 26 07 00 04 07 02 3E 01 00 01 07 02 3E FF 00 06 00 0D 07 00 02 07 02 D7 01 01 07 03 0A 07 02 05 01 07 02 0A 01 07 02 26 07 00 04 07 02 3E 01 00 02 07 02 3E 07 03 6E F8 00 08 FF 00 0E 00 06 07 00 02 07 02 D7 01 01 07 03 0A 07 02 05 00 01 07 02 51 FA 00 09 53 07 03 0A FF 00 06 00 05 07 00 02 07 02 D7 01 01 07 03 0A 00 02 07 03 0A 07 03 6E 47 07 03 0A 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  40     160    168    178    Any
        //  168    170    168    178    Any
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
    
    private static final void start$lambda$0(final MatchmakingWarProcessStage this$0) {
        this$0.sendReminders();
    }
    
    private static final void start$lambda$1(final MatchmakingWarProcessStage this$0) {
        this$0.updateTimeout();
    }
    
    private static final Unit start$lambda$2(final MatchmakingWarProcessStage this$0, final PlayerQuitEvent it) {
        final Player player = it.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player, "getPlayer(...)");
        this$0.quit(player);
        return Unit.INSTANCE;
    }
    
    private static final void start$lambda$3(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit start$lambda$5(final MatchmakingWarProcessStage this$0, final PlayerQuitClanEvent event) {
        final Player onlinePlayer = event.getPlayer().getOnlinePlayer();
        if (onlinePlayer != null) {
            final Player it = onlinePlayer;
            final int n = 0;
            this$0.quit(it);
        }
        return Unit.INSTANCE;
    }
    
    private static final void start$lambda$6(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit start$lambda$7(final MatchmakingWarProcessStage this$0, final PlayerCommandPreprocessEvent it) {
        Intrinsics.checkNotNull((Object)it);
        this$0.handleCommandExecution(it);
        return Unit.INSTANCE;
    }
    
    private static final void start$lambda$8(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Pair stop$lambda$11$lambda$9(final MatchmakingWarProcessStage this$0, final WarMember it) {
        return TuplesKt.to((Object)it, (Object)this$0.server.getPlayer(it.getUuid()));
    }
    
    private static final int join$lambda$16$lambda$13(final Player $player, final MatchmakingWarProcessStage this$0, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData playerData = $this$read.player(uniqueId);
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
        final int redClanId = this$0.redClanId;
        final Integer id = clan.getId();
        Label_0145: {
            if (id != null) {
                if (redClanId == id) {
                    break Label_0145;
                }
            }
            final int blueClanId = this$0.blueClanId;
            final Integer id2 = clan.getId();
            if (id2 != null) {
                if (blueClanId == id2) {
                    break Label_0145;
                }
            }
            throw new CallerClanNotWarMemberException();
        }
        final Integer id3 = clan.getId();
        Intrinsics.checkNotNull((Object)id3);
        return id3;
    }
    
    private static final boolean join$lambda$16$lambda$14(final Player $player, final int $clanId, final MatchmakingWarProcessStage this$0) {
        return $player.teleport((($clanId == this$0.blueClanId) ? this$0.getConfig().getWars().getBlueTeamRoom() : this$0.getConfig().getWars().getRedTeamRoom()).toLocation());
    }
    
    private static final Unit markReady$lambda$21$lambda$19(final Player $player, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final MemberPermission permission = MemberPermission.WAR_CONTROL;
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final MemberRole role = $this$read.player(uniqueId).getRole();
        if (role == null || !role.hasPermission(permission)) {
            throw new NoPermissionException(permission);
        }
        return Unit.INSTANCE;
    }
    
    private static final Unit markUnready$lambda$25$lambda$23(final Player $player, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final MemberPermission permission = MemberPermission.WAR_CONTROL;
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final MemberRole role = $this$read.player(uniqueId).getRole();
        if (role == null || !role.hasPermission(permission)) {
            throw new NoPermissionException(permission);
        }
        return Unit.INSTANCE;
    }
    
    private static final Unit sendRemindersForClan$lambda$41$lambda$40(final MatchmakingWarProcessStage this$0, final PlayerData <unused var>, final Player player) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final Iterable $this$any$iv = (Iterable)this$0.members;
        final int $i$f$any = 0;
        boolean b = false;
        Label_0107: {
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                b = false;
            }
            else {
                for (final Object element$iv : $this$any$iv) {
                    final WarMember it = (WarMember)element$iv;
                    final int n = 0;
                    if (Intrinsics.areEqual((Object)it.getUuid(), (Object)player.getUniqueId())) {
                        b = true;
                        break Label_0107;
                    }
                }
                b = false;
            }
        }
        if (b) {
            return Unit.INSTANCE;
        }
        player.sendMessage((ComponentLike)this$0.getMessages().getWarJoinReminder());
        return Unit.INSTANCE;
    }
    
    private static final boolean changeReadyState$lambda$45$lambda$42(final int $clanId, final WarMember it) {
        return it.getClanId() == $clanId;
    }
    
    private static final Player changeReadyState$lambda$45$lambda$43(final WarMember it) {
        return it.getPlayer();
    }
}
