// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.logging;

import org.apache.logging.log4j.LogManager;
import org.bukkit.World;
import org.bukkit.Location;
import java.util.Iterator;
import org.bukkit.ChatColor;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import main.java.me.dniym.enums.Msg;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.entity.Player;
import java.io.IOException;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import main.java.me.dniym.events.IllegalStackLogEvent;
import main.java.me.dniym.enums.Protections;
import java.util.Calendar;
import java.io.File;
import main.java.me.dniym.IllegalStack;
import org.apache.logging.log4j.Logger;

public class Log
{
    private static final Logger LOGGER;
    IllegalStack plugin;
    File file;
    Calendar date;
    
    public Log(final IllegalStack plugin) {
        this.plugin = plugin;
        if (Protections.LogOffensesInSeparateFile.isEnabled()) {
            this.file = new File(plugin.getDataFolder() + "/OffenseLog.txt");
        }
        this.date = Calendar.getInstance();
    }
    
    @Deprecated
    public void append2(final String message) {
        this.append(message, null);
    }
    
    public void append(String message, final Protections prot) {
        if (prot != null) {
            final IllegalStackLogEvent event = new IllegalStackLogEvent(message, prot);
            Bukkit.getPluginManager().callEvent((Event)event);
            if (event.isCancelled()) {
                return;
            }
        }
        if (Protections.LogOffensesInSeparateFile.isEnabled()) {
            try {
                Log.LOGGER.info(message);
                final BufferedWriter bw = new BufferedWriter(new FileWriter(this.file, true));
                bw.append((CharSequence)this.dateStamp()).append((CharSequence)message).append((CharSequence)"\r\n");
                bw.close();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        else {
            Log.LOGGER.info(message);
        }
        if (Protections.InGameNotifications.isEnabled()) {
            for (final Player p : IllegalStack.getPlugin().getServer().getOnlinePlayers()) {
                if (p.hasPermission("illegalstack.notify")) {
                    message = this.cleanMessage(message);
                    if (IllegalStack.isSpigot() && message.contains("@")) {
                        final TextComponent msg = new TextComponent(message);
                        msg.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(Msg.PluginTeleportText.getValue()).create()));
                        msg.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, this.getTeleportLoc(message)));
                        p.spigot().sendMessage((BaseComponent)msg);
                    }
                    else {
                        p.sendMessage(Msg.PluginPrefix.getValue() + ChatColor.RESET + message);
                    }
                }
            }
        }
    }
    
    private String getTeleportLoc(final String message) {
        final String[] words = message.split("@");
        final String[] coords = words[1].split(" ");
        String position = "";
        try {
            final int x = Integer.parseInt(coords[2]);
            final int y = Integer.parseInt(coords[3]);
            final int z = Integer.parseInt(coords[4]);
            position = "/istack teleport " + x + " " + y + " " + z + " " + ChatColor.stripColor(coords[1]);
        }
        catch (final NumberFormatException ex) {
            Log.LOGGER.error("Failed to get position");
            for (int i = 0; i < coords.length; ++i) {
                Log.LOGGER.error("Coord: {} {}", (Object)i, (Object)coords[i]);
            }
        }
        return position;
    }
    
    public String cleanMessage(String message) {
        if (message.contains("@Location{") || message.contains("@ Location{")) {
            String msg = message.substring(message.indexOf(64));
            final String[] words = msg.split(",");
            final String[] wld = words[0].split("name=");
            msg = wld[0].split("@")[0];
            final String world = wld[1].substring(0, wld[1].indexOf("}"));
            final int x = (int)Double.parseDouble(words[1].substring(2));
            final int y = (int)Double.parseDouble(words[2].substring(2));
            final int z = (int)Double.parseDouble(words[3].substring(2));
            if (Protections.PlayerOffenseNotifications.isEnabled()) {
                final World w = IllegalStack.getPlugin().getServer().getWorld(world);
                final Location offense = new Location(w, (double)x, (double)y, (double)z);
                for (final Player p : w.getPlayers()) {
                    if (p.getLocation().distance(offense) <= 10.0) {
                        String mNear = message.substring(0, message.indexOf(64));
                        mNear = Msg.PluginPrefix.getValue() + " " + Msg.PlayerNearbyNotification.getValue(mNear);
                        p.sendMessage(mNear);
                    }
                }
            }
            final String coords = "@ " + ChatColor.AQUA + world + " " + x + " " + y + " " + z;
            message = message.substring(0, message.indexOf(64)) + " " + coords;
        }
        return message;
    }
    
    public String dateStamp() {
        final String now = this.monthFromNumber(this.date.get(2)) + " " + this.date.get(5) + " " + this.date.get(1) + " (" + this.date.get(10) + ":" + this.date.get(12) + ":" + this.date.get(13) + ") - ";
        return now;
    }
    
    public String monthFromNumber(final int month) {
        switch (month) {
            case 1: {
                return "January";
            }
            case 2: {
                return "February";
            }
            case 3: {
                return "March";
            }
            case 4: {
                return "April";
            }
            case 5: {
                return "May";
            }
            case 6: {
                return "June";
            }
            case 7: {
                return "July";
            }
            case 8: {
                return "August";
            }
            case 9: {
                return "September";
            }
            case 10: {
                return "October";
            }
            case 11: {
                return "November";
            }
            case 12: {
                return "December";
            }
            default: {
                return "Unknown";
            }
        }
    }
    
    public void notify(final Protections prot, String message) {
        if (Protections.LogOffensesInSeparateFile.isEnabled()) {
            try {
                Log.LOGGER.info("(Notification Only) {} {}", (Object)prot.name(), (Object)message);
                final BufferedWriter bw = new BufferedWriter(new FileWriter(this.file, true));
                bw.append((CharSequence)this.dateStamp()).append((CharSequence)message).append((CharSequence)"\r\n");
                bw.close();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        else {
            Log.LOGGER.info("(Notification Only) {}", (Object)message);
        }
        if (Protections.LogOffensesInSeparateFile.isEnabled()) {
            for (final Player p : IllegalStack.getPlugin().getServer().getOnlinePlayers()) {
                if (p.hasPermission("illegalstack.notify")) {
                    message = this.cleanMessage(message);
                    if (IllegalStack.isSpigot() && message.contains("@")) {
                        final TextComponent msg = new TextComponent(ChatColor.GREEN + "(Notification Only) " + message);
                        msg.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(Msg.PluginTeleportText.getValue()).create()));
                        msg.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, this.getTeleportLoc(message)));
                        p.spigot().sendMessage((BaseComponent)msg);
                    }
                    else {
                        p.sendMessage(ChatColor.RED + "[IllegalStack] - (Notification Only)" + ChatColor.RESET + message);
                    }
                }
            }
        }
    }
    
    static {
        LOGGER = LogManager.getLogger("IllegalStack/" + Log.class.getSimpleName());
    }
}
