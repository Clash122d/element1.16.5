// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.libs.com.connorlinfoot.titleapi;

import java.net.URLConnection;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.Server;
import org.bukkit.plugin.Plugin;
import java.lang.reflect.Field;
import org.bukkit.ChatColor;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class TitleAPI extends JavaPlugin implements Listener
{
    @Deprecated
    public static void sendTitle(final Player player, final Integer n, final Integer n2, final Integer n3, final String s) {
        sendTitle(player, n, n2, n3, s, null);
    }
    
    @Deprecated
    public static void sendSubtitle(final Player player, final Integer n, final Integer n2, final Integer n3, final String s) {
        sendTitle(player, n, n2, n3, null, s);
    }
    
    @Deprecated
    public static void sendFullTitle(final Player player, final Integer n, final Integer n2, final Integer n3, final String s, final String s2) {
        sendTitle(player, n, n2, n3, s, s2);
    }
    
    public static void sendPacket(final Player obj, final Object o) {
        try {
            final Object invoke = obj.getClass().getMethod("getHandle", (Class<?>[])new Class[0]).invoke(obj, new Object[0]);
            final Object value = invoke.getClass().getField("playerConnection").get(invoke);
            value.getClass().getMethod("sendPacket", getNMSClass("Packet")).invoke(value, o);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    public static Class<?> getNMSClass(final String str) {
        final String str2 = Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
        try {
            return Class.forName("net.minecraft.server." + str2 + "." + str);
        }
        catch (final ClassNotFoundException ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    public static void sendTitle(final Player player, final Integer n, final Integer n2, final Integer n3, String str, String str2) {
        final TitleSendEvent titleSendEvent = new TitleSendEvent(player, str, str2);
        Bukkit.getPluginManager().callEvent((Event)titleSendEvent);
        if (titleSendEvent.isCancelled()) {
            return;
        }
        try {
            if (str != null) {
                str = ChatColor.translateAlternateColorCodes('&', str);
                str = str.replaceAll("%player%", player.getDisplayName());
                sendPacket(player, getNMSClass("PacketPlayOutTitle").getConstructor(getNMSClass("PacketPlayOutTitle").getDeclaredClasses()[0], getNMSClass("IChatBaseComponent"), Integer.TYPE, Integer.TYPE, Integer.TYPE).newInstance(getNMSClass("PacketPlayOutTitle").getDeclaredClasses()[0].getField("TIMES").get(null), getNMSClass("IChatBaseComponent").getDeclaredClasses()[0].getMethod("a", String.class).invoke(null, "{\"text\":\"" + str + "\"}"), n, n2, n3));
                sendPacket(player, getNMSClass("PacketPlayOutTitle").getConstructor(getNMSClass("PacketPlayOutTitle").getDeclaredClasses()[0], getNMSClass("IChatBaseComponent")).newInstance(getNMSClass("PacketPlayOutTitle").getDeclaredClasses()[0].getField("TITLE").get(null), getNMSClass("IChatBaseComponent").getDeclaredClasses()[0].getMethod("a", String.class).invoke(null, "{\"text\":\"" + str + "\"}")));
            }
            if (str2 != null) {
                str2 = ChatColor.translateAlternateColorCodes('&', str2);
                str2 = str2.replaceAll("%player%", player.getDisplayName());
                sendPacket(player, getNMSClass("PacketPlayOutTitle").getConstructor(getNMSClass("PacketPlayOutTitle").getDeclaredClasses()[0], getNMSClass("IChatBaseComponent"), Integer.TYPE, Integer.TYPE, Integer.TYPE).newInstance(getNMSClass("PacketPlayOutTitle").getDeclaredClasses()[0].getField("TIMES").get(null), getNMSClass("IChatBaseComponent").getDeclaredClasses()[0].getMethod("a", String.class).invoke(null, "{\"text\":\"" + str + "\"}"), n, n2, n3));
                sendPacket(player, getNMSClass("PacketPlayOutTitle").getConstructor(getNMSClass("PacketPlayOutTitle").getDeclaredClasses()[0], getNMSClass("IChatBaseComponent"), Integer.TYPE, Integer.TYPE, Integer.TYPE).newInstance(getNMSClass("PacketPlayOutTitle").getDeclaredClasses()[0].getField("SUBTITLE").get(null), getNMSClass("IChatBaseComponent").getDeclaredClasses()[0].getMethod("a", String.class).invoke(null, "{\"text\":\"" + str2 + "\"}"), n, n2, n3));
            }
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    public static void clearTitle(final Player player) {
        sendTitle(player, 0, 0, 0, "", "");
    }
    
    public static void sendTabTitle(final Player player, String str, String str2) {
        if (str == null) {
            str = "";
        }
        str = ChatColor.translateAlternateColorCodes('&', str);
        if (str2 == null) {
            str2 = "";
        }
        str2 = ChatColor.translateAlternateColorCodes('&', str2);
        final TabTitleSendEvent tabTitleSendEvent = new TabTitleSendEvent(player, str, str2);
        Bukkit.getPluginManager().callEvent((Event)tabTitleSendEvent);
        if (tabTitleSendEvent.isCancelled()) {
            return;
        }
        str = str.replaceAll("%player%", player.getDisplayName());
        str2 = str2.replaceAll("%player%", player.getDisplayName());
        try {
            final Object invoke = getNMSClass("IChatBaseComponent").getDeclaredClasses()[0].getMethod("a", String.class).invoke(null, "{\"text\":\"" + str + "\"}");
            final Object invoke2 = getNMSClass("IChatBaseComponent").getDeclaredClasses()[0].getMethod("a", String.class).invoke(null, "{\"text\":\"" + str2 + "\"}");
            final Object instance = getNMSClass("PacketPlayOutPlayerListHeaderFooter").getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            final Field declaredField = instance.getClass().getDeclaredField("a");
            declaredField.setAccessible(true);
            declaredField.set(instance, invoke);
            final Field declaredField2 = instance.getClass().getDeclaredField("b");
            declaredField2.setAccessible(true);
            declaredField2.set(instance, invoke2);
            sendPacket(player, instance);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    public void onEnable() {
        loadConfig0();
        final Server server = this.getServer();
        this.getConfig().options().copyDefaults(true);
        this.saveConfig();
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)this);
        server.getConsoleSender().sendMessage(ChatColor.AQUA + this.getDescription().getName() + " V" + this.getDescription().getVersion() + " has been enabled!");
        Bukkit.getPluginManager().registerEvents((Listener)new CLUpdate(this), (Plugin)this);
    }
    
    @EventHandler
    public void onPlayerJoin(final PlayerJoinEvent playerJoinEvent) {
        if (this.getConfig().getBoolean("Title On Join")) {
            sendTitle(playerJoinEvent.getPlayer(), 20, 50, 20, this.getConfig().getString("Title Message"), this.getConfig().getString("Subtitle Message"));
        }
        if (this.getConfig().getBoolean("Tab Header Enabled")) {
            sendTabTitle(playerJoinEvent.getPlayer(), this.getConfig().getString("Tab Header Message"), this.getConfig().getString("Tab Footer Message"));
        }
    }
}
