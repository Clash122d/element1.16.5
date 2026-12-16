// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.controller;

import org.jetbrains.annotations.Nullable;
import java.util.List;
import org.bukkit.potion.PotionEffectType;
import ru.elementcraft.clans.model.ClanFeature;
import java.util.Iterator;
import java.util.HashMap;
import ru.elementcraft.clans.model.logging.LogEntry;
import java.time.Instant;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import ru.elementcraft.clans.model.entity.ClanData;
import ru.elementcraft.clans.model.entity.PlayerData;
import java.util.UUID;
import org.bukkit.entity.Entity;
import kotlin.collections.ArraysKt;
import kotlin.Unit;
import org.bukkit.potion.PotionEffect;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import ru.elementcraft.clans.model.Faction;
import me.lucko.helper.scheduler.builder.TaskBuilder;
import me.lucko.helper.event.functional.single.SingleSubscriptionBuilder;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.Duration;
import me.lucko.helper.Schedulers;
import java.util.function.Predicate;
import com.projectkorra.projectkorra.event.AbilityDamageEntityEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDeathEvent;
import me.lucko.helper.event.filter.EventFilters;
import org.bukkit.event.entity.EntityDamageEvent;
import ru.elementcraft.clans.model.event.PlayerToggleClanEffectsEvent;
import ru.elementcraft.clans.model.event.PlayerQuitClanEvent;
import ru.elementcraft.clans.model.event.PlayerJoinClanEvent;
import ru.elementcraft.commons.paper.ExtensionsKt;
import me.lucko.helper.Events;
import org.bukkit.event.player.PlayerJoinEvent;
import me.lucko.helper.terminable.TerminableConsumer;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import java.util.Collections;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.entity.Player;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import me.lucko.helper.terminable.module.TerminableModule;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000^
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0006
                                                   \u0000
                                                   \u0002\u0010%
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010$
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u001e
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001#B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000eH\u0002J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0017\u001a\u00020\u000eH\u0002J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0018\u0010!\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010"\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010
                                                   \u001a\u00020\u000bX\u0082D¢\u0006\u0002
                                                   \u0000RN\u0010\f\u001aB\u0012\f\u0012
                                                    \u000f*\u0004\u0018\u00010\u000e0\u000e\u0012\f\u0012
                                                    \u000f*\u0004\u0018\u00010\u00100\u0010 \u000f* \u0012\f\u0012
                                                    \u000f*\u0004\u0018\u00010\u000e0\u000e\u0012\f\u0012
                                                    \u000f*\u0004\u0018\u00010\u00100\u0010\u0018\u00010\u00110\rX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006$""" }, d2 = { "Lru/elementcraft/clans/controller/ClanEffectsAndExperienceController;", "Lme/lucko/helper/terminable/module/TerminableModule;", "dataService", "Lru/elementcraft/clans/controller/DataService;", "clanController", "Lru/elementcraft/clans/controller/ClanController;", "loggingService", "Lru/elementcraft/clans/controller/LoggingService;", "<init>", "(Lru/elementcraft/clans/controller/DataService;Lru/elementcraft/clans/controller/ClanController;Lru/elementcraft/clans/controller/LoggingService;)V", "swimSpeed", "", "effectsData", "", "Lorg/bukkit/entity/Player;", "kotlin.jvm.PlatformType", "Lru/elementcraft/clans/controller/ClanEffectsAndExperienceController$EffectsData;", "", "setup", "", "consumer", "Lme/lucko/helper/terminable/TerminableConsumer;", "applyFastSwim", "player", "refresh", "load", "getPotionEffects", "", "Lorg/bukkit/potion/PotionEffect;", "faction", "Lru/elementcraft/clans/model/Faction;", "effectsLevel", "", "apply", "data", "EffectsData", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        ClanEffectsAndExperienceController.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ClanEffectsAndExperienceController.kt
                        ru/elementcraft/clans/controller/ClanEffectsAndExperienceController
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 3 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 4 _Maps.kt
                        kotlin/collections/MapsKt___MapsKt
                        + 5 _Sequences.kt
                        kotlin/sequences/SequencesKt___SequencesKt
                        *L
                        1#1,274:1
                        1#2:275
                        1557#3:276
                        1628#3,3:277
                        1368#3:280
                        1454#3,5:281
                        1755#3,3:292
                        1863#3,2:295
                        216#4,2:286
                        216#4,2:288
                        216#4,2:290
                        1317#5,2:297
                        *S KotlinDebug
                        *F
                        + 1 ClanEffectsAndExperienceController.kt
                        ru/elementcraft/clans/controller/ClanEffectsAndExperienceController
                        *L
                        229#1:276
                        229#1:277,3
                        234#1:280
                        234#1:281,5
                        259#1:292,3
                        251#1:295,2
                        135#1:286,2
                        143#1:288,2
                        149#1:290,2
                        262#1:297,2
                        *E
                        """ })
public final class ClanEffectsAndExperienceController implements TerminableModule
{
    @NotNull
    private final DataService dataService;
    @NotNull
    private final ClanController clanController;
    @NotNull
    private final LoggingService loggingService;
    private final double swimSpeed;
    private final Map<Player, EffectsData> effectsData;
    
    @Inject
    public ClanEffectsAndExperienceController(@NotNull final DataService dataService, @NotNull final ClanController clanController, @NotNull final LoggingService loggingService) {
        Intrinsics.checkNotNullParameter((Object)dataService, "dataService");
        Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
        Intrinsics.checkNotNullParameter((Object)loggingService, "loggingService");
        this.dataService = dataService;
        this.clanController = clanController;
        this.loggingService = loggingService;
        this.swimSpeed = 0.7;
        this.effectsData = Collections.synchronizedMap(new WeakHashMap<Player, EffectsData>());
    }
    
