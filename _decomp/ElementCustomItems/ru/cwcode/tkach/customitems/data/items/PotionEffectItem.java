// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems.data.items;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Location;
import java.util.Collection;
import ru.cwcode.cwutils.numbers.NumbersUtils;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.locale.Placeholder;
import ru.cwcode.cwutils.items.ItemStackUtils;
import ru.cwcode.tkach.customitems.Utils;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.event.block.Action;
import java.util.Set;
import ru.cwcode.tkach.customitems.data.ParticlesData;
import org.bukkit.potion.PotionEffect;
import java.util.List;
import ru.cwcode.tkach.customitems.config.Messages;

public class PotionEffectItem extends CustomItem
{
    private static Messages messages;
    double range;
    long cooldown;
    List<PotionEffect> effects;
    ParticlesData particles;
    Set<Action> allowedActions;
    
    public PotionEffectItem() {
        this.range = 10.0;
        this.cooldown = 60000L;
        this.effects = List.of(new PotionEffect(PotionEffectType.BLINDNESS, 10, 10));
        this.particles = new ParticlesData();
        this.allowedActions = Set.of(Action.RIGHT_CLICK_AIR, Action.RIGHT_CLICK_BLOCK);
    }
    
    @Override
    public void handleEvent(final PlayerInteractEvent event) {
        event.setCancelled(true);
        if (!this.allowedActions.contains(event.getAction())) {
            return;
        }
        final Location center = event.getPlayer().getLocation();
        if (!Utils.hasPVP(center)) {
            PotionEffectItem.messages.cannotUseItemHere.send((Audience)event.getPlayer(), Placeholder.add("item", ItemStackUtils.getDisplayNameWithoutBrackets(event.getItem())));
            return;
        }
        this.getNearbyPlayers(center, this.range, event.getPlayer()).forEach(player -> {
            final double distanceNormalized = NumbersUtils.bound(1.0 - center.distance(player.getLocation()) / this.range, 0.0, 1.0);
            player.addPotionEffects((Collection)this.effects.stream().map(potionEffect -> potionEffect.withDuration((int)(potionEffect.getDuration() * distanceNormalized))).toList());
            return;
        });
        this.particles.playParticleWave(center.clone().add(0.0, 1.0, 0.0));
        final ItemStack item = event.getItem();
        event.getPlayer().setCooldown(item.getType(), (int)(this.cooldown / 50L));
        item.subtract();
    }
}
