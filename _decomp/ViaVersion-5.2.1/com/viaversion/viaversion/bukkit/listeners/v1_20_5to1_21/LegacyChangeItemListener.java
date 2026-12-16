// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.bukkit.listeners.v1_20_5to1_21;

import org.bukkit.inventory.PlayerInventory;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.storage.EfficiencyAttributeStorage;
import com.viaversion.viaversion.api.connection.UserConnection;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockDamageEvent;
import com.viaversion.viaversion.ViaVersionPlugin;

public class LegacyChangeItemListener extends PlayerChangeItemListener
{
    public LegacyChangeItemListener(final ViaVersionPlugin plugin) {
        super(plugin);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBlockDamageEvent(final BlockDamageEvent event) {
        final Player player = event.getPlayer();
        final ItemStack item = event.getItemInHand();
        this.sendAttributeUpdate(player, item, Slot.HAND);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onInventoryClose(final InventoryCloseEvent event) {
        final HumanEntity player2 = event.getPlayer();
        if (player2 instanceof final Player player) {
            if (event.getInventory().getType() == InventoryType.CRAFTING || event.getInventory().getType() == InventoryType.PLAYER) {
                this.sendArmorUpdate(player);
            }
        }
    }
    
    private void sendArmorUpdate(final Player player) {
        final UserConnection connection = this.getUserConnection(player);
        final EfficiencyAttributeStorage storage = this.getEfficiencyStorage(connection);
        if (storage == null) {
            return;
        }
        final PlayerInventory inventory = player.getInventory();
        final ItemStack helmet = inventory.getHelmet();
        final ItemStack leggings = (this.swiftSneak != null) ? inventory.getLeggings() : null;
        final ItemStack boots = (this.depthStrider != null) ? inventory.getBoots() : null;
        storage.setEnchants(player.getEntityId(), connection, storage.activeEnchants().aquaAffinity((helmet != null) ? helmet.getEnchantmentLevel(this.aquaAffinity) : 0).swiftSneak((leggings != null) ? leggings.getEnchantmentLevel(this.swiftSneak) : 0).depthStrider((boots != null) ? boots.getEnchantmentLevel(this.depthStrider) : 0));
    }
}