    public void setup(@NotNull final TerminableConsumer consumer) {
        Intrinsics.checkNotNullParameter((Object)consumer, "consumer");
        final SingleSubscriptionBuilder subscribe = Events.subscribe((Class)PlayerJoinEvent.class);
        Intrinsics.checkNotNullExpressionValue((Object)subscribe, "subscribe(...)");
        ExtensionsKt.handlerAsync(subscribe, ClanEffectsAndExperienceController::setup$lambda$0).bindWith(consumer);
        final SingleSubscriptionBuilder subscribe2 = Events.subscribe((Class)PlayerJoinClanEvent.class);
        Intrinsics.checkNotNullExpressionValue((Object)subscribe2, "subscribe(...)");
        ExtensionsKt.handlerAsync(subscribe2, ClanEffectsAndExperienceController::setup$lambda$1).bindWith(consumer);
        final SingleSubscriptionBuilder subscribe3 = Events.subscribe((Class)PlayerQuitClanEvent.class);
        Intrinsics.checkNotNullExpressionValue((Object)subscribe3, "subscribe(...)");
        ExtensionsKt.handlerAsync(subscribe3, ClanEffectsAndExperienceController::setup$lambda$3).bindWith(consumer);
        final SingleSubscriptionBuilder subscribe4 = Events.subscribe((Class)PlayerToggleClanEffectsEvent.class);
        Intrinsics.checkNotNullExpressionValue((Object)subscribe4, "subscribe(...)");
        ExtensionsKt.handlerAsync(subscribe4, ClanEffectsAndExperienceController::setup$lambda$5).bindWith(consumer);
        final EntityDamageEvent.DamageCause[] fireDamageCauses = { EntityDamageEvent.DamageCause.FIRE, EntityDamageEvent.DamageCause.FIRE_TICK };
        Events.subscribe((Class)EntityDamageEvent.class).filter(EventFilters.ignoreCancelled()).filter(ClanEffectsAndExperienceController::setup$lambda$6).handler(ClanEffectsAndExperienceController::setup$lambda$8).bindWith(consumer);
        Events.subscribe((Class)EntityDeathEvent.class, EventPriority.MONITOR).filter(EventFilters.ignoreCancelled()).handler(ClanEffectsAndExperienceController::setup$lambda$12).bindWith(consumer);
        Events.subscribe((Class)AbilityDamageEntityEvent.class).filter(EventFilters.ignoreCancelled()).handler(ClanEffectsAndExperienceController::setup$lambda$14).bindWith(consumer);
        Events.subscribe((Class)EntityDamageEvent.class, EventPriority.LOW).filter(EventFilters.ignoreCancelled()).filter((Predicate)ClanEffectsAndExperienceController::setup$lambda$15).handler(ClanEffectsAndExperienceController::setup$lambda$17).bindWith(consumer);
        final TaskBuilder.ThreadContextual sync = Schedulers.builder().sync();
        final Duration.Companion companion = Duration.Companion;
        sync.every(ExtensionsKt.toTicks-LRDsOJo(DurationKt.toDuration(10, DurationUnit.SECONDS))).run(ClanEffectsAndExperienceController::setup$lambda$19).bindWith(consumer);
        final TaskBuilder.ThreadContextual async = Schedulers.builder().async();
        final Duration.Companion companion2 = Duration.Companion;
        async.every(ExtensionsKt.toTicks-LRDsOJo(DurationKt.toDuration(30, DurationUnit.SECONDS))).run(ClanEffectsAndExperienceController::setup$lambda$21).bindWith(consumer);
        Schedulers.builder().sync().every(1L).run(ClanEffectsAndExperienceController::setup$lambda$23).bindWith(consumer);
    }
    
    private final void applyFastSwim(final Player player, final EffectsData effectsData) {
        if (!effectsData.getEnabled()) {
            return;
        }
        if (effectsData.getFaction() != Faction.WATER) {
            return;
        }
        if (!player.isSneaking()) {
            return;
        }
        if (!ElementalAbility.isWater(player.getLocation().getBlock())) {
            return;
        }
        final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(player);
        if (bendingPlayer != null && bendingPlayer.hasElement(Element.WATER)) {
            return;
        }
        player.setVelocity(player.getEyeLocation().getDirection().clone().normalize().multiply(this.swimSpeed));
    }
    
    private final void refresh(final Player player) {
        final EffectsData it = this.load(player);
        final int n = 0;
        if (it == null) {
            this.effectsData.remove(it);
        }
        else {
            final Map<Player, EffectsData> effectsData = this.effectsData;
            Intrinsics.checkNotNullExpressionValue((Object)effectsData, "effectsData");
            effectsData.put(player, it);
            this.apply(player, it);
        }
    }
    
