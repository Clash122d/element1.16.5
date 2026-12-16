// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver.tasks;

import com.projectkorra.projectkorra.util.CooldownModifier;
import com.projectkorra.projectkorra.BendingPlayer;
import ru.elementcraft.shopgiver.configuration.totems.TotemConfig;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableItemNBT;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.shopgiver.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import org.bukkit.scheduler.BukkitRunnable;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001c
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006	""" }, d2 = { "Lru/elementcraft/shopgiver/tasks/TotemUpdateTask;", "Lorg/bukkit/scheduler/BukkitRunnable;", "config", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/shopgiver/configuration/Configuration;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "run", "", "element-shop-giver" })
@SourceDebugExtension({ """
                        SMAP
                        TotemUpdateTask.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 TotemUpdateTask.kt
                        ru/elementcraft/shopgiver/tasks/TotemUpdateTask
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,47:1
                        1863#2,2:48
                        *S KotlinDebug
                        *F
                        + 1 TotemUpdateTask.kt
                        ru/elementcraft/shopgiver/tasks/TotemUpdateTask
                        *L
                        19#1:48,2
                        *E
                        """ })
public final class TotemUpdateTask extends BukkitRunnable
{
    @NotNull
    private final ConfigurationProvider<Configuration> config;
    
    @Inject
    public TotemUpdateTask(@NotNull final ConfigurationProvider<Configuration> config) {
        Intrinsics.checkNotNullParameter((Object)config, "config");
        this.config = config;
    }
    
    public void run() {
        final Configuration config = (Configuration)this.config.get();
        final Collection onlinePlayers = Bukkit.getOnlinePlayers();
        Intrinsics.checkNotNullExpressionValue((Object)onlinePlayers, "getOnlinePlayers(...)");
        final Iterable $this$forEach$iv = onlinePlayers;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Player player = (Player)element$iv;
            final int n = 0;
            final ItemStack itemInOffHand = player.getInventory().getItemInOffHand();
            Intrinsics.checkNotNullExpressionValue((Object)itemInOffHand, "getItemInOffHand(...)");
            final ItemStack item = itemInOffHand;
            if (item != null && item.getType() != Material.AIR) {
                NBT.get(item, TotemUpdateTask::run$lambda$1$lambda$0);
            }
        }
    }
    
    private static final void run$lambda$1$lambda$0(final Configuration $config, final Player $player, final ReadableItemNBT it) {
        final String totem = it.getString("totem");
        if (totem == null || totem.length() == 0) {
            return;
        }
        final TotemConfig totemConfig2 = $config.getTotems().getTotems().get(totem);
        if (totemConfig2 == null) {
            return;
        }
        final TotemConfig totemConfig = totemConfig2;
        final BendingPlayer bendingPlayer2 = BendingPlayer.getBendingPlayer($player.getUniqueId());
        if (bendingPlayer2 == null) {
            return;
        }
        final BendingPlayer bendingPlayer = bendingPlayer2;
        final double cooldown = totemConfig.getAbilityCooldown();
        if (cooldown != 0.0) {
            bendingPlayer.addCooldownModifier(new CooldownModifier("totem_cooldown", System.currentTimeMillis() + 1500, cooldown));
        }
    }
}
