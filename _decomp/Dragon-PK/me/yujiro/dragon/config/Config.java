// 
// Decompiled by Procyon v0.6.0
// 

package me.yujiro.dragon.config;

import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.configuration.file.FileConfiguration;
import me.yujiro.dragon.Dragon;

public class Config
{
    private static ConfigFile main;
    static Dragon plugin;
    
    public Config(final Dragon plugin) {
        Config.plugin = plugin;
        Config.main = new ConfigFile("config");
        this.loadConfig();
    }
    
    public static FileConfiguration getConfig() {
        return Config.main.getConfig();
    }
    
    public void loadConfig() {
        final FileConfiguration config = Dragon.plugin.getConfig();
        config.addDefault("Dragon.DragonsBreath.Cooldown", (Object)5000L);
        config.addDefault("Dragon.DragonsBreath.ChargeTime", (Object)1000L);
        config.addDefault("Dragon.DragonsBreath.Duration", (Object)10000L);
        config.addDefault("Dragon.DragonsBreath.Damage", (Object)0.5);
        config.addDefault("Dragon.DragonsBreath.Range", (Object)6.0);
        config.addDefault("Dragon.DragonsBreath.FireHelixes", (Object)2);
        config.addDefault("Dragon.DragonsJet.Cooldown", (Object)10000L);
        config.addDefault("Dragon.DragonsJet.ManaTotal", (Object)50.0);
        config.addDefault("Dragon.DragonsJet.ManaRegenPerSecond", (Object)2.0);
        config.addDefault("Dragon.DragonsJet.ManaUseHoverPerSecond", (Object)4.0);
        config.addDefault("Dragon.DragonsJet.ManaUseLeap", (Object)10.0);
        config.addDefault("Dragon.DragonsJet.ManaUseSlowFlyPerSecond", (Object)5.0);
        config.addDefault("Dragon.DragonsJet.ManaUseFastFlyPerSecond", (Object)7.0);
        config.addDefault("Dragon.DragonsJet.LeapSpeed", (Object)5.0);
        config.addDefault("Dragon.DragonsJet.SlowFlySpeed", (Object)0.7);
        config.addDefault("Dragon.DragonsJet.FastFlySpeed", (Object)1.0);
        config.addDefault("Dragon.DragonsComet.Cooldown", (Object)5000L);
        config.addDefault("Dragon.DragonsComet.ChargeTime", (Object)2000L);
        config.addDefault("Dragon.DragonsComet.CometRadius", (Object)3.0);
        config.addDefault("Dragon.DragonsComet.ChargeRadius", (Object)5.0);
        config.addDefault("Dragon.DragonsComet.HitboxRadius", (Object)3.5);
        config.addDefault("Dragon.DragonsComet.Speed", (Object)1.5);
        config.addDefault("Dragon.DragonsComet.Damage", (Object)2.5);
        config.addDefault("Dragon.DragonsComet.Knockback", (Object)2.0);
        config.addDefault("Dragon.DragonsComet.Range", (Object)40.0);
        config.addDefault("Dragon.DragonsScales.Cooldown", (Object)2000L);
        config.addDefault("Dragon.DragonsScales.Duration", (Object)3000L);
        config.addDefault("Dragon.DragonsScales.ClickRadius", (Object)2.0);
        config.addDefault("Dragon.DragonsScales.ShiftRange", (Object)10.0);
        config.addDefault("Dragon.DragonsScales.ShiftLength", (Object)6.0);
        config.addDefault("Dragon.DragonsScales.ShiftGrowSpeed", (Object)1.0);
        config.addDefault("Dragon.DragonsScales.ShiftHeight", (Object)4.0);
        config.addDefault("Dragon.DragonsScales.CollisionRadius", (Object)0.2);
        config.addDefault("Dragon.DragonsSlam.Cooldown", (Object)10000L);
        config.addDefault("Dragon.DragonsSlam.MaxRadius", (Object)15.0);
        config.addDefault("Dragon.DragonsSlam.Speed", (Object)1.0);
        config.addDefault("Dragon.DragonsSlam.AngleIncrement", (Object)50.0);
        config.addDefault("Dragon.DragonsSlam.Damage", (Object)2.5);
        config.addDefault("Dragon.DragonsSlam.JumpHeight", (Object)1.0);
        config.addDefault("Dragon.DragonsSlam.Hitbox", (Object)1.0);
        config.addDefault("Dragon.DragonsBolt.Cooldown", (Object)5000L);
        config.addDefault("Dragon.DragonsBolt.Speed", (Object)1.0);
        config.addDefault("Dragon.DragonsBolt.Damage", (Object)1.5);
        config.addDefault("Dragon.DragonsBolt.Range", (Object)30.0);
        config.addDefault("Dragon.DragonsBolt.Hitbox", (Object)1.5);
        ConfigManager.languageConfig.save();
        config.options().copyDefaults(true);
        Config.plugin.saveConfig();
    }
}
