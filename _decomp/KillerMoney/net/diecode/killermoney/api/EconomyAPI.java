// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.api;

import net.diecode.killermoney.managers.EconomyManager;
import net.diecode.killermoney.functions.MultiplierHandler;
import org.bukkit.entity.Player;
import net.diecode.killermoney.functions.MoneyHandler;
import org.bukkit.inventory.ItemStack;

public class EconomyAPI
{
    public static boolean isMoneyItem(final ItemStack itemStack) {
        return MoneyHandler.isMoneyItem(itemStack);
    }
    
    public static double getPermBasedMoneyMultiplier(final Player player) {
        return MultiplierHandler.getPermBasedMoneyMultiplier(player);
    }
    
    public static double getPermBasedLimitMultiplier(final Player player) {
        return MultiplierHandler.getPermBasedMoneyLimitMultiplier(player);
    }
    
    public static boolean hasMoneyLimitBypass(final Player player) {
        return MoneyHandler.hasMoneyLimitBypass(player);
    }
    
    public static void deposit(final Player player, final double amount) {
        EconomyManager.deposit(player, amount);
    }
    
    public static void withdraw(final Player player, final double amount) {
        EconomyManager.withdraw(player, amount);
    }
}
