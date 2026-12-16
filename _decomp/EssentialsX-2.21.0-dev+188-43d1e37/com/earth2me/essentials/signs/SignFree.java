// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.meta.ItemMeta;
import com.earth2me.essentials.Trade;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.User;

public class SignFree extends EssentialsSign
{
    public SignFree() {
        super("Free");
    }
    
    @Override
    protected boolean onSignCreate(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException {
        try {
            ItemStack item = this.getItemStack(sign.getLine(1), 1, ess);
            item = this.getItemMeta(item, sign.getLine(2), ess);
            item = this.getItemMeta(item, sign.getLine(3), ess);
        }
        catch (final SignException ex) {
            sign.setLine(1, "§c<item>");
            throw new SignException(ex, "errorWithMessage", new Object[] { ex.getMessage() });
        }
        return true;
    }
    
    @Override
    protected boolean onSignInteract(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException {
        ItemStack itemStack = this.getItemStack(sign.getLine(1), 1, ess);
        itemStack = this.getItemMeta(player.getSource(), itemStack, sign.getLine(2), ess);
        final ItemStack item = this.getItemMeta(player.getSource(), itemStack, sign.getLine(3), ess);
        if (item.getType() == Material.AIR) {
            throw new SignException("cantSpawnItem", new Object[] { "Air" });
        }
        item.setAmount(item.getType().getMaxStackSize());
        final ItemMeta meta = item.getItemMeta();
        final String displayName = meta.hasDisplayName() ? meta.getDisplayName() : item.getType().toString();
        final Inventory invent = ess.getServer().createInventory((InventoryHolder)player.getBase(), 36, displayName);
        for (int i = 0; i < 36; ++i) {
            invent.addItem(new ItemStack[] { item });
        }
        player.getBase().openInventory(invent);
        Trade.log("Sign", "Free", "Interact", username, null, username, new Trade(item, ess), sign.getBlock().getLocation(), player.getMoney(), ess);
        return true;
    }
}
