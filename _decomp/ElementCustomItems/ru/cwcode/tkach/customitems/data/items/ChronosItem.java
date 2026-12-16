// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems.data.items;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Location;
import ru.cwcode.cwutils.datetime.TimeFormatter;
import java.time.Duration;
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
import com.projectkorra.projectkorra.event.PlayerCooldownChangeEvent;
import org.bukkit.event.block.Action;
import java.util.Set;
import ru.cwcode.tkach.customitems.data.ParticlesData;
import ru.cwcode.tkach.customitems.config.Messages;

public class ChronosItem extends CustomItem
{
    public static final String CHRONOS_EFFECT_TAG = "chronos_effect";
    private static Messages messages;
    double range;
    double cooldownModifier;
    long effectDuration;
    long cooldown;
    ParticlesData particles;
    Set<Action> allowedActions;
    
    public ChronosItem() {
        this.range = 10.0;
        this.cooldownModifier = 2.0;
        this.effectDuration = 30000L;
        this.cooldown = 60000L;
        this.particles = new ParticlesData();
        this.allowedActions = Set.of(Action.RIGHT_CLICK_AIR, Action.RIGHT_CLICK_BLOCK);
        this.subscribe(PlayerCooldownChangeEvent.class, EventPriority.HIGHEST, (EventHandler.TemporaryEvent<PlayerCooldownChangeEvent>)(event -> {
            if (event.isCancelled()) {
                return;
            }
            if (event.getResult() != PlayerCooldownChangeEvent.Result.ADDED) {
                return;
            }
            final Player player = event.getPlayer();
            final Long chronosEffect = (Long)NBT.getPersistentData((Entity)player, readableNBT -> readableNBT.getOrDefault("chronos_effect", (Object)(-1L)));
            if (chronosEffect > System.currentTimeMillis()) {
                event.setCooldown((long)(event.getCooldown() * this.cooldownModifier));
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
            ChronosItem.messages.cannotUseItemHere.send((Audience)event.getPlayer(), Placeholder.add("item", ItemStackUtils.getDisplayNameWithoutBrackets(event.getItem())));
            return;
        }
        this.getNearbyPlayers(center, this.range, event.getPlayer()).forEach(player -> {
            final double distanceNormalized = NumbersUtils.bound(1.0 - center.distance(player.getLocation()) / this.range, 0.0, 1.0);
            final long cooldown = (long)(this.effectDuration * distanceNormalized);
            final long expiresIn = System.currentTimeMillis() + cooldown;
            NBT.modifyPersistentData((Entity)player, readWriteNBT -> readWriteNBT.setLong("chronos_effect", Long.valueOf(expiresIn)));
            ChronosItem.messages.chronosEffectMessage.send((Audience)player, Placeholder.add("cooldown", TimeFormatter.getFormattedTime(Duration.ofMillis(cooldown))));
            return;
        });
        this.particles.playParticleWave(center.clone().add(0.0, 1.0, 0.0));
        final ItemStack item = event.getItem();
        event.getPlayer().setCooldown(item.getType(), (int)(this.cooldown / 50L));
        item.subtract();
    }
}