    private final EffectsData load(final Player player) {
        ExtensionsKt.asyncOnly();
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends EffectsData>)ClanEffectsAndExperienceController::load$lambda$25);
    }
    
    private final Collection<PotionEffect> getPotionEffects(final Faction faction, final int effectsLevel) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_1         /* faction */
        //     2: getstatic       ru/elementcraft/clans/model/Faction.AIR:Lru/elementcraft/clans/model/Faction;
        //     5: if_acmpne       55
        //     8: iload_2         /* effectsLevel */
        //     9: iconst_1       
        //    10: if_icmpne       55
        //    13: new             Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //    16: dup            
        //    17: getstatic       org/bukkit/potion/PotionEffectType.SPEED:Lorg/bukkit/potion/PotionEffectType;
        //    20: invokespecial   com/projectkorra/projectkorra/util/PotionEffectBuilder.<init>:(Lorg/bukkit/potion/PotionEffectType;)V
        //    23: iconst_0       
        //    24: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.amplifier:(I)Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //    27: getstatic       kotlin/time/Duration.Companion:Lkotlin/time/Duration$Companion;
        //    30: pop            
        //    31: bipush          15
        //    33: getstatic       kotlin/time/DurationUnit.SECONDS:Lkotlin/time/DurationUnit;
        //    36: invokestatic    kotlin/time/DurationKt.toDuration:(ILkotlin/time/DurationUnit;)J
        //    39: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.toTicks-LRDsOJo:(J)J
        //    42: l2i            
        //    43: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.duration:(I)Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //    46: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.invisible:()Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //    49: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //    52: goto            520
        //    55: aload_1         /* faction */
        //    56: getstatic       ru/elementcraft/clans/model/Faction.AIR:Lru/elementcraft/clans/model/Faction;
        //    59: if_acmpne       157
        //    62: iload_2         /* effectsLevel */
        //    63: iconst_2       
        //    64: if_icmpne       157
        //    67: iconst_2       
        //    68: anewarray       Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //    71: astore_3       
        //    72: aload_3        
        //    73: iconst_0       
        //    74: new             Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //    77: dup            
        //    78: getstatic       org/bukkit/potion/PotionEffectType.JUMP:Lorg/bukkit/potion/PotionEffectType;
        //    81: invokespecial   com/projectkorra/projectkorra/util/PotionEffectBuilder.<init>:(Lorg/bukkit/potion/PotionEffectType;)V
        //    84: iconst_1       
        //    85: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.amplifier:(I)Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //    88: getstatic       kotlin/time/Duration.Companion:Lkotlin/time/Duration$Companion;
        //    91: pop            
        //    92: bipush          15
        //    94: getstatic       kotlin/time/DurationUnit.SECONDS:Lkotlin/time/DurationUnit;
        //    97: invokestatic    kotlin/time/DurationKt.toDuration:(ILkotlin/time/DurationUnit;)J
        //   100: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.toTicks-LRDsOJo:(J)J
        //   103: l2i            
        //   104: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.duration:(I)Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   107: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.invisible:()Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   110: aastore        
        //   111: aload_3        
        //   112: iconst_1       
        //   113: new             Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   116: dup            
        //   117: getstatic       org/bukkit/potion/PotionEffectType.SPEED:Lorg/bukkit/potion/PotionEffectType;
        //   120: invokespecial   com/projectkorra/projectkorra/util/PotionEffectBuilder.<init>:(Lorg/bukkit/potion/PotionEffectType;)V
        //   123: iconst_1       
        //   124: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.amplifier:(I)Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   127: getstatic       kotlin/time/Duration.Companion:Lkotlin/time/Duration$Companion;
        //   130: pop            
        //   131: bipush          15
        //   133: getstatic       kotlin/time/DurationUnit.SECONDS:Lkotlin/time/DurationUnit;
        //   136: invokestatic    kotlin/time/DurationKt.toDuration:(ILkotlin/time/DurationUnit;)J
        //   139: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.toTicks-LRDsOJo:(J)J
        //   142: l2i            
        //   143: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.duration:(I)Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   146: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.invisible:()Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   149: aastore        
        //   150: aload_3        
        //   151: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   154: goto            520
        //   157: aload_1         /* faction */
        //   158: getstatic       ru/elementcraft/clans/model/Faction.WATER:Lru/elementcraft/clans/model/Faction;
        //   161: if_acmpne       211
        //   164: iload_2         /* effectsLevel */
        //   165: iconst_1       
        //   166: if_icmpne       211
        //   169: new             Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   172: dup            
        //   173: getstatic       org/bukkit/potion/PotionEffectType.WATER_BREATHING:Lorg/bukkit/potion/PotionEffectType;
        //   176: invokespecial   com/projectkorra/projectkorra/util/PotionEffectBuilder.<init>:(Lorg/bukkit/potion/PotionEffectType;)V
        //   179: iconst_0       
        //   180: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.amplifier:(I)Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   183: getstatic       kotlin/time/Duration.Companion:Lkotlin/time/Duration$Companion;
        //   186: pop            
        //   187: bipush          15
        //   189: getstatic       kotlin/time/DurationUnit.SECONDS:Lkotlin/time/DurationUnit;
        //   192: invokestatic    kotlin/time/DurationKt.toDuration:(ILkotlin/time/DurationUnit;)J
        //   195: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.toTicks-LRDsOJo:(J)J
        //   198: l2i            
        //   199: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.duration:(I)Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   202: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.invisible:()Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   205: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //   208: goto            520
        //   211: aload_1         /* faction */
        //   212: getstatic       ru/elementcraft/clans/model/Faction.WATER:Lru/elementcraft/clans/model/Faction;
        //   215: if_acmpne       313
        //   218: iload_2         /* effectsLevel */
        //   219: iconst_2       
        //   220: if_icmpne       313
        //   223: iconst_2       
        //   224: anewarray       Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   227: astore_3       
        //   228: aload_3        
        //   229: iconst_0       
        //   230: new             Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   233: dup            
        //   234: getstatic       org/bukkit/potion/PotionEffectType.WATER_BREATHING:Lorg/bukkit/potion/PotionEffectType;
        //   237: invokespecial   com/projectkorra/projectkorra/util/PotionEffectBuilder.<init>:(Lorg/bukkit/potion/PotionEffectType;)V
        //   240: iconst_0       
        //   241: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.amplifier:(I)Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   244: getstatic       kotlin/time/Duration.Companion:Lkotlin/time/Duration$Companion;
        //   247: pop            
        //   248: bipush          15
        //   250: getstatic       kotlin/time/DurationUnit.SECONDS:Lkotlin/time/DurationUnit;
        //   253: invokestatic    kotlin/time/DurationKt.toDuration:(ILkotlin/time/DurationUnit;)J
        //   256: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.toTicks-LRDsOJo:(J)J
        //   259: l2i            
        //   260: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.duration:(I)Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   263: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.invisible:()Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   266: aastore        
        //   267: aload_3        
        //   268: iconst_1       
        //   269: new             Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   272: dup            
        //   273: getstatic       org/bukkit/potion/PotionEffectType.NIGHT_VISION:Lorg/bukkit/potion/PotionEffectType;
        //   276: invokespecial   com/projectkorra/projectkorra/util/PotionEffectBuilder.<init>:(Lorg/bukkit/potion/PotionEffectType;)V
        //   279: iconst_0       
        //   280: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.amplifier:(I)Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   283: getstatic       kotlin/time/Duration.Companion:Lkotlin/time/Duration$Companion;
        //   286: pop            
        //   287: bipush          25
        //   289: getstatic       kotlin/time/DurationUnit.SECONDS:Lkotlin/time/DurationUnit;
        //   292: invokestatic    kotlin/time/DurationKt.toDuration:(ILkotlin/time/DurationUnit;)J
        //   295: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.toTicks-LRDsOJo:(J)J
        //   298: l2i            
        //   299: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.duration:(I)Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   302: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.invisible:()Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   305: aastore        
        //   306: aload_3        
        //   307: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   310: goto            520
        //   313: aload_1         /* faction */
        //   314: getstatic       ru/elementcraft/clans/model/Faction.EARTH:Lru/elementcraft/clans/model/Faction;
        //   317: if_acmpne       367
        //   320: iload_2         /* effectsLevel */
        //   321: iconst_1       
        //   322: if_icmpne       367
        //   325: new             Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   328: dup            
        //   329: getstatic       org/bukkit/potion/PotionEffectType.FAST_DIGGING:Lorg/bukkit/potion/PotionEffectType;
        //   332: invokespecial   com/projectkorra/projectkorra/util/PotionEffectBuilder.<init>:(Lorg/bukkit/potion/PotionEffectType;)V
        //   335: iconst_0       
        //   336: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.amplifier:(I)Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   339: getstatic       kotlin/time/Duration.Companion:Lkotlin/time/Duration$Companion;
        //   342: pop            
        //   343: bipush          15
        //   345: getstatic       kotlin/time/DurationUnit.SECONDS:Lkotlin/time/DurationUnit;
        //   348: invokestatic    kotlin/time/DurationKt.toDuration:(ILkotlin/time/DurationUnit;)J
        //   351: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.toTicks-LRDsOJo:(J)J
        //   354: l2i            
        //   355: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.duration:(I)Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   358: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.invisible:()Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   361: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //   364: goto            520
        //   367: aload_1         /* faction */
        //   368: getstatic       ru/elementcraft/clans/model/Faction.EARTH:Lru/elementcraft/clans/model/Faction;
        //   371: if_acmpne       469
        //   374: iload_2         /* effectsLevel */
        //   375: iconst_2       
        //   376: if_icmpne       469
        //   379: iconst_2       
        //   380: anewarray       Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   383: astore_3       
        //   384: aload_3        
        //   385: iconst_0       
        //   386: new             Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   389: dup            
        //   390: getstatic       org/bukkit/potion/PotionEffectType.FAST_DIGGING:Lorg/bukkit/potion/PotionEffectType;
        //   393: invokespecial   com/projectkorra/projectkorra/util/PotionEffectBuilder.<init>:(Lorg/bukkit/potion/PotionEffectType;)V
        //   396: iconst_0       
        //   397: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.amplifier:(I)Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   400: getstatic       kotlin/time/Duration.Companion:Lkotlin/time/Duration$Companion;
        //   403: pop            
        //   404: bipush          15
        //   406: getstatic       kotlin/time/DurationUnit.SECONDS:Lkotlin/time/DurationUnit;
        //   409: invokestatic    kotlin/time/DurationKt.toDuration:(ILkotlin/time/DurationUnit;)J
        //   412: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.toTicks-LRDsOJo:(J)J
        //   415: l2i            
        //   416: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.duration:(I)Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   419: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.invisible:()Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   422: aastore        
        //   423: aload_3        
        //   424: iconst_1       
        //   425: new             Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   428: dup            
        //   429: getstatic       org/bukkit/potion/PotionEffectType.LUCK:Lorg/bukkit/potion/PotionEffectType;
        //   432: invokespecial   com/projectkorra/projectkorra/util/PotionEffectBuilder.<init>:(Lorg/bukkit/potion/PotionEffectType;)V
        //   435: iconst_1       
        //   436: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.amplifier:(I)Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   439: getstatic       kotlin/time/Duration.Companion:Lkotlin/time/Duration$Companion;
        //   442: pop            
        //   443: bipush          15
        //   445: getstatic       kotlin/time/DurationUnit.SECONDS:Lkotlin/time/DurationUnit;
        //   448: invokestatic    kotlin/time/DurationKt.toDuration:(ILkotlin/time/DurationUnit;)J
        //   451: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.toTicks-LRDsOJo:(J)J
        //   454: l2i            
        //   455: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.duration:(I)Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   458: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.invisible:()Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   461: aastore        
        //   462: aload_3        
        //   463: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   466: goto            520
        //   469: aload_1         /* faction */
        //   470: getstatic       ru/elementcraft/clans/model/Faction.FIRE:Lru/elementcraft/clans/model/Faction;
        //   473: if_acmpne       487
        //   476: iload_2         /* effectsLevel */
        //   477: iconst_1       
        //   478: if_icmpne       487
        //   481: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   484: goto            520
        //   487: aload_1         /* faction */
        //   488: getstatic       ru/elementcraft/clans/model/Faction.FIRE:Lru/elementcraft/clans/model/Faction;
        //   491: if_acmpne       505
        //   494: iload_2         /* effectsLevel */
        //   495: iconst_2       
        //   496: if_icmpne       505
        //   499: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   502: goto            520
        //   505: new             Ljava/lang/IllegalArgumentException;
        //   508: dup            
        //   509: aload_1         /* faction */
        //   510: iload_2         /* effectsLevel */
        //   511: invokedynamic   BootstrapMethod #18, makeConcatWithConstants:(Lru/elementcraft/clans/model/Faction;I)Ljava/lang/String;
        //   516: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   519: athrow         
        //   520: astore          list
        //   522: iconst_0       
        //   523: istore          $i$a$-let-ClanEffectsAndExperienceController$getPotionEffects$1
        //   525: aload           list
        //   527: checkcast       Ljava/lang/Iterable;
        //   530: astore          $this$map$iv
        //   532: iconst_0       
        //   533: istore          $i$f$map
        //   535: aload           $this$map$iv
        //   537: astore          8
        //   539: new             Ljava/util/ArrayList;
        //   542: dup            
        //   543: aload           $this$map$iv
        //   545: bipush          10
        //   547: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   550: invokespecial   java/util/ArrayList.<init>:(I)V
        //   553: checkcast       Ljava/util/Collection;
        //   556: astore          destination$iv$iv
        //   558: iconst_0       
        //   559: istore          $i$f$mapTo
        //   561: aload           $this$mapTo$iv$iv
        //   563: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   568: astore          11
        //   570: aload           11
        //   572: invokeinterface java/util/Iterator.hasNext:()Z
        //   577: ifeq            620
        //   580: aload           11
        //   582: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   587: astore          item$iv$iv
        //   589: aload           destination$iv$iv
        //   591: aload           item$iv$iv
        //   593: checkcast       Lcom/projectkorra/projectkorra/util/PotionEffectBuilder;
        //   596: astore          13
        //   598: astore          14
        //   600: iconst_0       
        //   601: istore          $i$a$-map-ClanEffectsAndExperienceController$getPotionEffects$1$1
        //   603: aload           it
        //   605: invokevirtual   com/projectkorra/projectkorra/util/PotionEffectBuilder.build:()Lorg/bukkit/potion/PotionEffect;
        //   608: aload           14
        //   610: swap           
        //   611: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   616: pop            
        //   617: goto            570
        //   620: aload           destination$iv$iv
        //   622: checkcast       Ljava/util/List;
        //   625: nop            
        //   626: nop            
        //   627: checkcast       Ljava/util/Collection;
        //   630: areturn        
        //    Signature:
        //  (Lru/elementcraft/clans/model/Faction;I)Ljava/util/Collection<Lorg/bukkit/potion/PotionEffect;>;
        //    MethodParameters:
        //  Name          Flags  
        //  ------------  -----
        //  faction       
        //  effectsLevel  
        //    StackMapTable: 00 0B 37 FB 00 65 35 FB 00 65 35 FB 00 65 11 11 4E 07 02 3B FF 00 31 00 0C 07 00 02 07 01 8C 01 00 07 02 3B 01 07 02 3D 01 07 02 3D 07 02 48 01 07 02 4E 00 00 31
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void apply(final Player player, final EffectsData data) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   ru/elementcraft/clans/controller/ClanEffectsAndExperienceController$EffectsData.getHasAllFactionEffects:()Z
        //     4: ifeq            110
        //     7: invokestatic    ru/elementcraft/clans/model/Faction.getEntries:()Lkotlin/enums/EnumEntries;
        //    10: checkcast       Ljava/lang/Iterable;
        //    13: astore          $this$flatMap$iv
        //    15: iconst_0       
        //    16: istore          $i$f$flatMap
        //    18: aload           $this$flatMap$iv
        //    20: astore          6
        //    22: new             Ljava/util/ArrayList;
        //    25: dup            
        //    26: invokespecial   java/util/ArrayList.<init>:()V
        //    29: checkcast       Ljava/util/Collection;
        //    32: astore          destination$iv$iv
        //    34: iconst_0       
        //    35: istore          $i$f$flatMapTo
        //    37: aload           $this$flatMapTo$iv$iv
        //    39: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    44: astore          9
        //    46: aload           9
        //    48: invokeinterface java/util/Iterator.hasNext:()Z
        //    53: ifeq            98
        //    56: aload           9
        //    58: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    63: astore          element$iv$iv
        //    65: aload           element$iv$iv
        //    67: checkcast       Lru/elementcraft/clans/model/Faction;
        //    70: astore          it
        //    72: iconst_0       
        //    73: istore          $i$a$-flatMap-ClanEffectsAndExperienceController$apply$effects$1
        //    75: aload_0         /* this */
        //    76: aload           it
        //    78: iconst_2       
        //    79: invokespecial   ru/elementcraft/clans/controller/ClanEffectsAndExperienceController.getPotionEffects:(Lru/elementcraft/clans/model/Faction;I)Ljava/util/Collection;
        //    82: checkcast       Ljava/lang/Iterable;
        //    85: astore          list$iv$iv
        //    87: aload           destination$iv$iv
        //    89: aload           list$iv$iv
        //    91: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //    94: pop            
        //    95: goto            46
        //    98: aload           destination$iv$iv
        //   100: checkcast       Ljava/util/List;
        //   103: nop            
        //   104: checkcast       Ljava/util/Collection;
        //   107: goto            122
        //   110: aload_0         /* this */
        //   111: aload_2         /* data */
        //   112: invokevirtual   ru/elementcraft/clans/controller/ClanEffectsAndExperienceController$EffectsData.getFaction:()Lru/elementcraft/clans/model/Faction;
        //   115: aload_2         /* data */
        //   116: invokevirtual   ru/elementcraft/clans/controller/ClanEffectsAndExperienceController$EffectsData.getEffectsLevel:()I
        //   119: invokespecial   ru/elementcraft/clans/controller/ClanEffectsAndExperienceController.getPotionEffects:(Lru/elementcraft/clans/model/Faction;I)Ljava/util/Collection;
        //   122: invokestatic    kotlin/collections/CollectionsKt.toMutableList:(Ljava/util/Collection;)Ljava/util/List;
        //   125: astore_3        /* effects */
        //   126: aload_1         /* player */
        //   127: invokestatic    com/projectkorra/projectkorra/BendingPlayer.getBendingPlayer:(Lorg/bukkit/entity/Player;)Lcom/projectkorra/projectkorra/BendingPlayer;
        //   130: astore          bendingPlayer
        //   132: aload           bendingPlayer
        //   134: dup            
        //   135: ifnull          156
        //   138: getstatic       com/projectkorra/projectkorra/Element.AIR:Lcom/projectkorra/projectkorra/Element;
        //   141: invokevirtual   com/projectkorra/projectkorra/BendingPlayer.hasElement:(Lcom/projectkorra/projectkorra/Element;)Z
        //   144: iconst_1       
        //   145: if_icmpne       152
        //   148: iconst_1       
        //   149: goto            158
        //   152: iconst_0       
        //   153: goto            158
        //   156: pop            
        //   157: iconst_0       
        //   158: ifeq            178
        //   161: aload_3         /* effects */
        //   162: invokedynamic   BootstrapMethod #19, invoke:()Lkotlin/jvm/functions/Function1;
        //   167: invokedynamic   BootstrapMethod #20, test:(Lkotlin/jvm/functions/Function1;)Ljava/util/function/Predicate;
        //   172: invokeinterface java/util/List.removeIf:(Ljava/util/function/Predicate;)Z
        //   177: pop            
        //   178: aload           bendingPlayer
        //   180: dup            
        //   181: ifnull          202
        //   184: getstatic       com/projectkorra/projectkorra/Element.EARTH:Lcom/projectkorra/projectkorra/Element;
        //   187: invokevirtual   com/projectkorra/projectkorra/BendingPlayer.hasElement:(Lcom/projectkorra/projectkorra/Element;)Z
        //   190: iconst_1       
        //   191: if_icmpne       198
        //   194: iconst_1       
        //   195: goto            204
        //   198: iconst_0       
        //   199: goto            204
        //   202: pop            
        //   203: iconst_0       
        //   204: ifeq            224
        //   207: aload_3         /* effects */
        //   208: invokedynamic   BootstrapMethod #21, invoke:()Lkotlin/jvm/functions/Function1;
        //   213: invokedynamic   BootstrapMethod #22, test:(Lkotlin/jvm/functions/Function1;)Ljava/util/function/Predicate;
        //   218: invokeinterface java/util/List.removeIf:(Ljava/util/function/Predicate;)Z
        //   223: pop            
        //   224: aload_2         /* data */
        //   225: aload_3         /* effects */
        //   226: aload_1         /* player */
        //   227: invokedynamic   BootstrapMethod #23, invoke:(Lru/elementcraft/clans/controller/ClanEffectsAndExperienceController$EffectsData;Ljava/util/List;Lorg/bukkit/entity/Player;)Lkotlin/jvm/functions/Function0;
        //   232: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.runSync:(Lkotlin/jvm/functions/Function0;)Lme/lucko/helper/promise/Promise;
        //   235: invokeinterface me/lucko/helper/promise/Promise.join:()Ljava/lang/Object;
        //   240: pop            
        //   241: return         
        //    MethodParameters:
        //  Name    Flags  
        //  ------  -----
        //  player  
        //  data    
        //    StackMapTable: 00 0C FF 00 2E 00 0A 07 00 02 07 01 91 07 00 4B 00 07 02 3D 01 07 02 3D 07 02 48 01 07 02 4E 00 00 33 FF 00 0B 00 03 07 00 02 07 01 91 07 00 4B 00 00 4B 07 02 48 FD 00 1D 07 02 3B 07 01 A6 43 07 01 A6 41 01 13 13 43 07 01 A6 41 01 13
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final Unit setup$lambda$0(final ClanEffectsAndExperienceController this$0, final PlayerJoinEvent it) {
        final Player player = it.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player, "getPlayer(...)");
        this$0.refresh(player);
        return Unit.INSTANCE;
    }
    
    private static final Unit setup$lambda$1(final ClanEffectsAndExperienceController this$0, final PlayerJoinClanEvent it) {
        this$0.refresh(it.getPlayer());
        return Unit.INSTANCE;
    }
    
    private static final Unit setup$lambda$3(final ClanEffectsAndExperienceController this$0, final PlayerQuitClanEvent event) {
        final Player onlinePlayer = event.getPlayer().getOnlinePlayer();
        if (onlinePlayer != null) {
            final Player it = onlinePlayer;
            final int n = 0;
            this$0.refresh(it);
        }
        return Unit.INSTANCE;
    }
    
    private static final Unit setup$lambda$5(final ClanEffectsAndExperienceController this$0, final PlayerToggleClanEffectsEvent event) {
        final EffectsData effectsData = this$0.effectsData.get(event.getPlayer());
        if (effectsData != null) {
            final EffectsData it = effectsData;
            final int n = 0;
            it.setEnabled(event.getNewState());
            this$0.apply(event.getPlayer(), it);
        }
        return Unit.INSTANCE;
    }
    
    private static final boolean setup$lambda$6(final EntityDamageEvent.DamageCause[] $fireDamageCauses, final EntityDamageEvent it) {
        return ArraysKt.contains((Object[])$fireDamageCauses, (Object)it.getCause());
    }
    
    private static final Unit setup$lambda$7(final ClanEffectsAndExperienceController this$0, final EntityDamageEvent it) {
        final Entity entity = it.getEntity();
        final Player player2 = (entity instanceof Player) ? entity : null;
        if (player2 == null) {
            return Unit.INSTANCE;
        }
        final Player player = player2;
        final EffectsData effectsData2 = this$0.effectsData.get(player);
        if (effectsData2 == null) {
            return Unit.INSTANCE;
        }
        final EffectsData effectsData = effectsData2;
        if (effectsData.getEnabled() && effectsData.getFaction() == Faction.FIRE && effectsData.getEffectsLevel() >= 2) {
            it.setDamage(ExtensionsKt.removePercent(it.getDamage(), 50.0));
        }
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$8(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$11$lambda$10$lambda$9(final Player $killerPlayer, final int $experience, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final UUID uniqueId = $killerPlayer.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData playerData = $this$modify.player(uniqueId);
        final ClanData clan2 = playerData.getClan();
        if (clan2 == null) {
            return Unit.INSTANCE;
        }
        final ClanData clan = clan2;
        $this$modify.earnExperienceForClan(playerData, clan, $experience);
        return Unit.INSTANCE;
    }
    
    private static final Unit setup$lambda$11$lambda$10(final ClanEffectsAndExperienceController this$0, final Player $killerPlayer, final LivingEntity $entity) {
        final EffectsData effectsData2 = this$0.effectsData.get($killerPlayer);
        if (effectsData2 == null) {
            return Unit.INSTANCE;
        }
        final EffectsData effectsData = effectsData2;
        int n;
        if (effectsData.getFaction() == Faction.EARTH && $entity.getType() == EntityType.IRON_GOLEM) {
            n = 20;
        }
        else if (effectsData.getFaction() == Faction.WATER && $entity.getType() == EntityType.SQUID) {
            n = 1;
        }
        else if (effectsData.getFaction() == Faction.AIR && $entity.getType() == EntityType.SHULKER) {
            n = 10;
        }
        else {
            if (effectsData.getFaction() != Faction.FIRE || $entity.getType() != EntityType.GHAST) {
                return Unit.INSTANCE;
            }
            n = 200;
        }
        final int experience = n;
        this$0.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ?>)ClanEffectsAndExperienceController::setup$lambda$11$lambda$10$lambda$9);
        final LoggingService loggingService = this$0.loggingService;
        final Instant now = Instant.now();
        Intrinsics.checkNotNullExpressionValue((Object)now, "now(...)");
        final String name = $killerPlayer.getName();
        Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
        loggingService.log(new LoggingService.ExperienceEarnActive(now, name, experience));
        return Unit.INSTANCE;
    }
    
    private static final Unit setup$lambda$11(final ClanEffectsAndExperienceController this$0, final EntityDeathEvent it) {
        final LivingEntity entity2 = it.getEntity();
        Intrinsics.checkNotNullExpressionValue((Object)entity2, "getEntity(...)");
        final LivingEntity entity = entity2;
        final Player killer = entity.getKiller();
        if (killer == null) {
            return Unit.INSTANCE;
        }
        final Player killerPlayer = killer;
        ExtensionsKt.runAsync(ClanEffectsAndExperienceController::setup$lambda$11$lambda$10);
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$12(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$13(final ClanEffectsAndExperienceController this$0, final AbilityDamageEntityEvent it) {
        final Player player2 = it.getAbility().getPlayer();
        if (player2 == null) {
            return Unit.INSTANCE;
        }
        final Player player = player2;
        final EffectsData effectsData = this$0.effectsData.get(player);
        if (effectsData == null) {
            return Unit.INSTANCE;
        }
        final EffectsData data = effectsData;
        if (Intrinsics.areEqual((Object)data.getFaction().getTargetElement(), (Object)it.getAbility().getElement())) {
            final double bonus = (WhenMappings.$EnumSwitchMapping$0[data.getFaction().ordinal()] == 1) ? 20.0 : 10.0;
            it.setDamage(ExtensionsKt.addPercent(it.getDamage(), bonus));
        }
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$14(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final boolean setup$lambda$15(final EntityDamageEvent it) {
        return it.getCause() == EntityDamageEvent.DamageCause.FALL;
    }
    
    private static final Unit setup$lambda$16(final ClanEffectsAndExperienceController this$0, final EntityDamageEvent it) {
        final Entity entity = it.getEntity();
        final Player player2 = (entity instanceof Player) ? entity : null;
        if (player2 == null) {
            return Unit.INSTANCE;
        }
        final Player player = player2;
        final EffectsData effectsData = this$0.effectsData.get(player);
        Element targetElement = null;
        Label_0063: {
            if (effectsData != null) {
                final Faction faction = effectsData.getFaction();
                if (faction != null) {
                    targetElement = faction.getTargetElement();
                    break Label_0063;
                }
            }
            targetElement = null;
        }
        it.setCancelled(Intrinsics.areEqual((Object)targetElement, (Object)Element.AIR));
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$17(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final void setup$lambda$19(final ClanEffectsAndExperienceController this$0) {
        final HashMap tmpMap = new HashMap((Map<? extends K, ? extends V>)this$0.effectsData);
        final Map $this$forEach$iv = tmpMap;
        final int $i$f$forEach = 0;
        for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry;
            final int n = 0;
            final Player player = (Player)entry.getKey();
            final EffectsData data = (EffectsData)entry.getValue();
            Intrinsics.checkNotNull((Object)player);
            final Player player2 = player;
            Intrinsics.checkNotNull((Object)data);
            this$0.apply(player2, data);
        }
    }
    
    private static final void setup$lambda$21(final ClanEffectsAndExperienceController this$0) {
        final HashMap tmpMap = new HashMap((Map<? extends K, ? extends V>)this$0.effectsData);
        final Map $this$forEach$iv = tmpMap;
        final int $i$f$forEach = 0;
        for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry;
            final int n = 0;
            final Player player = (Player)entry.getKey();
            Intrinsics.checkNotNull((Object)player);
            this$0.refresh(player);
        }
    }
    
    private static final void setup$lambda$23(final ClanEffectsAndExperienceController this$0) {
        final Map<Player, EffectsData> effectsData = this$0.effectsData;
        Intrinsics.checkNotNullExpressionValue((Object)effectsData, "effectsData");
        final Map $this$forEach$iv = effectsData;
        final int $i$f$forEach = 0;
        for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry;
            final int n = 0;
            final Player player = (Player)entry.getKey();
            final EffectsData data = (EffectsData)entry.getValue();
            Intrinsics.checkNotNull((Object)player);
            final Player player2 = player;
            Intrinsics.checkNotNull((Object)data);
            this$0.applyFastSwim(player2, data);
        }
    }
    
    private static final EffectsData load$lambda$25(final Player $player, final ClanEffectsAndExperienceController this$0, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData playerData = $this$read.player(uniqueId);
        final ClanData clan2 = playerData.getClan();
        if (clan2 == null) {
            return null;
        }
        final ClanData clan = clan2;
        final boolean clanEffectsEnabled = playerData.getClanEffectsEnabled();
        final Faction faction = clan.getFaction();
        Intrinsics.checkNotNull((Object)faction);
        return new EffectsData(clanEffectsEnabled, faction, this$0.clanController.isClanFeatureAccessible(clan.getExperience(), ClanFeature.EFFECTS_2) ? 2 : 1, this$0.clanController.isClanFeatureAccessible(clan.getExperience(), ClanFeature.ALL_FACTIONS_EFFECTS));
    }
    
    private static final boolean apply$lambda$29(final PotionEffect it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return Intrinsics.areEqual((Object)it.getType(), (Object)PotionEffectType.SPEED) || Intrinsics.areEqual((Object)it.getType(), (Object)PotionEffectType.JUMP);
    }
    
    private static final boolean apply$lambda$30(final Function1 $tmp0, final Object p0) {
        return (boolean)$tmp0.invoke(p0);
    }
    
    private static final boolean apply$lambda$31(final PotionEffect it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return Intrinsics.areEqual((Object)it.getType(), (Object)PotionEffectType.JUMP);
    }
    
    private static final boolean apply$lambda$32(final Function1 $tmp0, final Object p0) {
        return (boolean)$tmp0.invoke(p0);
    }
    
    private static final boolean apply$lambda$39$lambda$37(final List $effects, final PotionEffect effect) {
        final Iterable $this$any$iv = $effects;
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final PotionEffect it = (PotionEffect)element$iv;
                final int n = 0;
                if (Intrinsics.areEqual((Object)it.getType(), (Object)effect.getType())) {
                    b = true;
                    return b && effect.getAmplifier() == effect.getAmplifier() && effect.getDuration() <= effect.getDuration();
                }
            }
            b = false;
        }
        return b && effect.getAmplifier() == effect.getAmplifier() && effect.getDuration() <= effect.getDuration();
    }
    
    private static final Object apply$lambda$39(final EffectsData $data, final List $effects, final Player $player) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   ru/elementcraft/clans/controller/ClanEffectsAndExperienceController$EffectsData.getEnabled:()Z
        //     4: ifeq            206
        //     7: aload_1         /* $effects */
        //     8: checkcast       Ljava/lang/Iterable;
        //    11: astore_3        /* $this$forEach$iv */
        //    12: iconst_0       
        //    13: istore          $i$f$forEach
        //    15: aload_3         /* $this$forEach$iv */
        //    16: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    21: astore          5
        //    23: aload           5
        //    25: invokeinterface java/util/Iterator.hasNext:()Z
        //    30: ifeq            189
        //    33: aload           5
        //    35: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    40: astore          element$iv
        //    42: aload           element$iv
        //    44: checkcast       Lorg/bukkit/potion/PotionEffect;
        //    47: astore          effect
        //    49: iconst_0       
        //    50: istore          $i$a$-forEach-ClanEffectsAndExperienceController$apply$3$1
        //    52: aload_2         /* $player */
        //    53: invokeinterface org/bukkit/entity/Player.getActivePotionEffects:()Ljava/util/Collection;
        //    58: dup            
        //    59: ldc_w           "getActivePotionEffects(...)"
        //    62: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    65: checkcast       Ljava/lang/Iterable;
        //    68: astore          9
        //    70: aload           9
        //    72: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    77: astore          10
        //    79: aload           10
        //    81: invokeinterface java/util/Iterator.hasNext:()Z
        //    86: ifeq            147
        //    89: aload           10
        //    91: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    96: astore          11
        //    98: aload           11
        //   100: checkcast       Lorg/bukkit/potion/PotionEffect;
        //   103: astore          it
        //   105: iconst_0       
        //   106: istore          $i$a$-find-ClanEffectsAndExperienceController$apply$3$1$1
        //   108: aload           it
        //   110: invokevirtual   org/bukkit/potion/PotionEffect.getDuration:()I
        //   113: aload           effect
        //   115: invokevirtual   org/bukkit/potion/PotionEffect.getDuration:()I
        //   118: if_icmpge       138
        //   121: aload           it
        //   123: invokevirtual   org/bukkit/potion/PotionEffect.getAmplifier:()I
        //   126: aload           effect
        //   128: invokevirtual   org/bukkit/potion/PotionEffect.getAmplifier:()I
        //   131: if_icmpgt       138
        //   134: iconst_1       
        //   135: goto            139
        //   138: iconst_0       
        //   139: ifeq            79
        //   142: aload           11
        //   144: goto            148
        //   147: aconst_null    
        //   148: checkcast       Lorg/bukkit/potion/PotionEffect;
        //   151: astore          14
        //   153: aload           14
        //   155: ifnull          183
        //   158: aload           14
        //   160: astore          15
        //   162: aload           15
        //   164: astore          it
        //   166: iconst_0       
        //   167: istore          $i$a$-also-ClanEffectsAndExperienceController$apply$3$1$2
        //   169: aload_2         /* $player */
        //   170: aload           effect
        //   172: invokevirtual   org/bukkit/potion/PotionEffect.getType:()Lorg/bukkit/potion/PotionEffectType;
        //   175: invokeinterface org/bukkit/entity/Player.removePotionEffect:(Lorg/bukkit/potion/PotionEffectType;)V
        //   180: goto            184
        //   183: nop            
        //   184: nop            
        //   185: nop            
        //   186: goto            23
        //   189: nop            
        //   190: aload_2         /* $player */
        //   191: aload_1         /* $effects */
        //   192: checkcast       Ljava/util/Collection;
        //   195: invokeinterface org/bukkit/entity/Player.addPotionEffects:(Ljava/util/Collection;)Z
        //   200: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   203: goto            295
        //   206: aload_2         /* $player */
        //   207: invokeinterface org/bukkit/entity/Player.getActivePotionEffects:()Ljava/util/Collection;
        //   212: dup            
        //   213: ldc_w           "getActivePotionEffects(...)"
        //   216: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   219: checkcast       Ljava/lang/Iterable;
        //   222: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //   225: aload_1         /* $effects */
        //   226: invokedynamic   BootstrapMethod #26, invoke:(Ljava/util/List;)Lkotlin/jvm/functions/Function1;
        //   231: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //   234: astore_3       
        //   235: nop            
        //   236: iconst_0       
        //   237: istore          $i$f$forEach
        //   239: aload_3         /* $this$forEach$iv */
        //   240: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //   245: astore          5
        //   247: aload           5
        //   249: invokeinterface java/util/Iterator.hasNext:()Z
        //   254: ifeq            291
        //   257: aload           5
        //   259: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   264: astore          element$iv
        //   266: aload           element$iv
        //   268: checkcast       Lorg/bukkit/potion/PotionEffect;
        //   271: astore          it
        //   273: iconst_0       
        //   274: istore          $i$a$-forEach-ClanEffectsAndExperienceController$apply$3$3
        //   276: aload_2         /* $player */
        //   277: aload           it
        //   279: invokevirtual   org/bukkit/potion/PotionEffect.getType:()Lorg/bukkit/potion/PotionEffectType;
        //   282: invokeinterface org/bukkit/entity/Player.removePotionEffect:(Lorg/bukkit/potion/PotionEffectType;)V
        //   287: nop            
        //   288: goto            247
        //   291: nop            
        //   292: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   295: areturn        
        //    MethodParameters:
        //  Name      Flags      
        //  --------  ---------
        //  $data     SYNTHETIC
        //  $effects  SYNTHETIC
        //  $player   SYNTHETIC
        //    StackMapTable: 00 0D FE 00 17 07 02 3D 01 07 02 4E FF 00 37 00 0B 07 00 4B 07 02 3B 07 01 91 07 02 3D 01 07 02 4E 07 00 04 07 03 EE 01 07 02 3D 07 02 4E 00 00 FE 00 3A 07 00 04 07 03 EE 01 40 01 F8 00 07 40 07 00 04 FF 00 22 00 0F 07 00 4B 07 02 3B 07 01 91 07 02 3D 01 07 02 4E 07 00 04 07 03 EE 01 07 02 3D 07 02 4E 00 00 00 07 03 EE 00 00 FF 00 00 00 0F 07 00 4B 07 02 3B 07 01 91 07 02 3D 01 07 02 4E 07 00 04 07 03 EE 01 07 00 04 00 00 00 00 07 03 EE 00 00 FF 00 04 00 06 07 00 4B 07 02 3B 07 01 91 07 02 3D 01 07 02 4E 00 00 F8 00 10 FE 00 28 07 04 29 01 07 02 4E 2B FF 00 03 00 06 07 00 4B 07 02 3B 07 01 91 07 00 04 01 07 02 4E 00 01 07 00 04
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000$
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0002\b\u0015
                                                       \u0002\u0010\u000e
                                                       \u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b	\u0010
                                                       J	\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003J	\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001b\u001a\u00020\u0007H\u00d6\u0001J	\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e
                                                       \u0000\u001a\u0004\b\u000b\u0010\f"\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0013\u0010\f¨\u0006\u001e""" }, d2 = { "Lru/elementcraft/clans/controller/ClanEffectsAndExperienceController$EffectsData;", "", "enabled", "", "faction", "Lru/elementcraft/clans/model/Faction;", "effectsLevel", "", "hasAllFactionEffects", "<init>", "(ZLru/elementcraft/clans/model/Faction;IZ)V", "getEnabled", "()Z", "setEnabled", "(Z)V", "getFaction", "()Lru/elementcraft/clans/model/Faction;", "getEffectsLevel", "()I", "getHasAllFactionEffects", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "element-clans" })
    private static final class EffectsData
    {
        private boolean enabled;
        @NotNull
        private final Faction faction;
        private final int effectsLevel;
        private final boolean hasAllFactionEffects;
        
        public EffectsData(final boolean enabled, @NotNull final Faction faction, final int effectsLevel, final boolean hasAllFactionEffects) {
            Intrinsics.checkNotNullParameter((Object)faction, "faction");
            this.enabled = enabled;
            this.faction = faction;
            this.effectsLevel = effectsLevel;
            this.hasAllFactionEffects = hasAllFactionEffects;
        }
        
        public final boolean getEnabled() {
            return this.enabled;
        }
        
        public final void setEnabled(final boolean <set-?>) {
            this.enabled = <set-?>;
        }
        
        @NotNull
        public final Faction getFaction() {
            return this.faction;
        }
        
        public final int getEffectsLevel() {
            return this.effectsLevel;
        }
        
        public final boolean getHasAllFactionEffects() {
            return this.hasAllFactionEffects;
        }
        
        public final boolean component1() {
            return this.enabled;
        }
        
        @NotNull
        public final Faction component2() {
            return this.faction;
        }
        
        public final int component3() {
            return this.effectsLevel;
        }
        
        public final boolean component4() {
            return this.hasAllFactionEffects;
        }
        
        @NotNull
        public final EffectsData copy(final boolean enabled, @NotNull final Faction faction, final int effectsLevel, final boolean hasAllFactionEffects) {
            Intrinsics.checkNotNullParameter((Object)faction, "faction");
            return new EffectsData(enabled, faction, effectsLevel, hasAllFactionEffects);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "EffectsData(enabled=" + this.enabled + ", faction=" + this.faction + ", effectsLevel=" + this.effectsLevel + ", hasAllFactionEffects=" + this.hasAllFactionEffects;
        }
        
        @Override
        public int hashCode() {
            int result = Boolean.hashCode(this.enabled);
            result = result * 31 + this.faction.hashCode();
            result = result * 31 + Integer.hashCode(this.effectsLevel);
            result = result * 31 + Boolean.hashCode(this.hasAllFactionEffects);
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EffectsData)) {
                return false;
            }
            final EffectsData effectsData = (EffectsData)other;
            return this.enabled == effectsData.enabled && this.faction == effectsData.faction && this.effectsLevel == effectsData.effectsLevel && this.hasAllFactionEffects == effectsData.hasAllFactionEffects;
        }
    }
}
