// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.spectate;

import org.bukkit.GameMode;
import kotlin.jvm.functions.Function1;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.paper.spectate.events.PlayerStoppedSpectatingEvent;
import ru.elementcraft.commons.paper.spectate.exceptions.PlayerNotSpectatorException;
import kotlin.Unit;
import ru.elementcraft.commons.paper.spectate.events.PlayerStartedSpectatingEvent;
import org.bukkit.event.Event;
import kotlin.jvm.functions.Function0;
import ru.elementcraft.commons.paper.ExtensionsKt;
import ru.elementcraft.commons.paper.spectate.exceptions.PlayerAlreadySpectatorException;
import java.util.concurrent.locks.Lock;
import org.bukkit.entity.Player;
import java.util.function.Predicate;
import me.lucko.helper.event.filter.EventFilters;
import org.bukkit.event.player.PlayerTeleportEvent;
import me.lucko.helper.Events;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerQuitEvent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.locks.ReentrantLock;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.elementcraft.commons.__libraries__.javax.annotation.concurrent.ThreadSafe;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000N
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b	
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0002%&B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0016\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0018J\u000e\u0010!\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010"\u001a\u0004\u0018\u00010\u00182\u0006\u0010#\u001a\u00020\u0012J\u000e\u0010$\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00150\u0011X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u00178F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006'""" }, d2 = { "Lru/elementcraft/commons/paper/spectate/SpectateService;", "", "plugin", "Lorg/bukkit/plugin/Plugin;", "server", "Lorg/bukkit/Server;", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lorg/bukkit/Server;Lorg/slf4j/Logger;)V", "getPlugin", "()Lorg/bukkit/plugin/Plugin;", "getServer", "()Lorg/bukkit/Server;", "getLogger", "()Lorg/slf4j/Logger;", "_activeSpectators", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/UUID;", "Lru/elementcraft/commons/paper/spectate/SpectateService$SpectatorData;", "_activeSpectatorsLocks", "Ljava/util/concurrent/locks/ReentrantLock;", "activeSpectators", "", "Lru/elementcraft/commons/paper/spectate/SpectateService$SpectateOwner;", "getActiveSpectators", "()Ljava/util/Map;", "setup", "", "startSpectating", "player", "Lorg/bukkit/entity/Player;", "owner", "stopSpectating", "isSpectating", "uuid", "getLock", "SpectateOwner", "SpectatorData", "paper" })
@ThreadSafe
@SourceDebugExtension({ """
                        SMAP
                        SpectateService.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 SpectateService.kt
                        ru/elementcraft/commons/paper/spectate/SpectateService
                        + 2 Maps.kt
                        kotlin/collections/MapsKt__MapsKt
                        + 3 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 4 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,106:1
                        462#2:107
                        412#2:108
                        1246#3,4:109
                        1#4:113
                        *S KotlinDebug
                        *F
                        + 1 SpectateService.kt
                        ru/elementcraft/commons/paper/spectate/SpectateService
                        *L
                        38#1:107
                        38#1:108
                        38#1:109,4
                        *E
                        """ })
