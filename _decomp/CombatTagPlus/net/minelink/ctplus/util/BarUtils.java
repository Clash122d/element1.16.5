// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.util;

import org.bukkit.Bukkit;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BarColor;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.HashMap;
import org.bukkit.boss.BossBar;
import java.util.Map;
import org.bukkit.entity.Player;
import net.minelink.ctplus.CombatTagPlus;

public final class BarUtils
{
    private static final CombatTagPlus plugin;
    private static Handler handler;
    
    public static void init() {
        BarUtils.handler = Handler.NEW_BUKKIT_API;
    }
    
    public static boolean hasBar(final Player player) {
        return BarUtils.handler != null && BarUtils.handler.hasBar(player);
    }
    
    public static void setMessage(final Player player, final String message, final int timeout) {
        if (BarUtils.handler != null) {
            BarUtils.handler.setMessage(player, message, timeout);
        }
    }
    
    public static void setMessage(final Player player, final String message, final float percent) {
        if (BarUtils.handler != null) {
            BarUtils.handler.setMessage(player, message, percent);
        }
    }
    
    public static void removeBar(final Player player) {
        if (BarUtils.handler != null) {
            BarUtils.handler.removeBar(player);
        }
    }
    
    static {
        plugin = (CombatTagPlus)CombatTagPlus.getPlugin((Class)CombatTagPlus.class);
    }
    
    private enum Handler permits BarUtils$Handler$1
    {
        NEW_BUKKIT_API {
            private final Map<Player, BossBar> bars;
            
            {
                this.bars = new HashMap<Player, BossBar>();
            }
            
            @Override
            public boolean hasBar(final Player player) {
                return this.bars.get(player) != null;
            }
            
            @Override
            public void setMessage(final Player player, final String message, final int timeout) {
                this.setMessage(player, message, 100.0f);
                new BukkitRunnable() {
                    public void run() {
                        Handler.this.removeBar(player);
                    }
                }.runTaskLater((Plugin)BarUtils.plugin, 20L * timeout);
            }
            
            @Override
            public void setMessage(final Player player, final String message, final float percent) {
                Preconditions.checkArgument(percent <= 100.0f, "Invalid percentage: %s", (Object)percent);
                BossBar bar = this.bars.get(player);
                if (bar == null) {
                    bar = Bukkit.createBossBar(message, BarColor.RED, BarStyle.SOLID, new BarFlag[0]);
                    this.bars.put(player, bar);
                    bar.addPlayer(player);
                }
                else {
                    bar.setTitle(message);
                }
                bar.setVisible(false);
                bar.setProgress(percent / 100.0);
                bar.setVisible(true);
            }
            
            @Override
            public void removeBar(final Player player) {
                final BossBar bar = this.bars.remove(player);
                if (bar != null) {
                    bar.removePlayer(player);
                }
            }
        };
        
        public abstract boolean hasBar(final Player player);
        
        public abstract void setMessage(final Player player, final String message, final int timeout);
        
        public abstract void setMessage(final Player player, final String message, final float percent);
        
        public abstract void removeBar(final Player player);
    }
}
