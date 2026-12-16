// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import org.bukkit.ChatColor;
import java.util.Iterator;
import java.util.HashMap;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class MVEconomist
{
    private final VaultHandler vaultHandler;
    
    public MVEconomist(final Plugin plugin) {
        this.vaultHandler = new VaultHandler(plugin);
    }
    
    private boolean isUsingVault(final int currency) {
        return !isItemCurrency(currency) && this.getVaultHandler().hasEconomy();
    }
    
    public boolean isUsingEconomyPlugin() {
        return this.getVaultHandler().hasEconomy();
    }
    
    public String formatPrice(final double amount, final int currency) {
        if (this.isUsingVault(currency)) {
            return this.getVaultHandler().getEconomy().format(amount);
        }
        return getFormattedPrice(amount, currency);
    }
    
    public String getEconomyName() {
        if (this.getVaultHandler().hasEconomy()) {
            return this.getVaultHandler().getEconomy().getName();
        }
        return getName();
    }
    
    public boolean isPlayerWealthyEnough(final Player player, final double amount, final int currency) {
        if (amount <= 0.0) {
            return true;
        }
        if (this.isUsingVault(currency)) {
            return this.getVaultHandler().getEconomy().has((OfflinePlayer)player, amount);
        }
        return hasEnough(player, amount, currency);
    }
    
    public String getNSFMessage(final int currency, final String message) {
        return "Sorry, you don't have enough " + (isItemCurrency(currency) ? "items" : "funds") + ". " + message;
    }
    
    public void deposit(final Player player, final double amount, final int currency) {
        if (this.isUsingVault(currency)) {
            this.getVaultHandler().getEconomy().depositPlayer((OfflinePlayer)player, amount);
        }
        else {
            deposit(player, amount, currency);
        }
    }
    
    public void withdraw(final Player player, final double amount, final int currency) {
        if (this.isUsingVault(currency)) {
            this.getVaultHandler().getEconomy().withdrawPlayer((OfflinePlayer)player, amount);
        }
        else {
            withdraw(player, amount, currency);
        }
    }
    
    public double getBalance(final Player player) throws IllegalStateException {
        return this.getBalance(player, null);
    }
    
    public double getBalance(final Player player, final World world) throws IllegalStateException {
        if (!this.isUsingEconomyPlugin()) {
            throw new IllegalStateException("getBalance is only available when using an economy plugin with Vault");
        }
        if (world != null) {
            return this.getVaultHandler().getEconomy().getBalance((OfflinePlayer)player, world.getName());
        }
        return this.getVaultHandler().getEconomy().getBalance((OfflinePlayer)player);
    }
    
    public void setBalance(final Player player, final double amount) throws IllegalStateException {
        this.setBalance(player, null, amount);
    }
    
    public void setBalance(final Player player, final World world, final double amount) throws IllegalStateException {
        if (!this.isUsingEconomyPlugin()) {
            throw new IllegalStateException("getBalance is only available when using an economy plugin with Vault");
        }
        if (world != null) {
            this.getVaultHandler().getEconomy().withdrawPlayer((OfflinePlayer)player, world.getName(), this.getBalance(player, world));
            this.getVaultHandler().getEconomy().depositPlayer((OfflinePlayer)player, world.getName(), amount);
        }
        else {
            this.getVaultHandler().getEconomy().withdrawPlayer((OfflinePlayer)player, this.getBalance(player));
            this.getVaultHandler().getEconomy().depositPlayer((OfflinePlayer)player, amount);
        }
    }
    
    @Deprecated
    public VaultHandler getVaultHandler() {
        return this.vaultHandler;
    }
    
    public static boolean isItemCurrency(final int currency) {
        return currency >= 0;
    }
    
    private static class ItemEconomy
    {
        private static final String ECONOMY_NAME = "Simple Item Economy";
        
        private static String getFormattedPrice(final double amount, final int currency) {
            if (MVEconomist.isItemCurrency(currency)) {
                final Material m = Material.getMaterial(currency);
                return (m != null) ? (String.valueOf(amount) + " " + m.toString()) : "NO ITEM FOUND";
            }
            return "";
        }
        
        private static String getName() {
            return "Simple Item Economy";
        }
        
        private static boolean hasEnough(final Player player, final double amount, final int currency) {
            return !MVEconomist.isItemCurrency(currency) || player.getInventory().contains(currency, (int)amount);
        }
        
        private static void deposit(final Player player, final double amount, final int currency) {
            if (MVEconomist.isItemCurrency(currency)) {
                giveItem(player, amount, currency);
            }
        }
        
        private static void withdraw(final Player player, final double amount, final int currency) {
            if (MVEconomist.isItemCurrency(currency)) {
                takeItem(player, amount, currency);
            }
        }
        
        private static void giveItem(final Player player, final double amount, final int type) {
            final ItemStack item = new ItemStack(type, (int)amount);
            player.getInventory().addItem(new ItemStack[] { item });
            showReceipt(player, amount * -1.0, type);
        }
        
        private static void takeItem(final Player player, final double amount, final int type) {
            int removed = 0;
            final HashMap<Integer, ItemStack> items = player.getInventory().all(type);
            for (final int i : items.keySet()) {
                if (removed >= amount) {
                    break;
                }
                final int diff = (int)(amount - removed);
                final int amt = player.getInventory().getItem(i).getAmount();
                if (amt - diff > 0) {
                    player.getInventory().getItem(i).setAmount(amt - diff);
                    break;
                }
                removed += amt;
                player.getInventory().clear(i);
            }
            showReceipt(player, amount, type);
        }
        
        private static void showReceipt(final Player player, final double price, final int item) {
            if (price > 0.0) {
                player.sendMessage(String.format("%s%s%s %s", ChatColor.WHITE, "You have been charged", ChatColor.GREEN, getFormattedPrice(price, item)));
            }
            else if (price < 0.0) {
                player.sendMessage(String.format("%s%s%s %s", ChatColor.DARK_GREEN, getFormattedPrice(price * -1.0, item), ChatColor.WHITE, "has been added to your inventory."));
            }
        }
    }
}
