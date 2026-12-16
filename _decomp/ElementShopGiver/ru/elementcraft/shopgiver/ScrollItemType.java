// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver;

import com.projectkorra.projectkorra.util.ExternalAbilityStarter;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.InventoryHolder;
import com.projectkorra.projectkorra.util.CooldownModifier;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;
import org.bukkit.Bukkit;
import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteItemNBT;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.bukkit.Material;
import ru.elementcraft.commons.paper.ItemBuilder;
import com.projectkorra.projectkorra.BendingPlayer;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.ComponentLike;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import java.util.Random;
import org.bukkit.Location;
import java.util.function.Function;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Server;
import org.bukkit.entity.LivingEntity;
import ru.elementcraft.shopgiver.configuration.Configuration;
import ru.elementcraft.shopgiver.services.AttackModifierService;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import kotlin.enums.EnumEntries;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000r
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0010
                                                   \u0002\b\u000f
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010	
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0011
                                                   \u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00016B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H&J0\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H&J \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020"H&J\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\u000e\u0010'\u001a\u00020 2\u0006\u0010%\u001a\u00020&J\u0016\u0010(\u001a\u00020)2\u0006\u0010%\u001a\u00020&2\u0006\u0010*\u001a\u00020$J\u0010\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020&H\u0002J\u001e\u0010-\u001a\u00020)2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010.\u001a\u00020 2\u0006\u0010/\u001a\u000200J\u001f\u00101\u001a\u00020)"\u0004\b\u0000\u001022\f\u00103\u001a\b\u0012\u0004\u0012\u0002H204¢\u0006\u0002\u00105j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b	j\u0002\b
                                                   j\u0002\b\u000bj\u0002\b\fj\u0002\bj\u0002\b\u000ej\u0002\b\u000f¨\u00067""" }, d2 = { "Lru/elementcraft/shopgiver/ScrollItemType;", "", "<init>", "(Ljava/lang/String;I)V", "KORRA", "AZULA", "ROKU", "APPA", "SUYUKI", "TAILI", "GAU", "SPIRIT_SOVOLIKI", "BUMI", "AANG", "CRYSTAL_PRISON", "BEND_ENCHANT", "onClick", "", "player", "Lorg/bukkit/entity/Player;", "plugin", "Lorg/bukkit/plugin/Plugin;", "attackModifierService", "Lru/elementcraft/shopgiver/services/AttackModifierService;", "config", "Lru/elementcraft/shopgiver/configuration/Configuration;", "onEntityClick", "entity", "Lorg/bukkit/entity/LivingEntity;", "createItem", "Lorg/bukkit/inventory/ItemStack;", "itemAmount", "", "server", "Lorg/bukkit/Server;", "getCooldown", "", "uuid", "Ljava/util/UUID;", "getActiveCooldowns", "addCooldown", "", "cooldown", "getOrCreateCooldownPlayer", "Lru/elementcraft/shopgiver/CooldownPlayer;", "playBumiEffect", "radius", "loc", "Lorg/bukkit/Location;", "simpleShuffle", "T", "arr", "", "([Ljava/lang/Object;)V", "Companion", "element-shop-giver" })
@SourceDebugExtension({ """
                        SMAP
                        ScrollItemType.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ScrollItemType.kt
                        ru/elementcraft/shopgiver/ScrollItemType
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,880:1
                        1863#2,2:881
                        *S KotlinDebug
                        *F
                        + 1 ScrollItemType.kt
                        ru/elementcraft/shopgiver/ScrollItemType
                        *L
                        819#1:881,2
                        *E
                        """ })
public enum ScrollItemType
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private static final Object2ObjectMap<UUID, CooldownPlayer> cooldowns;
    
    KORRA, 
    AZULA, 
    ROKU, 
    APPA, 
    SUYUKI, 
    TAILI, 
    GAU, 
    SPIRIT_SOVOLIKI, 
    BUMI, 
    AANG, 
    CRYSTAL_PRISON, 
    BEND_ENCHANT;
    
    private static final /* synthetic */ ScrollItemType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    public abstract boolean onClick(@NotNull final Player player, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config);
    
    public abstract boolean onEntityClick(@NotNull final Player player, @NotNull final LivingEntity entity, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config);
    
    @NotNull
    public abstract ItemStack createItem(@NotNull final Configuration config, final int itemAmount, @NotNull final Server server);
    
    public final long getCooldown(@NotNull final UUID uuid) {
        Intrinsics.checkNotNullParameter((Object)uuid, "uuid");
        final CooldownPlayer cooldownPlayer = this.getOrCreateCooldownPlayer(uuid);
        Long time = cooldownPlayer.getData().get(this);
        if (time == null) {
            time = 0L;
        }
        return (time - System.currentTimeMillis()) / 1000;
    }
    
    public final int getActiveCooldowns(@NotNull final UUID uuid) {
        Intrinsics.checkNotNullParameter((Object)uuid, "uuid");
        final CooldownPlayer cooldownPlayer = this.getOrCreateCooldownPlayer(uuid);
        int count = 0;
        final Iterable $this$forEach$iv = cooldownPlayer.getData().values();
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final long it = ((Number)element$iv).longValue();
            final int n = 0;
            if ((it - System.currentTimeMillis()) / 1000 > 0L) {
                ++count;
            }
        }
        return count;
    }
    
    public final void addCooldown(@NotNull final UUID uuid, final long cooldown) {
        Intrinsics.checkNotNullParameter((Object)uuid, "uuid");
        final CooldownPlayer cooldownPlayer = this.getOrCreateCooldownPlayer(uuid);
        cooldownPlayer.getData().put(this, System.currentTimeMillis() + cooldown * 1000);
    }
    
    private final CooldownPlayer getOrCreateCooldownPlayer(final UUID uuid) {
        final Object computeIfAbsent = ScrollItemType.cooldowns.computeIfAbsent((Object)uuid, (Function)ScrollItemType::getOrCreateCooldownPlayer$lambda$1);
        Intrinsics.checkNotNullExpressionValue(computeIfAbsent, "computeIfAbsent(...)");
        return (CooldownPlayer)computeIfAbsent;
    }
    
    public final void playBumiEffect(@NotNull final Plugin plugin, final int radius, @NotNull final Location loc) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)loc, "loc");
        final ScrollItemType$playBumiEffect$task.ScrollItemType$playBumiEffect$task$1 task = new ScrollItemType$playBumiEffect$task.ScrollItemType$playBumiEffect$task$1(loc, radius);
        task.runTaskTimerAsynchronously(plugin, 1L, 1L);
    }
    
    public final <T> void simpleShuffle(@NotNull final T[] arr) {
        Intrinsics.checkNotNullParameter((Object)arr, "arr");
        final Random r = new Random();
        for (int i = arr.length - 1; 0 < i; --i) {
            final int j = r.nextInt(i);
            final Object temp = arr[i];
            arr[i] = arr[j];
            arr[j] = (T)temp;
        }
    }
    
    @NotNull
    public static EnumEntries<ScrollItemType> getEntries() {
        return (EnumEntries<ScrollItemType>)ScrollItemType.$ENTRIES;
    }
    
    private static final CooldownPlayer getOrCreateCooldownPlayer$lambda$1(final UUID it) {
        Intrinsics.checkNotNull((Object)it);
        final Object2ObjectMap map = FastMap.newMap();
        Intrinsics.checkNotNullExpressionValue((Object)map, "newMap(...)");
        return new CooldownPlayer(it, (Map<ScrollItemType, Long>)map);
    }
    
    public static final /* synthetic */ Object2ObjectMap access$getCooldowns$cp() {
        return ScrollItemType.cooldowns;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])ScrollItemType.$VALUES);
        Companion = new Companion(null);
        final Object2ObjectMap map = FastMap.newMap();
        Intrinsics.checkNotNullExpressionValue((Object)map, "newMap(...)");
        cooldowns = map;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000C
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000*\u0001\u0000\b\u00ca\u0001\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J0\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J \u0010\u000f\u001a\u00020\u00102\u0006\u0010
                                                       \u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015""" }, d2 = { "ru/elementcraft/shopgiver/ScrollItemType.KORRA", "Lru/elementcraft/shopgiver/ScrollItemType;", "onClick", "", "player", "Lorg/bukkit/entity/Player;", "plugin", "Lorg/bukkit/plugin/Plugin;", "attackModifierService", "Lru/elementcraft/shopgiver/services/AttackModifierService;", "config", "Lru/elementcraft/shopgiver/configuration/Configuration;", "onEntityClick", "entity", "Lorg/bukkit/entity/LivingEntity;", "createItem", "Lorg/bukkit/inventory/ItemStack;", "itemAmount", "", "server", "Lorg/bukkit/Server;", "element-shop-giver" })
    @SourceDebugExtension({ """
                            SMAP
                            ScrollItemType.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$KORRA
                            + 2 ItemBuilder.kt
                            ru/elementcraft/commons/paper/ItemBuilder$Companion
                            *L
                            1#1,880:1
                            38#2:881
                            *S KotlinDebug
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$KORRA
                            *L
                            71#1:881
                            *E
                            """ })
    static final class KORRA extends ScrollItemType
    {
        KORRA(final String $enum$name, final int $enum$ordinal) {
            super($enum$name, $enum$ordinal, null);
        }
        
        @Override
        public boolean onClick(@NotNull final Player player, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            final UUID uniqueId = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            final long time = this.getCooldown(uniqueId);
            if (time > 0L) {
                player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)config.getScrolls().getKorra().getCooldownMessage(), "%time%", "" + time));
                return false;
            }
            final UUID uniqueId2 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
            final int count = this.getActiveCooldowns(uniqueId2);
            if (count >= config.getScrolls().getMaxConcurrentCooldowns()) {
                player.sendMessage((ComponentLike)config.getScrolls().getConcurrentCooldownMessage());
                return false;
            }
            final UUID uniqueId3 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId3, "getUniqueId(...)");
            this.addCooldown(uniqueId3, config.getScrolls().getKorra().getCooldown());
            final BendingPlayer bendingPlayer2 = BendingPlayer.getBendingPlayer(player.getUniqueId());
            if (bendingPlayer2 == null) {
                return false;
            }
            final BendingPlayer bendingPlayer = bendingPlayer2;
            bendingPlayer.getCooldowns().clear();
            player.sendMessage((ComponentLike)config.getScrolls().getKorra().getActivatedMessage());
            return true;
        }
        
        @Override
        public boolean onEntityClick(@NotNull final Player player, @NotNull final LivingEntity entity, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)entity, "entity");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            return false;
        }
        
        @NotNull
        @Override
        public ItemStack createItem(@NotNull final Configuration config, final int itemAmount, @NotNull final Server server) {
            Intrinsics.checkNotNullParameter((Object)config, "config");
            Intrinsics.checkNotNullParameter((Object)server, "server");
            final ItemBuilder.Companion this_$iv = ItemBuilder.Companion;
            final int $i$f$build = 0;
            final ItemBuilder $this$createItem_u24lambda_u241;
            final ItemBuilder itemBuilder = $this$createItem_u24lambda_u241 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
            final int n = 0;
            $this$createItem_u24lambda_u241.import(config.getScrolls().getKorra().getItem());
            $this$createItem_u24lambda_u241.setAmount(itemAmount);
            $this$createItem_u24lambda_u241.setNbtModifier(KORRA::createItem$lambda$1$lambda$0);
            return itemBuilder.build();
        }
        
        private static final Unit createItem$lambda$1$lambda$0(final KORRA this$0, final ReadWriteItemNBT nbt) {
            Intrinsics.checkNotNullParameter((Object)nbt, "nbt");
            nbt.setString("scroll", this$0.name());
            return Unit.INSTANCE;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000C
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000*\u0001\u0000\b\u00ca\u0001\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J0\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J \u0010\u000f\u001a\u00020\u00102\u0006\u0010
                                                       \u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015""" }, d2 = { "ru/elementcraft/shopgiver/ScrollItemType.AZULA", "Lru/elementcraft/shopgiver/ScrollItemType;", "onClick", "", "player", "Lorg/bukkit/entity/Player;", "plugin", "Lorg/bukkit/plugin/Plugin;", "attackModifierService", "Lru/elementcraft/shopgiver/services/AttackModifierService;", "config", "Lru/elementcraft/shopgiver/configuration/Configuration;", "onEntityClick", "entity", "Lorg/bukkit/entity/LivingEntity;", "createItem", "Lorg/bukkit/inventory/ItemStack;", "itemAmount", "", "server", "Lorg/bukkit/Server;", "element-shop-giver" })
    @SourceDebugExtension({ """
                            SMAP
                            ScrollItemType.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$AZULA
                            + 2 ItemBuilder.kt
                            ru/elementcraft/commons/paper/ItemBuilder$Companion
                            *L
                            1#1,880:1
                            38#2:881
                            *S KotlinDebug
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$AZULA
                            *L
                            130#1:881
                            *E
                            """ })
    static final class AZULA extends ScrollItemType
    {
        AZULA(final String $enum$name, final int $enum$ordinal) {
            super($enum$name, $enum$ordinal, null);
        }
        
        @Override
        public boolean onClick(@NotNull final Player player, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            final UUID uniqueId = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            final long time = this.getCooldown(uniqueId);
            if (time > 0L) {
                player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)config.getScrolls().getAzula().getCooldownMessage(), "%time%", "" + time));
                return false;
            }
            final UUID uniqueId2 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
            final int count = this.getActiveCooldowns(uniqueId2);
            if (count >= config.getScrolls().getMaxConcurrentCooldowns()) {
                player.sendMessage((ComponentLike)config.getScrolls().getConcurrentCooldownMessage());
                return false;
            }
            final UUID uniqueId3 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId3, "getUniqueId(...)");
            this.addCooldown(uniqueId3, config.getScrolls().getAzula().getCooldown());
            final AttackerModifier data = (AttackerModifier)attackModifierService.getModifiers().computeIfAbsent((Object)player.getUniqueId(), (Function)AZULA::onClick$lambda$0);
            data.setAzula(new DamageModifier(System.currentTimeMillis() + config.getScrolls().getAzula().getDuration() * 1000, 2.0));
            Bukkit.getScheduler().runTaskLater(plugin, AZULA::onClick$lambda$1, (long)(config.getScrolls().getAzula().getDuration() * 20));
            player.sendMessage((ComponentLike)config.getScrolls().getAzula().getActivatedMessage());
            return true;
        }
        
        @Override
        public boolean onEntityClick(@NotNull final Player player, @NotNull final LivingEntity entity, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)entity, "entity");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            return false;
        }
        
        @NotNull
        @Override
        public ItemStack createItem(@NotNull final Configuration config, final int itemAmount, @NotNull final Server server) {
            Intrinsics.checkNotNullParameter((Object)config, "config");
            Intrinsics.checkNotNullParameter((Object)server, "server");
            final ItemBuilder.Companion this_$iv = ItemBuilder.Companion;
            final int $i$f$build = 0;
            final ItemBuilder $this$createItem_u24lambda_u243;
            final ItemBuilder itemBuilder = $this$createItem_u24lambda_u243 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
            final int n = 0;
            $this$createItem_u24lambda_u243.import(config.getScrolls().getAzula().getItem());
            $this$createItem_u24lambda_u243.setAmount(itemAmount);
            $this$createItem_u24lambda_u243.setNbtModifier(AZULA::createItem$lambda$3$lambda$2);
            return itemBuilder.build();
        }
        
        private static final AttackerModifier onClick$lambda$0(final UUID it) {
            Intrinsics.checkNotNull((Object)it);
            return new AttackerModifier(it, null, null, null, null, null, null, 0L, 254, null);
        }
        
        private static final void onClick$lambda$1(final Player $player, final Configuration $config) {
            $player.sendMessage((ComponentLike)$config.getScrolls().getAzula().getDurationEndMessage());
        }
        
        private static final Unit createItem$lambda$3$lambda$2(final AZULA this$0, final ReadWriteItemNBT nbt) {
            Intrinsics.checkNotNullParameter((Object)nbt, "nbt");
            nbt.setString("scroll", this$0.name());
            return Unit.INSTANCE;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000C
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000*\u0001\u0000\b\u00ca\u0001\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J0\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J \u0010\u000f\u001a\u00020\u00102\u0006\u0010
                                                       \u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015""" }, d2 = { "ru/elementcraft/shopgiver/ScrollItemType.ROKU", "Lru/elementcraft/shopgiver/ScrollItemType;", "onClick", "", "player", "Lorg/bukkit/entity/Player;", "plugin", "Lorg/bukkit/plugin/Plugin;", "attackModifierService", "Lru/elementcraft/shopgiver/services/AttackModifierService;", "config", "Lru/elementcraft/shopgiver/configuration/Configuration;", "onEntityClick", "entity", "Lorg/bukkit/entity/LivingEntity;", "createItem", "Lorg/bukkit/inventory/ItemStack;", "itemAmount", "", "server", "Lorg/bukkit/Server;", "element-shop-giver" })
    @SourceDebugExtension({ """
                            SMAP
                            ScrollItemType.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$ROKU
                            + 2 ItemBuilder.kt
                            ru/elementcraft/commons/paper/ItemBuilder$Companion
                            *L
                            1#1,880:1
                            38#2:881
                            *S KotlinDebug
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$ROKU
                            *L
                            189#1:881
                            *E
                            """ })
    static final class ROKU extends ScrollItemType
    {
        ROKU(final String $enum$name, final int $enum$ordinal) {
            super($enum$name, $enum$ordinal, null);
        }
        
        @Override
        public boolean onClick(@NotNull final Player player, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            final UUID uniqueId = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            final long time = this.getCooldown(uniqueId);
            if (time > 0L) {
                player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)config.getScrolls().getRoku().getCooldownMessage(), "%time%", "" + time));
                return false;
            }
            final UUID uniqueId2 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
            final int count = this.getActiveCooldowns(uniqueId2);
            if (count >= config.getScrolls().getMaxConcurrentCooldowns()) {
                player.sendMessage((ComponentLike)config.getScrolls().getConcurrentCooldownMessage());
                return false;
            }
            final UUID uniqueId3 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId3, "getUniqueId(...)");
            this.addCooldown(uniqueId3, config.getScrolls().getRoku().getCooldown());
            final AttackerModifier data = (AttackerModifier)attackModifierService.getModifiers().computeIfAbsent((Object)player.getUniqueId(), (Function)ROKU::onClick$lambda$0);
            data.setRoku(new DamageModifier(System.currentTimeMillis() + config.getScrolls().getRoku().getDuration() * 1000, 2.0));
            Bukkit.getScheduler().runTaskLater(plugin, ROKU::onClick$lambda$1, (long)(config.getScrolls().getRoku().getDuration() * 20));
            player.sendMessage((ComponentLike)config.getScrolls().getRoku().getActivatedMessage());
            return true;
        }
        
        @Override
        public boolean onEntityClick(@NotNull final Player player, @NotNull final LivingEntity entity, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)entity, "entity");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            return false;
        }
        
        @NotNull
        @Override
        public ItemStack createItem(@NotNull final Configuration config, final int itemAmount, @NotNull final Server server) {
            Intrinsics.checkNotNullParameter((Object)config, "config");
            Intrinsics.checkNotNullParameter((Object)server, "server");
            final ItemBuilder.Companion this_$iv = ItemBuilder.Companion;
            final int $i$f$build = 0;
            final ItemBuilder $this$createItem_u24lambda_u243;
            final ItemBuilder itemBuilder = $this$createItem_u24lambda_u243 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
            final int n = 0;
            $this$createItem_u24lambda_u243.import(config.getScrolls().getRoku().getItem());
            $this$createItem_u24lambda_u243.setAmount(itemAmount);
            $this$createItem_u24lambda_u243.setNbtModifier(ROKU::createItem$lambda$3$lambda$2);
            return itemBuilder.build();
        }
        
        private static final AttackerModifier onClick$lambda$0(final UUID it) {
            Intrinsics.checkNotNull((Object)it);
            return new AttackerModifier(it, null, null, null, null, null, null, 0L, 254, null);
        }
        
        private static final void onClick$lambda$1(final Player $player, final Configuration $config) {
            $player.sendMessage((ComponentLike)$config.getScrolls().getRoku().getDurationEndMessage());
        }
        
        private static final Unit createItem$lambda$3$lambda$2(final ROKU this$0, final ReadWriteItemNBT nbt) {
            Intrinsics.checkNotNullParameter((Object)nbt, "nbt");
            nbt.setString("scroll", this$0.name());
            return Unit.INSTANCE;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000C
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000*\u0001\u0000\b\u00ca\u0001\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J0\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J \u0010\u000f\u001a\u00020\u00102\u0006\u0010
                                                       \u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015""" }, d2 = { "ru/elementcraft/shopgiver/ScrollItemType.APPA", "Lru/elementcraft/shopgiver/ScrollItemType;", "onClick", "", "player", "Lorg/bukkit/entity/Player;", "plugin", "Lorg/bukkit/plugin/Plugin;", "attackModifierService", "Lru/elementcraft/shopgiver/services/AttackModifierService;", "config", "Lru/elementcraft/shopgiver/configuration/Configuration;", "onEntityClick", "entity", "Lorg/bukkit/entity/LivingEntity;", "createItem", "Lorg/bukkit/inventory/ItemStack;", "itemAmount", "", "server", "Lorg/bukkit/Server;", "element-shop-giver" })
    @SourceDebugExtension({ """
                            SMAP
                            ScrollItemType.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$APPA
                            + 2 ItemBuilder.kt
                            ru/elementcraft/commons/paper/ItemBuilder$Companion
                            *L
                            1#1,880:1
                            38#2:881
                            *S KotlinDebug
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$APPA
                            *L
                            265#1:881
                            *E
                            """ })
    static final class APPA extends ScrollItemType
    {
        APPA(final String $enum$name, final int $enum$ordinal) {
            super($enum$name, $enum$ordinal, null);
        }
        
        @Override
        public boolean onClick(@NotNull final Player player, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            final UUID uniqueId = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            final long time = this.getCooldown(uniqueId);
            if (time > 0L) {
                player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)config.getScrolls().getAppa().getCooldownMessage(), "%time%", "" + time));
                return false;
            }
            final UUID uniqueId2 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
            final int count = this.getActiveCooldowns(uniqueId2);
            if (count >= config.getScrolls().getMaxConcurrentCooldowns()) {
                player.sendMessage((ComponentLike)config.getScrolls().getConcurrentCooldownMessage());
                return false;
            }
            final UUID uniqueId3 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId3, "getUniqueId(...)");
            this.addCooldown(uniqueId3, config.getScrolls().getAppa().getCooldown());
            final int height = 35;
            player.setVelocity(new Vector(0, height, 0));
            player.removePotionEffect(PotionEffectType.LEVITATION);
            player.addPotionEffect(new PotionEffect(PotionEffectType.LEVITATION, config.getScrolls().getAppa().getDuration() * 20, 1, false, false));
            player.removePotionEffect(PotionEffectType.INVISIBILITY);
            player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, config.getScrolls().getAppa().getDuration() * 20, 1, false, false));
            Bukkit.getScheduler().runTaskLater(plugin, APPA::onClick$lambda$0, (long)(config.getScrolls().getAppa().getDuration() * 20));
            player.sendMessage((ComponentLike)config.getScrolls().getAppa().getActivatedMessage());
            return true;
        }
        
        @Override
        public boolean onEntityClick(@NotNull final Player player, @NotNull final LivingEntity entity, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)entity, "entity");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            return false;
        }
        
        @NotNull
        @Override
        public ItemStack createItem(@NotNull final Configuration config, final int itemAmount, @NotNull final Server server) {
            Intrinsics.checkNotNullParameter((Object)config, "config");
            Intrinsics.checkNotNullParameter((Object)server, "server");
            final ItemBuilder.Companion this_$iv = ItemBuilder.Companion;
            final int $i$f$build = 0;
            final ItemBuilder $this$createItem_u24lambda_u242;
            final ItemBuilder itemBuilder = $this$createItem_u24lambda_u242 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
            final int n = 0;
            $this$createItem_u24lambda_u242.import(config.getScrolls().getAppa().getItem());
            $this$createItem_u24lambda_u242.setAmount(itemAmount);
            $this$createItem_u24lambda_u242.setNbtModifier(APPA::createItem$lambda$2$lambda$1);
            return itemBuilder.build();
        }
        
        private static final void onClick$lambda$0(final Player $player, final Configuration $config) {
            $player.sendMessage((ComponentLike)$config.getScrolls().getAppa().getDurationEndMessage());
        }
        
        private static final Unit createItem$lambda$2$lambda$1(final APPA this$0, final ReadWriteItemNBT nbt) {
            Intrinsics.checkNotNullParameter((Object)nbt, "nbt");
            nbt.setString("scroll", this$0.name());
            return Unit.INSTANCE;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000C
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000*\u0001\u0000\b\u00ca\u0001\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J0\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J \u0010\u000f\u001a\u00020\u00102\u0006\u0010
                                                       \u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015""" }, d2 = { "ru/elementcraft/shopgiver/ScrollItemType.SUYUKI", "Lru/elementcraft/shopgiver/ScrollItemType;", "onClick", "", "player", "Lorg/bukkit/entity/Player;", "plugin", "Lorg/bukkit/plugin/Plugin;", "attackModifierService", "Lru/elementcraft/shopgiver/services/AttackModifierService;", "config", "Lru/elementcraft/shopgiver/configuration/Configuration;", "onEntityClick", "entity", "Lorg/bukkit/entity/LivingEntity;", "createItem", "Lorg/bukkit/inventory/ItemStack;", "itemAmount", "", "server", "Lorg/bukkit/Server;", "element-shop-giver" })
    @SourceDebugExtension({ """
                            SMAP
                            ScrollItemType.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$SUYUKI
                            + 2 ItemBuilder.kt
                            ru/elementcraft/commons/paper/ItemBuilder$Companion
                            *L
                            1#1,880:1
                            38#2:881
                            *S KotlinDebug
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$SUYUKI
                            *L
                            360#1:881
                            *E
                            """ })
    static final class SUYUKI extends ScrollItemType
    {
        SUYUKI(final String $enum$name, final int $enum$ordinal) {
            super($enum$name, $enum$ordinal, null);
        }
        
        @Override
        public boolean onClick(@NotNull final Player player, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            final UUID uniqueId = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            final long time = this.getCooldown(uniqueId);
            if (time > 0L) {
                player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)config.getScrolls().getSuyuki().getCooldownMessage(), "%time%", "" + time));
                return false;
            }
            final UUID uniqueId2 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
            final int count = this.getActiveCooldowns(uniqueId2);
            if (count >= config.getScrolls().getMaxConcurrentCooldowns()) {
                player.sendMessage((ComponentLike)config.getScrolls().getConcurrentCooldownMessage());
                return false;
            }
            final UUID uniqueId3 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId3, "getUniqueId(...)");
            this.addCooldown(uniqueId3, config.getScrolls().getSuyuki().getCooldown());
            final AttackerModifier data = (AttackerModifier)attackModifierService.getModifiers().computeIfAbsent((Object)player.getUniqueId(), (Function)SUYUKI::onClick$lambda$0);
            data.setSuyuki((DamageHandler)new ScrollItemType$SUYUKI$onClick.ScrollItemType$SUYUKI$onClick$1(config, plugin, player));
            player.sendMessage((ComponentLike)config.getScrolls().getSuyuki().getActivatedMessage());
            return true;
        }
        
        @Override
        public boolean onEntityClick(@NotNull final Player player, @NotNull final LivingEntity entity, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)entity, "entity");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            return false;
        }
        
        @NotNull
        @Override
        public ItemStack createItem(@NotNull final Configuration config, final int itemAmount, @NotNull final Server server) {
            Intrinsics.checkNotNullParameter((Object)config, "config");
            Intrinsics.checkNotNullParameter((Object)server, "server");
            final ItemBuilder.Companion this_$iv = ItemBuilder.Companion;
            final int $i$f$build = 0;
            final ItemBuilder $this$createItem_u24lambda_u242;
            final ItemBuilder itemBuilder = $this$createItem_u24lambda_u242 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
            final int n = 0;
            $this$createItem_u24lambda_u242.import(config.getScrolls().getSuyuki().getItem());
            $this$createItem_u24lambda_u242.setAmount(itemAmount);
            $this$createItem_u24lambda_u242.setNbtModifier(SUYUKI::createItem$lambda$2$lambda$1);
            return itemBuilder.build();
        }
        
        private static final AttackerModifier onClick$lambda$0(final UUID it) {
            Intrinsics.checkNotNull((Object)it);
            return new AttackerModifier(it, null, null, null, null, null, null, 0L, 254, null);
        }
        
        private static final Unit createItem$lambda$2$lambda$1(final SUYUKI this$0, final ReadWriteItemNBT nbt) {
            Intrinsics.checkNotNullParameter((Object)nbt, "nbt");
            nbt.setString("scroll", this$0.name());
            return Unit.INSTANCE;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000C
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000*\u0001\u0000\b\u00ca\u0001\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J0\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J \u0010\u000f\u001a\u00020\u00102\u0006\u0010
                                                       \u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015""" }, d2 = { "ru/elementcraft/shopgiver/ScrollItemType.TAILI", "Lru/elementcraft/shopgiver/ScrollItemType;", "onClick", "", "player", "Lorg/bukkit/entity/Player;", "plugin", "Lorg/bukkit/plugin/Plugin;", "attackModifierService", "Lru/elementcraft/shopgiver/services/AttackModifierService;", "config", "Lru/elementcraft/shopgiver/configuration/Configuration;", "onEntityClick", "entity", "Lorg/bukkit/entity/LivingEntity;", "createItem", "Lorg/bukkit/inventory/ItemStack;", "itemAmount", "", "server", "Lorg/bukkit/Server;", "element-shop-giver" })
    @SourceDebugExtension({ """
                            SMAP
                            ScrollItemType.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$TAILI
                            + 2 ItemBuilder.kt
                            ru/elementcraft/commons/paper/ItemBuilder$Companion
                            *L
                            1#1,880:1
                            38#2:881
                            *S KotlinDebug
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$TAILI
                            *L
                            419#1:881
                            *E
                            """ })
    static final class TAILI extends ScrollItemType
    {
        TAILI(final String $enum$name, final int $enum$ordinal) {
            super($enum$name, $enum$ordinal, null);
        }
        
        @Override
        public boolean onClick(@NotNull final Player player, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            final UUID uniqueId = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            final long time = this.getCooldown(uniqueId);
            if (time > 0L) {
                player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)config.getScrolls().getTaili().getCooldownMessage(), "%time%", "" + time));
                return false;
            }
            final UUID uniqueId2 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
            final int count = this.getActiveCooldowns(uniqueId2);
            if (count >= config.getScrolls().getMaxConcurrentCooldowns()) {
                player.sendMessage((ComponentLike)config.getScrolls().getConcurrentCooldownMessage());
                return false;
            }
            final BendingPlayer bendingPlayer2 = BendingPlayer.getBendingPlayer(player.getUniqueId());
            if (bendingPlayer2 == null) {
                return false;
            }
            final BendingPlayer bendingPlayer = bendingPlayer2;
            final UUID uniqueId3 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId3, "getUniqueId(...)");
            this.addCooldown(uniqueId3, config.getScrolls().getTaili().getCooldown());
            bendingPlayer.addCooldownModifier(new CooldownModifier("scroll_taili", System.currentTimeMillis() + config.getScrolls().getTaili().getDuration() * 1000, config.getScrolls().getTailiModifier()));
            Bukkit.getScheduler().runTaskLater(plugin, TAILI::onClick$lambda$0, (long)(config.getScrolls().getTaili().getDuration() * 20));
            player.sendMessage((ComponentLike)config.getScrolls().getTaili().getActivatedMessage());
            return true;
        }
        
        @Override
        public boolean onEntityClick(@NotNull final Player player, @NotNull final LivingEntity entity, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)entity, "entity");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            return false;
        }
        
        @NotNull
        @Override
        public ItemStack createItem(@NotNull final Configuration config, final int itemAmount, @NotNull final Server server) {
            Intrinsics.checkNotNullParameter((Object)config, "config");
            Intrinsics.checkNotNullParameter((Object)server, "server");
            final ItemBuilder.Companion this_$iv = ItemBuilder.Companion;
            final int $i$f$build = 0;
            final ItemBuilder $this$createItem_u24lambda_u242;
            final ItemBuilder itemBuilder = $this$createItem_u24lambda_u242 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
            final int n = 0;
            $this$createItem_u24lambda_u242.import(config.getScrolls().getTaili().getItem());
            $this$createItem_u24lambda_u242.setAmount(itemAmount);
            $this$createItem_u24lambda_u242.setNbtModifier(TAILI::createItem$lambda$2$lambda$1);
            return itemBuilder.build();
        }
        
        private static final void onClick$lambda$0(final Player $player, final Configuration $config) {
            $player.sendMessage((ComponentLike)$config.getScrolls().getTaili().getDurationEndMessage());
        }
        
        private static final Unit createItem$lambda$2$lambda$1(final TAILI this$0, final ReadWriteItemNBT nbt) {
            Intrinsics.checkNotNullParameter((Object)nbt, "nbt");
            nbt.setString("scroll", this$0.name());
            return Unit.INSTANCE;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000C
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000*\u0001\u0000\b\u00ca\u0001\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J0\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J \u0010\u000f\u001a\u00020\u00102\u0006\u0010
                                                       \u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015""" }, d2 = { "ru/elementcraft/shopgiver/ScrollItemType.GAU", "Lru/elementcraft/shopgiver/ScrollItemType;", "onClick", "", "player", "Lorg/bukkit/entity/Player;", "plugin", "Lorg/bukkit/plugin/Plugin;", "attackModifierService", "Lru/elementcraft/shopgiver/services/AttackModifierService;", "config", "Lru/elementcraft/shopgiver/configuration/Configuration;", "onEntityClick", "entity", "Lorg/bukkit/entity/LivingEntity;", "createItem", "Lorg/bukkit/inventory/ItemStack;", "itemAmount", "", "server", "Lorg/bukkit/Server;", "element-shop-giver" })
    @SourceDebugExtension({ """
                            SMAP
                            ScrollItemType.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$GAU
                            + 2 ItemBuilder.kt
                            ru/elementcraft/commons/paper/ItemBuilder$Companion
                            *L
                            1#1,880:1
                            38#2:881
                            *S KotlinDebug
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$GAU
                            *L
                            455#1:881
                            *E
                            """ })
    static final class GAU extends ScrollItemType
    {
        GAU(final String $enum$name, final int $enum$ordinal) {
            super($enum$name, $enum$ordinal, null);
        }
        
        @Override
        public boolean onClick(@NotNull final Player player, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            Bukkit.getScheduler().runTask(plugin, GAU::onClick$lambda$0);
            player.sendMessage((ComponentLike)config.getScrolls().getGau().getActivatedMessage());
            return true;
        }
        
        @Override
        public boolean onEntityClick(@NotNull final Player player, @NotNull final LivingEntity entity, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)entity, "entity");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            return false;
        }
        
        @NotNull
        @Override
        public ItemStack createItem(@NotNull final Configuration config, final int itemAmount, @NotNull final Server server) {
            Intrinsics.checkNotNullParameter((Object)config, "config");
            Intrinsics.checkNotNullParameter((Object)server, "server");
            final ItemBuilder.Companion this_$iv = ItemBuilder.Companion;
            final int $i$f$build = 0;
            final ItemBuilder $this$createItem_u24lambda_u242;
            final ItemBuilder itemBuilder = $this$createItem_u24lambda_u242 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
            final int n = 0;
            $this$createItem_u24lambda_u242.import(config.getScrolls().getGau().getItem());
            $this$createItem_u24lambda_u242.setAmount(itemAmount);
            $this$createItem_u24lambda_u242.setNbtModifier(GAU::createItem$lambda$2$lambda$1);
            return itemBuilder.build();
        }
        
        private static final void onClick$lambda$0(final Player $player) {
            $player.openInventory(Bukkit.createInventory((InventoryHolder)new AnvilInventoryHolder(), InventoryType.ANVIL));
        }
        
        private static final Unit createItem$lambda$2$lambda$1(final GAU this$0, final ReadWriteItemNBT nbt) {
            Intrinsics.checkNotNullParameter((Object)nbt, "nbt");
            nbt.setString("scroll", this$0.name());
            return Unit.INSTANCE;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000C
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000*\u0001\u0000\b\u00ca\u0001\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J0\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J \u0010\u000f\u001a\u00020\u00102\u0006\u0010
                                                       \u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015""" }, d2 = { "ru/elementcraft/shopgiver/ScrollItemType.SPIRIT_SOVOLIKI", "Lru/elementcraft/shopgiver/ScrollItemType;", "onClick", "", "player", "Lorg/bukkit/entity/Player;", "plugin", "Lorg/bukkit/plugin/Plugin;", "attackModifierService", "Lru/elementcraft/shopgiver/services/AttackModifierService;", "config", "Lru/elementcraft/shopgiver/configuration/Configuration;", "onEntityClick", "entity", "Lorg/bukkit/entity/LivingEntity;", "createItem", "Lorg/bukkit/inventory/ItemStack;", "itemAmount", "", "server", "Lorg/bukkit/Server;", "element-shop-giver" })
    @SourceDebugExtension({ """
                            SMAP
                            ScrollItemType.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$SPIRIT_SOVOLIKI
                            + 2 ItemBuilder.kt
                            ru/elementcraft/commons/paper/ItemBuilder$Companion
                            *L
                            1#1,880:1
                            38#2:881
                            *S KotlinDebug
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$SPIRIT_SOVOLIKI
                            *L
                            556#1:881
                            *E
                            """ })
    static final class SPIRIT_SOVOLIKI extends ScrollItemType
    {
        SPIRIT_SOVOLIKI(final String $enum$name, final int $enum$ordinal) {
            super($enum$name, $enum$ordinal, null);
        }
        
        @Override
        public boolean onClick(@NotNull final Player player, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            final UUID uniqueId = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            final long time = this.getCooldown(uniqueId);
            if (time > 0L) {
                player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)config.getScrolls().getSpiritSovoliki().getCooldownMessage(), "%time%", "" + time));
                return false;
            }
            final UUID uniqueId2 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
            final int count = this.getActiveCooldowns(uniqueId2);
            if (count >= config.getScrolls().getMaxConcurrentCooldowns()) {
                player.sendMessage((ComponentLike)config.getScrolls().getConcurrentCooldownMessage());
                return false;
            }
            final UUID uniqueId3 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId3, "getUniqueId(...)");
            this.addCooldown(uniqueId3, config.getScrolls().getSpiritSovoliki().getCooldown());
            final AttackerModifier data = (AttackerModifier)attackModifierService.getModifiers().computeIfAbsent((Object)player.getUniqueId(), (Function)SPIRIT_SOVOLIKI::onClick$lambda$0);
            data.setSpiritSovoliki((DamageHandler)new ScrollItemType$SPIRIT_SOVOLIKI$onClick.ScrollItemType$SPIRIT_SOVOLIKI$onClick$1(config, player, plugin, this));
            player.sendMessage((ComponentLike)config.getScrolls().getSpiritSovoliki().getActivatedMessage());
            return true;
        }
        
        @Override
        public boolean onEntityClick(@NotNull final Player player, @NotNull final LivingEntity entity, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)entity, "entity");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            return false;
        }
        
        @NotNull
        @Override
        public ItemStack createItem(@NotNull final Configuration config, final int itemAmount, @NotNull final Server server) {
            Intrinsics.checkNotNullParameter((Object)config, "config");
            Intrinsics.checkNotNullParameter((Object)server, "server");
            final ItemBuilder.Companion this_$iv = ItemBuilder.Companion;
            final int $i$f$build = 0;
            final ItemBuilder $this$createItem_u24lambda_u242;
            final ItemBuilder itemBuilder = $this$createItem_u24lambda_u242 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
            final int n = 0;
            $this$createItem_u24lambda_u242.import(config.getScrolls().getSpiritSovoliki().getItem());
            $this$createItem_u24lambda_u242.setAmount(itemAmount);
            $this$createItem_u24lambda_u242.setNbtModifier(SPIRIT_SOVOLIKI::createItem$lambda$2$lambda$1);
            return itemBuilder.build();
        }
        
        private static final AttackerModifier onClick$lambda$0(final UUID it) {
            Intrinsics.checkNotNull((Object)it);
            return new AttackerModifier(it, null, null, null, null, null, null, 0L, 254, null);
        }
        
        private static final Unit createItem$lambda$2$lambda$1(final SPIRIT_SOVOLIKI this$0, final ReadWriteItemNBT nbt) {
            Intrinsics.checkNotNullParameter((Object)nbt, "nbt");
            nbt.setString("scroll", this$0.name());
            return Unit.INSTANCE;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000C
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000*\u0001\u0000\b\u00ca\u0001\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J0\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J \u0010\u000f\u001a\u00020\u00102\u0006\u0010
                                                       \u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015""" }, d2 = { "ru/elementcraft/shopgiver/ScrollItemType.BUMI", "Lru/elementcraft/shopgiver/ScrollItemType;", "onClick", "", "player", "Lorg/bukkit/entity/Player;", "plugin", "Lorg/bukkit/plugin/Plugin;", "attackModifierService", "Lru/elementcraft/shopgiver/services/AttackModifierService;", "config", "Lru/elementcraft/shopgiver/configuration/Configuration;", "onEntityClick", "entity", "Lorg/bukkit/entity/LivingEntity;", "createItem", "Lorg/bukkit/inventory/ItemStack;", "itemAmount", "", "server", "Lorg/bukkit/Server;", "element-shop-giver" })
    @SourceDebugExtension({ """
                            SMAP
                            ScrollItemType.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$BUMI
                            + 2 _Collections.kt
                            kotlin/collections/CollectionsKt___CollectionsKt
                            + 3 ItemBuilder.kt
                            ru/elementcraft/commons/paper/ItemBuilder$Companion
                            *L
                            1#1,880:1
                            1863#2,2:881
                            38#3:883
                            *S KotlinDebug
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$BUMI
                            *L
                            577#1:881,2
                            625#1:883
                            *E
                            """ })
    static final class BUMI extends ScrollItemType
    {
        BUMI(final String $enum$name, final int $enum$ordinal) {
            super($enum$name, $enum$ordinal, null);
        }
        
        @Override
        public boolean onClick(@NotNull final Player player, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            final int radius2;
            final int radius = radius2 = 10;
            final Location location = player.getLocation();
            Intrinsics.checkNotNullExpressionValue((Object)location, "getLocation(...)");
            this.playBumiEffect(plugin, radius2, location);
            final List players = player.getWorld().getPlayers();
            Intrinsics.checkNotNullExpressionValue((Object)players, "getPlayers(...)");
            final Iterable $this$forEach$iv = players;
            final int $i$f$forEach = 0;
            for (final Object element$iv : $this$forEach$iv) {
                final Player it = (Player)element$iv;
                final int n = 0;
                if (player != it && player.getLocation().distanceSquared(it.getLocation()) <= radius * radius) {
                    it.removePotionEffect(PotionEffectType.SLOW);
                    it.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, config.getScrolls().getBumi().getDuration() * 20, 5, false, false));
                    it.removePotionEffect(PotionEffectType.BLINDNESS);
                    it.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, config.getScrolls().getBumi().getDuration() * 20, 1, false, false));
                    final Player player2 = it;
                    final ComponentLike componentLike = (ComponentLike)config.getScrolls().getBumiApplyMessage();
                    final String s = "%player%";
                    final String name = player.getName();
                    Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
                    player2.sendMessage(AdventureExtensionsKt.replace(componentLike, s, name));
                }
            }
            Bukkit.getScheduler().runTaskLater(plugin, BUMI::onClick$lambda$1, (long)(config.getScrolls().getBumi().getDuration() * 20));
            player.sendMessage((ComponentLike)config.getScrolls().getBumi().getActivatedMessage());
            return true;
        }
        
        @Override
        public boolean onEntityClick(@NotNull final Player player, @NotNull final LivingEntity entity, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)entity, "entity");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            return false;
        }
        
        @NotNull
        @Override
        public ItemStack createItem(@NotNull final Configuration config, final int itemAmount, @NotNull final Server server) {
            Intrinsics.checkNotNullParameter((Object)config, "config");
            Intrinsics.checkNotNullParameter((Object)server, "server");
            final ItemBuilder.Companion this_$iv = ItemBuilder.Companion;
            final int $i$f$build = 0;
            final ItemBuilder $this$createItem_u24lambda_u243;
            final ItemBuilder itemBuilder = $this$createItem_u24lambda_u243 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
            final int n = 0;
            $this$createItem_u24lambda_u243.import(config.getScrolls().getBumi().getItem());
            $this$createItem_u24lambda_u243.setAmount(itemAmount);
            $this$createItem_u24lambda_u243.setNbtModifier(BUMI::createItem$lambda$3$lambda$2);
            return itemBuilder.build();
        }
        
        private static final void onClick$lambda$1(final Player $player, final Configuration $config) {
            $player.sendMessage((ComponentLike)$config.getScrolls().getBumi().getDurationEndMessage());
        }
        
        private static final Unit createItem$lambda$3$lambda$2(final BUMI this$0, final ReadWriteItemNBT nbt) {
            Intrinsics.checkNotNullParameter((Object)nbt, "nbt");
            nbt.setString("scroll", this$0.name());
            return Unit.INSTANCE;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000C
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000*\u0001\u0000\b\u00ca\u0001\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J0\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J \u0010\u000f\u001a\u00020\u00102\u0006\u0010
                                                       \u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015""" }, d2 = { "ru/elementcraft/shopgiver/ScrollItemType.AANG", "Lru/elementcraft/shopgiver/ScrollItemType;", "onClick", "", "player", "Lorg/bukkit/entity/Player;", "plugin", "Lorg/bukkit/plugin/Plugin;", "attackModifierService", "Lru/elementcraft/shopgiver/services/AttackModifierService;", "config", "Lru/elementcraft/shopgiver/configuration/Configuration;", "onEntityClick", "entity", "Lorg/bukkit/entity/LivingEntity;", "createItem", "Lorg/bukkit/inventory/ItemStack;", "itemAmount", "", "server", "Lorg/bukkit/Server;", "element-shop-giver" })
    @SourceDebugExtension({ """
                            SMAP
                            ScrollItemType.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$AANG
                            + 2 ItemBuilder.kt
                            ru/elementcraft/commons/paper/ItemBuilder$Companion
                            *L
                            1#1,880:1
                            38#2:881
                            *S KotlinDebug
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$AANG
                            *L
                            677#1:881
                            *E
                            """ })
    static final class AANG extends ScrollItemType
    {
        AANG(final String $enum$name, final int $enum$ordinal) {
            super($enum$name, $enum$ordinal, null);
        }
        
        @Override
        public boolean onClick(@NotNull final Player player, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            final UUID uniqueId = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            final long time = this.getCooldown(uniqueId);
            if (time > 0L) {
                player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)config.getScrolls().getAang().getCooldownMessage(), "%time%", "" + time));
                return false;
            }
            final UUID uniqueId2 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
            final int count = this.getActiveCooldowns(uniqueId2);
            if (count >= config.getScrolls().getMaxConcurrentCooldowns()) {
                player.sendMessage((ComponentLike)config.getScrolls().getConcurrentCooldownMessage());
                return false;
            }
            final UUID uniqueId3 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId3, "getUniqueId(...)");
            this.addCooldown(uniqueId3, config.getScrolls().getAang().getCooldown());
            final AttackerModifier data = (AttackerModifier)attackModifierService.getModifiers().computeIfAbsent((Object)player.getUniqueId(), (Function)AANG::onClick$lambda$0);
            data.setInstantDamage(8);
            player.sendMessage((ComponentLike)config.getScrolls().getAang().getActivatedMessage());
            return true;
        }
        
        @Override
        public boolean onEntityClick(@NotNull final Player player, @NotNull final LivingEntity entity, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)entity, "entity");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            return false;
        }
        
        @NotNull
        @Override
        public ItemStack createItem(@NotNull final Configuration config, final int itemAmount, @NotNull final Server server) {
            Intrinsics.checkNotNullParameter((Object)config, "config");
            Intrinsics.checkNotNullParameter((Object)server, "server");
            final ItemBuilder.Companion this_$iv = ItemBuilder.Companion;
            final int $i$f$build = 0;
            final ItemBuilder $this$createItem_u24lambda_u242;
            final ItemBuilder itemBuilder = $this$createItem_u24lambda_u242 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
            final int n = 0;
            $this$createItem_u24lambda_u242.import(config.getScrolls().getAang().getItem());
            $this$createItem_u24lambda_u242.setAmount(itemAmount);
            $this$createItem_u24lambda_u242.setNbtModifier(AANG::createItem$lambda$2$lambda$1);
            return itemBuilder.build();
        }
        
        private static final AttackerModifier onClick$lambda$0(final UUID it) {
            Intrinsics.checkNotNull((Object)it);
            return new AttackerModifier(it, null, null, null, null, null, null, 0L, 254, null);
        }
        
        private static final Unit createItem$lambda$2$lambda$1(final AANG this$0, final ReadWriteItemNBT nbt) {
            Intrinsics.checkNotNullParameter((Object)nbt, "nbt");
            nbt.setString("scroll", this$0.name());
            return Unit.INSTANCE;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000C
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000*\u0001\u0000\b\u00ca\u0001\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J0\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J \u0010\u000f\u001a\u00020\u00102\u0006\u0010
                                                       \u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015""" }, d2 = { "ru/elementcraft/shopgiver/ScrollItemType.CRYSTAL_PRISON", "Lru/elementcraft/shopgiver/ScrollItemType;", "onClick", "", "player", "Lorg/bukkit/entity/Player;", "plugin", "Lorg/bukkit/plugin/Plugin;", "attackModifierService", "Lru/elementcraft/shopgiver/services/AttackModifierService;", "config", "Lru/elementcraft/shopgiver/configuration/Configuration;", "onEntityClick", "entity", "Lorg/bukkit/entity/LivingEntity;", "createItem", "Lorg/bukkit/inventory/ItemStack;", "itemAmount", "", "server", "Lorg/bukkit/Server;", "element-shop-giver" })
    @SourceDebugExtension({ """
                            SMAP
                            ScrollItemType.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$CRYSTAL_PRISON
                            + 2 ItemBuilder.kt
                            ru/elementcraft/commons/paper/ItemBuilder$Companion
                            *L
                            1#1,880:1
                            38#2:881
                            *S KotlinDebug
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$CRYSTAL_PRISON
                            *L
                            725#1:881
                            *E
                            """ })
    static final class CRYSTAL_PRISON extends ScrollItemType
    {
        CRYSTAL_PRISON(final String $enum$name, final int $enum$ordinal) {
            super($enum$name, $enum$ordinal, null);
        }
        
        @Override
        public boolean onClick(@NotNull final Player player, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            return false;
        }
        
        @Override
        public boolean onEntityClick(@NotNull final Player player, @NotNull final LivingEntity entity, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)entity, "entity");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            final UUID uniqueId = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            final long time = this.getCooldown(uniqueId);
            if (time > 0L) {
                player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)config.getScrolls().getCrystalPrison().getCooldownMessage(), "%time%", "" + time));
                return false;
            }
            final UUID uniqueId2 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
            final int count = this.getActiveCooldowns(uniqueId2);
            if (count >= config.getScrolls().getMaxConcurrentCooldowns()) {
                player.sendMessage((ComponentLike)config.getScrolls().getConcurrentCooldownMessage());
                return false;
            }
            final UUID uniqueId3 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId3, "getUniqueId(...)");
            this.addCooldown(uniqueId3, config.getScrolls().getCrystalPrison().getCooldown());
            ExternalAbilityStarter.startAbility("CrystalPrisonAdm", player, entity);
            player.sendMessage((ComponentLike)config.getScrolls().getCrystalPrison().getActivatedMessage());
            return true;
        }
        
        @NotNull
        @Override
        public ItemStack createItem(@NotNull final Configuration config, final int itemAmount, @NotNull final Server server) {
            Intrinsics.checkNotNullParameter((Object)config, "config");
            Intrinsics.checkNotNullParameter((Object)server, "server");
            final ItemBuilder.Companion this_$iv = ItemBuilder.Companion;
            final int $i$f$build = 0;
            final ItemBuilder $this$createItem_u24lambda_u241;
            final ItemBuilder itemBuilder = $this$createItem_u24lambda_u241 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
            final int n = 0;
            $this$createItem_u24lambda_u241.import(config.getScrolls().getCrystalPrison().getItem());
            $this$createItem_u24lambda_u241.setAmount(itemAmount);
            $this$createItem_u24lambda_u241.setNbtModifier(CRYSTAL_PRISON::createItem$lambda$1$lambda$0);
            return itemBuilder.build();
        }
        
        private static final Unit createItem$lambda$1$lambda$0(final CRYSTAL_PRISON this$0, final ReadWriteItemNBT nbt) {
            Intrinsics.checkNotNullParameter((Object)nbt, "nbt");
            nbt.setString("scroll", this$0.name());
            return Unit.INSTANCE;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000C
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000*\u0001\u0000\b\u00ca\u0001\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J0\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0016J \u0010\u000f\u001a\u00020\u00102\u0006\u0010
                                                       \u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015""" }, d2 = { "ru/elementcraft/shopgiver/ScrollItemType.BEND_ENCHANT", "Lru/elementcraft/shopgiver/ScrollItemType;", "onClick", "", "player", "Lorg/bukkit/entity/Player;", "plugin", "Lorg/bukkit/plugin/Plugin;", "attackModifierService", "Lru/elementcraft/shopgiver/services/AttackModifierService;", "config", "Lru/elementcraft/shopgiver/configuration/Configuration;", "onEntityClick", "entity", "Lorg/bukkit/entity/LivingEntity;", "createItem", "Lorg/bukkit/inventory/ItemStack;", "itemAmount", "", "server", "Lorg/bukkit/Server;", "element-shop-giver" })
    @SourceDebugExtension({ """
                            SMAP
                            ScrollItemType.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$BEND_ENCHANT
                            + 2 ItemBuilder.kt
                            ru/elementcraft/commons/paper/ItemBuilder$Companion
                            *L
                            1#1,880:1
                            38#2:881
                            *S KotlinDebug
                            *F
                            + 1 ScrollItemType.kt
                            ru/elementcraft/shopgiver/ScrollItemType$BEND_ENCHANT
                            *L
                            774#1:881
                            *E
                            """ })
    static final class BEND_ENCHANT extends ScrollItemType
    {
        BEND_ENCHANT(final String $enum$name, final int $enum$ordinal) {
            super($enum$name, $enum$ordinal, null);
        }
        
        @Override
        public boolean onClick(@NotNull final Player player, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            final UUID uniqueId = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            final int count = this.getActiveCooldowns(uniqueId);
            if (count >= config.getScrolls().getMaxConcurrentCooldowns()) {
                player.sendMessage((ComponentLike)config.getScrolls().getConcurrentCooldownMessage());
                return false;
            }
            final UUID uniqueId2 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
            this.addCooldown(uniqueId2, config.getScrolls().getCrystalPrison().getCooldown());
            final AttackerModifier data = (AttackerModifier)attackModifierService.getModifiers().computeIfAbsent((Object)player.getUniqueId(), (Function)BEND_ENCHANT::onClick$lambda$0);
            data.setBendEnchantDamageModifier(new DamageModifier(System.currentTimeMillis() + config.getScrolls().getBendEnchant().getDuration() * 1000, 0.15));
            player.sendMessage((ComponentLike)config.getScrolls().getBendEnchant().getActivatedMessage());
            return true;
        }
        
        @Override
        public boolean onEntityClick(@NotNull final Player player, @NotNull final LivingEntity entity, @NotNull final Plugin plugin, @NotNull final AttackModifierService attackModifierService, @NotNull final Configuration config) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)entity, "entity");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            return false;
        }
        
        @NotNull
        @Override
        public ItemStack createItem(@NotNull final Configuration config, final int itemAmount, @NotNull final Server server) {
            Intrinsics.checkNotNullParameter((Object)config, "config");
            Intrinsics.checkNotNullParameter((Object)server, "server");
            final ItemBuilder.Companion this_$iv = ItemBuilder.Companion;
            final int $i$f$build = 0;
            final ItemBuilder $this$createItem_u24lambda_u242;
            final ItemBuilder itemBuilder = $this$createItem_u24lambda_u242 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
            final int n = 0;
            $this$createItem_u24lambda_u242.import(config.getScrolls().getBendEnchant().getItem());
            $this$createItem_u24lambda_u242.setAmount(itemAmount);
            $this$createItem_u24lambda_u242.setNbtModifier(BEND_ENCHANT::createItem$lambda$2$lambda$1);
            return itemBuilder.build();
        }
        
        private static final AttackerModifier onClick$lambda$0(final UUID it) {
            Intrinsics.checkNotNull((Object)it);
            return new AttackerModifier(it, null, null, null, null, null, null, 0L, 254, null);
        }
        
        private static final Unit createItem$lambda$2$lambda$1(final BEND_ENCHANT this$0, final ReadWriteItemNBT nbt) {
            Intrinsics.checkNotNullParameter((Object)nbt, "nbt");
            nbt.setString("scroll", this$0.name());
            return Unit.INSTANCE;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000"
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R2\u0010\u0004\u001a#\u0012\f\u0012
                                                        \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012
                                                        \u0007*\u0004\u0018\u00010\b0\b0\u0005¢\u0006\u0002\b	¢\u0006\b
                                                       \u0000\u001a\u0004\b
                                                       \u0010\u000b¨\u0006\f""" }, d2 = { "Lru/elementcraft/shopgiver/ScrollItemType$Companion;", "", "<init>", "()V", "cooldowns", "Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2ObjectMap;", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "Lru/elementcraft/shopgiver/CooldownPlayer;", "Lorg/jetbrains/annotations/NotNull;", "getCooldowns", "()Lit/unimi/dsi/fastutil/objects/Object2ObjectMap;", "element-shop-giver" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final Object2ObjectMap<UUID, CooldownPlayer> getCooldowns() {
            return (Object2ObjectMap<UUID, CooldownPlayer>)ScrollItemType.access$getCooldowns$cp();
        }
    }
}
