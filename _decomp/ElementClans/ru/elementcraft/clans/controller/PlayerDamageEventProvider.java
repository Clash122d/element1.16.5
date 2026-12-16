// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.controller;

import kotlin.jvm.functions.Function1;
import java.util.Map;
import kotlin.Unit;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.entity.Projectile;
import com.projectkorra.projectkorra.event.AbilityDamageEntityEvent;
import me.lucko.helper.event.filter.EventFilters;
import org.bukkit.event.entity.EntityDamageEvent;
import java.util.function.Predicate;
import me.lucko.helper.Events;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import me.lucko.helper.terminable.TerminableConsumer;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.Duration;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Caffeine;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.entity.LivingEntity;
import java.lang.ref.WeakReference;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Cache;
import org.bukkit.entity.Entity;
import java.util.WeakHashMap;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Server;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Singleton;
import me.lucko.helper.terminable.module.TerminableModule;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000F
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0014H\u0002J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\u0014H\u0002J\u0014\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000Rf\u0010	\u001aZ\u0012\f\u0012
                                                    \u000b*\u0004\u0018\u00010\b0\b\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\r \u000b*
                                                   \u0012\u0004\u0012\u00020\r\u0018\u00010\f0\f \u000b*,\u0012\f\u0012
                                                    \u000b*\u0004\u0018\u00010\b0\b\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\r \u000b*
                                                   \u0012\u0004\u0012\u00020\r\u0018\u00010\f0\f\u0018\u00010
                                                   0
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u001a""" }, d2 = { "Lru/elementcraft/clans/controller/PlayerDamageEventProvider;", "Lme/lucko/helper/terminable/module/TerminableModule;", "server", "Lorg/bukkit/Server;", "<init>", "(Lorg/bukkit/Server;)V", "controllers", "Ljava/util/WeakHashMap;", "Lorg/bukkit/entity/Entity;", "lastDamagers", "Lru/elementcraft/commons/__libraries__/com/github/benmanes/caffeine/cache/Cache;", "kotlin.jvm.PlatformType", "Ljava/lang/ref/WeakReference;", "Lorg/bukkit/entity/LivingEntity;", "setup", "", "consumer", "Lme/lucko/helper/terminable/TerminableConsumer;", "handle", "event", "Lorg/bukkit/event/entity/EntityDamageEvent;", "Lcom/projectkorra/projectkorra/event/AbilityDamageEntityEvent;", "saveLastDamager", "damageEvent", "extractDamager", "killerEntity", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        PlayerDamageEventProvider.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 PlayerDamageEventProvider.kt
                        ru/elementcraft/clans/controller/PlayerDamageEventProvider
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,101:1
                        1#2:102
                        *E
                        """ })
public final class PlayerDamageEventProvider implements TerminableModule
{
    @NotNull
    private final Server server;
    @NotNull
    private final WeakHashMap<Entity, Entity> controllers;
    private final Cache<Entity, WeakReference<LivingEntity>> lastDamagers;
    
    @Inject
    public PlayerDamageEventProvider(@NotNull final Server server) {
        Intrinsics.checkNotNullParameter((Object)server, "server");
        this.server = server;
        this.controllers = new WeakHashMap<Entity, Entity>();
        final Caffeine builder = Caffeine.newBuilder();
        final Duration.Companion companion = Duration.Companion;
        final long duration = DurationKt.toDuration(15, DurationUnit.SECONDS);
        final java.time.Duration ofSeconds = java.time.Duration.ofSeconds(Duration.getInWholeSeconds-impl(duration), Duration.getNanosecondsComponent-impl(duration));
        Intrinsics.checkNotNullExpressionValue((Object)ofSeconds, "toComponents-impl(...)");
        this.lastDamagers = (Cache<Entity, WeakReference<LivingEntity>>)builder.expireAfterWrite(ofSeconds).build();
    }
    
    public void setup(@NotNull final TerminableConsumer consumer) {
        Intrinsics.checkNotNullParameter((Object)consumer, "consumer");
        Events.subscribe((Class)EntityDamageByEntityEvent.class, EventPriority.MONITOR).filter((Predicate)PlayerDamageEventProvider::setup$lambda$0).handler(PlayerDamageEventProvider::setup$lambda$2).bindWith(consumer);
        Events.subscribe((Class)EntityDamageEvent.class, EventPriority.HIGHEST).handleSubclasses().filter(EventFilters.ignoreCancelled()).handler(PlayerDamageEventProvider::setup$lambda$4).bindWith(consumer);
        Events.subscribe((Class)AbilityDamageEntityEvent.class, EventPriority.HIGHEST).handleSubclasses().filter(EventFilters.ignoreCancelled()).handler(PlayerDamageEventProvider::setup$lambda$6).bindWith(consumer);
        Events.subscribe((Class)EntityDamageEvent.class, EventPriority.MONITOR).handleSubclasses().filter(EventFilters.ignoreCancelled()).handler(PlayerDamageEventProvider::setup$lambda$8).bindWith(consumer);
    }
    