public final class SpectateService
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Server server;
    @NotNull
    private final Logger logger;
    @NotNull
    private final ConcurrentHashMap<UUID, SpectatorData> _activeSpectators;
    @NotNull
    private final ConcurrentHashMap<UUID, ReentrantLock> _activeSpectatorsLocks;
    
    public SpectateService(@NotNull final Plugin plugin, @NotNull final Server server, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.plugin = plugin;
        this.server = server;
        this.logger = logger;
        this._activeSpectators = new ConcurrentHashMap<UUID, SpectatorData>();
        this._activeSpectatorsLocks = new ConcurrentHashMap<UUID, ReentrantLock>();
    }
    
    @NotNull
    public final Plugin getPlugin() {
        return this.plugin;
    }
    
    @NotNull
    public final Server getServer() {
        return this.server;
    }
    
    @NotNull
    public final Logger getLogger() {
        return this.logger;
    }
    
    @NotNull
    public final Map<UUID, SpectateOwner> getActiveSpectators() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/commons/paper/spectate/SpectateService._activeSpectators:Ljava/util/concurrent/ConcurrentHashMap;
        //     4: checkcast       Ljava/util/Map;
        //     7: astore_1        /* $this$mapValues$iv */
        //     8: iconst_0       
        //     9: istore_2        /* $i$f$mapValues */
        //    10: aload_1         /* $this$mapValues$iv */
        //    11: astore_3       
        //    12: new             Ljava/util/LinkedHashMap;
        //    15: dup            
        //    16: aload_1         /* $this$mapValues$iv */
        //    17: invokeinterface java/util/Map.size:()I
        //    22: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //    25: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //    28: checkcast       Ljava/util/Map;
        //    31: astore          destination$iv$iv
        //    33: iconst_0       
        //    34: istore          $i$f$mapValuesTo
        //    36: aload_3         /* $this$mapValuesTo$iv$iv */
        //    37: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    42: checkcast       Ljava/lang/Iterable;
        //    45: astore          $this$associateByTo$iv$iv$iv
        //    47: iconst_0       
        //    48: istore          $i$f$associateByTo
        //    50: aload           $this$associateByTo$iv$iv$iv
        //    52: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    57: astore          8
        //    59: aload           8
        //    61: invokeinterface java/util/Iterator.hasNext:()Z
        //    66: ifeq            146
        //    69: aload           8
        //    71: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    76: astore          element$iv$iv$iv
        //    78: aload           destination$iv$iv
        //    80: aload           element$iv$iv$iv
        //    82: checkcast       Ljava/util/Map$Entry;
        //    85: astore          10
        //    87: astore          11
        //    89: iconst_0       
        //    90: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv
        //    92: aload           it$iv$iv
        //    94: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //    99: aload           11
        //   101: swap           
        //   102: aload           element$iv$iv$iv
        //   104: checkcast       Ljava/util/Map$Entry;
        //   107: astore          13
        //   109: astore          16
        //   111: astore          15
        //   113: iconst_0       
        //   114: istore          $i$a$-mapValues-SpectateService$activeSpectators$1
        //   116: aload           it
        //   118: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   123: checkcast       Lru/elementcraft/commons/paper/spectate/SpectateService$SpectatorData;
        //   126: invokevirtual   ru/elementcraft/commons/paper/spectate/SpectateService$SpectatorData.getOwner:()Lru/elementcraft/commons/paper/spectate/SpectateService$SpectateOwner;
        //   129: astore          17
        //   131: aload           15
        //   133: aload           16
        //   135: aload           17
        //   137: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   142: pop            
        //   143: goto            59
        //   146: aload           destination$iv$iv
        //   148: nop            
        //   149: nop            
        //   150: ldc             0.25
        //   152: fstore          18
        //   154: astore          19
        //   156: new             Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap;
        //   159: dup            
        //   160: aload           19
        //   162: fload           18
        //   164: invokespecial   ru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap.<init>:(Ljava/util/Map;F)V
        //   167: checkcast       Ljava/util/Map;
        //   170: areturn        
        //    Signature:
        //  ()Ljava/util/Map<Ljava/util/UUID;Lru/elementcraft/commons/paper/spectate/SpectateService$SpectateOwner;>;
        //    StackMapTable: 00 02 FF 00 3B 00 09 07 00 02 07 00 3E 01 07 00 3E 07 00 3E 01 07 00 7B 01 07 00 81 00 00 FB 00 56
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
    
    public final void setup() {
        Events.subscribe((Class)PlayerQuitEvent.class, EventPriority.LOWEST).handler(SpectateService::setup$lambda$3);
        Events.subscribe((Class)PlayerTeleportEvent.class).filter(EventFilters.ignoreCancelled()).filter((Predicate)SpectateService::setup$lambda$4).handler(SpectateService::setup$lambda$6);
        new SpectateServiceProtocolLibHook(this.server, this, this.logger).setup();
    }
    
    public final void startSpectating(@NotNull final Player player, @NotNull final SpectateOwner owner) throws PlayerAlreadySpectatorException {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(owner, "owner");
        final UUID uniqueId = player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue(uniqueId, "getUniqueId(...)");
        final UUID uuid = uniqueId;
        final Lock lock = this.getLock(uuid);
        lock.lock();
        try {
            final int n = 0;
            final SpectateOwner spectating = this.isSpectating(uuid);
            if (spectating != null) {
                final SpectateOwner it = spectating;
                final int n2 = 0;
                throw new PlayerAlreadySpectatorException(player, it);
            }
            final SpectatorData data = (SpectatorData)ExtensionsKt.runSync((Function0<?>)SpectateService::startSpectating$lambda$9$lambda$8).join();
            this._activeSpectators.put(uuid, data);
            this.server.getPluginManager().callEvent((Event)new PlayerStartedSpectatingEvent(player, owner));
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
    }
    
    public final void stopSpectating(@NotNull final Player player) throws PlayerNotSpectatorException {
        Intrinsics.checkNotNullParameter(player, "player");
        final UUID uniqueId = player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue(uniqueId, "getUniqueId(...)");
        final UUID uuid = uniqueId;
        final Lock lock = this.getLock(uuid);
        lock.lock();
        try {
            final int n = 0;
            final SpectatorData spectatorData = this._activeSpectators.get(uuid);
            if (spectatorData == null) {
                throw new PlayerNotSpectatorException(player);
            }
            final SpectatorData data = spectatorData;
            ExtensionsKt.runSync((Function0<?>)SpectateService::stopSpectating$lambda$11$lambda$10).join();
            this._activeSpectators.remove(uuid);
            this.server.getPluginManager().callEvent((Event)new PlayerStoppedSpectatingEvent(player, data.getOwner()));
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
    }
    
    @Nullable
    public final SpectateOwner isSpectating(@NotNull final UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        final Lock lock = this.getLock(uuid);
        lock.lock();
        try {
            final int n = 0;
            final SpectatorData spectatorData = this._activeSpectators.get(uuid);
            return (spectatorData != null) ? spectatorData.getOwner() : null;
        }
        finally {
            lock.unlock();
        }
    }
    
    @NotNull
    public final ReentrantLock getLock(@NotNull final UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        final ReentrantLock computeIfAbsent = this._activeSpectatorsLocks.computeIfAbsent(uuid, SpectateService::getLock$lambda$14);
        Intrinsics.checkNotNullExpressionValue(computeIfAbsent, "computeIfAbsent(...)");
        return computeIfAbsent;
    }
    
    private static final Unit setup$lambda$2(final SpectateService this$0, final PlayerQuitEvent it) {
        final Player player2 = it.getPlayer();
        Intrinsics.checkNotNullExpressionValue(player2, "getPlayer(...)");
        final Player player = player2;
        final UUID uniqueId = player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue(uniqueId, "getUniqueId(...)");
        final UUID uuid = uniqueId;
        final Lock lock = this$0.getLock(uuid);
        lock.lock();
        try {
            final int n = 0;
            if (this$0._activeSpectators.containsKey(uuid)) {
                this$0.stopSpectating(player);
            }
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$3(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final boolean setup$lambda$4(final PlayerTeleportEvent it) {
        return it.getCause() == PlayerTeleportEvent.TeleportCause.SPECTATE;
    }
    
    private static final Unit setup$lambda$5(final SpectateService this$0, final PlayerTeleportEvent it) {
        it.setCancelled(this$0._activeSpectators.containsKey(it.getPlayer().getUniqueId()));
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$6(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final SpectatorData startSpectating$lambda$9$lambda$8(final SpectateOwner $owner, final Player $player) {
        final GameMode gameMode = $player.getGameMode();
        Intrinsics.checkNotNullExpressionValue(gameMode, "getGameMode(...)");
        final SpectatorData data = new SpectatorData($owner, gameMode);
        $player.setGameMode(GameMode.SPECTATOR);
        return data;
    }
    
    private static final Unit stopSpectating$lambda$11$lambda$10(final Player $player, final SpectatorData $data) {
        $player.setGameMode($data.getGameMode());
        return Unit.INSTANCE;
    }
    
    private static final ReentrantLock getLock$lambda$13(final UUID it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new ReentrantLock();
    }
    
    private static final ReentrantLock getLock$lambda$14(final Function1 $tmp0, final Object p0) {
        return $tmp0.invoke(p0);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000,
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b
                                                       
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0002
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J	\u0010\f\u001a\u00020\u0003H\u00c6\u0003J	\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J	\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\b\u0010	R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b
                                                       \u0010\u000b¨\u0006\u0016""" }, d2 = { "Lru/elementcraft/commons/paper/spectate/SpectateService$SpectatorData;", "", "owner", "Lru/elementcraft/commons/paper/spectate/SpectateService$SpectateOwner;", "gameMode", "Lorg/bukkit/GameMode;", "<init>", "(Lru/elementcraft/commons/paper/spectate/SpectateService$SpectateOwner;Lorg/bukkit/GameMode;)V", "getOwner", "()Lru/elementcraft/commons/paper/spectate/SpectateService$SpectateOwner;", "getGameMode", "()Lorg/bukkit/GameMode;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "paper" })
    private static final class SpectatorData
    {
        @NotNull
        private final SpectateOwner owner;
        @NotNull
        private final GameMode gameMode;
        
        public SpectatorData(@NotNull final SpectateOwner owner, @NotNull final GameMode gameMode) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(gameMode, "gameMode");
            this.owner = owner;
            this.gameMode = gameMode;
        }
        
        @NotNull
        public final SpectateOwner getOwner() {
            return this.owner;
        }
        
        @NotNull
        public final GameMode getGameMode() {
            return this.gameMode;
        }
        
        @NotNull
        public final SpectateOwner component1() {
            return this.owner;
        }
        
        @NotNull
        public final GameMode component2() {
            return this.gameMode;
        }
        
        @NotNull
        public final SpectatorData copy(@NotNull final SpectateOwner owner, @NotNull final GameMode gameMode) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(gameMode, "gameMode");
            return new SpectatorData(owner, gameMode);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "SpectatorData(owner=" + this.owner + ", gameMode=" + this.gameMode;
        }
        
        @Override
        public int hashCode() {
            int result = this.owner.hashCode();
            result = result * 31 + this.gameMode.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SpectatorData)) {
                return false;
            }
            final SpectatorData spectatorData = (SpectatorData)other;
            return Intrinsics.areEqual(this.owner, spectatorData.owner) && this.gameMode == spectatorData.gameMode;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000
                                                       
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000\bf\u0018\u00002\u00020\u0001\u00f8\u0001\u0000\u0082\u0002\u0006
                                                       \u0004\b!0\u0001¨\u0006\u0002\u00c0\u0006\u0001""" }, d2 = { "Lru/elementcraft/commons/paper/spectate/SpectateService$SpectateOwner;", "", "paper" })
    public interface SpectateOwner
    {
    }
}
