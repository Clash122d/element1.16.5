// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems.data.items;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Location;
import ru.cwcode.cwutils.datetime.TimeFormatter;
import java.time.Duration;
import org.bukkit.plugin.Plugin;
import java.util.Objects;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.entity.Entity;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import ru.cwcode.cwutils.numbers.NumbersUtils;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.locale.Placeholder;
import ru.cwcode.cwutils.items.ItemStackUtils;
import ru.cwcode.tkach.customitems.Utils;
import org.bukkit.event.player.PlayerInteractEvent;
import ru.cwcode.cwutils.event.EventHandler;
import org.bukkit.event.EventPriority;
import com.projectkorra.projectkorra.event.AbilityStartEvent;
import org.bukkit.event.block.Action;
import java.util.Set;
import ru.cwcode.tkach.customitems.data.ParticlesData;
import org.bukkit.plugin.java.JavaPlugin;
import ru.cwcode.tkach.customitems.config.Messages;

public class AntimageItem extends CustomItem
{
    public static final String ANTIMAGE_EFFECT_TAG = "antimage_effect";
    private static Messages messages;
    private static JavaPlugin plugin;
    double range;
    long effectDuration;
    long cooldown;
    ParticlesData particles;
    Set<Action> allowedActions;
    
    public AntimageItem() {
        this.range = 10.0;
        this.effectDuration = 30000L;
        this.cooldown = 60000L;
        this.particles = new ParticlesData();
        this.allowedActions = Set.of(Action.RIGHT_CLICK_AIR, Action.RIGHT_CLICK_BLOCK);
        this.subscribe(AbilityStartEvent.class, EventPriority.HIGHEST, (EventHandler.TemporaryEvent<AbilityStartEvent>)(event -> {
            if (event.isCancelled()) {
                return;
            }
            final Player player = event.getBendingPlayer().getPlayer();
            final Long antimageEffect = (Long)NBT.getPersistentData((Entity)player, readableNBT -> readableNBT.getOrDefault("antimage_effect", (Object)(-1L)));
            if (antimageEffect > System.currentTimeMillis()) {
                AntimageItem.messages.antimageEffectMessage.send((Audience)player, Placeholder.add("cooldown", TimeFormatter.getFormattedTime(Duration.ofMillis(antimageEffect - System.currentTimeMillis()))));
                event.setCancelled(true);
            }
        }));
    }
    
    @Override
    public void handleEvent(final PlayerInteractEvent event) {
        event.setCancelled(true);
        if (!this.allowedActions.contains(event.getAction())) {
            return;
        }
        final Location center = event.getPlayer().getLocation();
        if (!Utils.hasPVP(center)) {
            AntimageItem.messages.cannotUseItemHere.send((Audience)event.getPlayer(), Placeholder.add("item", ItemStackUtils.getDisplayNameWithoutBrackets(event.getItem())));
            return;
        }
        this.getNearbyPlayers(center, this.range, event.getPlayer()).forEach(player -> {
            final double distanceNormalized = NumbersUtils.bound(1.0 - center.distance(player.getLocation()) / this.range, 0.0, 1.0);
            final long cooldown = (long)(this.effectDuration * distanceNormalized);
            final long expiresIn = System.currentTimeMillis() + cooldown;
            NBT.modifyPersistentData((Entity)player, readWriteNBT -> readWriteNBT.setLong("antimage_effect", Long.valueOf(expiresIn)));
            final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(player);
            bendingPlayer.blockChi();
            Bukkit.getScheduler();
            final JavaPlugin plugin = AntimageItem.plugin;
            final Object obj;
            Objects.requireNonNull(obj);
            final BukkitScheduler bukkitScheduler;
            bukkitScheduler.runTaskLater((Plugin)plugin, obj::unblockChi, cooldown / 50L);
            AntimageItem.messages.antimageEffectMessage.send((Audience)player, Placeholder.add("cooldown", TimeFormatter.getFormattedTime(Duration.ofMillis(cooldown))));
            return;
        });
        this.particles.playParticleWave(center.clone().add(0.0, 1.0, 0.0));
        final ItemStack item = event.getItem();
        event.getPlayer().setCooldown(item.getType(), (int)(this.cooldown / 50L));
        item.subtract();
    }
}
