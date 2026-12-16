// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.managers;

import java.math.BigDecimal;
import org.bukkit.OfflinePlayer;
import net.diecode.killermoney.BukkitMain;
import org.bukkit.entity.Player;

public class EconomyManager
{
    public static void deposit(final Player player, final double amount) {
        BukkitMain.getEconomy().depositPlayer((OfflinePlayer)player, amount);
    }
    
    public static void deposit(final Player player, final BigDecimal amount) {
        BukkitMain.getEconomy().depositPlayer((OfflinePlayer)player, amount.doubleValue());
    }
    
    public static void withdraw(final Player player, final double amount) {
        BukkitMain.getEconomy().withdrawPlayer((OfflinePlayer)player, amount);
    }
    
    public static void withdraw(final Player player, final BigDecimal amount) {
        BukkitMain.getEconomy().withdrawPlayer((OfflinePlayer)player, amount.doubleValue());
    }
}
