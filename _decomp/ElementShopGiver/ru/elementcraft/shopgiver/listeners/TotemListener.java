// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver.listeners;

import kotlin.text.StringsKt;
import com.projectkorra.projectkorra.BendingPlayer;
import ru.elementcraft.shopgiver.configuration.totems.TotemConfig;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableItemNBT;
import me.frep.vulcan.api.event.VulcanFlagEvent;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityResurrectEvent;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.event.AbilityDamageEntityEvent;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.event.inventory.FurnaceSmeltEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.Material;
import org.bukkit.event.inventory.FurnaceBurnEvent;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.shopgiver.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import org.bukkit.event.Listener;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000@
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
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
                                                   \u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010	\u001a\u00020
                                                   H\u0007J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010	\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010	\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010	\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010	\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010	\u001a\u00020\u0014H\u0007R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0015""" }, d2 = { "Lru/elementcraft/shopgiver/listeners/TotemListener;", "Lorg/bukkit/event/Listener;", "config", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/shopgiver/configuration/Configuration;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "onFurnaceBurnEvent", "", "e", "Lorg/bukkit/event/inventory/FurnaceBurnEvent;", "onFurnaceSmeltEvent", "Lorg/bukkit/event/inventory/FurnaceSmeltEvent;", "onPrepareAnvilEvent", "Lorg/bukkit/event/inventory/PrepareAnvilEvent;", "onAbilityDamageEvent", "Lcom/projectkorra/projectkorra/event/AbilityDamageEntityEvent;", "onEntityResurrectEvent", "Lorg/bukkit/event/entity/EntityResurrectEvent;", "onVulcanFlagEvent", "Lme/frep/vulcan/api/event/VulcanFlagEvent;", "element-shop-giver" })
@SourceDebugExtension({ """
                        SMAP
                        TotemListener.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 TotemListener.kt
                        ru/elementcraft/shopgiver/listeners/TotemListener
                        + 2 _Arrays.kt
                        kotlin/collections/ArraysKt___ArraysKt
                        *L
                        1#1,176:1
                        13402#2,2:177
                        *S KotlinDebug
                        *F
                        + 1 TotemListener.kt
                        ru/elementcraft/shopgiver/listeners/TotemListener
                        *L
                        66#1:177,2
                        *E
                        """ })
public final class TotemListener implements Listener
{
    @NotNull
    private final ConfigurationProvider<Configuration> config;
    
    @Inject
    public TotemListener(@NotNull final ConfigurationProvider<Configuration> config) {
        Intrinsics.checkNotNullParameter((Object)config, "config");
        this.config = config;
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onFurnaceBurnEvent(@NotNull final FurnaceBurnEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        final ItemStack fuel = e.getFuel();
        Intrinsics.checkNotNullExpressionValue((Object)fuel, "getFuel(...)");
        final ItemStack item = fuel;
        if (item.getType() == Material.AIR) {
            return;
        }
        NBT.get(item, TotemListener::onFurnaceBurnEvent$lambda$0);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onFurnaceSmeltEvent(@NotNull final FurnaceSmeltEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        final ItemStack result = e.getResult();
        Intrinsics.checkNotNullExpressionValue((Object)result, "getResult(...)");
        final ItemStack item = result;
        if (item.getType() == Material.AIR) {
            return;
        }
        NBT.get(item, TotemListener::onFurnaceSmeltEvent$lambda$1);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onPrepareAnvilEvent(@NotNull final PrepareAnvilEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        final ItemStack[] storageContents = e.getInventory().getStorageContents();
        Intrinsics.checkNotNullExpressionValue((Object)storageContents, "getStorageContents(...)");
        final Object[] $this$forEach$iv = storageContents;
        final int $i$f$forEach = 0;
        for (int i = 0; i < $this$forEach$iv.length; ++i) {
            final Object element$iv = $this$forEach$iv[i];
            final ItemStack itemStack = (ItemStack)element$iv;
            final int n = 0;
            if (itemStack != null) {
                if (itemStack.getType() != Material.AIR) {
                    NBT.get(itemStack, TotemListener::onPrepareAnvilEvent$lambda$3$lambda$2);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onAbilityDamageEvent(@NotNull final AbilityDamageEntityEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        final Player damager = e.getSource();
        if (damager != null) {
            final ItemStack itemInOffHand = damager.getInventory().getItemInOffHand();
            Intrinsics.checkNotNullExpressionValue((Object)itemInOffHand, "getItemInOffHand(...)");
            final ItemStack item = itemInOffHand;
            if (item.getType() != Material.AIR) {
                NBT.get(item, TotemListener::onAbilityDamageEvent$lambda$4);
            }
        }
        if (!(e.getEntity() instanceof Player)) {
            return;
        }
        final Entity entity = e.getEntity();
        Intrinsics.checkNotNull((Object)entity, "null cannot be cast to non-null type org.bukkit.entity.Player");
        final Player victim = (Player)entity;
        final ItemStack itemInOffHand2 = victim.getInventory().getItemInOffHand();
        Intrinsics.checkNotNullExpressionValue((Object)itemInOffHand2, "getItemInOffHand(...)");
        final ItemStack item2 = itemInOffHand2;
        if (item2.getType() != Material.AIR) {
            NBT.get(item2, TotemListener::onAbilityDamageEvent$lambda$5);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onEntityResurrectEvent(@NotNull final EntityResurrectEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        if (!(e.getEntity() instanceof Player)) {
            return;
        }
        final LivingEntity entity = e.getEntity();
        Intrinsics.checkNotNull((Object)entity, "null cannot be cast to non-null type org.bukkit.entity.Player");
        final Player player = (Player)entity;
        final ItemStack itemInOffHand = player.getInventory().getItemInOffHand();
        Intrinsics.checkNotNullExpressionValue((Object)itemInOffHand, "getItemInOffHand(...)");
        final ItemStack item = itemInOffHand;
        if (item.getType() != Material.AIR) {
            NBT.get(item, TotemListener::onEntityResurrectEvent$lambda$6);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onVulcanFlagEvent(@NotNull final VulcanFlagEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        final String check = e.getCheck().getName();
        final Player player = e.getPlayer();
        final ItemStack itemInOffHand = player.getInventory().getItemInOffHand();
        Intrinsics.checkNotNullExpressionValue((Object)itemInOffHand, "getItemInOffHand(...)");
        final ItemStack item = itemInOffHand;
        if (item.getType() != Material.AIR) {
            NBT.get(item, TotemListener::onVulcanFlagEvent$lambda$7);
        }
    }
    
    private static final void onFurnaceBurnEvent$lambda$0(final TotemListener this$0, final FurnaceBurnEvent $e, final ReadableItemNBT it) {
        final String totem = it.getString("totem");
        if (totem == null || totem.length() == 0) {
            return;
        }
        if (((Configuration)this$0.config.get()).getTotems().getTotems().get(totem) == null) {
            return;
        }
        $e.setCancelled(true);
    }
    
    private static final void onFurnaceSmeltEvent$lambda$1(final TotemListener this$0, final FurnaceSmeltEvent $e, final ReadableItemNBT it) {
        final String totem = it.getString("totem");
        if (totem == null || totem.length() == 0) {
            return;
        }
        if (((Configuration)this$0.config.get()).getTotems().getTotems().get(totem) == null) {
            return;
        }
        $e.setCancelled(true);
    }
    
    private static final void onPrepareAnvilEvent$lambda$3$lambda$2(final TotemListener this$0, final PrepareAnvilEvent $e, final ReadableItemNBT it) {
        final String totem = it.getString("totem");
        if (totem == null || totem.length() == 0) {
            return;
        }
        if (((Configuration)this$0.config.get()).getTotems().getTotems().get(totem) == null) {
            return;
        }
        $e.setResult((ItemStack)null);
    }
    
    private static final void onAbilityDamageEvent$lambda$4(final TotemListener this$0, final AbilityDamageEntityEvent $e, final ReadableItemNBT it) {
        final String totem = it.getString("totem");
        if (totem == null || totem.length() == 0) {
            return;
        }
        final TotemConfig totemConfig2 = ((Configuration)this$0.config.get()).getTotems().getTotems().get(totem);
        if (totemConfig2 == null) {
            return;
        }
        final TotemConfig totemConfig = totemConfig2;
        if (totemConfig.getAbilityDamage() != 0.0) {
            $e.setDamage($e.getDamage() * totemConfig.getAbilityDamage());
        }
    }
    
    private static final void onAbilityDamageEvent$lambda$5(final TotemListener this$0, final AbilityDamageEntityEvent $e, final ReadableItemNBT it) {
        final String totem = it.getString("totem");
        if (totem == null || totem.length() == 0) {
            return;
        }
        final TotemConfig totemConfig2 = ((Configuration)this$0.config.get()).getTotems().getTotems().get(totem);
        if (totemConfig2 == null) {
            return;
        }
        final TotemConfig totemConfig = totemConfig2;
        if (totemConfig.getIgnoreArmorPercent() != 0.0) {
            $e.setIgnoreArmorPercent($e.getIgnoreArmorPercent() + totemConfig.getIgnoreArmorPercent());
        }
    }
    
    private static final void onEntityResurrectEvent$lambda$6(final Player $player, final ReadableItemNBT it) {
        final String totem = it.getString("totem");
        if (totem == null || totem.length() == 0) {
            return;
        }
        final BendingPlayer bendingPlayer2;
        final BendingPlayer bendingPlayer = bendingPlayer2 = BendingPlayer.getBendingPlayer($player.getUniqueId());
        if (bendingPlayer2 != null) {
            bendingPlayer2.removeAllPossibleControls(3);
        }
    }
    
    private static final void onVulcanFlagEvent$lambda$7(final TotemListener this$0, final String $check, final VulcanFlagEvent $e, final ReadableItemNBT it) {
        final String totem = it.getString("totem");
        if (totem == null || totem.length() == 0) {
            return;
        }
        final TotemConfig totemConfig2 = ((Configuration)this$0.config.get()).getTotems().getTotems().get(totem);
        if (totemConfig2 == null) {
            return;
        }
        final TotemConfig totemConfig = totemConfig2;
        if (totemConfig.getMovementSpeed() == 0.0) {
            return;
        }
        if (StringsKt.equals($check, "speed", true)) {
            $e.setCancelled(true);
        }
    }
}
