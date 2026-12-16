// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.config;

import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.configuration.file.FileConfiguration;
import me.xnuminousx.spirits.Main;

public class Config
{
    static Main plugin;
    private static ConfigFile main;
    
    public Config(final Main plugin) {
        Config.plugin = plugin;
        Config.main = new ConfigFile("config");
        this.loadConfig();
    }
    
    public static FileConfiguration getConfig() {
        return Config.main.getConfig();
    }
    
    public void loadConfig() {
        final FileConfiguration config = Main.plugin.getConfig();
        final FileConfiguration rankConfig = ConfigManager.languageConfig.get();
        final FileConfiguration langConfig = config;
        rankConfig.addDefault("Chat.Colors.Spirit", (Object)"DARK_AQUA");
        rankConfig.addDefault("Chat.Colors.SpiritSub", (Object)"DARK_PURPLE");
        rankConfig.addDefault("Chat.Colors.LightSpirit", (Object)"AQUA");
        rankConfig.addDefault("Chat.Colors.LightSpiritSub", (Object)"WHITE");
        rankConfig.addDefault("Chat.Colors.DarkSpirit", (Object)"BLUE");
        rankConfig.addDefault("Chat.Colors.DarkSpiritSub", (Object)"DARK_GRAY");
        rankConfig.addDefault("Chat.Prefixes.Spirit", (Object)"[Spirit]");
        rankConfig.addDefault("Chat.Prefixes.LightSpirit", (Object)"[LightSpirit]");
        rankConfig.addDefault("Chat.Prefixes.DarkSpirit", (Object)"[DarkSpirit]");
        langConfig.addDefault("Language.Abilities.Spirit.Agility.Description", (Object)"This ability offers you 2 modes of mobility. The first being the ability to dash forward very quickly. The second being the ability to soar through the skies as if gravity is non-existant.");
        langConfig.addDefault("Language.Abilities.Spirit.Agility.Instructions", (Object)"Left-Click: Dash \u23d0 Hold shift: Soar");
        langConfig.addDefault("Language.Abilities.Spirit.Possess.Description", (Object)"A very ancient ability of Spirits is the ability to jump inside the body of a human. As a Spirit, you'll be able to possess a human for a short amount of time and do harm. While this ability is active, both the Spirit and the target will be motionless.");
        langConfig.addDefault("Language.Abilities.Spirit.Possess.Instructions", (Object)"Hold shift and look at a human.");
        langConfig.addDefault("Language.Abilities.Spirit.Phase.Description", (Object)"This advanced combo allows a Spirit to dematerialize into a state where they can walk through walls and fly around a certain radius. They are able to do this because of their unqiue molecular makeup not seen in any other being!");
        langConfig.addDefault("Language.Abilities.Spirit.Phase.Instructions", (Object)"Vanish (Left-click 2x) > Possess (Tap-shift) > Vanish (Left-click) \u23d0 To Exit: Vanish (Tap-shift)");
        langConfig.addDefault("Language.Abilities.Spirit.Vanish.Description", (Object)"Spirits are often seen disappearing into thin air and then reappearing somewhere different. With this ability, you can harness that power as well! However, there is a certain duration you are able to vanish for an a radius of how far away from your original location you're allowed to get!");
        langConfig.addDefault("Language.Abilities.Spirit.Vanish.Instructions", (Object)"Hold shift: Disappear \u23d0 Release shift: Reappear");
        langConfig.addDefault("Language.Abilities.LightSpirit.Alleviate.Description", (Object)"The healing ability for LightSpirits, this allows you to heal yourself and others! When healing, whoever is being healed will be removed of ANY negative potion effects aswell as recieve regeneration for a period of time.");
        langConfig.addDefault("Language.Abilities.LightSpirit.Alleviate.Instructions", (Object)"Hold Shift while lookat at a target: Heal them \u23d0 Hold Shift while looking away: Heal yourself.");
        langConfig.addDefault("Language.Abilities.LightSpirit.Rejuvenate.Description", (Object)"After executing the combo sequence, you will mark the ground with positively charged spiritual energy for a duration of time. Entities can come to this location to heal themselves, but dark creatures must beware!");
        langConfig.addDefault("Language.Abilities.LightSpirit.Rejuvenate.Instructions", (Object)"Alleviate (Shift down) > Alleviate (Right-Click block) > Alleviate (Release shift)");
        langConfig.addDefault("Language.Abilities.LightSpirit.Orb.Description", (Object)"Plant an orb of positive energy on the ground which awaits for oncoming entities. If the orb detects something moving past it, it'll expand and harm anyone in its wake! More features to come...");
        langConfig.addDefault("Language.Abilities.LightSpirit.Orb.Instructions", (Object)"Hold shift until you see particles. Release shift while looking at an area nearby on the ground to plant it there.");
        langConfig.addDefault("Language.Abilities.DarkSpirit.Intoxicate.Description", (Object)"Sacrifice some of your energy to pour a bit of chaos into the souls of your nearby enemies by taking away their positive potion effects and adding negative ones. Then watch as it destroys them from the inside out! The great spirit Vaatu was known to have this influence over other unbalanced Spirits.");
        langConfig.addDefault("Language.Abilities.DarkSpirit.Intoxicate.Instructions", (Object)"Hold shift");
        langConfig.addDefault("Language.Abilities.LightSpirit.Shelter.Description", (Object)"A very useful tactic when group battling, a light spirit can temporarily shield a friend or even a foe from incoming enemies. Additionally, they have the options to shield themselves!");
        langConfig.addDefault("Language.Abilities.LightSpirit.Shelter.Instructions", (Object)"Left click: Shield others \u23d0 Hold shift: Shield yourself.");
        langConfig.addDefault("Language.Abilities.DarkSpirit.Infest.Description", (Object)"After executing the combo sequence, you will mark the ground with negatively charged spiritual energy for a duration of time. Monsters can come to this location for strength, but any other entities must beware!");
        langConfig.addDefault("Language.Abilities.DarkSpirit.Infest.Instructions", (Object)"Intoxicate (Shift down) > Intoxicate (Right-Click block) > Intoxicate (Release shift)");
        langConfig.addDefault("Language.Abilities.DarkSpirit.Shackle.Description", (Object)"With this technique a DarkSpirit is able to temporarily trap an anyone dead in their tracks, even if you can't see them! Useful for a quick get away...");
        langConfig.addDefault("Language.Abilities.DarkSpirit.Shackle.Instructions", (Object)"Left click");
        langConfig.addDefault("Language.Abilities.DarkSpirit.Strike.Description", (Object)"The most basic ability of an aggressive, unbalanced Spirit is to rush towards their enemy and try to bite them in 1 swift motion. When you activate this ability, you'll see your target zone. If your target zone gets in range of another entity, you'll be rushed over to them an deal damage.");
        langConfig.addDefault("Language.Abilities.DarkSpirit.Strike.Instructions", (Object)"Left-Click to trigger target spectacle");
        langConfig.addDefault("Language.Abilities.Water.Purify.Description", (Object)"A rare technique practice amongst waterbenders is the ability to influence a Spirits nature towards either the darkness or the light. Using this ability, you can influence a DarkSpirit to be peaceful and guide them towards the light.");
        langConfig.addDefault("Language.Abilities.Water.Purify.Instructions", (Object)"Hold shift while looking at an entity");
        langConfig.addDefault("Language.Abilities.Water.Corrupt.Description", (Object)"A rare technique practice amongst waterbenders is the ability to influence a Spirits nature towards either the darkness or the light. Using this ability, you can influence a LightSpirit to be chaotic and follow the will of the great DarkSpirit, Vatuu.");
        langConfig.addDefault("Language.Abilities.Water.Corrupt.Instructions", (Object)"Hold shift while looking at an entity");
        config.addDefault("Abilities.Spirits.Neutral.Agility.Enabled", (Object)true);
        config.addDefault("Abilities.Spirits.Neutral.Agility.Dash.Cooldown", (Object)2000);
        config.addDefault("Abilities.Spirits.Neutral.Agility.Dash.Distance", (Object)3);
        config.addDefault("Abilities.Spirits.Neutral.Agility.Soar.Cooldown", (Object)4500);
        config.addDefault("Abilities.Spirits.Neutral.Agility.Soar.Duration", (Object)1000);
        config.addDefault("Abilities.Spirits.Neutral.Agility.Soar.Speed", (Object)0.8);
        config.addDefault("Abilities.Spirits.Neutral.Possess.Enabled", (Object)true);
        config.addDefault("Abilities.Spirits.Neutral.Possess.Cooldown", (Object)5000);
        config.addDefault("Abilities.Spirits.Neutral.Possess.Radius", (Object)5);
        config.addDefault("Abilities.Spirits.Neutral.Possess.Damage", (Object)5);
        config.addDefault("Abilities.Spirits.Neutral.Possess.Duration", (Object)2000);
        config.addDefault("Abilities.Spirits.Neutral.Vanish.Enabled", (Object)true);
        config.addDefault("Abilities.Spirits.Neutral.Vanish.Cooldown", (Object)7000);
        config.addDefault("Abilities.Spirits.Neutral.Vanish.Duration", (Object)10000);
        config.addDefault("Abilities.Spirits.Neutral.Vanish.ChargeTime", (Object)1500);
        config.addDefault("Abilities.Spirits.Neutral.Vanish.Range", (Object)20);
        config.addDefault("Abilities.Spirits.Neutral.Vanish.Radius", (Object)10);
        config.addDefault("Abilities.Spirits.Neutral.Vanish.ParticleFrequency", (Object)5);
        config.addDefault("Abilities.Spirits.Neutral.Vanish.RemoveFire", (Object)true);
        config.addDefault("Abilities.Spirits.Neutral.Vanish.DivideRange.Enabled", (Object)true);
        config.addDefault("Abilities.Spirits.Neutral.Vanish.DivideRange.HealthRequired", (Object)10);
        config.addDefault("Abilities.Spirits.Neutral.Vanish.DivideRange.DivideFactor", (Object)2);
        config.addDefault("Abilities.Spirits.Neutral.Combo.Phase.Enabled", (Object)true);
        config.addDefault("Abilities.Spirits.Neutral.Combo.Phase.Cooldown", (Object)20000);
        config.addDefault("Abilities.Spirits.Neutral.Combo.Phase.Duration", (Object)10000);
        config.addDefault("Abilities.Spirits.Neutral.Combo.Phase.Range", (Object)10);
        config.addDefault("Abilities.Spirits.Neutral.Combo.Phase.MinHealth", (Object)6);
        config.addDefault("Abilities.Spirits.Neutral.Combo.Phase.Vanish.ApplyCooldown", (Object)true);
        config.addDefault("Abilities.Spirits.Neutral.Combo.Phase.Vanish.Cooldown", (Object)20000);
        config.addDefault("Abilities.Spirits.LightSpirit.Alleviate.Enabled", (Object)true);
        config.addDefault("Abilities.Spirits.LightSpirit.Alleviate.Others.Cooldown", (Object)5000);
        config.addDefault("Abilities.Spirits.LightSpirit.Alleviate.Others.Range", (Object)5);
        config.addDefault("Abilities.Spirits.LightSpirit.Alleviate.Others.PotionInterval", (Object)2000);
        config.addDefault("Abilities.Spirits.LightSpirit.Alleviate.Others.HealInterval", (Object)5000);
        config.addDefault("Abilities.Spirits.LightSpirit.Alleviate.Others.SelfDamage", (Object)6);
        config.addDefault("Abilities.Spirits.LightSpirit.Alleviate.Others.ParticleColor (Has to be 6 characters)", (Object)"FFFFFF");
        config.addDefault("Abilities.Spirits.LightSpirit.Alleviate.Self.Cooldown", (Object)5000);
        config.addDefault("Abilities.Spirits.LightSpirit.Alleviate.Self.ChargeTime", (Object)2000);
        config.addDefault("Abilities.Spirits.LightSpirit.Alleviate.Self.HealDuration", (Object)1.5);
        config.addDefault("Abilities.Spirits.LightSpirit.Alleviate.Self.NightVisionDuration", (Object)1.5);
        config.addDefault("Abilities.Spirits.LightSpirit.Alleviate.Self.RemoveNegativePotionEffects", (Object)true);
        config.addDefault("Abilities.Spirits.LightSpirit.Alleviate.Self.ParticleColor (Has to be 6 characters)", (Object)"FFFFFF");
        config.addDefault("Abilities.Spirits.LightSpirit.Orb.Enabled", (Object)true);
        config.addDefault("Abilities.Spirits.LightSpirit.Orb.Cooldown", (Object)10000);
        config.addDefault("Abilities.Spirits.LightSpirit.Orb.ChargeTime", (Object)2000);
        config.addDefault("Abilities.Spirits.LightSpirit.Orb.Duration", (Object)30000);
        config.addDefault("Abilities.Spirits.LightSpirit.Orb.Damage", (Object)3);
        config.addDefault("Abilities.Spirits.LightSpirit.Orb.PlaceRange", (Object)20);
        config.addDefault("Abilities.Spirits.LightSpirit.Orb.DetonateRange", (Object)3);
        config.addDefault("Abilities.Spirits.LightSpirit.Orb.EffectRange", (Object)5);
        config.addDefault("Abilities.Spirits.LightSpirit.Orb.BlindnessDuration", (Object)120);
        config.addDefault("Abilities.Spirits.LightSpirit.Orb.NauseaDuration", (Object)300);
        config.addDefault("Abilities.Spirits.LightSpirit.Orb.PotionPower", (Object)2);
        config.addDefault("Abilities.Spirits.LightSpirit.Orb.RequireGround", (Object)true);
        config.addDefault("Abilities.Spirits.LightSpirit.Shelter.Enabled", (Object)true);
        config.addDefault("Abilities.Spirits.LightSpirit.Shelter.RemoveOnDamage", (Object)true);
        config.addDefault("Abilities.Spirits.LightSpirit.Shelter.Duration", (Object)7000);
        config.addDefault("Abilities.Spirits.LightSpirit.Shelter.Range", (Object)20);
        config.addDefault("Abilities.Spirits.LightSpirit.Shelter.Others.ClickDelay", (Object)2000);
        config.addDefault("Abilities.Spirits.LightSpirit.Shelter.Others.Cooldown", (Object)10000);
        config.addDefault("Abilities.Spirits.LightSpirit.Shelter.Self.Cooldown", (Object)10000);
        config.addDefault("Abilities.Spirits.LightSpirit.Shelter.Others.ShieldSize", (Object)5);
        config.addDefault("Abilities.Spirits.LightSpirit.Shelter.Self.ShieldSize", (Object)4);
        config.addDefault("Abilities.Spirits.LightSpirit.Shelter.Others.KnockbackPower", (Object)1);
        config.addDefault("Abilities.Spirits.LightSpirit.Shelter.Self.KnockbackPower", (Object)1);
        config.addDefault("Abilities.Spirits.LightSpirit.Shelter.RemoveIfFarAway.Enabled", (Object)true);
        config.addDefault("Abilities.Spirits.LightSpirit.Shelter.RemoveIfFarAway.Distance", (Object)5);
        config.addDefault("Abilities.Spirits.LightSpirit.Combo.Rejuvenate.Enabled", (Object)true);
        config.addDefault("Abilities.Spirits.LightSpirit.Combo.Rejuvenate.Cooldown", (Object)15000);
        config.addDefault("Abilities.Spirits.LightSpirit.Combo.Rejuvenate.Duration", (Object)10000);
        config.addDefault("Abilities.Spirits.LightSpirit.Combo.Rejuvenate.Radius", (Object)5);
        config.addDefault("Abilities.Spirits.LightSpirit.Combo.Rejuvenate.Damage", (Object)1);
        config.addDefault("Abilities.Spirits.LightSpirit.Combo.Rejuvenate.EffectInterval", (Object)10);
        config.addDefault("Abilities.Spirits.LightSpirit.Combo.Rejuvenate.HurtDarkSpirits", (Object)true);
        config.addDefault("Abilities.Spirits.LightSpirit.Combo.Rejuvenate.HurtMonsters", (Object)true);
        config.addDefault("Abilities.Spirits.LightSpirit.Combo.Rejuvenate.AlwaysHeal", (Object)false);
        config.addDefault("Abilities.Spirits.DarkSpirit.Intoxicate.Enabled", (Object)true);
        config.addDefault("Abilities.Spirits.DarkSpirit.Intoxicate.Cooldown", (Object)5000);
        config.addDefault("Abilities.Spirits.DarkSpirit.Intoxicate.Radius", (Object)5);
        config.addDefault("Abilities.Spirits.DarkSpirit.Intoxicate.PotionInterval", (Object)2000);
        config.addDefault("Abilities.Spirits.DarkSpirit.Intoxicate.HarmInterval", (Object)5000);
        config.addDefault("Abilities.Spirits.DarkSpirit.Intoxicate.SelfDamage", (Object)4);
        config.addDefault("Abilities.Spirits.DarkSpirit.Intoxicate.ParticleColor (Has to be 6 characters)", (Object)"BD0000");
        config.addDefault("Abilities.Spirits.DarkSpirit.Shackle.Enabled", (Object)true);
        config.addDefault("Abilities.Spirits.DarkSpirit.Shackle.Cooldown", (Object)5000);
        config.addDefault("Abilities.Spirits.DarkSpirit.Shackle.Duration", (Object)2500);
        config.addDefault("Abilities.Spirits.DarkSpirit.Shackle.Range", (Object)20);
        config.addDefault("Abilities.Spirits.DarkSpirit.Shackle.Radius", (Object)2);
        config.addDefault("Abilities.Spirits.DarkSpirit.Strike.Enabled", (Object)true);
        config.addDefault("Abilities.Spirits.DarkSpirit.Strike.Cooldown", (Object)4000);
        config.addDefault("Abilities.Spirits.DarkSpirit.Strike.Range", (Object)5);
        config.addDefault("Abilities.Spirits.DarkSpirit.Strike.Damage", (Object)3);
        config.addDefault("Abilities.Spirits.DarkSpirit.Combo.Infest.Enabled", (Object)true);
        config.addDefault("Abilities.Spirits.DarkSpirit.Combo.Infest.Cooldown", (Object)15000);
        config.addDefault("Abilities.Spirits.DarkSpirit.Combo.Infest.Duration", (Object)10000);
        config.addDefault("Abilities.Spirits.DarkSpirit.Combo.Infest.Radius", (Object)8);
        config.addDefault("Abilities.Spirits.DarkSpirit.Combo.Infest.EffectInterval", (Object)10);
        config.addDefault("Abilities.Spirits.DarkSpirit.Combo.Infest.Damage", (Object)1);
        config.addDefault("Abilities.Spirits.DarkSpirit.Combo.Infest.DamageEntities", (Object)true);
        config.addDefault("Abilities.Spirits.DarkSpirit.Combo.Infest.HealDarkSpirits", (Object)true);
        config.addDefault("Abilities.Spirits.Water.Purify.Enabled", (Object)true);
        config.addDefault("Abilities.Spirits.Water.Purify.Cooldown", (Object)5000);
        config.addDefault("Abilities.Spirits.Water.Purify.Duration", (Object)20000);
        config.addDefault("Abilities.Spirits.Water.Purify.Range", (Object)10);
        config.addDefault("Abilities.Spirits.Water.Purify.SetElement", (Object)true);
        config.addDefault("Abilities.Spirits.Water.Corrupt.Enabled", (Object)true);
        config.addDefault("Abilities.Spirits.Water.Corrupt.Cooldown", (Object)5000);
        config.addDefault("Abilities.Spirits.Water.Corrupt.Duration", (Object)20000);
        config.addDefault("Abilities.Spirits.Water.Corrupt.Range", (Object)10);
        config.addDefault("Abilities.Spirits.Water.Corrupt.SetElement", (Object)true);
        ConfigManager.languageConfig.save();
        config.options().copyDefaults(true);
        Config.plugin.saveConfig();
    }
}
