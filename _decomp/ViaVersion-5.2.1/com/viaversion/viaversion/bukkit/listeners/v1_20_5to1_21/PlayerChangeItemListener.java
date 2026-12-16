// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.bukkit.listeners.v1_20_5to1_21;

import com.viaversion.viaversion.protocols.v1_20_5to1_21.storage.EfficiencyAttributeStorage;
import com.viaversion.viaversion.api.connection.UserConnection;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerItemHeldEvent;
import com.viaversion.viaversion.api.protocol.Protocol;
import org.bukkit.plugin.Plugin;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.Protocol1_20_5To1_21;
import com.viaversion.viaversion.ViaVersionPlugin;
import org.bukkit.enchantments.Enchantment;
import com.viaversion.viaversion.bukkit.listeners.ViaBukkitListener;

public class PlayerChangeItemListener extends ViaBukkitListener
{
    protected final Enchantment efficiency;
    protected final Enchantment aquaAffinity;
    protected final Enchantment depthStrider;
    protected final Enchantment soulSpeed;
    protected final Enchantment swiftSneak;
    
    public PlayerChangeItemListener(final ViaVersionPlugin plugin) {
        super((Plugin)plugin, Protocol1_20_5To1_21.class);
        this.efficiency = this.getByName("efficiency", "DIG_SPEED");
        this.aquaAffinity = this.getByName("aqua_affinity", "WATER_WORKER");
        this.depthStrider = this.getByName("depth_strider", "DEPTH_STRIDER");
        this.soulSpeed = this.getByName("soul_speed", "SOUL_SPEED");
        this.swiftSneak = this.getByName("swift_sneak", "SWIFT_SNEAK");
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerItemHeld(final PlayerItemHeldEvent event) {
        final Player player = event.getPlayer();
        final ItemStack item = player.getInventory().getItem(event.getNewSlot());
        this.sendAttributeUpdate(player, item, Slot.HAND);
    }
    
    protected EfficiencyAttributeStorage getEfficiencyStorage(final UserConnection connection) {
        return (connection != null) ? connection.get(EfficiencyAttributeStorage.class) : null;
    }
    
    void sendAttributeUpdate(final Player player, final ItemStack item, final Slot slot) {
        final UserConnection connection = this.getUserConnection(player);
        final EfficiencyAttributeStorage storage = this.getEfficiencyStorage(connection);
        if (storage == null) {
            return;
        }
        EfficiencyAttributeStorage.ActiveEnchants enchants = storage.activeEnchants();
        enchants = switch (slot) {
            default -> throw new IncompatibleClassChangeError();
            case HAND -> enchants.efficiency((item != null) ? item.getEnchantmentLevel(this.efficiency) : 0);
            case HELMET -> enchants.aquaAffinity((item != null) ? item.getEnchantmentLevel(this.aquaAffinity) : 0);
            case LEGGINGS -> enchants.swiftSneak((item != null && this.swiftSneak != null) ? item.getEnchantmentLevel(this.swiftSneak) : 0);
            case BOOTS -> enchants.depthStrider((item != null && this.depthStrider != null) ? item.getEnchantmentLevel(this.depthStrider) : 0);
        };
        storage.setEnchants(player.getEntityId(), connection, enchants);
    }
    
    private Enchantment getByName(final String newName, final String oldName) {
        final Enchantment enchantment = Enchantment.getByName(newName);
        if (enchantment == null) {
            return Enchantment.getByName(oldName);
        }
        return enchantment;
    }
    
    enum Slot
    {
        HAND, 
        BOOTS, 
        LEGGINGS, 
        HELMET;
    }
}
