// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.custom;

import wgextender.features.flags.OldPVPNoBowFlag;
import org.bukkit.Material;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.entity.Entity;
import java.util.logging.Level;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Function;
import java.util.Map;
import wgextender.features.flags.OldPVPNoShieldBlockFlag;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.attribute.AttributeInstance;
import java.util.Iterator;
import org.bukkit.attribute.Attribute;
import com.sk89q.worldguard.protection.flags.BooleanFlag;
import wgextender.utils.WGRegionUtils;
import wgextender.features.flags.OldPVPAttackSpeedFlag;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import wgextender.WGExtender;
import org.bukkit.Bukkit;
import wgextender.utils.ReflectionUtils;
import org.bukkit.event.entity.EntityDamageEvent;
import java.lang.reflect.Field;
import java.util.UUID;
import java.util.HashMap;
import org.bukkit.event.Listener;

public class OldPVPFlagsHandler implements Listener
{
    protected final HashMap<UUID, Double> oldValues;
    protected Field functionsField;
    
    public OldPVPFlagsHandler() {
        this.oldValues = new HashMap<UUID, Double>();
    }
    
    public void start() {
        this.functionsField = ReflectionUtils.getField(EntityDamageEvent.class, "modifierFunctions");
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)WGExtender.getInstance());
        Bukkit.getScheduler().scheduleSyncRepeatingTask((Plugin)WGExtender.getInstance(), () -> {
            Bukkit.getOnlinePlayers().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Player player = iterator.next();
                if (WGRegionUtils.isFlagTrue(player.getLocation(), OldPVPAttackSpeedFlag.getInstance())) {
                    if (!this.oldValues.containsKey(player.getUniqueId())) {
                        final AttributeInstance attribute = player.getAttribute(Attribute.GENERIC_ATTACK_SPEED);
                        this.oldValues.put(player.getUniqueId(), attribute.getBaseValue());
                        attribute.setBaseValue(16.0);
                    }
                    else {
                        continue;
                    }
                }
                else {
                    this.reset(player);
                }
            }
        }, 0L, 1L);
    }
    
    public void stop() {
        for (final Player player : Bukkit.getOnlinePlayers()) {
            this.reset(player);
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onQuit(final PlayerQuitEvent event) {
        this.reset(event.getPlayer());
    }
    
    private void reset(final Player player) {
        final Double oldValue = this.oldValues.remove(player.getUniqueId());
        if (oldValue != null) {
            player.getAttribute(Attribute.GENERIC_ATTACK_SPEED).setBaseValue((double)oldValue);
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onEntityDamageByEntity(final EntityDamageByEntityEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof final Player player) {
            if (player.isBlocking() && WGRegionUtils.isFlagTrue(entity.getLocation(), OldPVPNoShieldBlockFlag.getInstance())) {
                try {
                    final Map<EntityDamageEvent.DamageModifier, Function<Double, Double>> func = (Map<EntityDamageEvent.DamageModifier, Function<Double, Double>>)this.functionsField.get(event);
                    double damage = event.getDamage() + event.getDamage(EntityDamageEvent.DamageModifier.HARD_HAT);
                    event.setDamage(EntityDamageEvent.DamageModifier.BLOCKING, 0.0);
                    final double armorModifier = (double)func.get(EntityDamageEvent.DamageModifier.ARMOR).apply((Object)damage);
                    event.setDamage(EntityDamageEvent.DamageModifier.ARMOR, armorModifier);
                    damage += armorModifier;
                    final double resModifier = (double)func.get(EntityDamageEvent.DamageModifier.RESISTANCE).apply((Object)damage);
                    event.setDamage(EntityDamageEvent.DamageModifier.RESISTANCE, resModifier);
                    damage += resModifier;
                    final double magicModifier = (double)func.get(EntityDamageEvent.DamageModifier.MAGIC).apply((Object)damage);
                    event.setDamage(EntityDamageEvent.DamageModifier.MAGIC, magicModifier);
                    damage += magicModifier;
                    final double absorbtionModifier = (double)func.get(EntityDamageEvent.DamageModifier.ABSORPTION).apply((Object)damage);
                    event.setDamage(EntityDamageEvent.DamageModifier.ABSORPTION, absorbtionModifier);
                }
                catch (final IllegalArgumentException | IllegalAccessException e) {
                    WGExtender.getInstance().getLogger().log(Level.SEVERE, "Unable to recalculate blocking damage", e);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onInteract(final PlayerInteractEvent event) {
        if (event.getHand() == EquipmentSlot.OFF_HAND && event.getPlayer().getInventory().getItemInOffHand().getType() == Material.BOW && WGRegionUtils.isFlagTrue(event.getPlayer().getLocation(), OldPVPNoBowFlag.getInstance())) {
            event.setCancelled(true);
        }
    }
}
