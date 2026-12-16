// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.functions;

import java.util.Iterator;
import net.diecode.killermoney.enums.KMPermission;
import java.util.Map;
import net.diecode.killermoney.configs.DefaultConfig;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import net.diecode.killermoney.BukkitMain;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import net.diecode.killermoney.Utils;
import net.diecode.killermoney.managers.LanguageManager;
import net.diecode.killermoney.enums.LanguageString;
import net.diecode.killermoney.events.KMGlobalMultiplierChangeEvent;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.event.Listener;

public class MultiplierHandler implements Listener
{
    private static double globalMultiplier;
    private static BukkitTask timer;
    private static int minuteLeft;
    
    @EventHandler
    public void onGlobalMultiplierChange(final KMGlobalMultiplierChangeEvent e) {
        if (e.isCancelled()) {
            return;
        }
        if (e.getNewValue() == 1.0) {
            cancel();
            LanguageManager.send(e.getSender(), LanguageString.MULTIPLIER_CANCEL_CUSTOM_MULTIPLIER, new Object[0]);
        }
        else {
            set(e.getNewValue(), e.getMinute());
            LanguageManager.send(e.getSender(), LanguageString.MULTIPLIER_SET_NEW_MULTIPLIER_VALUE, getGlobalMultiplier(), Utils.getRemainingTimeHumanFormat(e.getMinute()));
        }
    }
    
    private static void set(final double newMultiplier, final int minute) {
        if (MultiplierHandler.timer != null) {
            MultiplierHandler.timer.cancel();
        }
        MultiplierHandler.globalMultiplier = newMultiplier;
        MultiplierHandler.minuteLeft = minute;
        MultiplierHandler.timer = Bukkit.getScheduler().runTaskTimer((Plugin)BukkitMain.getInstance(), (Runnable)new Runnable() {
            @Override
            public void run() {
                --MultiplierHandler.minuteLeft;
                if (MultiplierHandler.minuteLeft < 1) {
                    MultiplierHandler.cancel();
                }
            }
        }, 1200L, 1200L);
    }
    
    private static void cancel() {
        if (MultiplierHandler.timer != null) {
            MultiplierHandler.timer.cancel();
            MultiplierHandler.timer = null;
        }
        MultiplierHandler.globalMultiplier = 1.0;
        MultiplierHandler.minuteLeft = 0;
    }
    
    public static double getPermBasedMoneyMultiplier(final Player p) {
        double biggest = 1.0;
        if (p != null) {
            for (Map.Entry<String, Double> multiplier : DefaultConfig.getPermBasedMoneyMultipliers().entrySet()) {
                if (p.hasPermission(KMPermission.MONEY_MULTIPLIER.get() + "." + (String)multiplier.getKey()) && biggest < multiplier.getValue()) {
                    biggest = multiplier.getValue();
                }
            }
        }
        return biggest;
    }
    
    public static double getPermBasedMoneyLimitMultiplier(final Player p) {
        double biggest = 1.0;
        if (p != null) {
            for (Map.Entry<String, Double> multiplier : DefaultConfig.getPermBasedLimitMultipliers().entrySet()) {
                if (p.hasPermission(KMPermission.LIMIT_MONEY_MULTIPLIER.get() + "." + (String)multiplier.getKey()) && biggest < multiplier.getValue()) {
                    biggest = multiplier.getValue();
                }
            }
        }
        return biggest;
    }
    
    public static double getGlobalMultiplier() {
        return MultiplierHandler.globalMultiplier;
    }
    
    public static BukkitTask getTimer() {
        return MultiplierHandler.timer;
    }
    
    public static int getMinuteLeft() {
        return MultiplierHandler.minuteLeft;
    }
    
    static {
        MultiplierHandler.globalMultiplier = 1.0;
    }
}
