// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.shop;

import net.citizensnpcs.util.Util;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import net.citizensnpcs.api.gui.InputMenus;
import net.citizensnpcs.api.gui.InventoryMenuPage;
import java.util.function.Consumer;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import org.bukkit.Bukkit;
import net.milkbowl.vault.economy.Economy;
import net.citizensnpcs.api.persistence.Persist;

public class MoneyAction extends NPCShopAction
{
    @Persist
    public double money;
    
    public MoneyAction() {
    }
    
    public MoneyAction(final double cost) {
        this.money = cost;
    }
    
    @Override
    public String describe() {
        final Economy economy = (Economy)Bukkit.getServicesManager().getRegistration((Class)Economy.class).getProvider();
        return this.money + " " + economy.currencyNamePlural();
    }
    
    @Override
    public int getMaxRepeats(final Entity entity) {
        if (!(entity instanceof Player)) {
            return 0;
        }
        final Economy economy = (Economy)Bukkit.getServicesManager().getRegistration((Class)Economy.class).getProvider();
        return (int)Math.floor(economy.getBalance((OfflinePlayer)entity) / this.money);
    }
    
    @Override
    public Transaction grant(final Entity entity, final int repeats) {
        if (!(entity instanceof Player)) {
            return Transaction.fail();
        }
        final Economy economy = (Economy)Bukkit.getServicesManager().getRegistration((Class)Economy.class).getProvider();
        final Player player = (Player)entity;
        final double amount = this.money * repeats;
        return Transaction.create(() -> true, () -> economy.depositPlayer((OfflinePlayer)player, amount), () -> economy.withdrawPlayer((OfflinePlayer)player, amount));
    }
    
    @Override
    public Transaction take(final Entity entity, final int repeats) {
        if (!(entity instanceof Player)) {
            return Transaction.fail();
        }
        final Economy economy = (Economy)Bukkit.getServicesManager().getRegistration((Class)Economy.class).getProvider();
        final Player player = (Player)entity;
        final double amount = this.money * repeats;
        return Transaction.create(() -> economy.has((OfflinePlayer)player, amount), () -> economy.withdrawPlayer((OfflinePlayer)player, amount), () -> economy.depositPlayer((OfflinePlayer)player, amount));
    }
    
    public static class MoneyActionGUI implements GUI
    {
        private Boolean supported;
        
        @Override
        public InventoryMenuPage createEditor(final NPCShopAction previous, final Consumer<NPCShopAction> callback) {
            final MoneyAction action = (MoneyAction)((previous == null) ? new MoneyAction() : previous);
            return InputMenus.filteredStringSetter(() -> Double.toString(action.money), s -> {
                try {
                    final double result = Double.parseDouble(s);
                    if (result < 0.0) {
                        return Boolean.valueOf(false);
                    }
                    else {
                        action.money = result;
                    }
                }
                catch (final NumberFormatException nfe) {
                    return Boolean.valueOf(false);
                }
                callback.accept(action);
                return Boolean.valueOf(true);
            });
        }
        
        @Override
        public ItemStack createMenuItem(final NPCShopAction previous) {
            if (this.supported == null) {
                try {
                    this.supported = (Bukkit.getServicesManager().getRegistration((Class)Economy.class).getProvider() != null);
                }
                catch (final Throwable t) {
                    this.supported = false;
                }
            }
            if (!this.supported) {
                return null;
            }
            String description = null;
            if (previous != null) {
                final MoneyAction old = (MoneyAction)previous;
                description = old.describe();
            }
            return Util.createItem(Material.GOLD_INGOT, "Money", description);
        }
        
        @Override
        public boolean manages(final NPCShopAction action) {
            return action instanceof MoneyAction;
        }
    }
}
