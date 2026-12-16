// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.watcher.handler;

import org.bukkit.event.entity.CreatureSpawnEvent;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.EarthAbility;
import com.projectkorra.projectkorra.ability.WaterAbility;
import com.projectkorra.projectkorra.ability.AirAbility;
import com.projectkorra.projectkorra.ability.FireAbility;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.event.entity.EntityDamageByBlockEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.entity.Player;
import org.bukkit.entity.WitherSkull;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import java.util.Iterator;
import org.bukkit.Chunk;
import org.bukkit.event.world.ChunkUnloadEvent;
import org.bukkit.event.EventHandler;
import com.projectkorra.projectkorra.event.AbilityDamageEntityEvent;
import java.util.concurrent.TimeUnit;
import org.bukkit.event.HandlerList;
import org.bukkit.entity.Entity;
import java.util.Collection;
import java.util.ArrayList;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Caffeine;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Cache;
import java.util.concurrent.ForkJoinPool;
import java.util.UUID;
import kotlin.jvm.internal.SourceDebugExtension;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;
import org.bukkit.Material;
import kotlin.Unit;
import java.io.Serializable;
import org.bukkit.entity.Spider;
import org.bukkit.entity.Evoker;
import org.bukkit.block.Block;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import ru.elementcraft.commons.paper.area.Area;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import org.bukkit.entity.Mob;
import org.bukkit.Location;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import org.bukkit.scheduler.BukkitTask;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import ru.elementcraft.comets.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.paper.concurrent.BukkitThread;
import org.bukkit.plugin.Plugin;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.comets.comet.Comet;
import kotlin.Metadata;
import org.bukkit.event.Listener;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000h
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
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0010$
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002'(BA\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	\u0012\f\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u001bJ\u0006\u0010\u001d\u001a\u00020\u001bJ\b\u0010\u001e\u001a\u00020\u001bH\u0002J\u001c\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020!\u0012\f\u0012
                                                   \u0012\u0006\b\u0001\u0012\u00020#0"0 H\u0002J\u001a\u0010$\u001a\f\u0012\u0006\b\u0001\u0012\u00020#\u0018\u00010"2\u0006\u0010%\u001a\u00020&H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\b\u001a\u00020	X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R \u0010\u0011\u001a\b\u0018\u00010\u0012R\u00020\u0000X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0013\u0010\u0014"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002
                                                   \u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002
                                                   \u0000¨\u0006)""" }, d2 = { "Lru/elementcraft/comets/watcher/handler/CometDamageHandler;", "Lorg/bukkit/event/Listener;", "comet", "Lru/elementcraft/comets/comet/Comet;", "server", "Lorg/bukkit/Server;", "plugin", "Lorg/bukkit/plugin/Plugin;", "bukkitThread", "Lru/elementcraft/commons/paper/concurrent/BukkitThread;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/comets/configuration/Configuration;", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lru/elementcraft/comets/comet/Comet;Lorg/bukkit/Server;Lorg/bukkit/plugin/Plugin;Lru/elementcraft/commons/paper/concurrent/BukkitThread;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/slf4j/Logger;)V", "currentStage", "Lru/elementcraft/comets/watcher/handler/CometDamageHandler$Stage;", "getCurrentStage", "()Lru/elementcraft/comets/watcher/handler/CometDamageHandler$Stage;", "setCurrentStage", "(Lru/elementcraft/comets/watcher/handler/CometDamageHandler$Stage;)V", "locationResetTask", "Lorg/bukkit/scheduler/BukkitTask;", "validateMobsTask", "start", "", "stop", "startNewStage", "validateMobs", "findMobLocations", "", "Lorg/bukkit/Location;", "Ljava/lang/Class;", "Lorg/bukkit/entity/Mob;", "handlerMobType", "block", "Lorg/bukkit/block/Block;", "Stage", "MobHandler", "element-comets" })
public final class CometDamageHandler implements Listener
{
    @NotNull
    private final Comet comet;
    @NotNull
    private final Server server;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final BukkitThread bukkitThread;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Logger logger;
    @Nullable
    private Stage currentStage;
    @Nullable
    private BukkitTask locationResetTask;
    @Nullable
    private BukkitTask validateMobsTask;
    
    @Inject
    public CometDamageHandler(@Assisted @NotNull final Comet comet, @NotNull final Server server, @NotNull final Plugin plugin, @NotNull final BukkitThread bukkitThread, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)comet, "comet");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)bukkitThread, "bukkitThread");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        this.comet = comet;
        this.server = server;
        this.plugin = plugin;
        this.bukkitThread = bukkitThread;
        this.configurationProvider = configurationProvider;
        this.logger = logger;
    }
    
    @Nullable
    public final Stage getCurrentStage() {
        return this.currentStage;
    }
    
    public final void setCurrentStage(@Nullable final Stage <set-?>) {
        this.currentStage = <set-?>;
    }
    
    public final void start() {
        this.validateMobsTask = this.server.getScheduler().runTaskTimer(this.plugin, CometDamageHandler::start$lambda$0, 20L, 20L);
    }
    
    public final void stop() {
        this.bukkitThread.execute(CometDamageHandler::stop$lambda$1);
        this.bukkitThread.execute(CometDamageHandler::stop$lambda$2);
        final Stage currentStage = this.currentStage;
        if (currentStage != null) {
            currentStage.stop();
        }
    }
    
    public final synchronized void startNewStage() {
        final Map mobLocations = this.findMobLocations();
        final Stage currentStage = this.currentStage;
        if (currentStage != null) {
            currentStage.stop();
        }
        this.currentStage = new Stage();
        final Stage currentStage2 = this.currentStage;
        if (currentStage2 != null) {
            currentStage2.start(mobLocations);
        }
    }
    
    private final void validateMobs() {
        final Stage currentStage = this.currentStage;
        if (currentStage != null) {
            currentStage.validateMobs();
        }
    }
    
    private final Map<Location, Class<? extends Mob>> findMobLocations() {
        final Object2ObjectMap map = FastMap.newMap();
        Intrinsics.checkNotNullExpressionValue((Object)map, "newMap(...)");
        final Object2ObjectMap result = map;
        final Area searchArea = new Area(this.comet.getCraterCenter(), 6, 15, 6);
        this.bukkitThread.execute(CometDamageHandler::findMobLocations$lambda$5);
        return (Map)result;
    }
    
    private final Class<? extends Mob> handlerMobType(final Block block) {
        return switch (WhenMappings.$EnumSwitchMapping$0[block.getType().ordinal()]) {
            case 1 -> Evoker.class;
            case 2 -> Spider.class;
            default -> null;
        };
    }
    
    private static final void start$lambda$0(final CometDamageHandler this$0) {
        this$0.validateMobs();
    }
    
    private static final Unit stop$lambda$1(final CometDamageHandler this$0) {
        final BukkitTask locationResetTask = this$0.locationResetTask;
        Unit instance;
        if (locationResetTask != null) {
            locationResetTask.cancel();
            instance = Unit.INSTANCE;
        }
        else {
            instance = null;
        }
        return instance;
    }
    
    private static final Unit stop$lambda$2(final CometDamageHandler this$0) {
        final BukkitTask validateMobsTask = this$0.validateMobsTask;
        Unit instance;
        if (validateMobsTask != null) {
            validateMobsTask.cancel();
            instance = Unit.INSTANCE;
        }
        else {
            instance = null;
        }
        return instance;
    }
    
    private static final Unit findMobLocations$lambda$5$lambda$3(final CometDamageHandler this$0, final Object2ObjectMap $result, final Block it) {
        Intrinsics.checkNotNull((Object)it);
        final Class handlerMobType = this$0.handlerMobType(it);
        if (handlerMobType != null) {
            ((Map)$result).put(it.getLocation(), handlerMobType);
            it.setType(Material.AIR);
        }
        return Unit.INSTANCE;
    }
    
    private static final void findMobLocations$lambda$5$lambda$4(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit findMobLocations$lambda$5(final Area $searchArea, final CometDamageHandler this$0, final Object2ObjectMap $result) {
        $searchArea.blocksInside().forEach(CometDamageHandler::findMobLocations$lambda$5$lambda$4);
        return Unit.INSTANCE;
    }
    
    public static final /* synthetic */ BukkitThread access$getBukkitThread$p(final CometDamageHandler $this) {
        return $this.bukkitThread;
    }
    
    public static final /* synthetic */ Logger access$getLogger$p(final CometDamageHandler $this) {
        return $this.logger;
    }
    
    public static final /* synthetic */ Comet access$getComet$p(final CometDamageHandler $this) {
        return $this.comet;
    }
    
    public static final /* synthetic */ ConfigurationProvider access$getConfigurationProvider$p(final CometDamageHandler $this) {
        return $this.configurationProvider;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0088\u0001
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0010%
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\b
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u0002
                                                       \u0000
                                                       \u0002\u0010$
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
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
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000f\u001a\u0018\u0012\u0014\u0012\u0012 \u0011*\b\u0018\u00010\u0007R\u00020\b0\u0007R\u00020\b0\u0010J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016J"\u0010\u0017\u001a\u00020\u00182\u001a\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0012\f\u0012
                                                       \u0012\u0006\b\u0001\u0012\u00020\u001d0\u001c0\u001aJ\u0006\u0010\u001e\u001a\u00020\u0018J\u0006\u0010\u001f\u001a\u00020\u0018J\u0010\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020"H\u0007J\u0010\u0010#\u001a\u00020\u00182\u0006\u0010!\u001a\u00020$H\u0007J\u0010\u0010%\u001a\u00020\u00182\u0006\u0010!\u001a\u00020&H\u0007J\u0010\u0010'\u001a\u00020\u00182\u0006\u0010!\u001a\u00020(H\u0007J\u0010\u0010)\u001a\u00020\u00182\u0006\u0010!\u001a\u00020*H\u0007J\u0010\u0010+\u001a\u00020\u00182\u0006\u0010!\u001a\u00020,H\u0007J\u0010\u0010-\u001a\u00020\u00182\u0006\u0010!\u001a\u00020"H\u0002J\u0010\u0010.\u001a\u00020\u00132\u0006\u0010!\u001a\u00020"H\u0002J\u0010\u0010/\u001a\u00020\r2\u0006\u0010!\u001a\u00020"H\u0002R\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060\u0007R\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010	\u001a\u00020
                                                       X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u00060""" }, d2 = { "Lru/elementcraft/comets/watcher/handler/CometDamageHandler$Stage;", "Lorg/bukkit/event/Listener;", "<init>", "(Lru/elementcraft/comets/watcher/handler/CometDamageHandler;)V", "mobHandlers", "", "Ljava/util/UUID;", "Lru/elementcraft/comets/watcher/handler/CometDamageHandler$MobHandler;", "Lru/elementcraft/comets/watcher/handler/CometDamageHandler;", "damageProcessingPool", "Ljava/util/concurrent/ForkJoinPool;", "lastDamageEvents", "Lru/elementcraft/commons/__libraries__/com/github/benmanes/caffeine/cache/Cache;", "", "", "getMobHandlers", "Ljava/util/ArrayList;", "kotlin.jvm.PlatformType", "isMobHandler", "", "uuid", "entity", "Lorg/bukkit/entity/Entity;", "start", "", "mobHandlerLocations", "", "Lorg/bukkit/Location;", "Ljava/lang/Class;", "Lorg/bukkit/entity/Mob;", "stop", "validateMobs", "onAbilityDamage", "event", "Lcom/projectkorra/projectkorra/event/AbilityDamageEntityEvent;", "onChunkUnload", "Lorg/bukkit/event/world/ChunkUnloadEvent;", "onEntityDamageByEntity", "Lorg/bukkit/event/entity/EntityDamageByEntityEvent;", "onEntityDamage", "Lorg/bukkit/event/entity/EntityDamageEvent;", "onEntityDamageByBlock", "Lorg/bukkit/event/entity/EntityDamageByBlockEvent;", "onEntityTargetLivingEntity", "Lorg/bukkit/event/entity/EntityTargetLivingEntityEvent;", "handleAttack", "shouldIgnoreThisAttack", "eventToInt", "element-comets" })
    @SourceDebugExtension({ """
                            SMAP
                            CometDamageHandler.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 CometDamageHandler.kt
                            ru/elementcraft/comets/watcher/handler/CometDamageHandler$Stage
                            + 2 _Collections.kt
                            kotlin/collections/CollectionsKt___CollectionsKt
                            + 3 _Maps.kt
                            kotlin/collections/MapsKt___MapsKt
                            *L
                            1#1,302:1
                            1755#2,3:303
                            1863#2,2:310
                            1863#2,2:312
                            126#3:306
                            153#3,3:307
                            *S KotlinDebug
                            *F
                            + 1 CometDamageHandler.kt
                            ru/elementcraft/comets/watcher/handler/CometDamageHandler$Stage
                            *L
                            151#1:303,3
                            132#1:310,2
                            136#1:312,2
                            122#1:306
                            122#1:307,3
                            *E
                            """ })
    public final class Stage implements Listener
    {
        @NotNull
        private final Map<UUID, MobHandler> mobHandlers;
        @NotNull
        private final ForkJoinPool damageProcessingPool;
        @NotNull
        private final Cache<Integer, Object> lastDamageEvents;
        
        public Stage() {
            this.mobHandlers = new HashMap<UUID, MobHandler>();
            this.damageProcessingPool = new ForkJoinPool();
            final Cache build = Caffeine.newBuilder().maximumSize(10000L).expireAfterWrite(Duration.ofMillis(500L)).build();
            Intrinsics.checkNotNullExpressionValue((Object)build, "build(...)");
            this.lastDamageEvents = (Cache<Integer, Object>)build;
        }
        
        @NotNull
        public final ArrayList<MobHandler> getMobHandlers() {
            return new ArrayList<MobHandler>(this.mobHandlers.values());
        }
        
        public final boolean isMobHandler(@NotNull final UUID uuid) {
            Intrinsics.checkNotNullParameter((Object)uuid, "uuid");
            final MobHandler mobHandler = this.mobHandlers.get(uuid);
            return mobHandler != null && !mobHandler.getDestroyed();
        }
        
        public final boolean isMobHandler(@NotNull final Entity entity) {
            Intrinsics.checkNotNullParameter((Object)entity, "entity");
            final UUID uniqueId = entity.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            return this.isMobHandler(uniqueId);
        }
        
        public final void start(@NotNull final Map<Location, ? extends Class<? extends Mob>> mobHandlerLocations) {
            Intrinsics.checkNotNullParameter((Object)mobHandlerLocations, "mobHandlerLocations");
            CometDamageHandler.access$getBukkitThread$p(CometDamageHandler.this).execute(Stage::start$lambda$1);
        }
        
        public final void stop() {
            HandlerList.unregisterAll((Listener)this);
            this.damageProcessingPool.shutdownNow();
            this.damageProcessingPool.awaitTermination(1L, TimeUnit.MINUTES);
            CometDamageHandler.access$getBukkitThread$p(CometDamageHandler.this).execute(Stage::stop$lambda$3);
        }
        
        public final void validateMobs() {
            CometDamageHandler.access$getBukkitThread$p(CometDamageHandler.this).execute(Stage::validateMobs$lambda$5);
        }
        
        @EventHandler
        public final void onAbilityDamage(@NotNull final AbilityDamageEntityEvent event) {
            Intrinsics.checkNotNullParameter((Object)event, "event");
            final Entity entity = event.getEntity();
            Intrinsics.checkNotNullExpressionValue((Object)entity, "getEntity(...)");
            if (this.isMobHandler(entity)) {
                event.setCancelled(true);
                this.damageProcessingPool.submit(Stage::onAbilityDamage$lambda$6);
            }
        }
        
        @EventHandler(ignoreCancelled = true)
        public final void onChunkUnload(@NotNull final ChunkUnloadEvent event) {
            Intrinsics.checkNotNullParameter((Object)event, "event");
            final Chunk chunk2 = event.getChunk();
            Intrinsics.checkNotNullExpressionValue((Object)chunk2, "getChunk(...)");
            final Chunk chunk = chunk2;
            final Area area = new Area(chunk);
            final Iterable $this$any$iv = this.getMobHandlers();
            final int $i$f$any = 0;
            boolean b = false;
            Label_0119: {
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    b = false;
                }
                else {
                    for (final Object element$iv : $this$any$iv) {
                        final MobHandler it = (MobHandler)element$iv;
                        final int n = 0;
                        if (area.contains(it.getLocation())) {
                            b = true;
                            break Label_0119;
                        }
                    }
                    b = false;
                }
            }
            if (b) {
                CometDamageHandler.access$getLogger$p(CometDamageHandler.this).debug("Prevented chunk unload - {}", (Object)chunk);
            }
        }
        
        @EventHandler(ignoreCancelled = true)
        public final void onEntityDamageByEntity(@NotNull final EntityDamageByEntityEvent event) {
            Intrinsics.checkNotNullParameter((Object)event, "event");
            final Entity entity = event.getEntity();
            Intrinsics.checkNotNullExpressionValue((Object)entity, "getEntity(...)");
            if (this.isMobHandler(entity)) {
                event.setCancelled(true);
                final Entity damager2 = event.getDamager();
                Intrinsics.checkNotNullExpressionValue((Object)damager2, "getDamager(...)");
                Entity damager = damager2;
                if (damager instanceof final WitherSkull witherSkull) {
                    final ProjectileSource shooter = witherSkull.getShooter();
                    Intrinsics.checkNotNull((Object)shooter, "null cannot be cast to non-null type org.bukkit.entity.Entity");
                    damager = (Entity)shooter;
                }
                if (damager instanceof Player) {
                    return;
                }
                damager.remove();
            }
        }
        
        @EventHandler(ignoreCancelled = true)
        public final void onEntityDamage(@NotNull final EntityDamageEvent event) {
            Intrinsics.checkNotNullParameter((Object)event, "event");
            if (event.getCause() != EntityDamageEvent.DamageCause.CUSTOM) {
                final Entity entity = event.getEntity();
                Intrinsics.checkNotNullExpressionValue((Object)entity, "getEntity(...)");
                if (this.isMobHandler(entity)) {
                    event.setDamage(0.0);
                }
            }
        }
        
        @EventHandler(ignoreCancelled = true)
        public final void onEntityDamageByBlock(@NotNull final EntityDamageByBlockEvent event) {
            Intrinsics.checkNotNullParameter((Object)event, "event");
            final Entity entity = event.getEntity();
            Intrinsics.checkNotNullExpressionValue((Object)entity, "getEntity(...)");
            if (!this.isMobHandler(entity)) {
                return;
            }
            event.setCancelled(true);
        }
        
        @EventHandler(ignoreCancelled = true)
        public final void onEntityTargetLivingEntity(@NotNull final EntityTargetLivingEntityEvent event) {
            Intrinsics.checkNotNullParameter((Object)event, "event");
            final LivingEntity target = event.getTarget();
            if (target == null) {
                return;
            }
            final LivingEntity targetEntity = target;
            if (this.isMobHandler((Entity)targetEntity)) {
                event.setCancelled(true);
            }
        }
        
        private final void handleAttack(final AbilityDamageEntityEvent event) {
            if (this.shouldIgnoreThisAttack(event)) {
                return;
            }
            final Ability ability = event.getAbility();
            double damage = event.getDamage();
            if (ability instanceof FireAbility && CometDamageHandler.access$getComet$p(CometDamageHandler.this).getElement() == Comet.Element.FIRE) {
                damage *= 2.0;
            }
            else if (ability instanceof AirAbility && CometDamageHandler.access$getComet$p(CometDamageHandler.this).getElement() == Comet.Element.AIR) {
                damage *= 2.0;
            }
            else if (ability instanceof WaterAbility && CometDamageHandler.access$getComet$p(CometDamageHandler.this).getElement() == Comet.Element.WATER) {
                damage *= 2.0;
            }
            else if (ability instanceof EarthAbility && CometDamageHandler.access$getComet$p(CometDamageHandler.this).getElement() == Comet.Element.EARTH) {
                damage *= 2.0;
            }
            CometDamageHandler.access$getComet$p(CometDamageHandler.this).damage(damage, ability.getPlayer());
            CometDamageHandler.access$getLogger$p(CometDamageHandler.this).debug("Comet was damaged by ability. Ability = {}, issuer = {}, damage = {}", new Object[] { ability.getName(), ability.getPlayer().getName(), damage });
        }
        
        private final synchronized boolean shouldIgnoreThisAttack(final AbilityDamageEntityEvent event) {
            if (((Configuration)CometDamageHandler.access$getConfigurationProvider$p(CometDamageHandler.this).get()).getDamageDupeIgnoringAbilities().contains(event.getAbility().getName())) {
                return false;
            }
            final int hashCode = this.eventToInt(event);
            if (this.lastDamageEvents.getIfPresent((Object)hashCode) != null) {
                return true;
            }
            this.lastDamageEvents.put((Object)hashCode, new Object());
            return false;
        }
        
        private final int eventToInt(final AbilityDamageEntityEvent event) {
            int result = event.getAbility().getName().hashCode();
            result = 31 * result + event.getAbility().getPlayer().hashCode();
            return result;
        }
        
        private static final Unit start$lambda$1(final Map $mobHandlerLocations, final CometDamageHandler this$0, final Stage this$1) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: astore_3        /* $this$map$iv */
            //     2: iconst_0       
            //     3: istore          $i$f$map
            //     5: aload_3         /* $this$map$iv */
            //     6: astore          5
            //     8: new             Ljava/util/ArrayList;
            //    11: dup            
            //    12: aload_3         /* $this$map$iv */
            //    13: invokeinterface java/util/Map.size:()I
            //    18: invokespecial   java/util/ArrayList.<init>:(I)V
            //    21: checkcast       Ljava/util/Collection;
            //    24: astore          destination$iv$iv
            //    26: iconst_0       
            //    27: istore          $i$f$mapTo
            //    29: aload           $this$mapTo$iv$iv
            //    31: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
            //    36: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
            //    41: astore          8
            //    43: aload           8
            //    45: invokeinterface java/util/Iterator.hasNext:()Z
            //    50: ifeq            120
            //    53: aload           8
            //    55: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    60: checkcast       Ljava/util/Map$Entry;
            //    63: astore          item$iv$iv
            //    65: aload           destination$iv$iv
            //    67: aload           item$iv$iv
            //    69: astore          10
            //    71: astore          12
            //    73: iconst_0       
            //    74: istore          $i$a$-map-CometDamageHandler$Stage$start$1$1
            //    76: new             Lru/elementcraft/comets/watcher/handler/CometDamageHandler$MobHandler;
            //    79: dup            
            //    80: aload_1         /* this$0 */
            //    81: aload           it
            //    83: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
            //    88: checkcast       Lorg/bukkit/Location;
            //    91: aload           it
            //    93: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
            //    98: checkcast       Ljava/lang/Class;
            //   101: aload_2         /* this$1 */
            //   102: getfield        ru/elementcraft/comets/watcher/handler/CometDamageHandler$Stage.mobHandlers:Ljava/util/Map;
            //   105: invokespecial   ru/elementcraft/comets/watcher/handler/CometDamageHandler$MobHandler.<init>:(Lru/elementcraft/comets/watcher/handler/CometDamageHandler;Lorg/bukkit/Location;Ljava/lang/Class;Ljava/util/Map;)V
            //   108: aload           12
            //   110: swap           
            //   111: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   116: pop            
            //   117: goto            43
            //   120: aload           destination$iv$iv
            //   122: checkcast       Ljava/util/List;
            //   125: nop            
            //   126: pop            
            //   127: aload_1         /* this$0 */
            //   128: invokestatic    ru/elementcraft/comets/watcher/handler/CometDamageHandler.access$getServer$p:(Lru/elementcraft/comets/watcher/handler/CometDamageHandler;)Lorg/bukkit/Server;
            //   131: invokeinterface org/bukkit/Server.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
            //   136: aload_2         /* this$1 */
            //   137: checkcast       Lorg/bukkit/event/Listener;
            //   140: aload_1         /* this$0 */
            //   141: invokestatic    ru/elementcraft/comets/watcher/handler/CometDamageHandler.access$getPlugin$p:(Lru/elementcraft/comets/watcher/handler/CometDamageHandler;)Lorg/bukkit/plugin/Plugin;
            //   144: invokeinterface org/bukkit/plugin/PluginManager.registerEvents:(Lorg/bukkit/event/Listener;Lorg/bukkit/plugin/Plugin;)V
            //   149: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
            //   152: areturn        
            //    MethodParameters:
            //  Name                  Flags      
            //  --------------------  ---------
            //  $mobHandlerLocations  SYNTHETIC
            //  this$0                SYNTHETIC
            //  this$1                SYNTHETIC
            //    StackMapTable: 00 02 FF 00 2B 00 09 07 00 45 07 00 54 07 00 02 07 00 45 01 07 00 45 07 01 2B 01 07 01 36 00 00 FB 00 4C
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        
        private static final Unit stop$lambda$3(final Stage this$0) {
            final Iterable $this$forEach$iv = this$0.getMobHandlers();
            final int $i$f$forEach = 0;
            for (final Object element$iv : $this$forEach$iv) {
                final MobHandler it = (MobHandler)element$iv;
                final int n = 0;
                it.destroy();
            }
            return Unit.INSTANCE;
        }
        
        private static final Unit validateMobs$lambda$5(final Stage this$0) {
            final Iterable $this$forEach$iv = this$0.getMobHandlers();
            final int $i$f$forEach = 0;
            for (final Object element$iv : $this$forEach$iv) {
                final MobHandler it = (MobHandler)element$iv;
                final int n = 0;
                it.validateMob();
            }
            return Unit.INSTANCE;
        }
        
        private static final void onAbilityDamage$lambda$6(final Stage this$0, final AbilityDamageEntityEvent $event) {
            this$0.handleAttack($event);
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000:
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010%
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\f
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0005
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a
                                                       \u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020	\u0012\b\u0012\u00060\u0000R\u00020
                                                       0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001dJ\u0018\u0010\u001f\u001a\u00020\u00062\u000e\u0010 \u001a
                                                       \u0012\u0006\b\u0001\u0012\u00020\u00060\u0005H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a
                                                       \u0012\u0006\b\u0001\u0012\u00020\u00060\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000f\u0010\u0010R!\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020	\u0012\b\u0012\u00060\u0000R\u00020
                                                       0\b¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0006¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e
                                                       \u0000\u001a\u0004\b\u0018\u0010\u0019"\u0004\b\u001a\u0010\u001b¨\u0006!""" }, d2 = { "Lru/elementcraft/comets/watcher/handler/CometDamageHandler$MobHandler;", "", "location", "Lorg/bukkit/Location;", "type", "Ljava/lang/Class;", "Lorg/bukkit/entity/Mob;", "mobHandlers", "", "Ljava/util/UUID;", "Lru/elementcraft/comets/watcher/handler/CometDamageHandler;", "<init>", "(Lru/elementcraft/comets/watcher/handler/CometDamageHandler;Lorg/bukkit/Location;Ljava/lang/Class;Ljava/util/Map;)V", "getLocation", "()Lorg/bukkit/Location;", "getType", "()Ljava/lang/Class;", "getMobHandlers", "()Ljava/util/Map;", "mob", "getMob", "()Lorg/bukkit/entity/Mob;", "destroyed", "", "getDestroyed", "()Z", "setDestroyed", "(Z)V", "validateMob", "", "destroy", "createMob", "entityType", "element-comets" })
    public final class MobHandler
    {
        @NotNull
        private final Location location;
        @NotNull
        private final Class<? extends Mob> type;
        @NotNull
        private final Map<UUID, MobHandler> mobHandlers;
        @NotNull
        private final Mob mob;
        private boolean destroyed;
        
        public MobHandler(@NotNull final Location location, @NotNull final Class<? extends Mob> type, final Map<UUID, MobHandler> mobHandlers) {
            Intrinsics.checkNotNullParameter((Object)location, "location");
            Intrinsics.checkNotNullParameter((Object)type, "type");
            Intrinsics.checkNotNullParameter((Object)mobHandlers, "mobHandlers");
            this.location = location;
            this.type = type;
            this.mobHandlers = mobHandlers;
            this.mob = (Mob)CometDamageHandler.access$getBukkitThread$p(CometDamageHandler.this).execute(MobHandler::mob$lambda$0);
        }
        
        @NotNull
        public final Location getLocation() {
            return this.location;
        }
        
        @NotNull
        public final Class<? extends Mob> getType() {
            return this.type;
        }
        
        @NotNull
        public final Map<UUID, MobHandler> getMobHandlers() {
            return this.mobHandlers;
        }
        
        @NotNull
        public final Mob getMob() {
            return this.mob;
        }
        
        public final boolean getDestroyed() {
            return this.destroyed;
        }
        
        public final void setDestroyed(final boolean <set-?>) {
            this.destroyed = <set-?>;
        }
        
        public final void validateMob() {
            if (this.destroyed) {
                return;
            }
            CometDamageHandler.access$getBukkitThread$p(CometDamageHandler.this).checkMainThread();
            final boolean needRespawn = this.location.isChunkLoaded() && this.mob.isTicking() && !this.mob.isValid();
            if (!needRespawn) {
                return;
            }
            this.destroy();
            new MobHandler(this.location, this.type, this.mobHandlers);
        }
        
        public final void destroy() {
            this.destroyed = true;
            CometDamageHandler.access$getBukkitThread$p(CometDamageHandler.this).checkMainThread();
            this.mob.remove();
            this.mobHandlers.remove(this.mob.getUniqueId());
            CometDamageHandler.access$getLogger$p(CometDamageHandler.this).debug("MobHandler with uuid {} got destroyed", (Object)this.mob.getUniqueId());
        }
        
        private final Mob createMob(final Class<? extends Mob> entityType) {
            CometDamageHandler.access$getBukkitThread$p(CometDamageHandler.this).checkMainThread();
            final Location centerLocation = this.location.toCenterLocation();
            Intrinsics.checkNotNullExpressionValue((Object)centerLocation, "toCenterLocation(...)");
            final Location spawnLocation = centerLocation;
            final Entity spawn = spawnLocation.getWorld().spawn(spawnLocation, (Class)entityType, CreatureSpawnEvent.SpawnReason.CUSTOM, (org.bukkit.util.Consumer)new CometDamageHandler$MobHandler$createMob$mob.CometDamageHandler$MobHandler$createMob$mob$1(this));
            Intrinsics.checkNotNullExpressionValue((Object)spawn, "spawn(...)");
            final Mob mob = (Mob)spawn;
            return mob;
        }
        
        private static final Mob mob$lambda$0(final MobHandler this$0) {
            return this$0.createMob(this$0.type);
        }
    }
}
