// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.MythicMobs;

import io.lumine.mythic.api.config.MythicLineConfig;
import io.lumine.mythic.api.skills.targeters.ISkillTargeter;
import dev.lone.itemsadder.Core.OtherPlugins.MythicMobs.targeters.BoneTargeter;
import io.lumine.mythic.bukkit.events.MythicTargeterLoadEvent;
import ia.m.eL;
import io.lumine.mythic.api.drops.IDrop;
import dev.lone.itemsadder.Core.OtherPlugins.MythicMobs.drops.CustomItemDrop;
import ia.m.G;
import io.lumine.mythic.bukkit.events.MythicDropLoadEvent;
import org.bukkit.event.EventHandler;
import io.lumine.mythic.api.skills.ISkillMechanic;
import dev.lone.itemsadder.Core.OtherPlugins.MythicMobs.mechanics.DismountMechanic;
import dev.lone.itemsadder.Core.OtherPlugins.MythicMobs.mechanics.MountMechanic;
import dev.lone.itemsadder.Core.OtherPlugins.MythicMobs.mechanics.BoneMechanic;
import dev.lone.itemsadder.Core.OtherPlugins.MythicMobs.mechanics.CustomEntityMechanic;
import io.lumine.mythic.bukkit.events.MythicMechanicLoadEvent;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import ia.m.sf;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;

public class MythicMobsHook implements Listener
{
    private static MythicMobsHook instance;
    
    public static MythicMobsHook inst() {
        if (MythicMobsHook.instance == null) {
            MythicMobsHook.instance = new MythicMobsHook();
        }
        return MythicMobsHook.instance;
    }
    
    public void register(final Plugin plugin) {
        sf.a((Listener)inst(), plugin);
    }
    
    public static void reload() {
        if (MythicMobsHook.instance != null) {
            Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "mythicmobs reload");
        }
    }
    
    public void unregister() {
        if (MythicMobsHook.instance != null) {
            sf.a((Listener)MythicMobsHook.instance);
        }
    }
    
    @EventHandler
    public void onMythicMechanicLoad(final MythicMechanicLoadEvent mythicMechanicLoadEvent) {
        Object o = null;
        final String lowerCase = mythicMechanicLoadEvent.getMechanicName().toLowerCase();
        switch (lowerCase) {
            case "customentity": {
                o = new CustomEntityMechanic(mythicMechanicLoadEvent.getContainer(), mythicMechanicLoadEvent.getConfig().getLine(), mythicMechanicLoadEvent.getConfig());
                break;
            }
            case "bone": {
                o = new BoneMechanic(mythicMechanicLoadEvent.getContainer(), mythicMechanicLoadEvent.getConfig().getLine(), mythicMechanicLoadEvent.getConfig());
                break;
            }
            case "mountentity": {
                o = new MountMechanic(mythicMechanicLoadEvent.getContainer(), mythicMechanicLoadEvent.getConfig().getLine(), mythicMechanicLoadEvent.getConfig());
                break;
            }
            case "dismountentity": {
                o = new DismountMechanic(mythicMechanicLoadEvent.getContainer(), mythicMechanicLoadEvent.getConfig().getLine(), mythicMechanicLoadEvent.getConfig());
                break;
            }
        }
        if (o != null) {
            mythicMechanicLoadEvent.register((ISkillMechanic)o);
        }
    }
    
    @EventHandler
    public void onMythicDropLoad(final MythicDropLoadEvent mythicDropLoadEvent) {
        final eL n = G.k().n(mythicDropLoadEvent.getConfig().getKey());
        if (n != null) {
            mythicDropLoadEvent.register((IDrop)new CustomItemDrop(mythicDropLoadEvent.getConfig(), mythicDropLoadEvent.getContainer().getLine(), n));
        }
    }
    
    @EventHandler
    public void onMythicTargeterLoad(final MythicTargeterLoadEvent mythicTargeterLoadEvent) {
        Object o = null;
        final String lowerCase = mythicTargeterLoadEvent.getTargeterName().toLowerCase();
        switch (lowerCase) {
            case "bone": {
                o = new BoneTargeter(mythicTargeterLoadEvent.getConfig());
                break;
            }
        }
        if (o != null) {
            mythicTargeterLoadEvent.register((ISkillTargeter)o);
        }
    }
    
    public static boolean hasProp(final MythicLineConfig mythicLineConfig, final String s) {
        return mythicLineConfig.getString(s) != null;
    }
    
    public static Integer getInteger(final MythicLineConfig mythicLineConfig, final String s) {
        if (hasProp(mythicLineConfig, s)) {
            return mythicLineConfig.getInteger(s);
        }
        return null;
    }
    
    public static Boolean getBoolean(final MythicLineConfig mythicLineConfig, final String s) {
        if (hasProp(mythicLineConfig, s)) {
            return mythicLineConfig.getBoolean(s);
        }
        return null;
    }
    
    public static Integer getInteger(final MythicLineConfig mythicLineConfig, final String[] array) {
        for (int length = array.length, i = 0; i < length; ++i) {
            final Integer integer = getInteger(mythicLineConfig, array[i]);
            if (integer != null) {
                return integer;
            }
        }
        return null;
    }
    
    public static Boolean getBoolean(final MythicLineConfig mythicLineConfig, final String[] array) {
        for (int length = array.length, i = 0; i < length; ++i) {
            final Boolean boolean1 = getBoolean(mythicLineConfig, array[i]);
            if (boolean1 != null) {
                return boolean1;
            }
        }
        return null;
    }
}
