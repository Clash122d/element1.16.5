// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.listeners;

import me.yic.xconomy.lang.MessagesManager;
import me.yic.xconomy.task.Updater;
import org.bukkit.event.EventPriority;
import me.yic.xconomy.data.syncdata.tab.SyncTabJoin;
import org.bukkit.plugin.Plugin;
import me.yic.xconomy.XConomy;
import me.yic.xconomy.adapter.comp.CPlayer;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.EventHandler;
import me.yic.xconomy.data.DataLink;
import me.yic.xconomy.AdapterManager;
import me.yic.xconomy.data.syncdata.SyncData;
import me.yic.xconomy.data.DataCon;
import me.yic.xconomy.data.syncdata.tab.SyncTabQuit;
import me.yic.xconomy.XConomyLoad;
import me.yic.xconomy.data.caches.Cache;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.Listener;

public class ConnectionListeners implements Listener
{
    @EventHandler
    public void onQuit(final PlayerQuitEvent event) {
        if (Bukkit.getOnlinePlayers().size() == 1) {
            Cache.clearCache();
        }
        if (XConomyLoad.getSyncData_Enable()) {
            DataCon.SendMessTask(new SyncTabQuit(event.getPlayer().getName()));
        }
        AdapterManager.Tab_PlayerList.remove(event.getPlayer().getName());
        if (XConomyLoad.DConfig.isMySQL() && XConomyLoad.Config.PAY_TIPS) {
            DataLink.updatelogininfo(event.getPlayer().getUniqueId());
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onJoin(final PlayerJoinEvent event) {
        final CPlayer a = new CPlayer(event.getPlayer());
        if (XConomyLoad.DConfig.canasync) {
            Bukkit.getScheduler().runTaskAsynchronously((Plugin)XConomy.getInstance(), () -> DataLink.newPlayer(a));
        }
        else {
            DataLink.newPlayer(a);
        }
        if (XConomyLoad.getSyncData_Enable()) {
            DataCon.SendMessTask(new SyncTabJoin(event.getPlayer().getName()));
        }
        if (!AdapterManager.Tab_PlayerList.contains(a.getName())) {
            AdapterManager.Tab_PlayerList.add(a.getName());
        }
        if (XConomyLoad.DConfig.isMySQL() && XConomyLoad.Config.PAY_TIPS) {
            DataLink.selectlogininfo(a);
        }
        if (a.isOp()) {
            this.notifyUpdate(a);
        }
    }
    
    private void notifyUpdate(final CPlayer player) {
        if (!(XConomyLoad.Config.CHECK_UPDATE & Updater.old)) {
            return;
        }
        player.sendMessage("§f[XConomy]§b" + MessagesManager.systemMessage("\u53d1\u73b0\u65b0\u7248\u672c ") + Updater.newVersion);
        player.sendMessage("§f[XConomy]§ahttps://www.spigotmc.org/resources/xconomy.75669/");
        if (XConomyLoad.Config.LANGUAGE.equalsIgnoreCase("Chinese") | XConomyLoad.Config.LANGUAGE.equalsIgnoreCase("ChineseTW")) {
            player.sendMessage("§f[XConomy]§ahttps://www.mcbbs.net/thread-962904-1-1.html");
        }
    }
}
