// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems.data.items;

import org.bukkit.inventory.ItemStack;
import org.bukkit.Location;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.block.Action;
import java.util.Set;
import ru.cwcode.tkach.customitems.data.ParticlesData;

public class MendingItem extends CustomItem
{
    long cooldown;
    ParticlesData particles;
    Set<Action> allowedActions;
    
    public MendingItem() {
        this.cooldown = 60000L;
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
        for (final ItemStack armor : event.getPlayer().getEquipment().getArmorContents()) {
            if (armor.getEnchantLevel(Enchantment.MENDING) > 0) {
                final ItemMeta itemMeta = armor.getItemMeta();
                if (itemMeta instanceof final Damageable damageable) {
                    damageable.setDamage(0);
                    armor.setItemMeta((ItemMeta)damageable);
                }
            }
        }
        this.particles.playParticleWave(center.clone().add(0.0, 1.0, 0.0));
        final ItemStack item = event.getItem();
        event.getPlayer().setCooldown(item.getType(), (int)(this.cooldown / 50L));
        item.subtract();
    }
}
