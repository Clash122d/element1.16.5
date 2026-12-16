// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.holohealth;

import ru.elementcraft.commons.universal.timer.TimerRunnable;
import java.util.Iterator;
import kotlin.Unit;
import java.util.Arrays;
import kotlin.jvm.internal.StringCompanionObject;
import org.bukkit.Location;
import eu.decentsoftware.holograms.api.DHAPI;
import kotlin.collections.CollectionsKt;
import java.util.List;
import java.util.UUID;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import java.time.Instant;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Entity;
import java.util.concurrent.ForkJoinPool;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityDamageEvent;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectIterator;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSet;
import java.util.Timer;
import ru.elementcraft.holohealth.configuration.Configuration;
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
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/holohealth/Main;", "Lru/elementcraft/commons/paper/PaperPlugin;", "<init>", "()V", "createBootstrap", "Lru/elementcraft/commons/universal/bootstrap/Bootstrap;", "PluginEntryPoint", "element-holo-health" })
public final class Main extends PaperPlugin
{
    @NotNull
    protected Bootstrap createBootstrap() {
        return new Bootstrap(new Module[] { Modules.override(new Module[] { (Module)new EntryPointModule((Class)PluginEntryPoint.class), (Module)new PaperModule((Plugin)this) }).with(new Module[] { (Module)new Main$createBootstrap.Main$createBootstrap$1() }) });
    }
    