    private final void handle(final EntityDamageEvent event) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   org/bukkit/event/entity/EntityDamageEvent.getEntity:()Lorg/bukkit/entity/Entity;
        //     4: astore          4
        //     6: aload           4
        //     8: instanceof      Lorg/bukkit/entity/Player;
        //    11: ifeq            22
        //    14: aload           4
        //    16: checkcast       Lorg/bukkit/entity/Player;
        //    19: goto            23
        //    22: aconst_null    
        //    23: dup            
        //    24: ifnonnull       29
        //    27: pop            
        //    28: return         
        //    29: astore_2        /* victim */
        //    30: aload_0         /* this */
        //    31: aload_1         /* event */
        //    32: invokespecial   ru/elementcraft/clans/controller/PlayerDamageEventProvider.extractDamager:(Lorg/bukkit/event/entity/EntityDamageEvent;)Lorg/bukkit/entity/LivingEntity;
        //    35: astore_3        /* damager */
        //    36: aload_1         /* event */
        //    37: new             Lru/elementcraft/clans/model/event/PlayerDamageEvent;
        //    40: dup            
        //    41: aload_2         /* victim */
        //    42: aload_3         /* damager */
        //    43: aload_1         /* event */
        //    44: invokevirtual   org/bukkit/event/entity/EntityDamageEvent.getFinalDamage:()D
        //    47: invokespecial   ru/elementcraft/clans/model/event/PlayerDamageEvent.<init>:(Lorg/bukkit/entity/Player;Lorg/bukkit/entity/LivingEntity;D)V
        //    50: astore          4
        //    52: aload           4
        //    54: astore          5
        //    56: astore          7
        //    58: iconst_0       
        //    59: istore          $i$a$-also-PlayerDamageEventProvider$handle$1
        //    61: aload_0         /* this */
        //    62: getfield        ru/elementcraft/clans/controller/PlayerDamageEventProvider.server:Lorg/bukkit/Server;
        //    65: invokeinterface org/bukkit/Server.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //    70: aload           it
        //    72: checkcast       Lorg/bukkit/event/Event;
        //    75: invokeinterface org/bukkit/plugin/PluginManager.callEvent:(Lorg/bukkit/event/Event;)V
        //    80: nop            
        //    81: aload           7
        //    83: aload           4
        //    85: invokevirtual   ru/elementcraft/clans/model/event/PlayerDamageEvent.isCancelled:()Z
        //    88: invokevirtual   org/bukkit/event/entity/EntityDamageEvent.setCancelled:(Z)V
        //    91: return         
        //    MethodParameters:
        //  Name   Flags  
        //  -----  -----
        //  event  
        //    StackMapTable: 00 03 FE 00 16 00 00 07 01 05 40 07 01 03 45 07 01 03
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void handle(final AbilityDamageEntityEvent event) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   com/projectkorra/projectkorra/event/AbilityDamageEntityEvent.getEntity:()Lorg/bukkit/entity/Entity;
        //     4: astore          4
        //     6: aload           4
        //     8: instanceof      Lorg/bukkit/entity/Player;
        //    11: ifeq            22
        //    14: aload           4
        //    16: checkcast       Lorg/bukkit/entity/Player;
        //    19: goto            23
        //    22: aconst_null    
        //    23: dup            
        //    24: ifnonnull       29
        //    27: pop            
        //    28: return         
        //    29: astore_2        /* victim */
        //    30: aload_1         /* event */
        //    31: invokevirtual   com/projectkorra/projectkorra/event/AbilityDamageEntityEvent.getSource:()Lorg/bukkit/entity/Player;
        //    34: astore_3        /* damager */
        //    35: aload_1         /* event */
        //    36: new             Lru/elementcraft/clans/model/event/PlayerDamageEvent;
        //    39: dup            
        //    40: aload_2         /* victim */
        //    41: aload_3         /* damager */
        //    42: checkcast       Lorg/bukkit/entity/LivingEntity;
        //    45: aload_1         /* event */
        //    46: invokevirtual   com/projectkorra/projectkorra/event/AbilityDamageEntityEvent.getDamage:()D
        //    49: invokespecial   ru/elementcraft/clans/model/event/PlayerDamageEvent.<init>:(Lorg/bukkit/entity/Player;Lorg/bukkit/entity/LivingEntity;D)V
        //    52: astore          4
        //    54: aload           4
        //    56: astore          5
        //    58: astore          7
        //    60: iconst_0       
        //    61: istore          $i$a$-also-PlayerDamageEventProvider$handle$2
        //    63: aload_0         /* this */
        //    64: getfield        ru/elementcraft/clans/controller/PlayerDamageEventProvider.server:Lorg/bukkit/Server;
        //    67: invokeinterface org/bukkit/Server.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //    72: aload           it
        //    74: checkcast       Lorg/bukkit/event/Event;
        //    77: invokeinterface org/bukkit/plugin/PluginManager.callEvent:(Lorg/bukkit/event/Event;)V
        //    82: nop            
        //    83: aload           7
        //    85: aload           4
        //    87: invokevirtual   ru/elementcraft/clans/model/event/PlayerDamageEvent.isCancelled:()Z
        //    90: invokevirtual   com/projectkorra/projectkorra/event/AbilityDamageEntityEvent.setCancelled:(Z)V
        //    93: return         
        //    MethodParameters:
        //  Name   Flags  
        //  -----  -----
        //  event  
        //    StackMapTable: 00 03 FE 00 16 00 00 07 01 05 40 07 01 03 45 07 01 03
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void saveLastDamager(final EntityDamageEvent damageEvent) {
        final LivingEntity damager = this.extractDamager(damageEvent);
        if (damager != null) {
            final LivingEntity it = damager;
            final int n = 0;
            this.lastDamagers.put((Object)damageEvent.getEntity(), (Object)new WeakReference(it));
        }
    }
    
