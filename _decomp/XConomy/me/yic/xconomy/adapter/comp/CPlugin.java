// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.adapter.comp;

import java.lang.reflect.InvocationTargetException;
import org.bukkit.plugin.messaging.PluginMessageListener;
import java.io.ByteArrayOutputStream;
import org.bukkit.plugin.Plugin;
import me.yic.xconomy.XConomy;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.UUID;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import me.yic.xconomy.utils.UUIDMode;
import me.yic.xconomy.XConomyLoad;
import me.yic.xconomy.data.syncdata.PlayerData;
import me.yic.xconomy.adapter.iPlugin;

public class CPlugin implements iPlugin
{
    @Override
    public CPlayer getplayer(final PlayerData pd) {
        Player p = null;
        if (pd != null) {
            if (XConomyLoad.Config.UUIDMODE.equals(UUIDMode.SEMIONLINE)) {
                p = Bukkit.getPlayer(pd.getName());
            }
            else {
                p = Bukkit.getPlayer(pd.getUniqueId());
            }
        }
        return new CPlayer(p);
    }
    
    @Override
    public boolean getOnlinePlayersisEmpty() {
        return Bukkit.getOnlinePlayers().isEmpty();
    }
    
    @Override
    public List<UUID> getOnlinePlayersUUIDs() {
        final List<UUID> ol = new ArrayList<UUID>();
        for (final Player pp : Bukkit.getOnlinePlayers()) {
            ol.add(pp.getUniqueId());
        }
        return ol;
    }
    
    @Override
    public void broadcastMessage(final String message) {
        Bukkit.broadcastMessage(message);
    }
    
    @Override
    public void runTaskLaterAsynchronously(final Runnable ra, final long time) {
        Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)XConomy.getInstance(), ra, time);
    }
    
    @Override
    public void sendPluginMessage(final String channel, final ByteArrayOutputStream stream) {
        Bukkit.getOnlinePlayers().iterator().next().sendPluginMessage((Plugin)XConomy.getInstance(), channel, stream.toByteArray());
    }
    
    @Override
    public void registerIncomingPluginChannel(final String channel, final String classname) {
        try {
            final Class<?> clazz = Class.forName(classname);
            final Object ob = clazz.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            Bukkit.getServer().getMessenger().registerIncomingPluginChannel((Plugin)XConomy.getInstance(), channel, (PluginMessageListener)ob);
        }
        catch (final ClassNotFoundException | InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void registerOutgoingPluginChannel(final String channel) {
        Bukkit.getServer().getMessenger().registerOutgoingPluginChannel((Plugin)XConomy.getInstance(), channel);
    }
    
    @Override
    public void unregisterIncomingPluginChannel(final String channel, final String classname) {
        try {
            final Class<?> clazz = Class.forName(classname);
            final Object ob = clazz.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            Bukkit.getServer().getMessenger().unregisterIncomingPluginChannel((Plugin)XConomy.getInstance(), channel, (PluginMessageListener)ob);
        }
        catch (final ClassNotFoundException | InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void unregisterOutgoingPluginChannel(final String channel) {
        Bukkit.getServer().getMessenger().unregisterOutgoingPluginChannel((Plugin)XConomy.getInstance(), channel);
    }
}