    @Singleton
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000l
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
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
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0010 
                                                       \u0002\u0010\u000e
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001&B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020	¢\u0006\u0004\b
                                                       \u0010\u000bJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u001c\u0010!\u001a\u00020\u00162
                                                       \u0010"\u001a\u00060\u0010R\u00020\u00002\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010%\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\b\u001a\u00020	X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                       \u0000R)\u0010\u000e\u001a\u001d\u0012\u0014\u0012\u0012 \u0011*\b\u0018\u00010\u0010R\u00020\u00000\u0010R\u00020\u00000\u000f¢\u0006\u0002\b\u0012X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006'""" }, d2 = { "Lru/elementcraft/holohealth/Main$PluginEntryPoint;", "Lru/elementcraft/commons/universal/bootstrap/EntryPoint;", "Lorg/bukkit/event/Listener;", "server", "Lorg/bukkit/Server;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/holohealth/configuration/Configuration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "<init>", "(Lorg/bukkit/Server;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;)V", "timer", "Ljava/util/Timer;", "healthSeeSessions", "Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectSet;", "Lru/elementcraft/holohealth/Main$PluginEntryPoint$HealthSeeSession;", "kotlin.jvm.PlatformType", "Lorg/jetbrains/annotations/NotNull;", "lock", "", "enable", "", "disable", "onEntityDamage", "event", "Lorg/bukkit/event/entity/EntityDamageEvent;", "tick", "createText", "", "", "entity", "Lorg/bukkit/entity/LivingEntity;", "update", "session", "getHologramLocation", "Lorg/bukkit/Location;", "formatHealth", "HealthSeeSession", "element-holo-health" })
    @SourceDebugExtension({ """
                            SMAP
                            Main.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 Main.kt
                            ru/elementcraft/holohealth/Main$PluginEntryPoint
                            + 2 fake.kt
                            kotlin/jvm/internal/FakeKt
                            *L
                            1#1,163:1
                            1#2:164
                            *E
                            """ })
    public static final class PluginEntryPoint implements EntryPoint, Listener
    {
        @NotNull
        private final Server server;
        @NotNull
        private final ConfigurationProvider<Configuration> configurationProvider;
        @NotNull
        private final Plugin plugin;
        @NotNull
        private final Timer timer;
        @NotNull
        private final ObjectSet<HealthSeeSession> healthSeeSessions;
        @NotNull
        private final Object lock;
        
        @Inject
        public PluginEntryPoint(@NotNull final Server server, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Plugin plugin) {
            Intrinsics.checkNotNullParameter((Object)server, "server");
            Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            this.server = server;
            this.configurationProvider = configurationProvider;
            this.plugin = plugin;
            this.timer = new Timer();
            final ObjectSet create = FastSet.objects.create();
            Intrinsics.checkNotNullExpressionValue((Object)create, "create(...)");
            this.healthSeeSessions = (ObjectSet<HealthSeeSession>)create;
            this.lock = new Object();
        }
        
        public void enable() {
            this.server.getPluginManager().registerEvents((Listener)this, this.plugin);
            this.timer.scheduleAtFixedRate(((TimerRunnable)PluginEntryPoint::enable$lambda$1).wrap(), 0L, ((Configuration)this.configurationProvider.get()).getHologramUpdateRate().toMillis());
        }
        
        public void disable() {
            this.timer.cancel();
            final ObjectIterator iterator = this.healthSeeSessions.iterator();
            Intrinsics.checkNotNullExpressionValue((Object)iterator, "iterator(...)");
            final ObjectIterator objectIterator = iterator;
            while (objectIterator.hasNext()) {
                final HealthSeeSession healths = (HealthSeeSession)objectIterator.next();
                healths.getHologram().destroy();
            }
            this.healthSeeSessions.clear();
        }
        
        @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
        public final void onEntityDamage(@NotNull final EntityDamageEvent event) {
            Intrinsics.checkNotNullParameter((Object)event, "event");
            final Entity entity2 = event.getEntity();
            Intrinsics.checkNotNullExpressionValue((Object)entity2, "getEntity(...)");
            final Entity entity = entity2;
            if (!(entity instanceof LivingEntity)) {
                return;
            }
            if (entity.hasMetadata("NPC")) {
                return;
            }
            if (((LivingEntity)entity).getScoreboardTags().contains("CometMobHandler")) {
                return;
            }
            if (((Configuration)this.configurationProvider.get()).getBlacklistedEntities().contains(((LivingEntity)entity).getType())) {
                return;
            }
            ForkJoinPool.commonPool().submit(PluginEntryPoint::onEntityDamage$lambda$5);
        }
        
        private final void tick() {
            final ObjectIterator iterator2 = this.healthSeeSessions.iterator();
            Intrinsics.checkNotNullExpressionValue((Object)iterator2, "iterator(...)");
            final ObjectIterator iterator = iterator2;
            while (iterator.hasNext()) {
                final HealthSeeSession session = (HealthSeeSession)iterator.next();
                final Hologram hologram = session.getHologram();
                final UUID entityUuid = session.getEntityUuid();
                final Entity entity = this.server.getEntity(entityUuid);
                if (entity == null || !entity.isValid() || session.getLastDamageDate().plusSeconds(5L).isBefore(Instant.now())) {
                    iterator.remove();
                    hologram.destroy();
                }
                else {
                    Intrinsics.checkNotNull((Object)session);
                    this.update(session, (LivingEntity)entity);
                }
            }
        }
        
        private final List<String> createText(final LivingEntity entity) {
            return CollectionsKt.mutableListOf((Object[])new String[] { "§f" + this.formatHealth(entity) + " §4\u2764" });
        }
        
        private final void update(final HealthSeeSession session, final LivingEntity entity) {
            DHAPI.setHologramLines(session.getHologram(), (List)this.createText(entity));
            DHAPI.moveHologram(session.getHologram(), this.getHologramLocation(entity));
        }
        
        private final Location getHologramLocation(final LivingEntity entity) {
            final Location add = entity.getLocation().clone().add(0.0, entity.getHeight() + 0.5, 0.0);
            Intrinsics.checkNotNullExpressionValue((Object)add, "add(...)");
            return add;
        }
        
        private final String formatHealth(final LivingEntity entity) {
            final StringCompanionObject instance = StringCompanionObject.INSTANCE;
            final String format = "%,.1f";
            final Object[] original = { entity.getHealth() };
            final String format2 = String.format(format, Arrays.copyOf(original, original.length));
            Intrinsics.checkNotNullExpressionValue((Object)format2, "format(...)");
            return format2;
        }
        
        private static final void enable$lambda$1(final PluginEntryPoint this$0) {
            synchronized (this$0.lock) {
                final int n = 0;
                this$0.tick();
                final Unit instance = Unit.INSTANCE;
            }
        }
        
        private static final void onEntityDamage$lambda$5(final Entity $entity, final PluginEntryPoint this$0) {
            final UUID uniqueId = ((LivingEntity)$entity).getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            final UUID entityUuid = uniqueId;
            synchronized (this$0.lock) {
                final int n = 0;
                while (true) {
                    for (final Object next : (Iterable)this$0.healthSeeSessions) {
                        final HealthSeeSession it = (HealthSeeSession)next;
                        final int n2 = 0;
                        if (Intrinsics.areEqual((Object)it.getEntityUuid(), (Object)entityUuid)) {
                            final HealthSeeSession healthSeeSession = (HealthSeeSession)next;
                            HealthSeeSession healthSeeSession2;
                            if ((healthSeeSession2 = healthSeeSession) == null) {
                                final PluginEntryPoint $this$onEntityDamage_u24lambda_u245_u24lambda_u244_u24lambda_u243 = this$0;
                                final int n3 = 0;
                                final Hologram newHologram = DHAPI.createHologram(entityUuid.toString(), $this$onEntityDamage_u24lambda_u245_u24lambda_u244_u24lambda_u243.getHologramLocation((LivingEntity)$entity), (List)$this$onEntityDamage_u24lambda_u245_u24lambda_u244_u24lambda_u243.createText((LivingEntity)$entity));
                                newHologram.setUpdateInterval(1);
                                final PluginEntryPoint this$ = $this$onEntityDamage_u24lambda_u245_u24lambda_u244_u24lambda_u243;
                                final UUID entityUuid2 = entityUuid;
                                Intrinsics.checkNotNull((Object)newHologram);
                                final Hologram hologram = newHologram;
                                final Instant now = Instant.now();
                                Intrinsics.checkNotNullExpressionValue((Object)now, "now(...)");
                                final HealthSeeSession newSession = this$.new HealthSeeSession(entityUuid2, hologram, now);
                                $this$onEntityDamage_u24lambda_u245_u24lambda_u244_u24lambda_u243.healthSeeSessions.add((Object)newSession);
                                $this$onEntityDamage_u24lambda_u245_u24lambda_u244_u24lambda_u243.update(newSession, (LivingEntity)$entity);
                                healthSeeSession2 = newSession;
                            }
                            final HealthSeeSession healthSeeSession3;
                            final HealthSeeSession session = healthSeeSession3 = healthSeeSession2;
                            final Instant now2 = Instant.now();
                            Intrinsics.checkNotNullExpressionValue((Object)now2, "now(...)");
                            healthSeeSession3.setLastDamageDate(now2);
                            final Unit instance = Unit.INSTANCE;
                            return;
                        }
                    }
                    final HealthSeeSession healthSeeSession = null;
                    continue;
                }
            }
        }
        
        @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                           \u0000\u001e
                                                           \u0002\u0018\u0002
                                                           \u0002\u0010\u0000
                                                           \u0000
                                                           \u0002\u0018\u0002
                                                           \u0000
                                                           \u0002\u0018\u0002
                                                           \u0000
                                                           \u0002\u0018\u0002
                                                           \u0002\b\u000b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                           \u0000\u001a\u0004\b
                                                           \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                           \u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e
                                                           \u0000\u001a\u0004\b\u000e\u0010\u000f"\u0004\b\u0010\u0010\u0011¨\u0006\u0012""" }, d2 = { "Lru/elementcraft/holohealth/Main$PluginEntryPoint$HealthSeeSession;", "", "entityUuid", "Ljava/util/UUID;", "hologram", "Leu/decentsoftware/holograms/api/holograms/Hologram;", "lastDamageDate", "Ljava/time/Instant;", "<init>", "(Lru/elementcraft/holohealth/Main$PluginEntryPoint;Ljava/util/UUID;Leu/decentsoftware/holograms/api/holograms/Hologram;Ljava/time/Instant;)V", "getEntityUuid", "()Ljava/util/UUID;", "getHologram", "()Leu/decentsoftware/holograms/api/holograms/Hologram;", "getLastDamageDate", "()Ljava/time/Instant;", "setLastDamageDate", "(Ljava/time/Instant;)V", "element-holo-health" })
        public final class HealthSeeSession
        {
            @NotNull
            private final UUID entityUuid;
            @NotNull
            private final Hologram hologram;
            @NotNull
            private Instant lastDamageDate;
            
            public HealthSeeSession(@NotNull final UUID entityUuid, @NotNull final Hologram hologram, final Instant lastDamageDate) {
                Intrinsics.checkNotNullParameter((Object)entityUuid, "entityUuid");
                Intrinsics.checkNotNullParameter((Object)hologram, "hologram");
                Intrinsics.checkNotNullParameter((Object)lastDamageDate, "lastDamageDate");
                this.entityUuid = entityUuid;
                this.hologram = hologram;
                this.lastDamageDate = lastDamageDate;
            }
            
            @NotNull
            public final UUID getEntityUuid() {
                return this.entityUuid;
            }
            
            @NotNull
            public final Hologram getHologram() {
                return this.hologram;
            }
            
            @NotNull
            public final Instant getLastDamageDate() {
                return this.lastDamageDate;
            }
            
            public final void setLastDamageDate(@NotNull final Instant <set-?>) {
                Intrinsics.checkNotNullParameter((Object)<set-?>, "<set-?>");
                this.lastDamageDate = <set-?>;
            }
        }
    }
}
