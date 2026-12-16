// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.Main;
import org.bukkit.entity.Player;
import java.util.ArrayList;

public class SignAndBlockCooldowns
{
    public static ArrayList<Player> inOnBlockCooldown;
    public static ArrayList<Player> inOnSignCooldown;
    public static ArrayList<Player> inOnNPCsCooldown;
    public static ArrayList<Player> inOnInteractionCooldown;
    public static ArrayList<Player> isOnHologramCooldown;
    public static int BLOCK_SEC;
    public static int SIGN_SEC;
    public static int NPCS_SEC;
    public static int INTERACTION_SEC;
    public static int HOLOGRAMS_SEC;
    
    static {
        SignAndBlockCooldowns.inOnBlockCooldown = new ArrayList<Player>();
        SignAndBlockCooldowns.inOnSignCooldown = new ArrayList<Player>();
        SignAndBlockCooldowns.inOnNPCsCooldown = new ArrayList<Player>();
        SignAndBlockCooldowns.inOnInteractionCooldown = new ArrayList<Player>();
        SignAndBlockCooldowns.isOnHologramCooldown = new ArrayList<Player>();
        SignAndBlockCooldowns.BLOCK_SEC = 5;
        SignAndBlockCooldowns.SIGN_SEC = 5;
        SignAndBlockCooldowns.NPCS_SEC = 3;
        SignAndBlockCooldowns.INTERACTION_SEC = 5;
        SignAndBlockCooldowns.HOLOGRAMS_SEC = 5;
    }
    
    public static void AddBlockCooldown(final Player player) {
        SignAndBlockCooldowns.inOnBlockCooldown.add(player);
        Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                if (SignAndBlockCooldowns.inOnBlockCooldown.contains(player)) {
                    SignAndBlockCooldowns.inOnBlockCooldown.remove(player);
                }
            }
        }, SignAndBlockCooldowns.BLOCK_SEC * 20L);
    }
    
    public static void AddSignsCooldown(final Player player) {
        SignAndBlockCooldowns.inOnSignCooldown.add(player);
        Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                if (SignAndBlockCooldowns.inOnSignCooldown.contains(player)) {
                    SignAndBlockCooldowns.inOnSignCooldown.remove(player);
                }
            }
        }, SignAndBlockCooldowns.SIGN_SEC * 20L);
    }
    
    public static void AddNPCsCooldown(final Player player) {
        SignAndBlockCooldowns.inOnNPCsCooldown.add(player);
        Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                if (SignAndBlockCooldowns.inOnNPCsCooldown.contains(player)) {
                    SignAndBlockCooldowns.inOnNPCsCooldown.remove(player);
                }
            }
        }, SignAndBlockCooldowns.NPCS_SEC * 20L);
    }
    
    public static void AddInteractionCooldown(final Player player) {
        SignAndBlockCooldowns.inOnInteractionCooldown.add(player);
        Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                if (SignAndBlockCooldowns.inOnInteractionCooldown.contains(player)) {
                    SignAndBlockCooldowns.inOnInteractionCooldown.remove(player);
                }
            }
        }, SignAndBlockCooldowns.INTERACTION_SEC * 20L);
    }
    
    public static void AddHologramCooldown(final Player player) {
        SignAndBlockCooldowns.isOnHologramCooldown.add(player);
        Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                if (SignAndBlockCooldowns.isOnHologramCooldown.contains(player)) {
                    SignAndBlockCooldowns.isOnHologramCooldown.remove(player);
                }
            }
        }, SignAndBlockCooldowns.HOLOGRAMS_SEC * 20L);
    }
}
