// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.watcher;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.function.Predicate;
import org.bukkit.Material;
import java.util.concurrent.CancellationException;
import java.util.function.Supplier;
import java.util.Optional;
import org.bukkit.block.Block;
import ru.elementcraft.comets.regeneration.RegenerationData;
import ru.elementcraft.commons.paper.world.wrapper.BlockInformation;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.commons.paper.area.Area;
import java.util.Collection;
import ru.elementcraft.commons.universal.util.RandomUtil;
import ru.elementcraft.comets.configuration.CometConfiguration;
import kotlin.Unit;
import ru.elementcraft.comets.api.CometDestroyEvent;
import org.bukkit.event.Event;
import org.bukkit.Location;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.comets.comet.Comet;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.paper.world.BukkitTaskManager;
import org.bukkit.Server;
import org.slf4j.Logger;
import ru.elementcraft.comets.schematic.SchematicLoader;
import ru.elementcraft.commons.paper.concurrent.BukkitThread;
import ru.elementcraft.comets.service.CometSpawnScheduler;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.comets.factory.assisted.simple.CometWatchSessionFactory;
import ru.elementcraft.comets.factory.assisted.simple.CometFactory;
import ru.elementcraft.comets.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000r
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
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007\b\u0007\u0018\u0000 .2\u00020\u0001:\u0002-.B]\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010	\u001a\b\u0012\u0004\u0012\u00020\u000b0
                                                   \u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010!\u001a\u00020"2\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020"J\b\u0010&\u001a\u00020"H\u0002J\b\u0010'\u001a\u00020(H\u0002J\u0018\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020(2\u0006\u0010#\u001a\u00020$H\u0002J\u0018\u0010+\u001a\u00020"2\u0006\u0010#\u001a\u00020$2\u0006\u0010*\u001a\u00020(H\u0002J\u0010\u0010,\u001a\u00020$2\u0006\u0010#\u001a\u00020$H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010	\u001a\b\u0012\u0004\u0012\u00020\u000b0
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002
                                                   \u0000R"\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019@BX\u0086\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0016\u0010\u001e\u001a
                                                   \u0012\u0004\u0012\u00020 \u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002
                                                   \u0000¨\u0006/""" }, d2 = { "Lru/elementcraft/comets/watcher/CometWatcher;", "", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/comets/configuration/Configuration;", "cometFactory", "Lru/elementcraft/comets/factory/assisted/simple/CometFactory;", "cometWatchSessionFactory", "Lru/elementcraft/comets/factory/assisted/simple/CometWatchSessionFactory;", "cometSpawnSchedulerProvider", "Lru/elementcraft/commons/__libraries__/com/google/inject/Provider;", "Lru/elementcraft/comets/service/CometSpawnScheduler;", "bukkitThread", "Lru/elementcraft/commons/paper/concurrent/BukkitThread;", "schematicLoader", "Lru/elementcraft/comets/schematic/SchematicLoader;", "logger", "Lorg/slf4j/Logger;", "server", "Lorg/bukkit/Server;", "bukkitTaskManager", "Lru/elementcraft/commons/paper/world/BukkitTaskManager;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/comets/factory/assisted/simple/CometFactory;Lru/elementcraft/comets/factory/assisted/simple/CometWatchSessionFactory;Lcom/google/inject/Provider;Lru/elementcraft/commons/paper/concurrent/BukkitThread;Lru/elementcraft/comets/schematic/SchematicLoader;Lorg/slf4j/Logger;Lorg/bukkit/Server;Lru/elementcraft/commons/paper/world/BukkitTaskManager;)V", "value", "Lru/elementcraft/comets/watcher/CometWatchSession;", "cometWatchSession", "getCometWatchSession", "()Lru/elementcraft/comets/watcher/CometWatchSession;", "stateLock", "spawnFuture", "Ljava/util/concurrent/CompletableFuture;", "Lru/elementcraft/comets/comet/Comet;", "spawnComet", "", "location", "Lorg/bukkit/Location;", "destroyComet", "scheduleRespawn", "selectCometTemplate", "Lru/elementcraft/comets/configuration/CometConfiguration;", "createComet", "template", "pasteCrater", "findCraterCenter", "State", "CometState", "element-comets" })
@SourceDebugExtension({ """
                        SMAP
                        CometWatcher.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 CometWatcher.kt
                        ru/elementcraft/comets/watcher/CometWatcher
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,150:1
                        1#2:151
                        *E
                        """ })
public final class CometWatcher
{
    @NotNull
    public static final CometState CometState;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final CometFactory cometFactory;
    @NotNull
    private final CometWatchSessionFactory cometWatchSessionFactory;
    @NotNull
    private final Provider<CometSpawnScheduler> cometSpawnSchedulerProvider;
    @NotNull
    private final BukkitThread bukkitThread;
    @NotNull
    private final SchematicLoader schematicLoader;
    @NotNull
    private final Logger logger;
    @NotNull
    private final Server server;
    @NotNull
    private final BukkitTaskManager bukkitTaskManager;
    @Nullable
    private CometWatchSession cometWatchSession;
    @NotNull
    private final Object stateLock;
    @Nullable
    private CompletableFuture<Comet> spawnFuture;
    @NotNull
    private static State state;
    
    @Inject
    public CometWatcher(@NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final CometFactory cometFactory, @NotNull final CometWatchSessionFactory cometWatchSessionFactory, @NotNull final Provider<CometSpawnScheduler> cometSpawnSchedulerProvider, @NotNull final BukkitThread bukkitThread, @NotNull final SchematicLoader schematicLoader, @NotNull final Logger logger, @NotNull final Server server, @NotNull final BukkitTaskManager bukkitTaskManager) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)cometFactory, "cometFactory");
        Intrinsics.checkNotNullParameter((Object)cometWatchSessionFactory, "cometWatchSessionFactory");
        Intrinsics.checkNotNullParameter((Object)cometSpawnSchedulerProvider, "cometSpawnSchedulerProvider");
        Intrinsics.checkNotNullParameter((Object)bukkitThread, "bukkitThread");
        Intrinsics.checkNotNullParameter((Object)schematicLoader, "schematicLoader");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)bukkitTaskManager, "bukkitTaskManager");
        this.configurationProvider = configurationProvider;
        this.cometFactory = cometFactory;
        this.cometWatchSessionFactory = cometWatchSessionFactory;
        this.cometSpawnSchedulerProvider = cometSpawnSchedulerProvider;
        this.bukkitThread = bukkitThread;
        this.schematicLoader = schematicLoader;
        this.logger = logger;
        this.server = server;
        this.bukkitTaskManager = bukkitTaskManager;
        this.stateLock = new Object();
    }
    
    @Nullable
    public final CometWatchSession getCometWatchSession() {
        return this.cometWatchSession;
    }
    
    public final void spawnComet(@NotNull final Location location) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "location"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        ru/elementcraft/comets/watcher/CometWatcher.stateLock:Ljava/lang/Object;
        //    10: astore_3       
        //    11: aload_3        
        //    12: monitorenter   
        //    13: nop            
        //    14: iconst_0       
        //    15: istore          $i$a$-synchronized-CometWatcher$spawnComet$1
        //    17: getstatic       ru/elementcraft/comets/watcher/CometWatcher.state:Lru/elementcraft/comets/watcher/CometWatcher$State;
        //    20: getstatic       ru/elementcraft/comets/watcher/CometWatcher$State.COMET_NOT_EXISTS:Lru/elementcraft/comets/watcher/CometWatcher$State;
        //    23: if_acmpne       30
        //    26: iconst_1       
        //    27: goto            31
        //    30: iconst_0       
        //    31: ifne            54
        //    34: iconst_0       
        //    35: istore          $i$a$-check-CometWatcher$spawnComet$1$1
        //    37: ldc             "Comet already exist"
        //    39: astore          null
        //    41: new             Ljava/lang/IllegalStateException;
        //    44: dup            
        //    45: aload           5
        //    47: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    50: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //    53: athrow         
        //    54: getstatic       ru/elementcraft/comets/watcher/CometWatcher.CometState:Lru/elementcraft/comets/watcher/CometWatcher$CometState;
        //    57: pop            
        //    58: getstatic       ru/elementcraft/comets/watcher/CometWatcher$State.COMET_IS_SPAWNING:Lru/elementcraft/comets/watcher/CometWatcher$State;
        //    61: putstatic       ru/elementcraft/comets/watcher/CometWatcher.state:Lru/elementcraft/comets/watcher/CometWatcher$State;
        //    64: nop            
        //    65: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //    68: astore          4
        //    70: aload_3        
        //    71: monitorexit    
        //    72: goto            82
        //    75: astore          5
        //    77: aload_3        
        //    78: monitorexit    
        //    79: aload           5
        //    81: athrow         
        //    82: aload_0         /* this */
        //    83: getfield        ru/elementcraft/comets/watcher/CometWatcher.logger:Lorg/slf4j/Logger;
        //    86: aload_1         /* location */
        //    87: invokedynamic   BootstrapMethod #0, makeConcatWithConstants:(Lorg/bukkit/Location;)Ljava/lang/String;
        //    92: invokeinterface org/slf4j/Logger.info:(Ljava/lang/String;)V
        //    97: aload_0         /* this */
        //    98: invokespecial   ru/elementcraft/comets/watcher/CometWatcher.selectCometTemplate:()Lru/elementcraft/comets/configuration/CometConfiguration;
        //   101: astore_2        /* template */
        //   102: aload_0         /* this */
        //   103: aload_0         /* this */
        //   104: aload_2         /* template */
        //   105: aload_1         /* location */
        //   106: invokedynamic   BootstrapMethod #1, get:(Lru/elementcraft/comets/watcher/CometWatcher;Lru/elementcraft/comets/configuration/CometConfiguration;Lorg/bukkit/Location;)Ljava/util/function/Supplier;
        //   111: invokestatic    java/util/concurrent/CompletableFuture.supplyAsync:(Ljava/util/function/Supplier;)Ljava/util/concurrent/CompletableFuture;
        //   114: aload_0         /* this */
        //   115: aload_1         /* location */
        //   116: aload_2         /* template */
        //   117: invokedynamic   BootstrapMethod #2, apply:(Lru/elementcraft/comets/watcher/CometWatcher;Lorg/bukkit/Location;Lru/elementcraft/comets/configuration/CometConfiguration;)Ljava/util/function/Function;
        //   122: invokevirtual   java/util/concurrent/CompletableFuture.exceptionally:(Ljava/util/function/Function;)Ljava/util/concurrent/CompletableFuture;
        //   125: astore_3       
        //   126: aload_3        
        //   127: astore          4
        //   129: astore          6
        //   131: iconst_0       
        //   132: istore          $i$a$-also-CometWatcher$spawnComet$4
        //   134: aload           it
        //   136: aload_0         /* this */
        //   137: invokedynamic   BootstrapMethod #3, invoke:(Lru/elementcraft/comets/watcher/CometWatcher;)Lkotlin/jvm/functions/Function1;
        //   142: invokedynamic   BootstrapMethod #4, accept:(Lkotlin/jvm/functions/Function1;)Ljava/util/function/Consumer;
        //   147: invokevirtual   java/util/concurrent/CompletableFuture.thenAccept:(Ljava/util/function/Consumer;)Ljava/util/concurrent/CompletableFuture;
        //   150: pop            
        //   151: nop            
        //   152: aload           6
        //   154: aload_3        
        //   155: putfield        ru/elementcraft/comets/watcher/CometWatcher.spawnFuture:Ljava/util/concurrent/CompletableFuture;
        //   158: return         
        //    MethodParameters:
        //  Name      Flags  
        //  --------  -----
        //  location  
        //    StackMapTable: 00 05 FE 00 1E 00 07 00 04 01 40 01 16 FF 00 14 00 04 07 00 02 07 00 9F 00 07 00 04 00 01 07 00 A1 FC 00 06 07 00 99
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  13     70     75     82     Any
        //  75     77     75     82     Any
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
    
    public final void destroyComet() {
        synchronized (this.stateLock) {
            final int n = 0;
            if (CometWatcher.state == State.COMET_NOT_EXISTS) {
                return;
            }
            final CompletableFuture<Comet> spawnFuture = this.spawnFuture;
            if (spawnFuture != null) {
                final CompletableFuture it = spawnFuture;
                final int n2 = 0;
                it.cancel(true);
                this.spawnFuture = null;
            }
            final CometWatchSession cometWatchSession = this.cometWatchSession;
            if (cometWatchSession != null) {
                final CometWatchSession it2 = cometWatchSession;
                final int n3 = 0;
                it2.remove();
                this.cometWatchSession = null;
                this.server.getPluginManager().callEvent((Event)new CometDestroyEvent(it2.getComet().getLastDamager()));
            }
            final CometState cometState = CometWatcher.CometState;
            CometWatcher.state = State.COMET_NOT_EXISTS;
            this.scheduleRespawn();
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    private final void scheduleRespawn() {
        if (this.server.isStopping()) {
            this.logger.warn("Server is stopping, ignoring comet spawn schedule request");
            return;
        }
        ((CometSpawnScheduler)this.cometSpawnSchedulerProvider.get()).schedule();
    }
    
    private final CometConfiguration selectCometTemplate() {
        return (CometConfiguration)RandomUtil.Companion.randomElement((Collection)((Configuration)this.configurationProvider.get()).getComets());
    }
    
    private final Comet createComet(final CometConfiguration template, final Location location) {
        final Area area;
        final Area regenerationArea = area = new Area(location, template.getCrater().getRegenerationLength(), template.getCrater().getRegenerationHeight(), template.getCrater().getRegenerationWidth());
        final Collection<BlockInformation> value = BukkitTaskManager.scanBlocks$default(this.bukkitTaskManager, regenerationArea, ((Configuration)this.configurationProvider.get()).getPerfomance().getScanBlocksPerTick(), (Function1)null, 4, (Object)null).run().get();
        Intrinsics.checkNotNullExpressionValue((Object)value, "get(...)");
        final RegenerationData regenerationData = new RegenerationData(area, value);
        this.pasteCrater(location, template);
        final Location craterCenter = this.findCraterCenter(location);
        return this.cometFactory.create(template, craterCenter, regenerationData);
    }
    
    private final void pasteCrater(final Location location, final CometConfiguration template) {
        this.schematicLoader.load(template.getCrater().getSchematic()).paste(location);
    }
    
    private final Location findCraterCenter(final Location location) {
        final Area area = new Area(location, 20, 5, 20);
        final Location location2 = ((Optional)this.bukkitThread.execute(CometWatcher::findCraterCenter$lambda$13)).orElseThrow(CometWatcher::findCraterCenter$lambda$14).getLocation();
        Intrinsics.checkNotNullExpressionValue((Object)location2, "getLocation(...)");
        return location2;
    }
    
    private static final Comet spawnComet$lambda$2(final CometWatcher this$0, final CometConfiguration $template, final Location $location) {
        return this$0.createComet($template, $location);
    }
    
    private static final Comet spawnComet$lambda$3(final CometWatcher this$0, final Location $location, final CometConfiguration $template, final Throwable it) {
        if (!(it instanceof CancellationException)) {
            this$0.logger.error("Failed to spawn comet. Location {}, template {}", (Object)$location, (Object)$template);
            it.printStackTrace();
            this$0.scheduleRespawn();
        }
        return null;
    }
    
    private static final Unit spawnComet$lambda$7$lambda$5(final CometWatcher this$0, final Comet comet) {
        this$0.logger.info("Looks like everything is ready, registering the comet!");
        synchronized (this$0.stateLock) {
            final int n = 0;
            final CometState cometState = CometWatcher.CometState;
            CometWatcher.state = State.COMET_EXISTS;
            final CometWatchSessionFactory cometWatchSessionFactory = this$0.cometWatchSessionFactory;
            Intrinsics.checkNotNull((Object)comet);
            this$0.cometWatchSession = cometWatchSessionFactory.create(comet);
            final Unit instance = Unit.INSTANCE;
        }
        final CometWatchSession cometWatchSession = this$0.cometWatchSession;
        if (cometWatchSession != null) {
            cometWatchSession.start();
        }
        return Unit.INSTANCE;
    }
    
    private static final void spawnComet$lambda$7$lambda$6(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final boolean findCraterCenter$lambda$13$lambda$11(final Block it) {
        return it.getType() == Material.FLOWER_POT;
    }
    
    private static final boolean findCraterCenter$lambda$13$lambda$12(final Function1 $tmp0, final Object p0) {
        return (boolean)$tmp0.invoke(p0);
    }
    
    private static final Optional findCraterCenter$lambda$13(final Area $area) {
        return $area.blocksInside().filter(CometWatcher::findCraterCenter$lambda$13$lambda$12).findAny();
    }
    
    private static final RuntimeException findCraterCenter$lambda$14() {
        return new RuntimeException("Crater center not found");
    }
    
    public static final /* synthetic */ State access$getState$cp() {
        return CometWatcher.state;
    }
    
    public static final /* synthetic */ void access$setState$cp(final State <set-?>) {
        CometWatcher.state = <set-?>;
    }
    
    static {
        CometState = new CometState(null);
        CometWatcher.state = State.COMET_NOT_EXISTS;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\f
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0010
                                                       \u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/comets/watcher/CometWatcher$State;", "", "<init>", "(Ljava/lang/String;I)V", "COMET_NOT_EXISTS", "COMET_IS_SPAWNING", "COMET_EXISTS", "element-comets" })
    public enum State
    {
        COMET_NOT_EXISTS, 
        COMET_IS_SPAWNING, 
        COMET_EXISTS;
        
        private static final /* synthetic */ State[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;
        
        @NotNull
        public static EnumEntries<State> getEntries() {
            return (EnumEntries<State>)State.$ENTRIES;
        }
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])State.$VALUES);
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0014
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e
                                                       \u0000\u001a\u0004\b\u0006\u0010\u0007"\u0004\b\b\u0010	¨\u0006
                                                       """ }, d2 = { "Lru/elementcraft/comets/watcher/CometWatcher$CometState;", "", "<init>", "()V", "state", "Lru/elementcraft/comets/watcher/CometWatcher$State;", "getState", "()Lru/elementcraft/comets/watcher/CometWatcher$State;", "setState", "(Lru/elementcraft/comets/watcher/CometWatcher$State;)V", "element-comets" })
    public static final class CometState
    {
        private CometState() {
        }
        
        @NotNull
        public final State getState() {
            return CometWatcher.access$getState$cp();
        }
        
        public final void setState(@NotNull final State <set-?>) {
            Intrinsics.checkNotNullParameter((Object)<set-?>, "<set-?>");
            CometWatcher.access$setState$cp(<set-?>);
        }
    }
}
