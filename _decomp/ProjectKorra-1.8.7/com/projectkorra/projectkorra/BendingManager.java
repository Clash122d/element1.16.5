// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra;

import lombok.Generated;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.earthbending.metal.MetalClips;
import com.projectkorra.projectkorra.util.ActionBar;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.waterbending.blood.Bloodbending;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.util.TempArmor;
import com.projectkorra.projectkorra.object.HorizontalVelocityTracker;
import com.projectkorra.projectkorra.util.RevertChecker;
import com.projectkorra.projectkorra.util.TempPotionEffect;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.entity.Player;
import com.projectkorra.rpg.RPGMethods;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.Bukkit;
import java.util.Iterator;
import org.bukkit.ChatColor;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import org.bukkit.World;
import java.util.Map;

public class BendingManager extends Thread
{
    public static Map<World, String> events;
    private static BendingManager instance;
    private final Map<World, Boolean> times;
    long time;
    long interval;
    
    public BendingManager() {
        this.times = (Map<World, Boolean>)FastMap.newMap();
        BendingManager.instance = this;
        this.time = System.currentTimeMillis();
    }
    
    public static String getSunriseMessage() {
        return ChatColor.translateAlternateColorCodes('&', ConfigManager.languageConfig.get().getString("Extras.Fire.DayMessage"));
    }
    
    public static String getSunsetMessage() {
        return ChatColor.translateAlternateColorCodes('&', ConfigManager.languageConfig.get().getString("Extras.Fire.NightMessage"));
    }
    
    public static String getMoonriseMessage() {
        return ChatColor.translateAlternateColorCodes('&', ConfigManager.languageConfig.get().getString("Extras.Water.NightMessage"));
    }
    
    public static String getMoonsetMessage() {
        return ChatColor.translateAlternateColorCodes('&', ConfigManager.languageConfig.get().getString("Extras.Water.DayMessage"));
    }
    
    public void handleCooldowns() {
        for (final BendingPlayer bPlayer : BendingPlayer.getAllBendingPlayers()) {
            bPlayer.handleCooldowns();
        }
    }
    
    public void handleDayNight() {
        for (World world : Bukkit.getServer().getWorlds()) {
            if (!this.times.containsKey(world)) {
                if (ElementalAbility.isDay(world)) {
                    this.times.put(world, true);
                }
                else {
                    this.times.put(world, false);
                }
            }
            else {
                if (GeneralMethods.hasRPG()) {
                    if (RPGMethods.isFullMoon(world) || RPGMethods.isLunarEclipse(world) || RPGMethods.isSolarEclipse(world)) {
                        continue;
                    }
                    if (RPGMethods.isSozinsComet(world)) {
                        continue;
                    }
                }
                if (this.times.get(world) && !ElementalAbility.isDay(world)) {
                    this.times.put(world, false);
                    for (Player player : world.getPlayers()) {
                        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
                        if (bPlayer == null) {
                            continue;
                        }
                        if (bPlayer.hasElement(Element.WATER) && player.hasPermission("bending.message.daymessage")) {
                            player.sendMessage(String.valueOf(Element.WATER.getColor()) + getMoonriseMessage());
                        }
                        if (!bPlayer.hasElement(Element.FIRE) || !player.hasPermission("bending.message.nightmessage")) {
                            continue;
                        }
                        player.sendMessage(String.valueOf(Element.FIRE.getColor()) + getSunsetMessage());
                    }
                }
                if (this.times.get(world) || !ElementalAbility.isDay(world)) {
                    continue;
                }
                this.times.put(world, true);
                for (Player player : world.getPlayers()) {
                    final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
                    if (bPlayer == null) {
                        continue;
                    }
                    if (bPlayer.hasElement(Element.WATER) && player.hasPermission("bending.message.nightmessage")) {
                        player.sendMessage(String.valueOf(Element.WATER.getColor()) + getMoonsetMessage());
                    }
                    if (!bPlayer.hasElement(Element.FIRE) || !player.hasPermission("bending.message.daymessage")) {
                        continue;
                    }
                    player.sendMessage(String.valueOf(Element.FIRE.getColor()) + getSunriseMessage());
                }
            }
        }
    }
    
    private int getThreadSpeed() {
        int speed = ConfigManager.defaultConfig.get().getInt("Thread.BaseSpeed");
        final double tps = TpsManager.get();
        if (tps <= ConfigManager.defaultConfig.get().getInt("Thread.StartTPS")) {
            int mod = (int)(20.0 - tps);
            mod = ((mod <= 0) ? 0 : mod);
            speed += mod * ConfigManager.defaultConfig.get().getInt("Thread.MidificatorTPS");
        }
        if (speed >= ConfigManager.defaultConfig.get().getInt("Thread.MaxSpeed")) {
            speed = ConfigManager.defaultConfig.get().getInt("Thread.MaxSpeed");
        }
        if (ConfigManager.defaultConfig.get().getBoolean("Thread.DebugShowSpeed")) {
            System.out.println("Speed: " + speed);
        }
        return speed;
    }
    
    @Override
    public void run() {
        while (!Thread.interrupted()) {
            try {
                Thread.sleep(this.getThreadSpeed());
            }
            catch (final InterruptedException e1) {
                e1.printStackTrace();
                return;
            }
            try {
                this.interval = System.currentTimeMillis() - this.time;
                this.time = System.currentTimeMillis();
                ProjectKorra.time_step = this.interval;
                new BukkitRunnable() {
                    public void run() {
                        CoreAbility.progressAll();
                        TempPotionEffect.progressAll();
                        RevertChecker.revertAirBlocks();
                        HorizontalVelocityTracker.updateAll();
                        TempArmor.cleanup();
                    }
                }.runTask((Plugin)ProjectKorra.plugin);
                this.handleDayNight();
                this.handleCooldowns();
                for (Player player : Bukkit.getOnlinePlayers()) {
                    if (Bloodbending.isBloodbent((Entity)player)) {
                        ActionBar.sendActionBar(String.valueOf(Element.BLOOD.getColor()) + "* Bloodbent *", player);
                    }
                    else {
                        if (!MetalClips.isControlled((LivingEntity)player)) {
                            continue;
                        }
                        ActionBar.sendActionBar(String.valueOf(Element.METAL.getColor()) + "* MetalClipped *", player);
                    }
                }
            }
            catch (final Exception e2) {
                e2.printStackTrace();
            }
        }
    }
    
    @Generated
    public static BendingManager getInstance() {
        return BendingManager.instance;
    }
    
    static {
        BendingManager.events = (Map<World, String>)FastMap.newMap();
    }
}
