// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.adapter.comp;

import me.yic.xconomy.api.event.NonPlayerAccountEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Event;
import me.yic.xconomy.api.event.PlayerAccountEvent;
import me.yic.xconomy.XConomy;
import org.bukkit.Bukkit;
import me.yic.xconomy.info.RecordInfo;
import java.math.BigDecimal;
import java.util.UUID;

public class CallAPI
{
    public static void CallPlayerAccountEvent(final UUID u, final String name, final BigDecimal bal, final BigDecimal amount, final Boolean isAdd, final RecordInfo ri) {
        Bukkit.getScheduler().runTask((Plugin)XConomy.getInstance(), () -> Bukkit.getPluginManager().callEvent((Event)new PlayerAccountEvent(u, name, bal, amount, isAdd, ri.getCommand(), ri.getType())));
    }
    
    public static void CallNonPlayerAccountEvent(final String u, final BigDecimal bal, final BigDecimal amount, final boolean isAdd, final String type) {
        Bukkit.getScheduler().runTask((Plugin)XConomy.getInstance(), () -> Bukkit.getPluginManager().callEvent((Event)new NonPlayerAccountEvent(u, bal, amount, isAdd, type)));
    }
}
