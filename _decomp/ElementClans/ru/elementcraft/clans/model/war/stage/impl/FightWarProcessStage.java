// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.war.stage.impl;

import java.util.List;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Item;
import org.bukkit.entity.Entity;
import me.lucko.helper.serialize.BlockRegion;
import com.earth2me.essentials.User;
import com.earth2me.essentials.Essentials;
import ru.elementcraft.commons.paper.spectate.exceptions.PlayerNotSpectatorException;
import java.util.Map;
import net.kyori.adventure.text.Component;
import ru.elementcraft.clans.model.entity.ClanData;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.bukkit.command.CommandSender;
import kotlin.jvm.functions.Function1;
import kotlin.Unit;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import ru.elementcraft.commons.paper.spectate.events.PlayerStoppedSpectatingEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.Location;
import ru.elementcraft.commons.paper.ExtensionsKt;
import kotlin.random.Random;
import kotlin.sequences.SequencesKt;
import kotlin.collections.CollectionsKt;
import me.lucko.helper.serialize.Point;
import java.util.Iterator;
import ru.elementcraft.clans.model.exception.WarOperationUnsupportedNowException;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import org.bukkit.plugin.RegisteredServiceProvider;
import kotlin.ranges.RangesKt;
import java.time.temporal.Temporal;
import java.time.temporal.TemporalAmount;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.Duration;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import ru.elementcraft.commons.paper.spectate.SpectateService;
import java.time.Instant;
import ru.elementcraft.commons.paper.SmartLifoCompositeTerminable;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.clans.controller.ClanWarController;
import ru.elementcraft.clans.controller.DataService;
import ru.elementcraft.clans.view.ViewService;
import org.bukkit.Server;
import ru.elementcraft.clans.controller.ClanController;
import ru.elementcraft.clans.configuration.Configuration;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.model.war.WarMember;
import java.util.Collection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.clans.model.war.stage.WarProcessStage;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000²\u0001
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u001e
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
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b
                                                   
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010	
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0002\b\b
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001RBy\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020
                                                   0	\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0	\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u00102\u001a\u000203H\u0016J\u0010\u00104\u001a\u0002032\u0006\u00105\u001a\u00020/H\u0016J\u0010\u00106\u001a\u0002032\u0006\u00107\u001a\u000208H\u0016J\u0010\u00109\u001a\u0002032\u0006\u00107\u001a\u000208H\u0016J\u0010\u0010:\u001a\u0002032\u0006\u00107\u001a\u000208H\u0016J\u0010\u0010;\u001a\u0002032\u0006\u00107\u001a\u000208H\u0016J\u0010\u0010<\u001a\u00020/2\u0006\u00107\u001a\u000208H\u0016J\b\u0010=\u001a\u000203H\u0002J\u001e\u0010>\u001a\u0002032\u0006\u0010?\u001a\u00020\u00032\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\u0006H\u0002J\u0018\u0010B\u001a\u0002032\u0006\u00107\u001a\u0002082\u0006\u0010C\u001a\u00020/H\u0002J\u0010\u0010D\u001a\u0002032\u0006\u0010E\u001a\u00020FH\u0002J\u0010\u0010G\u001a\u0002032\u0006\u0010E\u001a\u00020HH\u0002J\u0010\u0010I\u001a\u0002032\u0006\u0010E\u001a\u00020JH\u0002J\u0010\u0010K\u001a\u0002032\u0006\u0010E\u001a\u00020LH\u0002J\u0010\u0010M\u001a\u0002032\u0006\u0010E\u001a\u00020NH\u0002J\u0010\u0010O\u001a\u0002032\u0006\u0010P\u001a\u00020\u0007H\u0002J\u0010\u0010Q\u001a\u00020/2\u0006\u0010?\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020
                                                   0	X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0	X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002
                                                   \u0000R"\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c@RX\u0096\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020
                                                   8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010"R\u0014\u0010#\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0016\u0010(\u001a
                                                    **\u0004\u0018\u00010)0)X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0016\u0010+\u001a
                                                    **\u0004\u0018\u00010)0)X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002
                                                   \u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006S""" }, d2 = { "Lru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage;", "Lru/elementcraft/clans/model/war/stage/WarProcessStage;", "redClanId", "", "blueClanId", "members", "", "Lru/elementcraft/clans/model/war/WarMember;", "messagesConfiguration", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "configurationProvider", "Lru/elementcraft/clans/configuration/Configuration;", "clanController", "Lru/elementcraft/clans/controller/ClanController;", "server", "Lorg/bukkit/Server;", "viewService", "Lru/elementcraft/clans/view/ViewService;", "dataService", "Lru/elementcraft/clans/controller/DataService;", "clanWarController", "Lru/elementcraft/clans/controller/ClanWarController;", "logger", "Lorg/slf4j/Logger;", "<init>", "(IILjava/util/Collection;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/clans/controller/ClanController;Lorg/bukkit/Server;Lru/elementcraft/clans/view/ViewService;Lru/elementcraft/clans/controller/DataService;Lru/elementcraft/clans/controller/ClanWarController;Lorg/slf4j/Logger;)V", "value", "Lru/elementcraft/clans/model/war/stage/WarProcessStage$Result;", "result", "getResult", "()Lru/elementcraft/clans/model/war/stage/WarProcessStage$Result;", "messages", "getMessages", "()Lru/elementcraft/clans/configuration/MessagesConfiguration;", "config", "getConfig", "()Lru/elementcraft/clans/configuration/Configuration;", "compositeTerminable", "Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;", "startDate", "Ljava/time/Instant;", "kotlin.jvm.PlatformType", "timeoutDate", "maxSeconds", "", "timedOut", "", "spectateService", "Lru/elementcraft/commons/paper/spectate/SpectateService;", "start", "", "stop", "force", "toggleSpectating", "player", "Lorg/bukkit/entity/Player;", "join", "markReady", "markUnready", "isWarMember", "updateTimeout", "teleportTeamMembers", "clanId", "locations", "Lme/lucko/helper/serialize/Point;", "startSpectating", "warMember", "handleDeath", "event", "Lorg/bukkit/event/entity/PlayerDeathEvent;", "handleQuit", "Lorg/bukkit/event/player/PlayerQuitEvent;", "handleJoin", "Lorg/bukkit/event/player/PlayerJoinEvent;", "handleStopSpectating", "Lru/elementcraft/commons/paper/spectate/events/PlayerStoppedSpectatingEvent;", "handleCommandExecution", "Lorg/bukkit/event/player/PlayerCommandPreprocessEvent;", "killVirtually", "member", "isClanDead", "FightSpectateOwner", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        FightWarProcessStage.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 FightWarProcessStage.kt
                        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage
                        + 2 _Sequences.kt
                        kotlin/sequences/SequencesKt___SequencesKt
                        + 3 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 4 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 5 _Maps.kt
                        kotlin/collections/MapsKt___MapsKt
                        + 6 _Arrays.kt
                        kotlin/collections/ArraysKt___ArraysKt
                        *L
                        1#1,358:1
                        1317#2,2:359
                        607#2:385
                        763#2,2:417
                        779#2,4:419
                        1228#2,2:426
                        618#2:436
                        618#2:437
                        1557#3:361
                        1628#3,3:362
                        1863#3,2:365
                        774#3:367
                        865#3,2:368
                        774#3:370
                        865#3,2:371
                        1557#3:373
                        1628#3,3:374
                        1863#3,2:377
                        1557#3:379
                        1628#3,3:380
                        1863#3,2:383
                        1557#3:387
                        1628#3,3:388
                        1863#3,2:391
                        1557#3:393
                        1628#3,3:394
                        1863#3,2:397
                        1755#3,3:399
                        1557#3:402
                        1628#3,3:403
                        1863#3,2:406
                        1755#3,3:408
                        1557#3:411
                        1628#3,3:412
                        1863#3,2:415
                        1755#3,3:423
                        1863#3,2:428
                        1863#3,2:432
                        1#4:386
                        216#5,2:430
                        216#5,2:438
                        12567#6,2:434
                        *S KotlinDebug
                        *F
                        + 1 FightWarProcessStage.kt
                        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage
                        *L
                        105#1:359,2
                        171#1:385
                        280#1:417,2
                        280#1:419,4
                        349#1:426,2
                        205#1:436
                        208#1:437
                        149#1:361
                        149#1:362,3
                        149#1:365,2
                        155#1:367
                        155#1:368,2
                        156#1:370
                        156#1:371,2
                        159#1:373
                        159#1:374,3
                        159#1:377,2
                        160#1:379
                        160#1:380,3
                        160#1:383,2
                        214#1:387
                        214#1:388,3
                        214#1:391,2
                        220#1:393
                        220#1:394,3
                        220#1:397,2
                        227#1:399,3
                        239#1:402
                        239#1:403,3
                        239#1:406,2
                        257#1:408,3
                        267#1:411
                        267#1:412,3
                        267#1:415,2
                        335#1:423,3
                        108#1:428,2
                        142#1:432,2
                        123#1:430,2
                        283#1:438,2
                        204#1:434,2
                        *E
                        """ })
public final class FightWarProcessStage implements WarProcessStage
{
    private final int redClanId;
    private final int blueClanId;
    @NotNull
    private final Collection<WarMember> members;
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
    @Nullable
    private Result result;
    @NotNull
    private final SmartLifoCompositeTerminable compositeTerminable;
    private final Instant startDate;
    private final Instant timeoutDate;
    private final long maxSeconds;
    private boolean timedOut;
    @NotNull
    private final SpectateService spectateService;
    
