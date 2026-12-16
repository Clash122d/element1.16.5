// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.task;

import java.util.Iterator;
import me.yic.xconomy.data.DataLink;
import org.bukkit.entity.Player;
import me.yic.xconomy.XConomyLoad;
import org.bukkit.Bukkit;
import me.yic.xconomy.data.DataCon;
import me.yic.xconomy.data.sql.SQL;
import me.yic.xconomy.data.caches.Cache;
import org.bukkit.scheduler.BukkitRunnable;

public class Baltop extends BukkitRunnable
{
    public void run() {
        Cache.baltop_papi.clear();
        Cache.baltop.clear();
        SQL.getBaltop();
        DataCon.sumbal();
        if (Bukkit.getOnlinePlayers().isEmpty()) {
            Cache.clearCache();
        }
        else if (XConomyLoad.DConfig.isMySQL() && XConomyLoad.Config.PAY_TIPS) {
            for (final Player pp : Bukkit.getOnlinePlayers()) {
                DataLink.updatelogininfo(pp.getUniqueId());
            }
        }
    }
}
