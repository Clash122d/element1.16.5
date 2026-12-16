// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.util;

import org.bukkit.plugin.Plugin;
import com.trafalcraft.antiRedstoneClock.Main;
import org.bukkit.Bukkit;

public class CheckTPS
{
    private static long lastPoll;
    private static boolean tpsIsOK;
    private static int repeatingTaskID;
    private static long tps;
    
    public static boolean isTpsOK() {
        return CheckTPS.tpsIsOK;
    }
    
    public static long getTPS() {
        return CheckTPS.tps;
    }
    
    public static void initCheckTPS(final int minimumTPS, final int maximumTPS, final int interval) {
        if (CheckTPS.repeatingTaskID != -1) {
            Bukkit.getScheduler().cancelTask(CheckTPS.repeatingTaskID);
        }
        if (minimumTPS != -1 && maximumTPS != -1) {
            CheckTPS.repeatingTaskID = Bukkit.getScheduler().scheduleSyncRepeatingTask((Plugin)Main.getInstance(), () -> {
                if (minimumTPS <= 0) {
                    Bukkit.getScheduler().cancelTask(CheckTPS.repeatingTaskID);
                    CheckTPS.repeatingTaskID = -1;
                }
                else {
                    final long now = System.currentTimeMillis();
                    long timeSpent = (now - CheckTPS.lastPoll) / 1000L;
                    if (timeSpent == 0L) {
                        timeSpent = 1L;
                    }
                    CheckTPS.tps = 20 * interval / timeSpent;
                    if (minimumTPS < 0) {
                        CheckTPS.tpsIsOK = (CheckTPS.tps <= maximumTPS);
                    }
                    else if (maximumTPS < 0) {
                        CheckTPS.tpsIsOK = (CheckTPS.tps >= minimumTPS);
                    }
                    else {
                        CheckTPS.tpsIsOK = (CheckTPS.tps >= minimumTPS && CheckTPS.tps <= maximumTPS);
                    }
                    CheckTPS.lastPoll = now;
                }
            }, 0L, (long)(20 * interval));
        }
    }
    
    static {
        CheckTPS.lastPoll = System.currentTimeMillis();
        CheckTPS.tpsIsOK = true;
        CheckTPS.repeatingTaskID = -1;
        CheckTPS.tps = 20L;
    }
}
