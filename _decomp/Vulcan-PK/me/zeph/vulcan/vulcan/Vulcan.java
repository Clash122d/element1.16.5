// 
// Decompiled by Procyon v0.6.0
// 

package me.zeph.vulcan.vulcan;

import org.bukkit.configuration.file.FileConfiguration;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import me.zeph.vulcan.listener.AbilityListener;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.plugin.java.JavaPlugin;

public final class Vulcan extends JavaPlugin
{
    public static final String CONFIG_PATH = "ExtraAbilities.Vulcan.Abilities.";
    private static Vulcan instance;
    
    public static Vulcan getInstance() {
        return Vulcan.instance;
    }
    
    public void onEnable() {
        CoreAbility.registerPluginAbilities((JavaPlugin)(Vulcan.instance = this), "me.zeph.vulcan.abilities");
        CoreAbility.registerPluginAbilities((JavaPlugin)this, "me.zeph.vulcan.abilities.combos");
        this.loadConfigs();
        this.registerListeners();
        this.getLogger().info("Successfully enabled Vulcan.");
    }
    
    public void onDisable() {
        this.getLogger().info("Successfully disabled Vulcan.");
    }
    
    private void registerListeners() {
        this.getServer().getPluginManager().registerEvents((Listener)new AbilityListener(), (Plugin)this);
    }
    
    private void loadConfigs() {
        final FileConfiguration configuration = ConfigManager.getConfig();
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..Erupt.range", (Object)20);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..Erupt.hitbox", (Object)1);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..Erupt.speed", (Object)1.5);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..Erupt.cooldown", (Object)3000);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..Erupt.radius", (Object)4);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..Erupt.duration", (Object)5000);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..Erupt.height", (Object)6);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..Erupt.sourcerange", (Object)10);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..Erupt.damage", (Object)0.5);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..Erupt.shots", (Object)4);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaTendrilShot.range", (Object)10);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaTendrilShot.hitbox", (Object)1);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaTendrilShot.speed", (Object)1);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaTendrilShot.cooldown", (Object)3000);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaTendrilShot.damage", (Object)2);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaTendrilShot.riseduration", (Object)250);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaTendril.sourcerange", (Object)10);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaTendril.cooldown", (Object)3000);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaStream.range", (Object)20);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaStream.hitbox", (Object)1);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaStream.speed", (Object)1);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaStream.cooldown", (Object)3000);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaStream.damage", (Object)2);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaStream.sourcerange", (Object)10);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaStream.radius", (Object)2.5);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaPool.range", (Object)10);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaPool.cooldown", (Object)3000);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaPool.radius", (Object)2);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaPool.duration", (Object)2000);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaLine.range", (Object)20);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaLine.hitbox", (Object)1.5);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaLine.speed", (Object)1);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaLine.cooldown", (Object)3000);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaLine.damage", (Object)2);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaLine.sourcerange", (Object)10);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaLine.width", (Object)1.5);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..LavaLine.duration", (Object)3000);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..IgneousShift.range", (Object)10);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..IgneousShift.cooldown", (Object)3000);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..IgneousShift.radius", (Object)2);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..IgneousShift.duration", (Object)4000);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..MagmaMelt.maxheight", (Object)30);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..MagmaMelt.speed", (Object)1);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..MagmaMelt.cooldown", (Object)3000);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..MagmaMelt.radius", (Object)4);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..MagmaMelt.durationmagma", (Object)5000);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..MagmaMelt.durationgrow", (Object)5000);
        configuration.addDefault("ExtraAbilities.Vulcan.Abilities..MagmaMelt.revertduration", (Object)60000);
    }
}
