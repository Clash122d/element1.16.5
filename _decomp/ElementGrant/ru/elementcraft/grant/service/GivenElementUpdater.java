// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.grant.service;

import kotlin.Unit;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import ru.elementcraft.grant.repository.entity.GivenElementModern;
import org.bukkit.entity.Player;
import org.bukkit.OfflinePlayer;
import java.util.UUID;
import java.util.Iterator;
import com.projectkorra.projectkorra.BendingPlayer;
import ru.elementcraft.grant.repository.entity.GivenDonate;
import java.util.List;
import kotlin.jvm.internal.Ref;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.scheduler.BukkitTask;
import org.slf4j.Logger;
import ru.elementcraft.grant.repository.GrantRepository;
import org.bukkit.plugin.Plugin;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.grant.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000B
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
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
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0003\u0018\u00002\u00020\u0001B?\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0014J\b\u0010\u0016\u001a\u00020\u0014H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002
                                                   \u0000¨\u0006\u0017""" }, d2 = { "Lru/elementcraft/grant/service/GivenElementUpdater;", "", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/grant/configuration/Configuration;", "server", "Lorg/bukkit/Server;", "plugin", "Lorg/bukkit/plugin/Plugin;", "grantRepository", "Lru/elementcraft/grant/repository/GrantRepository;", "logger", "Lorg/slf4j/Logger;", "playerJoinNotifier", "Lru/elementcraft/grant/service/PlayerJoinNotifier;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/Server;Lorg/bukkit/plugin/Plugin;Lru/elementcraft/grant/repository/GrantRepository;Lorg/slf4j/Logger;Lru/elementcraft/grant/service/PlayerJoinNotifier;)V", "bukkitTask", "Lorg/bukkit/scheduler/BukkitTask;", "setup", "", "destroy", "tick", "element-grant" })
@SourceDebugExtension({ """
                        SMAP
                        GivenElementUpdater.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 GivenElementUpdater.kt
                        ru/elementcraft/grant/service/GivenElementUpdater
                        + 2 _Sequences.kt
                        kotlin/sequences/SequencesKt___SequencesKt
                        + 3 SessionEnvironment.kt
                        ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment
                        *L
                        1#1,93:1
                        1317#2,2:94
                        63#3:96
                        *S KotlinDebug
                        *F
                        + 1 GivenElementUpdater.kt
                        ru/elementcraft/grant/service/GivenElementUpdater
                        *L
                        56#1:94,2
                        71#1:96
                        *E
                        """ })
public final class GivenElementUpdater
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Server server;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final GrantRepository grantRepository;
    @NotNull
    private final Logger logger;
    @NotNull
    private final PlayerJoinNotifier playerJoinNotifier;
    private BukkitTask bukkitTask;
    
    @Inject
    public GivenElementUpdater(@NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Server server, @NotNull final Plugin plugin, @NotNull final GrantRepository grantRepository, @NotNull final Logger logger, @NotNull final PlayerJoinNotifier playerJoinNotifier) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)grantRepository, "grantRepository");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)playerJoinNotifier, "playerJoinNotifier");
        this.configurationProvider = configurationProvider;
        this.server = server;
        this.plugin = plugin;
        this.grantRepository = grantRepository;
        this.logger = logger;
        this.playerJoinNotifier = playerJoinNotifier;
    }
    
    public final void setup() {
        this.bukkitTask = this.server.getScheduler().runTaskTimerAsynchronously(this.plugin, GivenElementUpdater::setup$lambda$0, 60L, ((Configuration)this.configurationProvider.get()).getCheckPeriod().toMillis() / 50L);
    }
    
    public final void destroy() {
        BukkitTask bukkitTask;
        if ((bukkitTask = this.bukkitTask) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bukkitTask");
            bukkitTask = null;
        }
        bukkitTask.cancel();
    }
    
    private final void tick() {
        final Configuration config = (Configuration)this.configurationProvider.get();
        final Ref.ObjectRef expiredDonates = new Ref.ObjectRef();
        this.grantRepository.openSession(GivenElementUpdater::tick$lambda$7);
        final Object element = expiredDonates.element;
        Intrinsics.checkNotNull(element);
        for (GivenDonate donate : (List)element) {
            final Server server = this.server;
            final UUID targetUuid = donate.getTargetUuid();
            Intrinsics.checkNotNull((Object)targetUuid);
            final OfflinePlayer offlinePlayer2 = server.getOfflinePlayer(targetUuid);
            Intrinsics.checkNotNullExpressionValue((Object)offlinePlayer2, "getOfflinePlayer(...)");
            final OfflinePlayer offlinePlayer = offlinePlayer2;
            final Player player = offlinePlayer.getPlayer();
            if (player == null || BendingPlayer.getBendingPlayer(offlinePlayer) == null) {
                this.logger.warn(donate + " is expired, but the player is offline. It will be removed on player join.");
            }
            else {
                this.playerJoinNotifier.notify(player);
            }
        }
    }
    
    private static final void setup$lambda$0(final GivenElementUpdater this$0) {
        try {
            this$0.tick();
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    private static final boolean tick$lambda$7$lambda$4$lambda$1(final GivenElementModern it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return !it.getExpired();
    }
    
    private static final boolean tick$lambda$7$lambda$4$lambda$2(final GivenElementModern it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return it.remainingTime().getSeconds() < 1L;
    }
    
    private static final boolean tick$lambda$7$lambda$5(final GivenDonate it) {
        return !it.getExpired();
    }
    
    private static final Unit tick$lambda$7$lambda$6(final SessionEnvironment $this_openSession, final GivenDonate donate) {
        $this_openSession.getSession().setReadOnly((Object)donate, false);
        donate.setExpired(true);
        return Unit.INSTANCE;
    }
    
    private static final Unit tick$lambda$7(final Ref.ObjectRef $expiredDonates, final GivenElementUpdater this$0, final SessionEnvironment $this$openSession) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$openSession"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* $this$openSession */
        //     8: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.getSession:()Lru/elementcraft/commons/__libraries__/org/hibernate/Session;
        //    11: iconst_1       
        //    12: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/Session.setDefaultReadOnly:(Z)V
        //    17: aload_2         /* $this$openSession */
        //    18: ldc_w           Lru/elementcraft/grant/repository/entity/GivenElementModern;.class
        //    21: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    24: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.all:(Lkotlin/reflect/KClass;)Ljava/util/stream/Stream;
        //    27: checkcast       Ljava/lang/AutoCloseable;
        //    30: astore_3       
        //    31: aconst_null    
        //    32: astore          4
        //    34: nop            
        //    35: aload_3        
        //    36: checkcast       Ljava/util/stream/Stream;
        //    39: astore          stream
        //    41: iconst_0       
        //    42: istore          $i$a$-use-GivenElementUpdater$tick$1$1
        //    44: aload           stream
        //    46: invokestatic    kotlin/streams/jdk8/StreamsKt.asSequence:(Ljava/util/stream/Stream;)Lkotlin/sequences/Sequence;
        //    49: invokedynamic   BootstrapMethod #3, invoke:()Lkotlin/jvm/functions/Function1;
        //    54: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    57: invokedynamic   BootstrapMethod #4, invoke:()Lkotlin/jvm/functions/Function1;
        //    62: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    65: astore          7
        //    67: nop            
        //    68: iconst_0       
        //    69: istore          $i$f$forEach
        //    71: aload           $this$forEach$iv
        //    73: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //    78: astore          9
        //    80: aload           9
        //    82: invokeinterface java/util/Iterator.hasNext:()Z
        //    87: ifeq            208
        //    90: aload           9
        //    92: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    97: astore          element$iv
        //    99: aload           element$iv
        //   101: checkcast       Lru/elementcraft/grant/repository/entity/GivenElementModern;
        //   104: astore          it
        //   106: iconst_0       
        //   107: istore          $i$a$-forEach-GivenElementUpdater$tick$1$1$3
        //   109: aload_2         /* $this$openSession */
        //   110: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.getSession:()Lru/elementcraft/commons/__libraries__/org/hibernate/Session;
        //   113: aload           it
        //   115: iconst_0       
        //   116: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/Session.setReadOnly:(Ljava/lang/Object;Z)V
        //   121: aload           it
        //   123: iconst_1       
        //   124: invokevirtual   ru/elementcraft/grant/repository/entity/GivenElementModern.setExpired:(Z)V
        //   127: aload_1         /* this$0 */
        //   128: getfield        ru/elementcraft/grant/service/GivenElementUpdater.server:Lorg/bukkit/Server;
        //   131: aload           it
        //   133: invokevirtual   ru/elementcraft/grant/repository/entity/GivenElementModern.getTo:()Ljava/util/UUID;
        //   136: dup            
        //   137: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   140: invokeinterface org/bukkit/Server.getOfflinePlayer:(Ljava/util/UUID;)Lorg/bukkit/OfflinePlayer;
        //   145: dup            
        //   146: ldc             "getOfflinePlayer(...)"
        //   148: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   151: astore          offlinePlayer
        //   153: aload           offlinePlayer
        //   155: invokeinterface org/bukkit/OfflinePlayer.getPlayer:()Lorg/bukkit/entity/Player;
        //   160: astore          player
        //   162: aload           player
        //   164: ifnull          175
        //   167: aload           offlinePlayer
        //   169: invokestatic    com/projectkorra/projectkorra/BendingPlayer.getBendingPlayer:(Lorg/bukkit/OfflinePlayer;)Lcom/projectkorra/projectkorra/BendingPlayer;
        //   172: ifnonnull       194
        //   175: aload_1         /* this$0 */
        //   176: getfield        ru/elementcraft/grant/service/GivenElementUpdater.logger:Lorg/slf4j/Logger;
        //   179: aload           it
        //   181: invokedynamic   BootstrapMethod #2, makeConcatWithConstants:(Lru/elementcraft/grant/repository/entity/GivenElementModern;)Ljava/lang/String;
        //   186: invokeinterface org/slf4j/Logger.warn:(Ljava/lang/String;)V
        //   191: goto            203
        //   194: aload_1         /* this$0 */
        //   195: getfield        ru/elementcraft/grant/service/GivenElementUpdater.playerJoinNotifier:Lru/elementcraft/grant/service/PlayerJoinNotifier;
        //   198: aload           player
        //   200: invokevirtual   ru/elementcraft/grant/service/PlayerJoinNotifier.notify:(Lorg/bukkit/entity/Player;)V
        //   203: nop            
        //   204: nop            
        //   205: goto            80
        //   208: nop            
        //   209: nop            
        //   210: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   213: astore          5
        //   215: aload_3        
        //   216: aload           4
        //   218: invokestatic    kotlin/jdk7/AutoCloseableKt.closeFinally:(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
        //   221: goto            244
        //   224: astore          6
        //   226: aload           6
        //   228: astore          4
        //   230: aload           6
        //   232: athrow         
        //   233: astore          6
        //   235: aload_3        
        //   236: aload           4
        //   238: invokestatic    kotlin/jdk7/AutoCloseableKt.closeFinally:(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
        //   241: aload           6
        //   243: athrow         
        //   244: aload_0         /* $expiredDonates */
        //   245: aload_2         /* $this$openSession */
        //   246: astore          4
        //   248: ldc_w           "FROM GivenDonate WHERE expiryDate < :now"
        //   251: astore          hql$iv
        //   253: iconst_0       
        //   254: istore          $i$f$createSelectionQuery
        //   256: aload           this_$iv
        //   258: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.getSession:()Lru/elementcraft/commons/__libraries__/org/hibernate/Session;
        //   261: aload           hql$iv
        //   263: ldc             Lru/elementcraft/grant/repository/entity/GivenDonate;.class
        //   265: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/Session.createSelectionQuery:(Ljava/lang/String;Ljava/lang/Class;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //   270: dup            
        //   271: ldc_w           "createSelectionQuery(...)"
        //   274: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   277: ldc_w           "now"
        //   280: invokestatic    java/time/Instant.now:()Ljava/time/Instant;
        //   283: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.setParameter:(Ljava/lang/String;Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //   288: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.getResultList:()Ljava/util/List;
        //   293: dup            
        //   294: ldc_w           "getResultList(...)"
        //   297: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   300: checkcast       Ljava/lang/Iterable;
        //   303: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //   306: invokedynamic   BootstrapMethod #5, invoke:()Lkotlin/jvm/functions/Function1;
        //   311: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //   314: aload_2         /* $this$openSession */
        //   315: invokedynamic   BootstrapMethod #6, invoke:(Lru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment;)Lkotlin/jvm/functions/Function1;
        //   320: invokestatic    kotlin/sequences/SequencesKt.onEach:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //   323: invokestatic    kotlin/sequences/SequencesKt.toList:(Lkotlin/sequences/Sequence;)Ljava/util/List;
        //   326: putfield        kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
        //   329: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   332: areturn        
        //    MethodParameters:
        //  Name               Flags      
        //  -----------------  ---------
        //  $expiredDonates    SYNTHETIC
        //  this$0             SYNTHETIC
        //  $this$openSession  
        //    StackMapTable: 00 08 FF 00 50 00 0A 07 00 2C 07 00 02 07 01 19 07 01 40 05 07 01 42 01 07 01 5C 01 07 00 B2 00 00 FF 00 5E 00 0F 07 00 2C 07 00 02 07 01 19 07 01 40 05 07 01 42 01 07 01 5C 01 07 00 B2 07 00 04 07 01 06 01 07 00 CA 07 00 D6 00 00 12 08 FF 00 04 00 0A 07 00 2C 07 00 02 07 01 19 07 01 40 05 07 01 42 01 07 01 5C 01 07 00 B2 00 00 FF 00 0F 00 05 07 00 2C 07 00 02 07 01 19 07 01 40 05 00 01 07 00 F9 FF 00 08 00 05 07 00 2C 07 00 02 07 01 19 07 01 40 07 00 F9 00 01 07 00 F9 FF 00 0A 00 0A 07 00 2C 07 00 02 07 01 19 07 01 40 05 07 01 29 01 07 01 5C 01 07 00 B2 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  34     215    224    233    Ljava/lang/Throwable;
        //  34     215    233    244    Any
        //  224    233    233    244    Any
        //  233    235    233    244    Any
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
}
