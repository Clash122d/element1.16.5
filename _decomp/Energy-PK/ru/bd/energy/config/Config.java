// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.config;

import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.configuration.file.FileConfiguration;
import ru.bd.energy.Energy;

public class Config
{
    static Energy plugin;
    private static ConfigFile main;
    
    public Config(final Energy plugin) {
        Config.plugin = plugin;
        Config.main = new ConfigFile("config");
        this.loadConfig();
    }
    
    public static FileConfiguration getConfig() {
        return Config.main.getConfig();
    }
    
    public void loadConfig() {
        final FileConfiguration config = Energy.plugin.getConfig();
        final FileConfiguration rankConfig = ConfigManager.languageConfig.get();
        rankConfig.addDefault("Chat.Colors.Energy", (Object)"DARK_PURPLE");
        rankConfig.addDefault("Chat.Prefixes.Energy", (Object)"[Energy]");
        config.addDefault("Energy.EnergyBlast.Cooldown", (Object)1000L);
        config.addDefault("Energy.EnergyBlast.Damage", (Object)2.0);
        config.addDefault("Energy.EnergyBlast.Range", (Object)20.0);
        config.addDefault("Energy.EnergyBlast.HitboxRadius", (Object)1.0);
        config.addDefault("Energy.EnergyBlast.Speed", (Object)1.0);
        config.addDefault("Energy.EnergyBlast.Shots", (Object)3);
        config.addDefault("Energy.EnergyDash.Speed", (Object)3.0);
        config.addDefault("Energy.EnergyDash.Cooldown", (Object)2000L);
        config.addDefault("Energy.EnergyDash.NoDamageSeconds", (Object)1);
        config.addDefault("Energy.EnergyRage.Cooldown", (Object)3000L);
        config.addDefault("Energy.EnergyRage.Damage", (Object)2.0);
        config.addDefault("Energy.EnergyRage.Range", (Object)30.0);
        config.addDefault("Energy.EnergyRage.HitboxRadius", (Object)1);
        config.addDefault("Energy.EnergyRage.Speed", (Object)1.0);
        config.addDefault("Energy.EnergyRage.Heads", (Object)5);
        config.addDefault("Energy.EnergyRage.ExplosionRadius", (Object)3);
        config.addDefault("Energy.EnergyRage.RevertTime", (Object)2000);
        config.addDefault("Energy.EnergyHole.Cooldown", (Object)5000);
        config.addDefault("Energy.EnergyHole.Radius", (Object)10);
        config.addDefault("Energy.EnergyHole.Power", (Object)0.2);
        config.addDefault("Energy.EnergyHole.Damage", (Object)10);
        config.addDefault("Energy.PowerVines.Cooldown", (Object)5000);
        config.addDefault("Energy.PowerVines.VinesCount", (Object)7);
        config.addDefault("Energy.PowerVines.VinesRadius", (Object)0.34);
        config.addDefault("Energy.PowerVines.ActionTime", (Object)7000);
        config.addDefault("Energy.PowerVines.VineHeight", (Object)7);
        config.addDefault("Energy.PowerVines.SpawnRadius", (Object)5);
        config.addDefault("Energy.PowerVines.DamagePerSecond", (Object)2);
        config.addDefault("Energy.PowerfulSplash.Cooldown", (Object)2000);
        config.addDefault("Energy.PowerfulSplash.Range", (Object)20);
        config.addDefault("Energy.PowerfulSplash.DamageRadius", (Object)1);
        config.addDefault("Energy.PowerfulSplash.Damage", (Object)2);
        config.addDefault("Energy.PowerfulSplash.PointsInterval", (Object)0.3);
        config.addDefault("Energy.PowerfulSplash.LineLength", (Object)3);
        config.addDefault("Energy.PowerfulSplash.PrepareTime", (Object)3000);
        config.addDefault("Energy.PowerfulSplash.ActionTime", (Object)3000);
        config.addDefault("Energy.EnergySphere.Damage", (Object)1);
        config.addDefault("Energy.EnergySphere.Cooldown", (Object)5000);
        config.addDefault("Energy.EnergySphere.SphereRadius", (Object)5);
        config.addDefault("Energy.EnergySphere.RingsDensityRatio", (Object)0.05);
        config.addDefault("Energy.EnergySphere.DensityRatio", (Object)0.06);
        config.addDefault("Energy.EnergySphere.ActionTime", (Object)5000);
        config.addDefault("Energy.EnergySphere.DamageInterval", (Object)2000);
        config.addDefault("Energy.EnergyState.Cooldown", (Object)5000);
        config.addDefault("Energy.EnergyState.PrepareTime", (Object)2000);
        config.addDefault("Energy.EnergyState.ActionTime", (Object)5000);
        config.addDefault("Energy.EnergyState.NoMagicTime", (Object)10000);
        config.addDefault("Energy.EnergyState.ParticleDistance", (Object)0.3);
        config.addDefault("Energy.EnergyState.SneakParticleDistanceDifference", (Object)0.125);
        config.addDefault("Energy.EnergyState.EyesDistanceFromCenter", (Object)0.2);
        config.addDefault("Energy.EnergyTp.Cooldown", (Object)5000);
        config.addDefault("Energy.EnergyTp.TeleportationRadius", (Object)5);
        config.addDefault("Energy.EnergyTp.Damage", (Object)2);
        config.addDefault("Energy.EnergyTp.DamageRadius", (Object)5);
        config.addDefault("Energy.EnergyTp.ParticlesForTick", (Object)20);
        config.addDefault("Energy.EnergyTp.ActionTime", (Object)5000);
        config.addDefault("Energy.EnergyFists.Cooldown", (Object)30000);
        config.addDefault("Energy.EnergyFists.ChargeTime", (Object)2000);
        config.addDefault("Energy.EnergyFists.Duration", (Object)7000);
        config.addDefault("Energy.EnergyFists.EffectDuration", (Object)60);
        config.addDefault("Energy.EnergyFists.Damage", (Object)2);
        config.addDefault("Energy.Escape.Cooldown", (Object)10000);
        config.addDefault("Energy.Escape.Duration", (Object)10000);
        ConfigManager.languageConfig.save();
        config.options().copyDefaults(true);
        Config.plugin.saveConfig();
    }
}