    private final LivingEntity extractDamager(final EntityDamageEvent damageEvent) {
        if (damageEvent instanceof final EntityDamageByEntityEvent entityDamageByEntityEvent) {
            return this.extractDamager(entityDamageByEntityEvent.getDamager());
        }
        final WeakReference weakReference = (WeakReference)this.lastDamagers.getIfPresent((Object)damageEvent.getEntity());
        return (weakReference != null) ? ((LivingEntity)weakReference.get()) : null;
    }
    
    private final LivingEntity extractDamager(final Entity killerEntity) {
        LivingEntity livingEntity;
        if (killerEntity instanceof final LivingEntity livingEntity2) {
            livingEntity = livingEntity2;
        }
        else if (killerEntity instanceof final Projectile projectile) {
            final Entity entity = (Entity)projectile.getShooter();
            if (entity != null) {
                final Entity it = entity;
                final int n = 0;
                livingEntity = this.extractDamager(it);
            }
            else {
                livingEntity = null;
            }
        }
        else if (killerEntity instanceof final TNTPrimed tntPrimed) {
            final Entity source = tntPrimed.getSource();
            if (source != null) {
                final Entity it = source;
                final int n2 = 0;
                livingEntity = this.extractDamager(it);
            }
            else {
                livingEntity = null;
            }
        }
        else if (killerEntity instanceof EnderCrystal) {
            final Entity entity2 = this.controllers.get(killerEntity);
            if (entity2 != null) {
                final Entity it = entity2;
                final int n3 = 0;
                livingEntity = this.extractDamager(it);
            }
            else {
                livingEntity = null;
            }
        }
        else {
            livingEntity = null;
        }
        return livingEntity;
    }
    
    private static final boolean setup$lambda$0(final EntityDamageByEntityEvent it) {
        return it.getEntity().getType() == EntityType.ENDER_CRYSTAL;
    }
    
    private static final Unit setup$lambda$1(final PlayerDamageEventProvider this$0, final EntityDamageByEntityEvent it) {
        this$0.controllers.put(it.getEntity(), it.getDamager());
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$2(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$3(final PlayerDamageEventProvider this$0, final EntityDamageEvent it) {
        Intrinsics.checkNotNull((Object)it);
        this$0.handle(it);
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$4(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$5(final PlayerDamageEventProvider this$0, final AbilityDamageEntityEvent it) {
        Intrinsics.checkNotNull((Object)it);
        this$0.handle(it);
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$6(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$7(final PlayerDamageEventProvider this$0, final EntityDamageEvent it) {
        Intrinsics.checkNotNull((Object)it);
        this$0.saveLastDamager(it);
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$8(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
}
