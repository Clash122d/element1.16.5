// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import dev.lone.itemsadder.Main;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;

public class ru
{
    public static String TO;
    public static String TP;
    private static final rc TQ;
    
    public static void a(final String to, final Plugin plugin) {
        ru.TO = to;
        ru.TQ.cC(to);
    }
    
    public static void dS(final String tp) {
        ru.TP = tp;
    }
    
    public static void f(final CommandSender commandSender, final String s) {
        a(commandSender, s, null);
    }
    
    public static void a(final CommandSender commandSender, final String s, final Throwable t) {
        dT(s);
        if (commandSender != null && commandSender != Bukkit.getConsoleSender()) {
            commandSender.sendMessage(ru.TO + s);
        }
        if (t != null) {
            t.printStackTrace();
        }
    }
    
    public static void dT(final String s) {
        ru.TQ.a(Level.INFO, s);
    }
    
    public static void a(final String s, final Level level) {
        ru.TQ.a(level, s);
    }
    
    public static void dU(final String anObject) {
        if (ChatColor.stripColor(anObject).equals(anObject)) {
            ru.TQ.a(Level.SEVERE, ChatColor.RED + anObject);
        }
        else {
            ru.TQ.a(Level.SEVERE, anObject);
        }
    }
    
    public static void a(final String anObject, final Throwable t) {
        if (ChatColor.stripColor(anObject).equals(anObject)) {
            ru.TQ.a(Level.SEVERE, ChatColor.RED + anObject);
        }
        else {
            ru.TQ.a(Level.SEVERE, anObject);
        }
        if (t != null) {
            t.printStackTrace();
        }
    }
    
    public static void dV(final String anObject) {
        if (ChatColor.stripColor(anObject).equals(anObject)) {
            ru.TQ.a(Level.WARNING, ChatColor.YELLOW + anObject);
        }
        else {
            ru.TQ.a(Level.WARNING, anObject);
        }
    }
    
    public static void b(final String s, final Throwable t) {
        dV(s);
        if (t != null) {
            t.printStackTrace();
        }
    }
    
    public static void g(final CommandSender commandSender, final String s) {
        commandSender.sendMessage(s);
    }
    
    public static void n(final Player player, final String s) {
        player.sendMessage(ru.TO + s);
    }
    
    public static void h(final CommandSender commandSender, final String s) {
        commandSender.sendMessage(ru.TO + Main.Ax.dR(s));
    }
    
    public static void i(final CommandSender commandSender, final String s) {
        commandSender.sendMessage(ru.TO + s);
    }
    
    public static void dW(final String s) {
        dT(s);
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (player.isOp()) {
                player.sendMessage(ru.TO + s);
            }
        }
    }
    
    public static void pn() {
        if (Main.AC) {
            dT(ChatColor.AQUA + "\n" + ChatColor.AQUA + "  ___  ___        __        __   __   ___  __  " + ChatColor.DARK_GREEN + "    ItemsAdder" + ChatColor.GRAY + " " + Main.f(Main.iU().getFile()).get("version") + "\n" + ChatColor.AQUA + "|  |  |__   |\\/| /__`  /\\  |  \\ |  \\ |__  |__) " + ChatColor.DARK_GREEN + "    LoneLibs" + ChatColor.GRAY + " " + Bukkit.getPluginManager().getPlugin("LoneLibs").getDescription().getVersion() + "\n" + ChatColor.AQUA + "|  |  |___  |  | .__/ /--\\ |__/ |__/ |___ |  \\ " + ChatColor.DARK_GRAY + "    " + Bukkit.getServer().getName() + " " + Bukkit.getServer().getVersion() + "\n" + ChatColor.AQUA + "                                               ");
        }
    }
    
    static {
        ru.TO = "[ItemsAdder] ";
        ru.TP = "[ItemsAdder] ";
        TQ = new rc(ru.TO);
    }
}