    @Inject
    public FightWarProcessStage(@Assisted("redClanId") final int redClanId, @Assisted("blueClanId") final int blueClanId, @Assisted @NotNull final Collection<WarMember> members, @NotNull final ConfigurationProvider<MessagesConfiguration> messagesConfiguration, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ClanController clanController, @NotNull final Server server, @NotNull final ViewService viewService, @NotNull final DataService dataService, @NotNull final ClanWarController clanWarController, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)members, "members");
        Intrinsics.checkNotNullParameter((Object)messagesConfiguration, "messagesConfiguration");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)viewService, "viewService");
        Intrinsics.checkNotNullParameter((Object)dataService, "dataService");
        Intrinsics.checkNotNullParameter((Object)clanWarController, "clanWarController");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        this.redClanId = redClanId;
        this.blueClanId = blueClanId;
        this.members = members;
        this.messagesConfiguration = messagesConfiguration;
        this.configurationProvider = configurationProvider;
        this.clanController = clanController;
        this.server = server;
        this.viewService = viewService;
        this.dataService = dataService;
        this.clanWarController = clanWarController;
        this.compositeTerminable = new SmartLifoCompositeTerminable(logger, (Duration)null, 2, (DefaultConstructorMarker)null);
        this.startDate = Instant.now();
        this.timeoutDate = this.startDate.plus((TemporalAmount)this.getConfig().getWars().getWarFightMaxDuration());
        this.maxSeconds = RangesKt.coerceAtLeast(java.time.Duration.between(this.startDate, this.timeoutDate).getSeconds(), 1L);
        final RegisteredServiceProvider registration = this.server.getServicesManager().getRegistration((Class)SpectateService.class);
        final SpectateService spectateService = (registration != null) ? ((SpectateService)registration.getProvider()) : null;
        Intrinsics.checkNotNull((Object)spectateService);
        this.spectateService = spectateService;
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
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_0         /* this */
        //     2: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.redClanId:I
        //     5: aload_0         /* this */
        //     6: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.getConfig:()Lru/elementcraft/clans/configuration/Configuration;
        //     9: invokevirtual   ru/elementcraft/clans/configuration/Configuration.getWars:()Lru/elementcraft/clans/configuration/Configuration$Wars;
        //    12: invokevirtual   ru/elementcraft/clans/configuration/Configuration$Wars.getRedTeamSpawns:()Ljava/util/Set;
        //    15: checkcast       Ljava/util/Collection;
        //    18: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.teleportTeamMembers:(ILjava/util/Collection;)V
        //    21: aload_0         /* this */
        //    22: aload_0         /* this */
        //    23: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.blueClanId:I
        //    26: aload_0         /* this */
        //    27: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.getConfig:()Lru/elementcraft/clans/configuration/Configuration;
        //    30: invokevirtual   ru/elementcraft/clans/configuration/Configuration.getWars:()Lru/elementcraft/clans/configuration/Configuration$Wars;
        //    33: invokevirtual   ru/elementcraft/clans/configuration/Configuration$Wars.getBlueTeamSpawns:()Ljava/util/Set;
        //    36: checkcast       Ljava/util/Collection;
        //    39: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.teleportTeamMembers:(ILjava/util/Collection;)V
        //    42: ldc_w           Lorg/bukkit/event/entity/PlayerDeathEvent;.class
        //    45: getstatic       org/bukkit/event/EventPriority.MONITOR:Lorg/bukkit/event/EventPriority;
        //    48: invokestatic    me/lucko/helper/Events.subscribe:(Ljava/lang/Class;Lorg/bukkit/event/EventPriority;)Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //    51: aload_0         /* this */
        //    52: invokedynamic   BootstrapMethod #0, invoke:(Lru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage;)Lkotlin/jvm/functions/Function1;
        //    57: invokedynamic   BootstrapMethod #1, accept:(Lkotlin/jvm/functions/Function1;)Ljava/util/function/Consumer;
        //    62: invokeinterface me/lucko/helper/event/functional/single/SingleSubscriptionBuilder.handler:(Ljava/util/function/Consumer;)Lme/lucko/helper/event/SingleSubscription;
        //    67: aload_0         /* this */
        //    68: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.compositeTerminable:Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;
        //    71: checkcast       Lme/lucko/helper/terminable/TerminableConsumer;
        //    74: invokeinterface me/lucko/helper/event/SingleSubscription.bindWith:(Lme/lucko/helper/terminable/TerminableConsumer;)V
        //    79: ldc_w           Lorg/bukkit/event/player/PlayerQuitEvent;.class
        //    82: invokestatic    me/lucko/helper/Events.subscribe:(Ljava/lang/Class;)Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //    85: aload_0         /* this */
        //    86: invokedynamic   BootstrapMethod #2, invoke:(Lru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage;)Lkotlin/jvm/functions/Function1;
        //    91: invokedynamic   BootstrapMethod #3, accept:(Lkotlin/jvm/functions/Function1;)Ljava/util/function/Consumer;
        //    96: invokeinterface me/lucko/helper/event/functional/single/SingleSubscriptionBuilder.handler:(Ljava/util/function/Consumer;)Lme/lucko/helper/event/SingleSubscription;
        //   101: aload_0         /* this */
        //   102: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.compositeTerminable:Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;
        //   105: checkcast       Lme/lucko/helper/terminable/TerminableConsumer;
        //   108: invokeinterface me/lucko/helper/event/SingleSubscription.bindWith:(Lme/lucko/helper/terminable/TerminableConsumer;)V
        //   113: ldc_w           Lorg/bukkit/event/player/PlayerJoinEvent;.class
        //   116: invokestatic    me/lucko/helper/Events.subscribe:(Ljava/lang/Class;)Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //   119: aload_0         /* this */
        //   120: invokedynamic   BootstrapMethod #4, invoke:(Lru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage;)Lkotlin/jvm/functions/Function1;
        //   125: invokedynamic   BootstrapMethod #5, accept:(Lkotlin/jvm/functions/Function1;)Ljava/util/function/Consumer;
        //   130: invokeinterface me/lucko/helper/event/functional/single/SingleSubscriptionBuilder.handler:(Ljava/util/function/Consumer;)Lme/lucko/helper/event/SingleSubscription;
        //   135: aload_0         /* this */
        //   136: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.compositeTerminable:Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;
        //   139: checkcast       Lme/lucko/helper/terminable/TerminableConsumer;
        //   142: invokeinterface me/lucko/helper/event/SingleSubscription.bindWith:(Lme/lucko/helper/terminable/TerminableConsumer;)V
        //   147: ldc_w           Lru/elementcraft/commons/paper/spectate/events/PlayerStoppedSpectatingEvent;.class
        //   150: invokestatic    me/lucko/helper/Events.subscribe:(Ljava/lang/Class;)Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //   153: aload_0         /* this */
        //   154: invokedynamic   BootstrapMethod #6, invoke:(Lru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage;)Lkotlin/jvm/functions/Function1;
        //   159: invokedynamic   BootstrapMethod #7, accept:(Lkotlin/jvm/functions/Function1;)Ljava/util/function/Consumer;
        //   164: invokeinterface me/lucko/helper/event/functional/single/SingleSubscriptionBuilder.handler:(Ljava/util/function/Consumer;)Lme/lucko/helper/event/SingleSubscription;
        //   169: aload_0         /* this */
        //   170: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.compositeTerminable:Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;
        //   173: checkcast       Lme/lucko/helper/terminable/TerminableConsumer;
        //   176: invokeinterface me/lucko/helper/event/SingleSubscription.bindWith:(Lme/lucko/helper/terminable/TerminableConsumer;)V
        //   181: ldc_w           Lorg/bukkit/event/player/PlayerCommandPreprocessEvent;.class
        //   184: invokestatic    me/lucko/helper/Events.subscribe:(Ljava/lang/Class;)Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //   187: aload_0         /* this */
        //   188: invokedynamic   BootstrapMethod #8, invoke:(Lru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage;)Lkotlin/jvm/functions/Function1;
        //   193: invokedynamic   BootstrapMethod #9, accept:(Lkotlin/jvm/functions/Function1;)Ljava/util/function/Consumer;
        //   198: invokeinterface me/lucko/helper/event/functional/single/SingleSubscriptionBuilder.handler:(Ljava/util/function/Consumer;)Lme/lucko/helper/event/SingleSubscription;
        //   203: aload_0         /* this */
        //   204: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.compositeTerminable:Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;
        //   207: checkcast       Lme/lucko/helper/terminable/TerminableConsumer;
        //   210: invokeinterface me/lucko/helper/event/SingleSubscription.bindWith:(Lme/lucko/helper/terminable/TerminableConsumer;)V
        //   215: invokestatic    me/lucko/helper/Schedulers.builder:()Lme/lucko/helper/scheduler/builder/TaskBuilder;
        //   218: invokeinterface me/lucko/helper/scheduler/builder/TaskBuilder.async:()Lme/lucko/helper/scheduler/builder/TaskBuilder$ThreadContextual;
        //   223: dup            
        //   224: ldc_w           "async(...)"
        //   227: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   230: lconst_1       
        //   231: invokestatic    java/time/Duration.ofSeconds:(J)Ljava/time/Duration;
        //   234: dup            
        //   235: ldc_w           "ofSeconds(...)"
        //   238: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   241: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.every:(Lme/lucko/helper/scheduler/builder/TaskBuilder$ThreadContextual;Ljava/time/Duration;)Lme/lucko/helper/scheduler/builder/ContextualTaskBuilder;
        //   244: aload_0         /* this */
        //   245: invokedynamic   BootstrapMethod #10, run:(Lru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage;)Ljava/lang/Runnable;
        //   250: invokeinterface me/lucko/helper/scheduler/builder/ContextualTaskBuilder.run:(Ljava/lang/Runnable;)Lme/lucko/helper/scheduler/Task;
        //   255: aload_0         /* this */
        //   256: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.compositeTerminable:Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;
        //   259: checkcast       Lme/lucko/helper/terminable/TerminableConsumer;
        //   262: invokeinterface me/lucko/helper/scheduler/Task.bindWith:(Lme/lucko/helper/terminable/TerminableConsumer;)V
        //   267: aload_0         /* this */
        //   268: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.members:Ljava/util/Collection;
        //   271: checkcast       Ljava/lang/Iterable;
        //   274: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //   277: aload_0         /* this */
        //   278: invokedynamic   BootstrapMethod #11, invoke:(Lru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage;)Lkotlin/jvm/functions/Function1;
        //   283: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //   286: astore_1       
        //   287: nop            
        //   288: iconst_0       
        //   289: istore_2        /* $i$f$forEach */
        //   290: aload_1         /* $this$forEach$iv */
        //   291: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //   296: astore_3       
        //   297: aload_3        
        //   298: invokeinterface java/util/Iterator.hasNext:()Z
        //   303: ifeq            334
        //   306: aload_3        
        //   307: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   312: astore          element$iv
        //   314: aload           element$iv
        //   316: checkcast       Lru/elementcraft/clans/model/war/WarMember;
        //   319: astore          it
        //   321: iconst_0       
        //   322: istore          $i$a$-forEach-FightWarProcessStage$start$8
        //   324: aload_0         /* this */
        //   325: aload           it
        //   327: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.killVirtually:(Lru/elementcraft/clans/model/war/WarMember;)V
        //   330: nop            
        //   331: goto            297
        //   334: nop            
        //   335: aload_0         /* this */
        //   336: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.dataService:Lru/elementcraft/clans/controller/DataService;
        //   339: aload_0         /* this */
        //   340: invokedynamic   BootstrapMethod #12, invoke:(Lru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage;)Lkotlin/jvm/functions/Function1;
        //   345: invokevirtual   ru/elementcraft/clans/controller/DataService.read:(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
        //   348: pop            
        //   349: return         
        //    StackMapTable: 00 02 FE 01 29 07 01 FB 01 07 02 01 24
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
    
    @Override
    public void stop(final boolean force) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.compositeTerminable:Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;
        //     4: invokevirtual   ru/elementcraft/commons/paper/SmartLifoCompositeTerminable.closeAndReportException:()V
        //     7: aload_0         /* this */
        //     8: invokedynamic   BootstrapMethod #13, invoke:(Lru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage;)Lkotlin/jvm/functions/Function0;
        //    13: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.runSync:(Lkotlin/jvm/functions/Function0;)Lme/lucko/helper/promise/Promise;
        //    16: invokeinterface me/lucko/helper/promise/Promise.join:()Ljava/lang/Object;
        //    21: pop            
        //    22: ldc_w           Lcom/earth2me/essentials/Essentials;.class
        //    25: invokestatic    org/bukkit/plugin/java/JavaPlugin.getPlugin:(Ljava/lang/Class;)Lorg/bukkit/plugin/java/JavaPlugin;
        //    28: dup            
        //    29: ldc_w           "getPlugin(...)"
        //    32: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    35: checkcast       Lcom/earth2me/essentials/Essentials;
        //    38: astore_2        /* essentials */
        //    39: aload_0         /* this */
        //    40: aload_2         /* essentials */
        //    41: invokedynamic   BootstrapMethod #14, invoke:(Lru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage;Lcom/earth2me/essentials/Essentials;)Lkotlin/jvm/functions/Function0;
        //    46: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.runSync:(Lkotlin/jvm/functions/Function0;)Lme/lucko/helper/promise/Promise;
        //    49: invokeinterface me/lucko/helper/promise/Promise.join:()Ljava/lang/Object;
        //    54: pop            
        //    55: aload_0         /* this */
        //    56: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.timedOut:Z
        //    59: ifeq            236
        //    62: aload_0         /* this */
        //    63: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.members:Ljava/util/Collection;
        //    66: checkcast       Ljava/lang/Iterable;
        //    69: astore_3        /* $this$map$iv */
        //    70: iconst_0       
        //    71: istore          $i$f$map
        //    73: aload_3         /* $this$map$iv */
        //    74: astore          5
        //    76: new             Ljava/util/ArrayList;
        //    79: dup            
        //    80: aload_3         /* $this$map$iv */
        //    81: bipush          10
        //    83: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    86: invokespecial   java/util/ArrayList.<init>:(I)V
        //    89: checkcast       Ljava/util/Collection;
        //    92: astore          destination$iv$iv
        //    94: iconst_0       
        //    95: istore          $i$f$mapTo
        //    97: aload           $this$mapTo$iv$iv
        //    99: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   104: astore          8
        //   106: aload           8
        //   108: invokeinterface java/util/Iterator.hasNext:()Z
        //   113: ifeq            156
        //   116: aload           8
        //   118: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   123: astore          item$iv$iv
        //   125: aload           destination$iv$iv
        //   127: aload           item$iv$iv
        //   129: checkcast       Lru/elementcraft/clans/model/war/WarMember;
        //   132: astore          10
        //   134: astore          29
        //   136: iconst_0       
        //   137: istore          $i$a$-map-FightWarProcessStage$stop$3
        //   139: aload           it
        //   141: invokevirtual   ru/elementcraft/clans/model/war/WarMember.getPlayer:()Lorg/bukkit/entity/Player;
        //   144: aload           29
        //   146: swap           
        //   147: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   152: pop            
        //   153: goto            106
        //   156: aload           destination$iv$iv
        //   158: checkcast       Ljava/util/List;
        //   161: nop            
        //   162: checkcast       Ljava/lang/Iterable;
        //   165: astore_3       
        //   166: nop            
        //   167: iconst_0       
        //   168: istore          $i$f$forEach
        //   170: aload_3         /* $this$forEach$iv */
        //   171: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   176: astore          5
        //   178: aload           5
        //   180: invokeinterface java/util/Iterator.hasNext:()Z
        //   185: ifeq            232
        //   188: aload           5
        //   190: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   195: astore          element$iv
        //   197: aload           element$iv
        //   199: checkcast       Lorg/bukkit/entity/Player;
        //   202: astore          it
        //   204: iconst_0       
        //   205: istore          $i$a$-forEach-FightWarProcessStage$stop$4
        //   207: aload           it
        //   209: aload_0         /* this */
        //   210: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   213: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getWarTimeoutTitle:()Lru/elementcraft/commons/paper/configuration/configurate/type/TitleConfiguration;
        //   216: iconst_0       
        //   217: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   220: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/TitleConfiguration.createTitle:([Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;)Lnet/kyori/adventure/title/Title;
        //   223: invokeinterface org/bukkit/entity/Player.showTitle:(Lnet/kyori/adventure/title/Title;)V
        //   228: nop            
        //   229: goto            178
        //   232: nop            
        //   233: goto            1776
        //   236: aload_0         /* this */
        //   237: aload_0         /* this */
        //   238: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.blueClanId:I
        //   241: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.isClanDead:(I)Z
        //   244: ifne            251
        //   247: iconst_1       
        //   248: goto            252
        //   251: iconst_0       
        //   252: istore_3        /* blueClanWon */
        //   253: iload_3         /* blueClanWon */
        //   254: ifeq            264
        //   257: aload_0         /* this */
        //   258: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.blueClanId:I
        //   261: goto            268
        //   264: aload_0         /* this */
        //   265: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.redClanId:I
        //   268: istore          winnerClanId
        //   270: iload_3         /* blueClanWon */
        //   271: ifeq            281
        //   274: aload_0         /* this */
        //   275: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.redClanId:I
        //   278: goto            285
        //   281: aload_0         /* this */
        //   282: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.blueClanId:I
        //   285: istore          loserClanId
        //   287: aload_0         /* this */
        //   288: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.members:Ljava/util/Collection;
        //   291: checkcast       Ljava/lang/Iterable;
        //   294: astore          $this$filter$iv
        //   296: iconst_0       
        //   297: istore          $i$f$filter
        //   299: aload           $this$filter$iv
        //   301: astore          9
        //   303: new             Ljava/util/ArrayList;
        //   306: dup            
        //   307: invokespecial   java/util/ArrayList.<init>:()V
        //   310: checkcast       Ljava/util/Collection;
        //   313: astore          destination$iv$iv
        //   315: iconst_0       
        //   316: istore          $i$f$filterTo
        //   318: aload           $this$filterTo$iv$iv
        //   320: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   325: astore          12
        //   327: aload           12
        //   329: invokeinterface java/util/Iterator.hasNext:()Z
        //   334: ifeq            387
        //   337: aload           12
        //   339: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   344: astore          element$iv$iv
        //   346: aload           element$iv$iv
        //   348: checkcast       Lru/elementcraft/clans/model/war/WarMember;
        //   351: astore          it
        //   353: iconst_0       
        //   354: istore          $i$a$-filter-FightWarProcessStage$stop$winners$1
        //   356: aload           it
        //   358: invokevirtual   ru/elementcraft/clans/model/war/WarMember.getClanId:()I
        //   361: iload           winnerClanId
        //   363: if_icmpne       370
        //   366: iconst_1       
        //   367: goto            371
        //   370: iconst_0       
        //   371: ifeq            327
        //   374: aload           destination$iv$iv
        //   376: aload           element$iv$iv
        //   378: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   383: pop            
        //   384: goto            327
        //   387: aload           destination$iv$iv
        //   389: checkcast       Ljava/util/List;
        //   392: nop            
        //   393: astore          winners
        //   395: aload_0         /* this */
        //   396: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.members:Ljava/util/Collection;
        //   399: checkcast       Ljava/lang/Iterable;
        //   402: astore          $this$filter$iv
        //   404: iconst_0       
        //   405: istore          $i$f$filter
        //   407: aload           $this$filter$iv
        //   409: astore          10
        //   411: new             Ljava/util/ArrayList;
        //   414: dup            
        //   415: invokespecial   java/util/ArrayList.<init>:()V
        //   418: checkcast       Ljava/util/Collection;
        //   421: astore          destination$iv$iv
        //   423: iconst_0       
        //   424: istore          $i$f$filterTo
        //   426: aload           $this$filterTo$iv$iv
        //   428: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   433: astore          13
        //   435: aload           13
        //   437: invokeinterface java/util/Iterator.hasNext:()Z
        //   442: ifeq            495
        //   445: aload           13
        //   447: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   452: astore          element$iv$iv
        //   454: aload           element$iv$iv
        //   456: checkcast       Lru/elementcraft/clans/model/war/WarMember;
        //   459: astore          it
        //   461: iconst_0       
        //   462: istore          $i$a$-filter-FightWarProcessStage$stop$losers$1
        //   464: aload           it
        //   466: invokevirtual   ru/elementcraft/clans/model/war/WarMember.getClanId:()I
        //   469: iload           loserClanId
        //   471: if_icmpne       478
        //   474: iconst_1       
        //   475: goto            479
        //   478: iconst_0       
        //   479: ifeq            435
        //   482: aload           destination$iv$iv
        //   484: aload           element$iv$iv
        //   486: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   491: pop            
        //   492: goto            435
        //   495: aload           destination$iv$iv
        //   497: checkcast       Ljava/util/List;
        //   500: nop            
        //   501: astore          losers
        //   503: aload           winners
        //   505: checkcast       Ljava/lang/Iterable;
        //   508: astore          $this$map$iv
        //   510: iconst_0       
        //   511: istore          $i$f$map
        //   513: aload           $this$map$iv
        //   515: astore          10
        //   517: new             Ljava/util/ArrayList;
        //   520: dup            
        //   521: aload           $this$map$iv
        //   523: bipush          10
        //   525: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   528: invokespecial   java/util/ArrayList.<init>:(I)V
        //   531: checkcast       Ljava/util/Collection;
        //   534: astore          destination$iv$iv
        //   536: iconst_0       
        //   537: istore          $i$f$mapTo
        //   539: aload           $this$mapTo$iv$iv
        //   541: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   546: astore          13
        //   548: aload           13
        //   550: invokeinterface java/util/Iterator.hasNext:()Z
        //   555: ifeq            598
        //   558: aload           13
        //   560: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   565: astore          item$iv$iv
        //   567: aload           destination$iv$iv
        //   569: aload           item$iv$iv
        //   571: checkcast       Lru/elementcraft/clans/model/war/WarMember;
        //   574: astore          15
        //   576: astore          29
        //   578: iconst_0       
        //   579: istore          $i$a$-map-FightWarProcessStage$stop$5
        //   581: aload           it
        //   583: invokevirtual   ru/elementcraft/clans/model/war/WarMember.getPlayer:()Lorg/bukkit/entity/Player;
        //   586: aload           29
        //   588: swap           
        //   589: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   594: pop            
        //   595: goto            548
        //   598: aload           destination$iv$iv
        //   600: checkcast       Ljava/util/List;
        //   603: nop            
        //   604: checkcast       Ljava/lang/Iterable;
        //   607: astore          8
        //   609: nop            
        //   610: iconst_0       
        //   611: istore          $i$f$forEach
        //   613: aload           $this$forEach$iv
        //   615: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   620: astore          10
        //   622: aload           10
        //   624: invokeinterface java/util/Iterator.hasNext:()Z
        //   629: ifeq            676
        //   632: aload           10
        //   634: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   639: astore          element$iv
        //   641: aload           element$iv
        //   643: checkcast       Lorg/bukkit/entity/Player;
        //   646: astore          it
        //   648: iconst_0       
        //   649: istore          $i$a$-forEach-FightWarProcessStage$stop$6
        //   651: aload           it
        //   653: aload_0         /* this */
        //   654: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   657: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getWarWinTitle:()Lru/elementcraft/commons/paper/configuration/configurate/type/TitleConfiguration;
        //   660: iconst_0       
        //   661: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   664: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/TitleConfiguration.createTitle:([Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;)Lnet/kyori/adventure/title/Title;
        //   667: invokeinterface org/bukkit/entity/Player.showTitle:(Lnet/kyori/adventure/title/Title;)V
        //   672: nop            
        //   673: goto            622
        //   676: nop            
        //   677: aload           losers
        //   679: checkcast       Ljava/lang/Iterable;
        //   682: astore          $this$map$iv
        //   684: iconst_0       
        //   685: istore          $i$f$map
        //   687: aload           $this$map$iv
        //   689: astore          10
        //   691: new             Ljava/util/ArrayList;
        //   694: dup            
        //   695: aload           $this$map$iv
        //   697: bipush          10
        //   699: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   702: invokespecial   java/util/ArrayList.<init>:(I)V
        //   705: checkcast       Ljava/util/Collection;
        //   708: astore          destination$iv$iv
        //   710: iconst_0       
        //   711: istore          $i$f$mapTo
        //   713: aload           $this$mapTo$iv$iv
        //   715: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   720: astore          13
        //   722: aload           13
        //   724: invokeinterface java/util/Iterator.hasNext:()Z
        //   729: ifeq            772
        //   732: aload           13
        //   734: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   739: astore          item$iv$iv
        //   741: aload           destination$iv$iv
        //   743: aload           item$iv$iv
        //   745: checkcast       Lru/elementcraft/clans/model/war/WarMember;
        //   748: astore          15
        //   750: astore          29
        //   752: iconst_0       
        //   753: istore          $i$a$-map-FightWarProcessStage$stop$7
        //   755: aload           it
        //   757: invokevirtual   ru/elementcraft/clans/model/war/WarMember.getPlayer:()Lorg/bukkit/entity/Player;
        //   760: aload           29
        //   762: swap           
        //   763: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   768: pop            
        //   769: goto            722
        //   772: aload           destination$iv$iv
        //   774: checkcast       Ljava/util/List;
        //   777: nop            
        //   778: checkcast       Ljava/lang/Iterable;
        //   781: astore          8
        //   783: nop            
        //   784: iconst_0       
        //   785: istore          $i$f$forEach
        //   787: aload           $this$forEach$iv
        //   789: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   794: astore          10
        //   796: aload           10
        //   798: invokeinterface java/util/Iterator.hasNext:()Z
        //   803: ifeq            850
        //   806: aload           10
        //   808: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   813: astore          element$iv
        //   815: aload           element$iv
        //   817: checkcast       Lorg/bukkit/entity/Player;
        //   820: astore          it
        //   822: iconst_0       
        //   823: istore          $i$a$-forEach-FightWarProcessStage$stop$8
        //   825: aload           it
        //   827: aload_0         /* this */
        //   828: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   831: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getWarLoseTitle:()Lru/elementcraft/commons/paper/configuration/configurate/type/TitleConfiguration;
        //   834: iconst_0       
        //   835: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   838: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/TitleConfiguration.createTitle:([Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;)Lnet/kyori/adventure/title/Title;
        //   841: invokeinterface org/bukkit/entity/Player.showTitle:(Lnet/kyori/adventure/title/Title;)V
        //   846: nop            
        //   847: goto            796
        //   850: nop            
        //   851: aload_0         /* this */
        //   852: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.clanWarController:Lru/elementcraft/clans/controller/ClanWarController;
        //   855: invokevirtual   ru/elementcraft/clans/controller/ClanWarController.getArenaRegion:()Lme/lucko/helper/serialize/BlockRegion;
        //   858: astore          region
        //   860: aload_0         /* this */
        //   861: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.server:Lorg/bukkit/Server;
        //   864: aload_0         /* this */
        //   865: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.clanWarController:Lru/elementcraft/clans/controller/ClanWarController;
        //   868: invokevirtual   ru/elementcraft/clans/controller/ClanWarController.getArenaRegion:()Lme/lucko/helper/serialize/BlockRegion;
        //   871: invokevirtual   me/lucko/helper/serialize/BlockRegion.getMin:()Lme/lucko/helper/serialize/BlockPosition;
        //   874: invokevirtual   me/lucko/helper/serialize/BlockPosition.getWorld:()Ljava/lang/String;
        //   877: invokeinterface org/bukkit/Server.getWorld:(Ljava/lang/String;)Lorg/bukkit/World;
        //   882: dup            
        //   883: ifnonnull       901
        //   886: pop            
        //   887: new             Ljava/lang/IllegalStateException;
        //   890: dup            
        //   891: ldc_w           "World for arena region is null"
        //   894: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   897: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   900: athrow         
        //   901: astore          world
        //   903: aload           world
        //   905: invokeinterface org/bukkit/World.getEntities:()Ljava/util/List;
        //   910: dup            
        //   911: ldc_w           "getEntities(...)"
        //   914: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   917: checkcast       Ljava/lang/Iterable;
        //   920: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //   923: aload           region
        //   925: invokedynamic   BootstrapMethod #15, invoke:(Lme/lucko/helper/serialize/BlockRegion;)Lkotlin/jvm/functions/Function1;
        //   930: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //   933: invokedynamic   BootstrapMethod #16, invoke:()Lkotlin/jvm/functions/Function1;
        //   938: invokestatic    kotlin/sequences/SequencesKt.mapNotNull:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //   941: invokedynamic   BootstrapMethod #17, invoke:()Lkotlin/jvm/functions/Function1;
        //   946: invokestatic    kotlin/sequences/SequencesKt.onEach:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //   949: invokedynamic   BootstrapMethod #18, invoke:()Lkotlin/jvm/functions/Function1;
        //   954: invokestatic    kotlin/sequences/SequencesKt.map:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //   957: astore          12
        //   959: nop            
        //   960: iconst_0       
        //   961: istore          $i$f$sortedBy
        //   963: aload           $this$sortedBy$iv
        //   965: new             Lru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage$stop$$inlined$sortedBy$1;
        //   968: dup            
        //   969: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage$stop$$inlined$sortedBy$1.<init>:()V
        //   972: checkcast       Ljava/util/Comparator;
        //   975: invokestatic    kotlin/sequences/SequencesKt.sortedWith:(Lkotlin/sequences/Sequence;Ljava/util/Comparator;)Lkotlin/sequences/Sequence;
        //   978: getstatic       ru/elementcraft/commons/__libraries__/io/github/blackbaroness/fastutilextender/common/list/FastList.objects:Lru/elementcraft/commons/__libraries__/io/github/blackbaroness/fastutilextender/common/list/factory/ObjectListFactory;
        //   981: invokevirtual   ru/elementcraft/commons/__libraries__/io/github/blackbaroness/fastutilextender/common/list/factory/ObjectListFactory.create:()Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectList;
        //   984: dup            
        //   985: ldc_w           "create(...)"
        //   988: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   991: checkcast       Ljava/util/Collection;
        //   994: invokestatic    kotlin/sequences/SequencesKt.toCollection:(Lkotlin/sequences/Sequence;Ljava/util/Collection;)Ljava/util/Collection;
        //   997: dup            
        //   998: ldc_w           "toCollection(...)"
        //  1001: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1004: checkcast       Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectList;
        //  1007: astore          items
        //  1009: bipush          7
        //  1011: istore          itemsToDisplay
        //  1013: aload           items
        //  1015: checkcast       Ljava/lang/Iterable;
        //  1018: astore          13
        //  1020: iconst_0       
        //  1021: istore          14
        //  1023: aload           13
        //  1025: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1030: astore          15
        //  1032: aload           15
        //  1034: invokeinterface java/util/Iterator.hasNext:()Z
        //  1039: ifeq            1082
        //  1042: aload           15
        //  1044: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1049: astore          16
        //  1051: iload           14
        //  1053: aload           16
        //  1055: checkcast       Lorg/bukkit/inventory/ItemStack;
        //  1058: astore          17
        //  1060: istore          29
        //  1062: iconst_0       
        //  1063: istore          $i$a$-sumOfInt-FightWarProcessStage$stop$totalAmount$1
        //  1065: aload           it
        //  1067: invokevirtual   org/bukkit/inventory/ItemStack.getAmount:()I
        //  1070: istore          30
        //  1072: iload           29
        //  1074: iload           30
        //  1076: iadd           
        //  1077: istore          14
        //  1079: goto            1032
        //  1082: iload           14
        //  1084: istore          totalAmount
        //  1086: aload           items
        //  1088: invokeinterface ru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectList.size:()I
        //  1093: istore          stackAmount
        //  1095: aload_0         /* this */
        //  1096: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.getConfig:()Lru/elementcraft/clans/configuration/Configuration;
        //  1099: invokevirtual   ru/elementcraft/clans/configuration/Configuration.getWars:()Lru/elementcraft/clans/configuration/Configuration$Wars;
        //  1102: invokevirtual   ru/elementcraft/clans/configuration/Configuration$Wars.getRewardChestItem:()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //  1105: astore          template
        //  1107: iconst_0       
        //  1108: istore          $i$a$-let-FightWarProcessStage$stop$rewardBox$1
        //  1110: aload           template
        //  1112: aconst_null    
        //  1113: iconst_0       
        //  1114: aconst_null    
        //  1115: aload           template
        //  1117: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.getLore:()Ljava/util/List;
        //  1120: checkcast       Ljava/lang/Iterable;
        //  1123: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //  1126: ldc_w           "%total_amount%"
        //  1129: iload           totalAmount
        //  1131: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1134: checkcast       Ljava/lang/Number;
        //  1137: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.replace:(Lkotlin/sequences/Sequence;Ljava/lang/String;Ljava/lang/Number;)Lkotlin/sequences/Sequence;
        //  1140: ldc_w           "%stack_count%"
        //  1143: iload           stackAmount
        //  1145: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1148: checkcast       Ljava/lang/Number;
        //  1151: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.replace:(Lkotlin/sequences/Sequence;Ljava/lang/String;Ljava/lang/Number;)Lkotlin/sequences/Sequence;
        //  1154: ldc_w           "%extra_items%"
        //  1157: iload           stackAmount
        //  1159: iload           itemsToDisplay
        //  1161: isub           
        //  1162: iconst_0       
        //  1163: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //  1166: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1169: checkcast       Ljava/lang/Number;
        //  1172: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.replace:(Lkotlin/sequences/Sequence;Ljava/lang/String;Ljava/lang/Number;)Lkotlin/sequences/Sequence;
        //  1175: astore          18
        //  1177: astore          19
        //  1179: istore          20
        //  1181: astore          21
        //  1183: astore          22
        //  1185: iconst_0       
        //  1186: istore          $i$a$-let-FightWarProcessStage$stop$rewardBox$1$1
        //  1188: aconst_null    
        //  1189: astore          result
        //  1191: aload           lore
        //  1193: astore          result
        //  1195: iconst_0       
        //  1196: istore          25
        //  1198: iload           25
        //  1200: iload           itemsToDisplay
        //  1202: if_icmpge       1291
        //  1205: iload           25
        //  1207: istore          index
        //  1209: iconst_0       
        //  1210: istore          $i$a$-repeat-FightWarProcessStage$stop$rewardBox$1$1$1
        //  1212: aload           result
        //  1214: iload           index
        //  1216: iconst_1       
        //  1217: iadd           
        //  1218: invokedynamic   BootstrapMethod #19, makeConcatWithConstants:(I)Ljava/lang/String;
        //  1223: aload           items
        //  1225: invokeinterface ru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectList.size:()I
        //  1230: iload           index
        //  1232: if_icmple       1263
        //  1235: getstatic       ru/elementcraft/commons/paper/configuration/PaperCommonsConfigurationProvider.Companion:Lru/elementcraft/commons/paper/configuration/PaperCommonsConfigurationProvider$Companion;
        //  1238: aload           items
        //  1240: iload           index
        //  1242: invokeinterface ru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectList.get:(I)Ljava/lang/Object;
        //  1247: dup            
        //  1248: ldc_w           "get(...)"
        //  1251: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1254: checkcast       Lorg/bukkit/inventory/ItemStack;
        //  1257: invokevirtual   ru/elementcraft/commons/paper/configuration/PaperCommonsConfigurationProvider$Companion.formatItem:(Lorg/bukkit/inventory/ItemStack;)Lnet/kyori/adventure/text/Component;
        //  1260: goto            1276
        //  1263: ldc_w           "<gray>-"
        //  1266: iconst_0       
        //  1267: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //  1270: aconst_null    
        //  1271: iconst_2       
        //  1272: aconst_null    
        //  1273: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //  1276: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //  1279: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.replace:(Lkotlin/sequences/Sequence;Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lkotlin/sequences/Sequence;
        //  1282: astore          result
        //  1284: nop            
        //  1285: iinc            25, 1
        //  1288: goto            1198
        //  1291: aload           result
        //  1293: astore          28
        //  1295: aload           22
        //  1297: aload           21
        //  1299: iload           20
        //  1301: aload           19
        //  1303: aload           28
        //  1305: nop            
        //  1306: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.wrap:(Lkotlin/sequences/Sequence;)Ljava/util/List;
        //  1309: aconst_null    
        //  1310: aconst_null    
        //  1311: aconst_null    
        //  1312: aconst_null    
        //  1313: aconst_null    
        //  1314: sipush          503
        //  1317: aconst_null    
        //  1318: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.copy$default:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;ILjava/lang/Object;)Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //  1321: nop            
        //  1322: nop            
        //  1323: astore          it
        //  1325: iconst_0       
        //  1326: istore          $i$a$-let-FightWarProcessStage$stop$rewardBox$2
        //  1328: aload           it
        //  1330: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.toItem:()Lorg/bukkit/inventory/ItemStack;
        //  1333: astore          18
        //  1335: aload           18
        //  1337: astore          item
        //  1339: iconst_0       
        //  1340: istore          $i$a$-also-FightWarProcessStage$stop$rewardBox$2$1
        //  1342: getstatic       ru/elementcraft/commons/paper/itemstorage/ItemBox.Companion:Lru/elementcraft/commons/paper/itemstorage/ItemBox$Companion;
        //  1345: ldc_w           "clanWarRewardBox"
        //  1348: aload           item
        //  1350: aload           items
        //  1352: checkcast       Ljava/util/Collection;
        //  1355: invokevirtual   ru/elementcraft/commons/paper/itemstorage/ItemBox$Companion.fill:(Ljava/lang/String;Lorg/bukkit/inventory/ItemStack;Ljava/util/Collection;)V
        //  1358: aload           18
        //  1360: nop            
        //  1361: nop            
        //  1362: astore          rewardBox
        //  1364: aload_0         /* this */
        //  1365: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.dataService:Lru/elementcraft/clans/controller/DataService;
        //  1368: aload           winners
        //  1370: invokedynamic   BootstrapMethod #20, invoke:(Ljava/util/List;)Lkotlin/jvm/functions/Function1;
        //  1375: invokevirtual   ru/elementcraft/clans/controller/DataService.read:(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
        //  1378: checkcast       Lru/elementcraft/clans/model/war/WarMember;
        //  1381: astore          rewardTarget
        //  1383: aload           rewardTarget
        //  1385: ifnonnull       1558
        //  1388: aload           winners
        //  1390: checkcast       Ljava/lang/Iterable;
        //  1393: astore          $this$map$iv
        //  1395: iconst_0       
        //  1396: istore          $i$f$map
        //  1398: aload           $this$map$iv
        //  1400: astore          18
        //  1402: new             Ljava/util/ArrayList;
        //  1405: dup            
        //  1406: aload           $this$map$iv
        //  1408: bipush          10
        //  1410: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //  1413: invokespecial   java/util/ArrayList.<init>:(I)V
        //  1416: checkcast       Ljava/util/Collection;
        //  1419: astore          destination$iv$iv
        //  1421: iconst_0       
        //  1422: istore          $i$f$mapTo
        //  1424: aload           $this$mapTo$iv$iv
        //  1426: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1431: astore          21
        //  1433: aload           21
        //  1435: invokeinterface java/util/Iterator.hasNext:()Z
        //  1440: ifeq            1483
        //  1443: aload           21
        //  1445: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1450: astore          item$iv$iv
        //  1452: aload           destination$iv$iv
        //  1454: aload           item$iv$iv
        //  1456: checkcast       Lru/elementcraft/clans/model/war/WarMember;
        //  1459: astore          23
        //  1461: astore          29
        //  1463: iconst_0       
        //  1464: istore          $i$a$-map-FightWarProcessStage$stop$9
        //  1466: aload           it
        //  1468: invokevirtual   ru/elementcraft/clans/model/war/WarMember.getPlayer:()Lorg/bukkit/entity/Player;
        //  1471: aload           29
        //  1473: swap           
        //  1474: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //  1479: pop            
        //  1480: goto            1433
        //  1483: aload           destination$iv$iv
        //  1485: checkcast       Ljava/util/List;
        //  1488: nop            
        //  1489: checkcast       Ljava/lang/Iterable;
        //  1492: astore          16
        //  1494: nop            
        //  1495: iconst_0       
        //  1496: istore          $i$f$forEach
        //  1498: aload           $this$forEach$iv
        //  1500: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1505: astore          18
        //  1507: aload           18
        //  1509: invokeinterface java/util/Iterator.hasNext:()Z
        //  1514: ifeq            1554
        //  1517: aload           18
        //  1519: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1524: astore          element$iv
        //  1526: aload           element$iv
        //  1528: checkcast       Lorg/bukkit/entity/Player;
        //  1531: astore          it
        //  1533: iconst_0       
        //  1534: istore          $i$a$-forEach-FightWarProcessStage$stop$10
        //  1536: aload           it
        //  1538: aload_0         /* this */
        //  1539: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //  1542: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getWarRewardNotGiven:()Ljava/lang/String;
        //  1545: invokeinterface org/bukkit/entity/Player.sendMessage:(Ljava/lang/String;)V
        //  1550: nop            
        //  1551: goto            1507
        //  1554: nop            
        //  1555: goto            1776
        //  1558: aload           rewardTarget
        //  1560: invokevirtual   ru/elementcraft/clans/model/war/WarMember.getPlayer:()Lorg/bukkit/entity/Player;
        //  1563: astore          player
        //  1565: aload           player
        //  1567: aload           rewardBox
        //  1569: invokedynamic   BootstrapMethod #21, invoke:(Lorg/bukkit/entity/Player;Lorg/bukkit/inventory/ItemStack;)Lkotlin/jvm/functions/Function0;
        //  1574: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.runSync:(Lkotlin/jvm/functions/Function0;)Lme/lucko/helper/promise/Promise;
        //  1577: invokeinterface me/lucko/helper/promise/Promise.join:()Ljava/lang/Object;
        //  1582: pop            
        //  1583: aload           winners
        //  1585: checkcast       Ljava/lang/Iterable;
        //  1588: astore          $this$map$iv
        //  1590: iconst_0       
        //  1591: istore          $i$f$map
        //  1593: aload           $this$map$iv
        //  1595: astore          19
        //  1597: new             Ljava/util/ArrayList;
        //  1600: dup            
        //  1601: aload           $this$map$iv
        //  1603: bipush          10
        //  1605: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //  1608: invokespecial   java/util/ArrayList.<init>:(I)V
        //  1611: checkcast       Ljava/util/Collection;
        //  1614: astore          destination$iv$iv
        //  1616: iconst_0       
        //  1617: istore          $i$f$mapTo
        //  1619: aload           $this$mapTo$iv$iv
        //  1621: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1626: astore          22
        //  1628: aload           22
        //  1630: invokeinterface java/util/Iterator.hasNext:()Z
        //  1635: ifeq            1678
        //  1638: aload           22
        //  1640: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1645: astore          item$iv$iv
        //  1647: aload           destination$iv$iv
        //  1649: aload           item$iv$iv
        //  1651: checkcast       Lru/elementcraft/clans/model/war/WarMember;
        //  1654: astore          24
        //  1656: astore          29
        //  1658: iconst_0       
        //  1659: istore          $i$a$-map-FightWarProcessStage$stop$12
        //  1661: aload           it
        //  1663: invokevirtual   ru/elementcraft/clans/model/war/WarMember.getPlayer:()Lorg/bukkit/entity/Player;
        //  1666: aload           29
        //  1668: swap           
        //  1669: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //  1674: pop            
        //  1675: goto            1628
        //  1678: aload           destination$iv$iv
        //  1680: checkcast       Ljava/util/List;
        //  1683: nop            
        //  1684: checkcast       Ljava/lang/Iterable;
        //  1687: astore          17
        //  1689: nop            
        //  1690: iconst_0       
        //  1691: istore          $i$f$forEach
        //  1693: aload           $this$forEach$iv
        //  1695: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1700: astore          19
        //  1702: aload           19
        //  1704: invokeinterface java/util/Iterator.hasNext:()Z
        //  1709: ifeq            1775
        //  1712: aload           19
        //  1714: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1719: astore          element$iv
        //  1721: aload           element$iv
        //  1723: checkcast       Lorg/bukkit/entity/Player;
        //  1726: astore          it
        //  1728: iconst_0       
        //  1729: istore          $i$a$-forEach-FightWarProcessStage$stop$13
        //  1731: aload           it
        //  1733: checkcast       Lorg/bukkit/command/CommandSender;
        //  1736: aload_0         /* this */
        //  1737: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //  1740: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getWarRewardGiven:()Ljava/lang/String;
        //  1743: iconst_1       
        //  1744: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //  1747: astore          23
        //  1749: aload           23
        //  1751: iconst_0       
        //  1752: ldc_w           "target"
        //  1755: aload           player
        //  1757: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  1762: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //  1765: aastore        
        //  1766: aload           23
        //  1768: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.sendMessage:(Lorg/bukkit/command/CommandSender;Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;)V
        //  1771: nop            
        //  1772: goto            1702
        //  1775: nop            
        //  1776: return         
        //    MethodParameters:
        //  Name   Flags  
        //  -----  -----
        //  force  
        //    StackMapTable: 00 2C FF 00 6A 00 09 07 00 02 01 07 02 39 07 01 E5 01 07 01 E5 07 01 1D 01 07 02 01 00 00 31 FF 00 15 00 07 07 00 02 01 07 02 39 07 01 E5 01 07 02 01 07 00 04 00 00 35 FF 00 03 00 03 07 00 02 01 07 02 39 00 00 0E 40 01 FC 00 0B 01 43 01 FC 00 0C 01 43 01 FF 00 29 00 0D 07 00 02 01 07 02 39 01 01 01 00 07 01 E5 01 07 01 E5 07 01 1D 01 07 02 01 00 00 FE 00 2A 07 00 04 07 02 0A 01 40 01 F8 00 0F FF 00 2F 00 0E 07 00 02 01 07 02 39 01 01 01 07 02 5F 07 01 E5 07 01 E5 01 07 01 E5 07 01 1D 01 07 02 01 00 00 FE 00 2A 07 00 04 07 02 0A 01 40 01 F8 00 0F FF 00 34 00 0E 07 00 02 01 07 02 39 01 01 01 07 02 5F 07 02 5F 07 01 E5 01 07 01 E5 07 01 1D 01 07 02 01 00 00 31 FF 00 17 00 0C 07 00 02 01 07 02 39 01 01 01 07 02 5F 07 02 5F 07 01 E5 01 07 02 01 07 00 04 00 00 35 FF 00 2D 00 0E 07 00 02 01 07 02 39 01 01 01 07 02 5F 07 02 5F 07 01 E5 01 07 01 E5 07 01 1D 01 07 02 01 00 00 31 FF 00 17 00 0C 07 00 02 01 07 02 39 01 01 01 07 02 5F 07 02 5F 07 01 E5 01 07 02 01 07 00 04 00 00 35 FF 00 32 00 0C 07 00 02 01 07 02 39 01 01 01 07 02 5F 07 02 5F 07 02 83 01 07 02 01 07 00 04 00 01 07 02 9C FF 00 82 00 10 07 00 02 01 07 02 39 01 01 01 07 02 5F 07 02 5F 07 02 83 07 02 9C 07 02 EB 01 07 01 FB 07 01 E5 01 07 02 01 00 00 31 FF 00 73 00 1A 07 00 02 01 07 02 39 01 01 01 07 02 5F 07 02 5F 07 02 83 07 02 9C 07 02 EB 01 01 01 01 07 02 01 07 02 F9 01 07 01 FB 05 01 05 07 02 F9 01 07 01 FB 01 00 00 FF 00 40 00 1C 07 00 02 01 07 02 39 01 01 01 07 02 5F 07 02 5F 07 02 83 07 02 9C 07 02 EB 01 01 01 01 07 02 01 07 02 F9 01 07 01 FB 05 01 05 07 02 F9 01 07 01 FB 01 01 01 00 02 07 01 FB 07 03 2B FF 00 0C 00 1C 07 00 02 01 07 02 39 01 01 01 07 02 5F 07 02 5F 07 02 83 07 02 9C 07 02 EB 01 01 01 01 07 02 01 07 02 F9 01 07 01 FB 05 01 05 07 02 F9 01 07 01 FB 01 01 01 00 03 07 01 FB 07 03 2B 07 03 33 F9 00 0E FF 00 8D 00 1D 07 00 02 01 07 02 39 01 01 01 07 02 5F 07 02 5F 07 02 83 07 02 9C 07 02 EB 01 01 01 07 02 ED 07 02 0A 07 01 E5 01 07 01 E5 07 01 1D 01 07 02 01 07 00 04 00 00 01 00 00 07 01 FB 00 00 31 FF 00 17 00 1D 07 00 02 01 07 02 39 01 01 01 07 02 5F 07 02 5F 07 02 83 07 02 9C 07 02 EB 01 01 01 07 02 ED 07 02 0A 07 01 E5 01 07 02 01 07 00 04 00 00 07 00 04 00 00 01 00 00 07 01 FB 00 00 2E FF 00 03 00 1D 07 00 02 01 07 02 39 01 01 01 07 02 5F 07 02 5F 07 02 83 07 02 9C 07 02 EB 01 01 01 07 02 ED 07 02 0A 07 02 F9 01 07 02 ED 07 02 ED 01 05 07 02 F9 01 07 01 FB 01 00 00 07 01 FB 00 00 FF 00 45 00 1D 07 00 02 01 07 02 39 01 01 01 07 02 5F 07 02 5F 07 02 83 07 02 9C 07 02 EB 01 01 01 07 02 ED 07 02 0A 07 00 7C 07 01 E5 01 07 01 E5 07 01 1D 01 07 02 01 00 07 00 04 01 00 00 07 01 FB 00 00 31 FF 00 17 00 1D 07 00 02 01 07 02 39 01 01 01 07 02 5F 07 02 5F 07 02 83 07 02 9C 07 02 EB 01 01 01 07 02 ED 07 02 0A 07 00 7C 07 01 E5 01 07 02 01 07 00 04 00 00 00 07 00 04 01 00 00 07 01 FB 00 00 FB 00 48 FF 00 00 00 07 07 00 02 01 07 02 39 00 01 00 07 00 04 00 00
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
    
    @Override
    public void toggleSpectating(@NotNull final Player player) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "player"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_1         /* player */
        //     8: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //    13: dup            
        //    14: ldc_w           "getUniqueId(...)"
        //    17: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    20: astore_2        /* uuid */
        //    21: aload_0         /* this */
        //    22: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.members:Ljava/util/Collection;
        //    25: checkcast       Ljava/lang/Iterable;
        //    28: astore_3        /* $this$any$iv */
        //    29: iconst_0       
        //    30: istore          $i$f$any
        //    32: aload_3         /* $this$any$iv */
        //    33: instanceof      Ljava/util/Collection;
        //    36: ifeq            55
        //    39: aload_3         /* $this$any$iv */
        //    40: checkcast       Ljava/util/Collection;
        //    43: invokeinterface java/util/Collection.isEmpty:()Z
        //    48: ifeq            55
        //    51: iconst_0       
        //    52: goto            109
        //    55: aload_3         /* $this$any$iv */
        //    56: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    61: astore          5
        //    63: aload           5
        //    65: invokeinterface java/util/Iterator.hasNext:()Z
        //    70: ifeq            108
        //    73: aload           5
        //    75: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    80: astore          element$iv
        //    82: aload           element$iv
        //    84: checkcast       Lru/elementcraft/clans/model/war/WarMember;
        //    87: astore          it
        //    89: iconst_0       
        //    90: istore          $i$a$-any-FightWarProcessStage$toggleSpectating$1
        //    92: aload           it
        //    94: invokevirtual   ru/elementcraft/clans/model/war/WarMember.getUuid:()Ljava/util/UUID;
        //    97: aload_2         /* uuid */
        //    98: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   101: ifeq            63
        //   104: iconst_1       
        //   105: goto            109
        //   108: iconst_0       
        //   109: ifeq            120
        //   112: new             Lru/elementcraft/clans/model/exception/CallerIsWarMemberException;
        //   115: dup            
        //   116: invokespecial   ru/elementcraft/clans/model/exception/CallerIsWarMemberException.<init>:()V
        //   119: athrow         
        //   120: aload_0         /* this */
        //   121: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.spectateService:Lru/elementcraft/commons/paper/spectate/SpectateService;
        //   124: aload_2         /* uuid */
        //   125: invokevirtual   ru/elementcraft/commons/paper/spectate/SpectateService.getLock:(Ljava/util/UUID;)Ljava/util/concurrent/locks/ReentrantLock;
        //   128: checkcast       Ljava/util/concurrent/locks/Lock;
        //   131: astore_3       
        //   132: aload_3        
        //   133: invokeinterface java/util/concurrent/locks/Lock.lock:()V
        //   138: nop            
        //   139: iconst_0       
        //   140: istore          $i$a$-withLock-FightWarProcessStage$toggleSpectating$2
        //   142: aload_0         /* this */
        //   143: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.spectateService:Lru/elementcraft/commons/paper/spectate/SpectateService;
        //   146: aload_2         /* uuid */
        //   147: invokevirtual   ru/elementcraft/commons/paper/spectate/SpectateService.isSpectating:(Ljava/util/UUID;)Lru/elementcraft/commons/paper/spectate/SpectateService$SpectateOwner;
        //   150: astore          spectateOwner
        //   152: aload           spectateOwner
        //   154: instanceof      Lru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage$FightSpectateOwner;
        //   157: ifeq            184
        //   160: aload_0         /* this */
        //   161: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.spectateService:Lru/elementcraft/commons/paper/spectate/SpectateService;
        //   164: aload_1         /* player */
        //   165: invokevirtual   ru/elementcraft/commons/paper/spectate/SpectateService.stopSpectating:(Lorg/bukkit/entity/Player;)V
        //   168: aload_1         /* player */
        //   169: aload_0         /* this */
        //   170: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   173: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getWarSpectatorStop:()Ljava/lang/String;
        //   176: invokeinterface org/bukkit/entity/Player.sendMessage:(Ljava/lang/String;)V
        //   181: goto            397
        //   184: aload_0         /* this */
        //   185: aload_1         /* player */
        //   186: iconst_0       
        //   187: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.startSpectating:(Lorg/bukkit/entity/Player;Z)V
        //   190: aload_1         /* player */
        //   191: aload_0         /* this */
        //   192: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   195: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getWarSpectatorStartSender:()Ljava/lang/String;
        //   198: invokeinterface org/bukkit/entity/Player.sendMessage:(Ljava/lang/String;)V
        //   203: aload_0         /* this */
        //   204: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.members:Ljava/util/Collection;
        //   207: checkcast       Ljava/lang/Iterable;
        //   210: astore          $this$map$iv
        //   212: iconst_0       
        //   213: istore          $i$f$map
        //   215: aload           $this$map$iv
        //   217: astore          8
        //   219: new             Ljava/util/ArrayList;
        //   222: dup            
        //   223: aload           $this$map$iv
        //   225: bipush          10
        //   227: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   230: invokespecial   java/util/ArrayList.<init>:(I)V
        //   233: checkcast       Ljava/util/Collection;
        //   236: astore          destination$iv$iv
        //   238: iconst_0       
        //   239: istore          $i$f$mapTo
        //   241: aload           $this$mapTo$iv$iv
        //   243: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   248: astore          11
        //   250: aload           11
        //   252: invokeinterface java/util/Iterator.hasNext:()Z
        //   257: ifeq            300
        //   260: aload           11
        //   262: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   267: astore          item$iv$iv
        //   269: aload           destination$iv$iv
        //   271: aload           item$iv$iv
        //   273: checkcast       Lru/elementcraft/clans/model/war/WarMember;
        //   276: astore          13
        //   278: astore          14
        //   280: iconst_0       
        //   281: istore          $i$a$-map-FightWarProcessStage$toggleSpectating$2$1
        //   283: aload           it
        //   285: invokevirtual   ru/elementcraft/clans/model/war/WarMember.getPlayer:()Lorg/bukkit/entity/Player;
        //   288: aload           14
        //   290: swap           
        //   291: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   296: pop            
        //   297: goto            250
        //   300: aload           destination$iv$iv
        //   302: checkcast       Ljava/util/List;
        //   305: nop            
        //   306: checkcast       Ljava/lang/Iterable;
        //   309: astore          6
        //   311: nop            
        //   312: iconst_0       
        //   313: istore          $i$f$forEach
        //   315: aload           $this$forEach$iv
        //   317: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   322: astore          8
        //   324: aload           8
        //   326: invokeinterface java/util/Iterator.hasNext:()Z
        //   331: ifeq            396
        //   334: aload           8
        //   336: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   341: astore          element$iv
        //   343: aload           element$iv
        //   345: checkcast       Lorg/bukkit/entity/Player;
        //   348: astore          it
        //   350: iconst_0       
        //   351: istore          $i$a$-forEach-FightWarProcessStage$toggleSpectating$2$2
        //   353: aload           it
        //   355: checkcast       Lorg/bukkit/command/CommandSender;
        //   358: aload_0         /* this */
        //   359: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   362: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getWarSpectatorStartMembers:()Ljava/lang/String;
        //   365: iconst_1       
        //   366: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   369: astore          12
        //   371: aload           12
        //   373: iconst_0       
        //   374: ldc_w           "player"
        //   377: aload_1         /* player */
        //   378: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   383: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   386: aastore        
        //   387: aload           12
        //   389: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.sendMessage:(Lorg/bukkit/command/CommandSender;Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;)V
        //   392: nop            
        //   393: goto            324
        //   396: nop            
        //   397: nop            
        //   398: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   401: astore          4
        //   403: aload_3        
        //   404: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //   409: goto            423
        //   412: astore          5
        //   414: aload_3        
        //   415: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //   420: aload           5
        //   422: athrow         
        //   423: return         
        //    MethodParameters:
        //  Name    Flags  
        //  ------  -----
        //  player  
        //    StackMapTable: 00 0D FE 00 37 07 03 C0 07 01 E5 01 FC 00 07 07 02 01 2C FF 00 00 00 05 07 00 02 07 00 7C 07 03 C0 07 01 E5 01 00 01 01 0A FF 00 3F 00 06 07 00 02 07 00 7C 07 03 C0 07 03 D0 01 07 00 9F 00 00 FF 00 41 00 0C 07 00 02 07 00 7C 07 03 C0 07 03 D0 01 07 00 9F 07 01 E5 01 07 01 E5 07 01 1D 01 07 02 01 00 00 31 FF 00 17 00 0A 07 00 02 07 00 7C 07 03 C0 07 03 D0 01 07 00 9F 07 01 E5 01 07 02 01 07 00 04 00 00 FB 00 47 FF 00 00 00 06 07 00 02 07 00 7C 07 03 C0 07 03 D0 01 07 00 9F 00 00 FF 00 0E 00 04 07 00 02 07 00 7C 07 03 C0 07 03 D0 00 01 07 03 F1 FD 00 0A 07 03 E8 07 00 9F
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  138    403    412    423    Any
        //  412    414    412    423    Any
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
    
    @Override
    public void join(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        throw new WarOperationUnsupportedNowException();
    }
    
    @Override
    public void markReady(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        throw new WarOperationUnsupportedNowException();
    }
    
    @Override
    public void markUnready(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        throw new WarOperationUnsupportedNowException();
    }
    
    @Override
    public boolean isWarMember(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final Iterable $this$any$iv = this.members;
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final WarMember it = (WarMember)element$iv;
                final int n = 0;
                if (Intrinsics.areEqual((Object)it.getUuid(), (Object)player.getUniqueId())) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    private final void updateTimeout() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.timedOut:Z
        //     4: ifeq            8
        //     7: return         
        //     8: aload_0         /* this */
        //     9: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.startDate:Ljava/time/Instant;
        //    12: checkcast       Ljava/time/temporal/Temporal;
        //    15: invokestatic    java/time/Instant.now:()Ljava/time/Instant;
        //    18: checkcast       Ljava/time/temporal/Temporal;
        //    21: invokestatic    java/time/Duration.between:(Ljava/time/temporal/Temporal;Ljava/time/temporal/Temporal;)Ljava/time/Duration;
        //    24: invokevirtual   java/time/Duration.getSeconds:()J
        //    27: lconst_0       
        //    28: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(JJ)J
        //    31: l2i            
        //    32: istore_1        /* currentSeconds */
        //    33: aload_0         /* this */
        //    34: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.maxSeconds:J
        //    37: iload_1         /* currentSeconds */
        //    38: i2l            
        //    39: lsub           
        //    40: l2i            
        //    41: istore_2        /* remainingSeconds */
        //    42: aload_0         /* this */
        //    43: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //    46: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getWarTimeoutMessages:()Ljava/util/Map;
        //    49: iload_2         /* remainingSeconds */
        //    50: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    53: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    58: checkcast       Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //    61: dup            
        //    62: ifnull          243
        //    65: astore_3       
        //    66: aload_3        
        //    67: astore          message
        //    69: iconst_0       
        //    70: istore          $i$a$-also-FightWarProcessStage$updateTimeout$1
        //    72: aload_0         /* this */
        //    73: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.members:Ljava/util/Collection;
        //    76: checkcast       Ljava/lang/Iterable;
        //    79: astore          $this$map$iv
        //    81: iconst_0       
        //    82: istore          $i$f$map
        //    84: aload           $this$map$iv
        //    86: astore          8
        //    88: new             Ljava/util/ArrayList;
        //    91: dup            
        //    92: aload           $this$map$iv
        //    94: bipush          10
        //    96: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    99: invokespecial   java/util/ArrayList.<init>:(I)V
        //   102: checkcast       Ljava/util/Collection;
        //   105: astore          destination$iv$iv
        //   107: iconst_0       
        //   108: istore          $i$f$mapTo
        //   110: aload           $this$mapTo$iv$iv
        //   112: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   117: astore          11
        //   119: aload           11
        //   121: invokeinterface java/util/Iterator.hasNext:()Z
        //   126: ifeq            169
        //   129: aload           11
        //   131: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   136: astore          item$iv$iv
        //   138: aload           destination$iv$iv
        //   140: aload           item$iv$iv
        //   142: checkcast       Lru/elementcraft/clans/model/war/WarMember;
        //   145: astore          13
        //   147: astore          14
        //   149: iconst_0       
        //   150: istore          $i$a$-map-FightWarProcessStage$updateTimeout$1$1
        //   152: aload           it
        //   154: invokevirtual   ru/elementcraft/clans/model/war/WarMember.getPlayer:()Lorg/bukkit/entity/Player;
        //   157: aload           14
        //   159: swap           
        //   160: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   165: pop            
        //   166: goto            119
        //   169: aload           destination$iv$iv
        //   171: checkcast       Ljava/util/List;
        //   174: nop            
        //   175: checkcast       Ljava/lang/Iterable;
        //   178: astore          6
        //   180: nop            
        //   181: iconst_0       
        //   182: istore          $i$f$forEach
        //   184: aload           $this$forEach$iv
        //   186: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   191: astore          8
        //   193: aload           8
        //   195: invokeinterface java/util/Iterator.hasNext:()Z
        //   200: ifeq            238
        //   203: aload           8
        //   205: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   210: astore          element$iv
        //   212: aload           element$iv
        //   214: checkcast       Lorg/bukkit/entity/Player;
        //   217: astore          it
        //   219: iconst_0       
        //   220: istore          $i$a$-forEach-FightWarProcessStage$updateTimeout$1$2
        //   222: aload           it
        //   224: aload           message
        //   226: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   229: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/ComponentLike;)V
        //   234: nop            
        //   235: goto            193
        //   238: nop            
        //   239: nop            
        //   240: goto            245
        //   243: pop            
        //   244: nop            
        //   245: iload_2         /* remainingSeconds */
        //   246: ifne            275
        //   249: aload_0         /* this */
        //   250: invokevirtual   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.getResult:()Lru/elementcraft/clans/model/war/stage/WarProcessStage$Result;
        //   253: ifnonnull       275
        //   256: aload_0         /* this */
        //   257: iconst_1       
        //   258: putfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.timedOut:Z
        //   261: aload_0         /* this */
        //   262: new             Lru/elementcraft/clans/model/war/stage/WarProcessStage$StopWarResult;
        //   265: dup            
        //   266: invokespecial   ru/elementcraft/clans/model/war/stage/WarProcessStage$StopWarResult.<init>:()V
        //   269: checkcast       Lru/elementcraft/clans/model/war/stage/WarProcessStage$Result;
        //   272: putfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.result:Lru/elementcraft/clans/model/war/stage/WarProcessStage$Result;
        //   275: return         
        //    StackMapTable: 00 08 08 FF 00 6E 00 0C 07 00 02 01 01 07 04 08 07 04 08 01 07 01 E5 01 07 01 E5 07 01 1D 01 07 02 01 00 00 31 FF 00 17 00 0A 07 00 02 01 01 07 04 08 07 04 08 01 07 01 E5 01 07 02 01 07 00 04 00 00 2C FF 00 04 00 03 07 00 02 01 01 00 01 07 04 08 01 1D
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
    
    private final void teleportTeamMembers(final int clanId, final Collection<Point> locations) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage.members:Ljava/util/Collection;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //    10: iload_1         /* clanId */
        //    11: invokedynamic   BootstrapMethod #22, invoke:(I)Lkotlin/jvm/functions/Function1;
        //    16: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    19: aload_0         /* this */
        //    20: invokedynamic   BootstrapMethod #23, invoke:(Lru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage;)Lkotlin/jvm/functions/Function1;
        //    25: invokestatic    kotlin/sequences/SequencesKt.mapNotNull:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    28: astore          4
        //    30: nop            
        //    31: iconst_0       
        //    32: istore          $i$f$associateWith
        //    34: new             Ljava/util/LinkedHashMap;
        //    37: dup            
        //    38: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    41: astore          result$iv
        //    43: aload           $this$associateWith$iv
        //    45: astore          $this$associateWithTo$iv$iv
        //    47: iconst_0       
        //    48: istore          $i$f$associateWithTo
        //    50: aload           $this$associateWithTo$iv$iv
        //    52: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //    57: astore          9
        //    59: aload           9
        //    61: invokeinterface java/util/Iterator.hasNext:()Z
        //    66: ifeq            132
        //    69: aload           9
        //    71: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    76: astore          element$iv$iv
        //    78: aload           result$iv
        //    80: checkcast       Ljava/util/Map;
        //    83: aload           element$iv$iv
        //    85: aload           element$iv$iv
        //    87: checkcast       Lorg/bukkit/entity/Player;
        //    90: astore          11
        //    92: astore          14
        //    94: astore          13
        //    96: iconst_0       
        //    97: istore          $i$a$-associateWith-FightWarProcessStage$teleportTeamMembers$playersAndLocations$3
        //    99: aload_2         /* locations */
        //   100: getstatic       kotlin/random/Random.Default:Lkotlin/random/Random$Default;
        //   103: checkcast       Lkotlin/random/Random;
        //   106: invokestatic    kotlin/collections/CollectionsKt.random:(Ljava/util/Collection;Lkotlin/random/Random;)Ljava/lang/Object;
        //   109: checkcast       Lme/lucko/helper/serialize/Point;
        //   112: invokevirtual   me/lucko/helper/serialize/Point.toLocation:()Lorg/bukkit/Location;
        //   115: astore          15
        //   117: aload           13
        //   119: aload           14
        //   121: aload           15
        //   123: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   128: pop            
        //   129: goto            59
        //   132: aload           result$iv
        //   134: checkcast       Ljava/util/Map;
        //   137: nop            
        //   138: astore_3        /* playersAndLocations */
        //   139: aload_3         /* playersAndLocations */
        //   140: invokedynamic   BootstrapMethod #24, invoke:(Ljava/util/Map;)Lkotlin/jvm/functions/Function0;
        //   145: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.runSync:(Lkotlin/jvm/functions/Function0;)Lme/lucko/helper/promise/Promise;
        //   148: invokeinterface me/lucko/helper/promise/Promise.join:()Ljava/lang/Object;
        //   153: pop            
        //   154: return         
        //    Signature:
        //  (ILjava/util/Collection<Lme/lucko/helper/serialize/Point;>;)V
        //    MethodParameters:
        //  Name       Flags  
        //  ---------  -----
        //  clanId     
        //  locations  
        //    StackMapTable: 00 02 FF 00 3B 00 0A 07 00 02 01 07 01 1D 00 07 01 FB 01 07 04 28 07 01 FB 01 07 02 01 00 00 FB 00 48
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
    
    private final void startSpectating(final Player player, final boolean warMember) {
        final SpectateService spectateService = this.spectateService;
        final Location add = player.getLocation().add(0.0, 1.0, 0.0);
        Intrinsics.checkNotNullExpressionValue((Object)add, "add(...)");
        spectateService.startSpectating(player, (SpectateService.SpectateOwner)new FightSpectateOwner(player, add, warMember));
        final Player player2 = (Player)SequencesKt.firstOrNull(SequencesKt.mapNotNull(SequencesKt.filter(CollectionsKt.asSequence((Iterable)this.members), FightWarProcessStage::startSpectating$lambda$63), FightWarProcessStage::startSpectating$lambda$64));
        Location location2 = null;
        Label_0143: {
            if (player2 != null) {
                final Location location = player2.getLocation();
                if (location != null) {
                    final Location add2 = location.add(0.0, 10.0, 0.0);
                    if (add2 != null) {
                        location2 = add2;
                        break Label_0143;
                    }
                }
            }
            location2 = ((Point)CollectionsKt.random((Collection)this.getConfig().getWars().getRedTeamSpawns(), (Random)Random.Default)).toLocation();
        }
        final Location teleportLocation = location2;
        ExtensionsKt.runSync(FightWarProcessStage::startSpectating$lambda$65).join();
    }
    
    private final void handleDeath(final PlayerDeathEvent event) {
        final Player entity = event.getEntity();
        Intrinsics.checkNotNullExpressionValue((Object)entity, "getEntity(...)");
        final Player player = entity;
        while (true) {
            for (final Object next : this.members) {
                final WarMember it = (WarMember)next;
                final int n = 0;
                if (Intrinsics.areEqual((Object)it.getUuid(), (Object)player.getUniqueId())) {
                    final WarMember warMember = (WarMember)next;
                    final WarMember warMember2 = warMember;
                    if (warMember2 == null) {
                        return;
                    }
                    final WarMember member = warMember2;
                    this.killVirtually(member);
                    player.spigot().respawn();
                    this.startSpectating(player, true);
                    return;
                }
            }
            final WarMember warMember = null;
            continue;
        }
    }
    
    private final void handleQuit(final PlayerQuitEvent event) {
        final Player player2 = event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final Player player = player2;
        while (true) {
            for (final Object next : this.members) {
                final WarMember it = (WarMember)next;
                final int n = 0;
                if (Intrinsics.areEqual((Object)it.getUuid(), (Object)player.getUniqueId())) {
                    final WarMember warMember = (WarMember)next;
                    final WarMember warMember2 = warMember;
                    if (warMember2 == null) {
                        return;
                    }
                    final WarMember member = warMember2;
                    this.killVirtually(member);
                    return;
                }
            }
            final WarMember warMember = null;
            continue;
        }
    }
    
    private final void handleJoin(final PlayerJoinEvent event) {
        final Player player2 = event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final Player player = player2;
        while (true) {
            for (final Object next : this.members) {
                final WarMember it = (WarMember)next;
                final int n = 0;
                if (Intrinsics.areEqual((Object)it.getUuid(), (Object)player.getUniqueId())) {
                    final WarMember warMember = (WarMember)next;
                    final WarMember warMember2 = warMember;
                    if (warMember2 == null) {
                        return;
                    }
                    final WarMember member = warMember2;
                    member.setPlayer(player);
                    if (member.getDead()) {
                        this.startSpectating(player, true);
                    }
                    return;
                }
            }
            final WarMember warMember = null;
            continue;
        }
    }
    
    private final void handleStopSpectating(final PlayerStoppedSpectatingEvent event) {
        final SpectateService.SpectateOwner oldOwner = event.getOldOwner();
        final FightSpectateOwner fightSpectateOwner = (oldOwner instanceof FightSpectateOwner) ? oldOwner : null;
        if (fightSpectateOwner == null) {
            return;
        }
        final FightSpectateOwner owner = fightSpectateOwner;
        ExtensionsKt.runSync(FightWarProcessStage::handleStopSpectating$lambda$69).join();
    }
    
    private final void handleCommandExecution(final PlayerCommandPreprocessEvent event) {
        final Player player2 = event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final Player player = player2;
        Iterable $this$any$iv = this.getConfig().getWars().getBlockedCommands();
        int $i$f$any = 0;
        boolean b = false;
        Label_0116: {
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                b = false;
            }
            else {
                for (final Object element$iv : $this$any$iv) {
                    final String it = (String)element$iv;
                    final int n = 0;
                    final String message = event.getMessage();
                    Intrinsics.checkNotNullExpressionValue((Object)message, "getMessage(...)");
                    if (StringsKt.startsWith$default(message, it, false, 2, (Object)null)) {
                        b = true;
                        break Label_0116;
                    }
                }
                b = false;
            }
        }
        if (b) {
            $this$any$iv = this.members;
            $i$f$any = 0;
            boolean b2 = false;
            Label_0212: {
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    b2 = false;
                }
                else {
                    for (final Object element$iv : $this$any$iv) {
                        final WarMember it2 = (WarMember)element$iv;
                        final int n2 = 0;
                        if (Intrinsics.areEqual((Object)it2.getUuid(), (Object)player.getUniqueId())) {
                            b2 = true;
                            break Label_0212;
                        }
                    }
                    b2 = false;
                }
            }
            if (b2) {
                event.setCancelled(true);
                player.sendMessage(this.getMessages().getErrors().getCallerCannotRunThisCommandNow());
            }
        }
    }
    
    private final void killVirtually(final WarMember member) {
        member.setDead(true);
        if (this.isClanDead(member.getClanId())) {
            this.result = new StopWarResult();
        }
    }
    
    private final boolean isClanDead(final int clanId) {
        final Sequence $this$all$iv = SequencesKt.filter(CollectionsKt.asSequence((Iterable)this.members), FightWarProcessStage::isClanDead$lambda$72);
        final int $i$f$all = 0;
        for (final Object element$iv : $this$all$iv) {
            final WarMember it = (WarMember)element$iv;
            final int n = 0;
            if (!it.getDead()) {
                return false;
            }
        }
        return true;
    }
    
    private static final Unit start$lambda$0(final FightWarProcessStage this$0, final PlayerDeathEvent it) {
        Intrinsics.checkNotNull((Object)it);
        this$0.handleDeath(it);
        return Unit.INSTANCE;
    }
    
    private static final void start$lambda$1(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit start$lambda$2(final FightWarProcessStage this$0, final PlayerQuitEvent it) {
        Intrinsics.checkNotNull((Object)it);
        this$0.handleQuit(it);
        return Unit.INSTANCE;
    }
    
    private static final void start$lambda$3(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit start$lambda$4(final FightWarProcessStage this$0, final PlayerJoinEvent it) {
        Intrinsics.checkNotNull((Object)it);
        this$0.handleJoin(it);
        return Unit.INSTANCE;
    }
    
    private static final void start$lambda$5(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit start$lambda$6(final FightWarProcessStage this$0, final PlayerStoppedSpectatingEvent it) {
        Intrinsics.checkNotNull((Object)it);
        this$0.handleStopSpectating(it);
        return Unit.INSTANCE;
    }
    
    private static final void start$lambda$7(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit start$lambda$8(final FightWarProcessStage this$0, final PlayerCommandPreprocessEvent it) {
        Intrinsics.checkNotNull((Object)it);
        this$0.handleCommandExecution(it);
        return Unit.INSTANCE;
    }
    
    private static final void start$lambda$9(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final void start$lambda$10(final FightWarProcessStage this$0) {
        this$0.updateTimeout();
    }
    
    private static final boolean start$lambda$11(final FightWarProcessStage this$0, final WarMember it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return this$0.server.getPlayer(it.getUuid()) == null;
    }
    
    private static final Unit start$lambda$14(final FightWarProcessStage this$0, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final Collection onlinePlayers = this$0.server.getOnlinePlayers();
        Intrinsics.checkNotNullExpressionValue((Object)onlinePlayers, "getOnlinePlayers(...)");
        final Iterable $this$forEach$iv = onlinePlayers;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Player onlinePlayer = (Player)element$iv;
            final int n = 0;
            Intrinsics.checkNotNull((Object)onlinePlayer);
            final CommandSender commandSender = (CommandSender)onlinePlayer;
            final String warBroadcastStarted = this$0.getMessages().getWarBroadcastStarted();
            final TagResolver[] array2;
            final TagResolver[] array = array2 = new TagResolver[2];
            final int n2 = 0;
            final String s = "clan1";
            final ClanData clanById = $this$read.clanById(this$0.redClanId);
            Component component;
            if (clanById == null || (component = clanById.getDisplayName()) == null) {
                component = ExtensionsKt.parseMiniMessage$default("?", new TagResolver[0], (MiniMessage)null, 2, (Object)null);
            }
            array2[n2] = (TagResolver)Placeholder.component(s, (ComponentLike)component);
            final TagResolver[] array3 = array;
            final int n3 = 1;
            final String s2 = "clan2";
            final ClanData clanById2 = $this$read.clanById(this$0.blueClanId);
            Component component2;
            if (clanById2 == null || (component2 = clanById2.getDisplayName()) == null) {
                component2 = ExtensionsKt.parseMiniMessage$default("?", new TagResolver[0], (MiniMessage)null, 2, (Object)null);
            }
            array3[n3] = (TagResolver)Placeholder.component(s2, (ComponentLike)component2);
            AdventureExtensionsKt.sendMessage(commandSender, warBroadcastStarted, array);
        }
        return Unit.INSTANCE;
    }
    
    private static final Unit stop$lambda$16(final FightWarProcessStage this$0) {
        final Map $this$forEach$iv = this$0.spectateService.getActiveSpectators();
        final int $i$f$forEach = 0;
        for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry;
            final int n = 0;
            final SpectateService.SpectateOwner rawOwner = (SpectateService.SpectateOwner)entry.getValue();
            final FightSpectateOwner fightSpectateOwner = (rawOwner instanceof FightSpectateOwner) ? rawOwner : null;
            if (fightSpectateOwner == null) {
                continue;
            }
            final FightSpectateOwner owner = fightSpectateOwner;
            if (owner.isWarMember()) {
                continue;
            }
            final Player player = owner.getPlayer();
            player.teleport(owner.getPreviousLocation());
            try {
                this$0.spectateService.stopSpectating(player);
            }
            catch (final PlayerNotSpectatorException ex) {}
            player.sendMessage(this$0.getMessages().getWarSpectatorWarEnded());
        }
        return Unit.INSTANCE;
    }
    
    private static final Unit stop$lambda$18(final FightWarProcessStage this$0, final Essentials $essentials) {
        final Iterable $this$forEach$iv = this$0.members;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final WarMember member = (WarMember)element$iv;
            final int n = 0;
            member.returnToSourceLocation();
            final User user = $essentials.getUser(member.getUuid());
            if (user != null) {
                user.setLastLocation(member.getSourceLocation());
            }
        }
        return Unit.INSTANCE;
    }
    
    private static final boolean stop$lambda$27(final BlockRegion $region, final Entity it) {
        return $region.inRegion(it.getLocation().getBlock());
    }
    
    private static final Item stop$lambda$28(final Entity it) {
        return (it instanceof Item) ? it : null;
    }
    
    private static final Unit stop$lambda$29(final Item it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        it.remove();
        return Unit.INSTANCE;
    }
    
    private static final ItemStack stop$lambda$30(final Item it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return it.getItemStack();
    }
    
    private static final boolean stop$lambda$44$lambda$38(final WarMember it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return it.getPlayer().isOnline();
    }
    
    private static final boolean stop$lambda$44$lambda$40(final WarMember it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        final ItemStack[] storageContents = it.getPlayer().getInventory().getStorageContents();
        Intrinsics.checkNotNullExpressionValue((Object)storageContents, "getStorageContents(...)");
        final Object[] $this$any$iv = storageContents;
        final int $i$f$any = 0;
        for (int i = 0; i < $this$any$iv.length; ++i) {
            final Object element$iv = $this$any$iv[i];
            final ItemStack item = (ItemStack)element$iv;
            final int n = 0;
            if (item == null) {
                return true;
            }
        }
        return false;
    }
    
    private static final boolean stop$lambda$44$lambda$42(final WarMember it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return it.getPlayer().isOnline();
    }
    
    private static final WarMember stop$lambda$44(final List $winners, final DataService.ReadSession $this$read) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$read"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* $winners */
        //     8: checkcast       Ljava/lang/Iterable;
        //    11: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //    14: invokedynamic   BootstrapMethod #30, invoke:()Lkotlin/jvm/functions/Function1;
        //    19: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    22: invokedynamic   BootstrapMethod #31, invoke:()Lkotlin/jvm/functions/Function1;
        //    27: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    30: astore_2       
        //    31: nop            
        //    32: iconst_0       
        //    33: istore_3        /* $i$f$sortedByDescending */
        //    34: aload_2         /* $this$sortedByDescending$iv */
        //    35: new             Lru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage$stop$lambda$44$$inlined$sortedByDescending$1;
        //    38: dup            
        //    39: aload_1         /* $this$read */
        //    40: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage$stop$lambda$44$$inlined$sortedByDescending$1.<init>:(Lru/elementcraft/clans/controller/DataService$ReadSession;)V
        //    43: checkcast       Ljava/util/Comparator;
        //    46: invokestatic    kotlin/sequences/SequencesKt.sortedWith:(Lkotlin/sequences/Sequence;Ljava/util/Comparator;)Lkotlin/sequences/Sequence;
        //    49: invokestatic    kotlin/sequences/SequencesKt.firstOrNull:(Lkotlin/sequences/Sequence;)Ljava/lang/Object;
        //    52: checkcast       Lru/elementcraft/clans/model/war/WarMember;
        //    55: dup            
        //    56: ifnonnull       100
        //    59: pop            
        //    60: aload_0         /* $winners */
        //    61: checkcast       Ljava/lang/Iterable;
        //    64: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //    67: invokedynamic   BootstrapMethod #32, invoke:()Lkotlin/jvm/functions/Function1;
        //    72: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    75: astore_2       
        //    76: nop            
        //    77: iconst_0       
        //    78: istore_3        /* $i$f$sortedByDescending */
        //    79: aload_2         /* $this$sortedByDescending$iv */
        //    80: new             Lru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage$stop$lambda$44$$inlined$sortedByDescending$2;
        //    83: dup            
        //    84: aload_1         /* $this$read */
        //    85: invokespecial   ru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage$stop$lambda$44$$inlined$sortedByDescending$2.<init>:(Lru/elementcraft/clans/controller/DataService$ReadSession;)V
        //    88: checkcast       Ljava/util/Comparator;
        //    91: invokestatic    kotlin/sequences/SequencesKt.sortedWith:(Lkotlin/sequences/Sequence;Ljava/util/Comparator;)Lkotlin/sequences/Sequence;
        //    94: invokestatic    kotlin/sequences/SequencesKt.firstOrNull:(Lkotlin/sequences/Sequence;)Ljava/lang/Object;
        //    97: checkcast       Lru/elementcraft/clans/model/war/WarMember;
        //   100: areturn        
        //    MethodParameters:
        //  Name        Flags      
        //  ----------  ---------
        //  $winners    SYNTHETIC
        //  $this$read  
        //    StackMapTable: 00 01 FF 00 64 00 04 07 02 5F 07 00 89 07 01 FB 01 00 01 07 02 0A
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
    
    private static final Unit stop$lambda$47(final Player $player, final ItemStack $rewardBox) {
        ExtensionsKt.addOrDropItems($player, (Collection)CollectionsKt.listOf((Object)$rewardBox));
        return Unit.INSTANCE;
    }
    
    private static final boolean teleportTeamMembers$lambda$58(final int $clanId, final WarMember it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return it.getClanId() == $clanId;
    }
    
    private static final Player teleportTeamMembers$lambda$59(final FightWarProcessStage this$0, final WarMember it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return this$0.server.getPlayer(it.getUuid());
    }
    
    private static final Unit teleportTeamMembers$lambda$62(final Map $playersAndLocations) {
        final Map $this$forEach$iv = $playersAndLocations;
        final int $i$f$forEach = 0;
        for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry;
            final int n = 0;
            final Player player = (Player)entry.getKey();
            final Location location = (Location)entry.getValue();
            player.teleport(location);
        }
        return Unit.INSTANCE;
    }
    
    private static final boolean startSpectating$lambda$63(final WarMember it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return !it.getDead();
    }
    
    private static final Player startSpectating$lambda$64(final FightWarProcessStage this$0, final WarMember it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return this$0.server.getPlayer(it.getUuid());
    }
    
    private static final boolean startSpectating$lambda$65(final Player $player, final Location $teleportLocation) {
        return $player.teleport($teleportLocation);
    }
    
    private static final boolean handleStopSpectating$lambda$69(final PlayerStoppedSpectatingEvent $event, final FightSpectateOwner $owner) {
        return $event.getPlayer().teleport($owner.getPreviousLocation());
    }
    
    private static final boolean isClanDead$lambda$72(final int $clanId, final WarMember it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return it.getClanId() == $clanId;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u001e
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000b
                                                       \u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b
                                                       \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u000f""" }, d2 = { "Lru/elementcraft/clans/model/war/stage/impl/FightWarProcessStage$FightSpectateOwner;", "Lru/elementcraft/commons/paper/spectate/SpectateService$SpectateOwner;", "player", "Lorg/bukkit/entity/Player;", "previousLocation", "Lorg/bukkit/Location;", "isWarMember", "", "<init>", "(Lorg/bukkit/entity/Player;Lorg/bukkit/Location;Z)V", "getPlayer", "()Lorg/bukkit/entity/Player;", "getPreviousLocation", "()Lorg/bukkit/Location;", "()Z", "element-clans" })
    private static final class FightSpectateOwner implements SpectateService.SpectateOwner
    {
        @NotNull
        private final Player player;
        @NotNull
        private final Location previousLocation;
        private final boolean isWarMember;
        
        public FightSpectateOwner(@NotNull final Player player, @NotNull final Location previousLocation, final boolean isWarMember) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)previousLocation, "previousLocation");
            this.player = player;
            this.previousLocation = previousLocation;
            this.isWarMember = isWarMember;
        }
        
        @NotNull
        public final Player getPlayer() {
            return this.player;
        }
        
        @NotNull
        public final Location getPreviousLocation() {
            return this.previousLocation;
        }
        
        public final boolean isWarMember() {
            return this.isWarMember;
        }
    }
}
