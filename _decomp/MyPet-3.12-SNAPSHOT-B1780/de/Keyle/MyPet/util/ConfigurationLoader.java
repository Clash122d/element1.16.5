// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util;

import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import java.util.Set;
import java.util.HashSet;
import java.util.Arrays;
import org.bukkit.Material;
import de.Keyle.MyPet.api.util.ConfigItem;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Iterator;
import org.bukkit.event.entity.CreatureSpawnEvent;
import java.util.Collection;
import de.Keyle.MyPet.api.util.Colorizer;
import java.util.List;
import de.Keyle.MyPet.api.util.NameFilter;
import org.bukkit.configuration.file.FileConfiguration;
import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.api.skill.experience.MonsterExperience;
import org.bukkit.entity.EntityType;
import org.bukkit.ChatColor;
import org.bukkit.configuration.InvalidConfigurationException;
import java.io.IOException;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import de.Keyle.MyPet.util.sentry.SentryErrorReporter;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.MyPetApi;

public class ConfigurationLoader
{
    public static void setDefault() {
        FileConfiguration config = MyPetApi.getPlugin().getConfig();
        config.options().header("#################################################################\n           This is the main configuration of MyPet              #\n             You can find more info on the wiki:                #\n  https://wiki.mypet-plugin.de/setup/configurations/config.yml  #\n#################################################################\n");
        config.options().copyHeader(true);
        config.addDefault("MyPet.Update.Check", (Object)Configuration.Update.CHECK);
        config.addDefault("MyPet.Update.Download", (Object)Configuration.Update.DOWNLOAD);
        config.addDefault("MyPet.Update.ReplaceOld", (Object)Configuration.Update.REPLACE_OLD);
        config.addDefault("MyPet.Update.In-Background", (Object)Configuration.Update.ASYNC);
        config.addDefault("MyPet.Update.OP-Notification", (Object)Configuration.Update.SHOW_OP);
        config.addDefault("MyPet.Leash.Consume", (Object)Configuration.Misc.CONSUME_LEASH_ITEM);
        config.addDefault("MyPet.Leash.AllowRanged", (Object)Configuration.Misc.ALLOW_RANGED_LEASHING);
        config.addDefault("MyPet.OwnerCanAttackPet", (Object)Configuration.Misc.OWNER_CAN_ATTACK_PET);
        config.addDefault("MyPet.DisablePetVersusPlayer", (Object)Configuration.Misc.DISABLE_PET_VS_PLAYER);
        config.addDefault("MyPet.RetainEquipmentOnTame", (Object)Configuration.Misc.RETAIN_EQUIPMENT_ON_TAME);
        config.addDefault("MyPet.Make-Pet-Invisible-When-Owner-Is-Invisible", (Object)Configuration.Misc.INVISIBLE_LIKE_OWNER);
        config.addDefault("MyPet.Log.Level", (Object)Configuration.Log.LEVEL);
        config.addDefault("MyPet.Log.Report-Errors", (Object)true);
        config.addDefault("MyPet.Log.Unique-ID", (Object)SentryErrorReporter.getServerUUID().toString());
        config.addDefault("MyPet.Max-Stored-Pet-Count", (Object)Configuration.Misc.MAX_STORED_PET_COUNT);
        config.addDefault("MyPet.Throw-PlayerMoveEvent-While-Riding", (Object)Configuration.Misc.THROW_PLAYER_MOVE_EVENT_WHILE_RIDING);
        config.addDefault("MyPet.Disable-All-Actionbar-Messages", (Object)Configuration.Misc.DISABLE_ALL_ACTIONBAR_MESSAGES);
        config.addDefault("MyPet.OverwriteLanguages", (Object)Configuration.Misc.OVERWRITE_LANGUAGE);
        config.addDefault("MyPet.Right-Click-Command", (Object)Configuration.Misc.RIGHT_CLICK_COMMAND);
        config.addDefault("MyPet.Recall-Pet-After-Despawn", (Object)Configuration.Misc.RECALL_PET_AFTER_DESPAWN);
        config.addDefault("MyPet.Entity.Skip-Target-AI-Ticks", (Object)Configuration.Entity.SKIP_TARGET_AI_TICKS);
        config.addDefault("MyPet.Entity.FollowStartDistance", (Object)Configuration.Entity.MYPET_FOLLOW_START_DISTANCE);
        config.addDefault("MyPet.Repository.Type", (Object)Configuration.Repository.REPOSITORY_TYPE);
        config.addDefault("MyPet.Repository.ConvertFrom", (Object)Configuration.Repository.CONVERT_FROM);
        config.addDefault("MyPet.Repository.LoadDelay", (Object)Configuration.Repository.EXTERNAL_LOAD_DELAY);
        config.addDefault("MyPet.Repository.MySQL.Database", (Object)Configuration.Repository.MySQL.DATABASE);
        config.addDefault("MyPet.Repository.MySQL.TablePrefix", (Object)Configuration.Repository.MySQL.PREFIX);
        config.addDefault("MyPet.Repository.MySQL.Host", (Object)Configuration.Repository.MySQL.HOST);
        config.addDefault("MyPet.Repository.MySQL.Password", (Object)Configuration.Repository.MySQL.PASSWORD);
        config.addDefault("MyPet.Repository.MySQL.User", (Object)Configuration.Repository.MySQL.USER);
        config.addDefault("MyPet.Repository.MySQL.Port", (Object)Configuration.Repository.MySQL.PORT);
        config.addDefault("MyPet.Repository.MySQL.MaxConnections", (Object)Configuration.Repository.MySQL.POOL_SIZE);
        config.addDefault("MyPet.Repository.MySQL.CharacterEncoding", (Object)Configuration.Repository.MySQL.CHARACTER_ENCODING);
        config.addDefault("MyPet.Repository.MongoDB.Database", (Object)Configuration.Repository.MongoDB.DATABASE);
        config.addDefault("MyPet.Repository.MongoDB.CollectionPrefix", (Object)Configuration.Repository.MongoDB.PREFIX);
        config.addDefault("MyPet.Repository.MongoDB.Host", (Object)Configuration.Repository.MongoDB.HOST);
        config.addDefault("MyPet.Repository.MongoDB.Password", (Object)Configuration.Repository.MongoDB.PASSWORD);
        config.addDefault("MyPet.Repository.MongoDB.User", (Object)Configuration.Repository.MongoDB.USER);
        config.addDefault("MyPet.Repository.MongoDB.Port", (Object)Configuration.Repository.MongoDB.PORT);
        config.addDefault("MyPet.Respawn.Time.Disabled", (Object)Configuration.Respawn.DISABLE_AUTO_RESPAWN);
        config.addDefault("MyPet.Respawn.Time.Default.Factor", (Object)Configuration.Respawn.TIME_FACTOR);
        config.addDefault("MyPet.Respawn.Time.Player.Factor", (Object)Configuration.Respawn.TIME_PLAYER_FACTOR);
        config.addDefault("MyPet.Respawn.Time.Default.Fixed", (Object)Configuration.Respawn.TIME_FIXED);
        config.addDefault("MyPet.Respawn.Time.Player.Fixed", (Object)Configuration.Respawn.TIME_PLAYER_FIXED);
        config.addDefault("MyPet.Respawn.EconomyCost.Fixed", (Object)Configuration.Respawn.COSTS_FIXED);
        config.addDefault("MyPet.Respawn.EconomyCost.Factor", (Object)Configuration.Respawn.COSTS_FACTOR);
        config.addDefault("MyPet.Permissions.Enabled", (Object)Configuration.Permissions.ENABLED);
        config.addDefault("MyPet.Permissions.Extended", (Object)Configuration.Permissions.EXTENDED);
        config.addDefault("MyPet.Permissions.Legacy", (Object)Configuration.Permissions.LEGACY);
        config.addDefault("MyPet.LevelSystem.CalculationMode", (Object)Configuration.LevelSystem.CALCULATION_MODE);
        config.addDefault("MyPet.HungerSystem.Active", (Object)Configuration.HungerSystem.USE_HUNGER_SYSTEM);
        config.addDefault("MyPet.HungerSystem.Time", (Object)Configuration.HungerSystem.HUNGER_SYSTEM_TIME);
        config.addDefault("MyPet.HungerSystem.SaturationPerFeed", (Object)Configuration.HungerSystem.HUNGER_SYSTEM_SATURATION_PER_FEED);
        config.addDefault("MyPet.HungerSystem.Affect-Ride-Speed", (Object)Configuration.HungerSystem.AFFECT_RIDE_SPEED);
        config.addDefault("MyPet.HungerSystem.Affect-Beacon-Range", (Object)Configuration.HungerSystem.AFFECT_BEACON_RANGE);
        config.addDefault("MyPet.HungerSystem.Feed-From-Inventory", (Object)Configuration.HungerSystem.FEED_FROM_INVENTORY);
        config.addDefault("MyPet.HungerSystem.Damage.Fixed", (Object)Configuration.HungerSystem.HUNGER_SYSTEM_FIXED);
        config.addDefault("MyPet.HungerSystem.Damage.Factor", (Object)Configuration.HungerSystem.HUNGER_SYSTEM_FACTOR);
        config.addDefault("MyPet.HungerSystem.Damage.Time-Before-Damage", (Object)Configuration.HungerSystem.HUNGER_SYSTEM_TIME_BEFORE_DAMAGE);
        config.addDefault("MyPet.HungerSystem.Damage.can-kill", (Object)Configuration.HungerSystem.HUNGER_SYSTEM_CAN_KILL);
        config.addDefault("MyPet.Skilltree.AutomaticAssignment", (Object)Configuration.Skilltree.AUTOMATIC_SKILLTREE_ASSIGNMENT);
        config.addDefault("MyPet.Skilltree.RandomAssignment", (Object)Configuration.Skilltree.RANDOM_SKILLTREE_ASSIGNMENT);
        config.addDefault("MyPet.Skilltree.ChooseOnce", (Object)Configuration.Skilltree.CHOOSE_SKILLTREE_ONLY_ONCE);
        config.addDefault("MyPet.Skilltree.PreventLevellingWithout", (Object)Configuration.Skilltree.PREVENT_LEVELLING_WITHOUT_SKILLTREE);
        config.addDefault("MyPet.Skilltree.SwitchFee.Fixed", (Object)Configuration.Skilltree.SWITCH_FEE_FIXED);
        config.addDefault("MyPet.Skilltree.SwitchFee.Percent", (Object)Configuration.Skilltree.SWITCH_FEE_PERCENT);
        config.addDefault("MyPet.Skilltree.SwitchFee.Admin", (Object)Configuration.Skilltree.SWITCH_FEE_ADMIN);
        config.addDefault("MyPet.Name.Filter", (Object)Lists.newArrayList((Object[])new String[] { "whore", "fuck" }));
        config.addDefault("MyPet.Name.MaxLength", (Object)Configuration.Name.MAX_LENGTH);
        config.addDefault("MyPet.Name.Tag.Show", (Object)Configuration.Name.Tag.SHOW);
        config.addDefault("MyPet.Name.Tag.Prefix", (Object)Configuration.Name.Tag.PREFIX);
        config.addDefault("MyPet.Name.Tag.Suffix", (Object)Configuration.Name.Tag.SUFFIX);
        config.addDefault("MyPet.Exp.DamageWeightedExperienceDistribution", (Object)Configuration.LevelSystem.Experience.DAMAGE_WEIGHTED_EXPERIENCE_DISTRIBUTION);
        config.addDefault("MyPet.Exp.Passive.Always-Grant-Passive-XP", (Object)Configuration.LevelSystem.Experience.ALWAYS_GRANT_PASSIVE_XP);
        config.addDefault("MyPet.Exp.Passive.PercentPerMonster", (Object)Configuration.LevelSystem.Experience.PASSIVE_PERCENT_PER_MONSTER);
        config.addDefault("MyPet.Exp.Loss.Percent", (Object)Configuration.LevelSystem.Experience.LOSS_PERCENT);
        config.addDefault("MyPet.Exp.Loss.Fixed", (Object)Configuration.LevelSystem.Experience.LOSS_FIXED);
        config.addDefault("MyPet.Exp.Loss.Drop", (Object)Configuration.LevelSystem.Experience.DROP_LOST_EXP);
        config.addDefault("MyPet.Exp.Loss.Allow-Level-Drowngrade", (Object)Configuration.LevelSystem.Experience.ALLOW_LEVEL_DOWNGRADE);
        config.addDefault("MyPet.Exp.Gain.PreventFromSpawnReason", (Object)new ArrayList());
        config.addDefault("MyPet.Exp.LevelCap", (Object)Configuration.LevelSystem.Experience.LEVEL_CAP);
        config.addDefault("MyPet.Exp.Disabled-Worlds", (Object)new String[0]);
        config.addDefault("MyPet.Exp.Modifier.Global", (Object)Configuration.LevelSystem.Experience.Modifier.GLOBAL);
        config.addDefault("MyPet.Exp.Modifier.Use-Permissions", (Object)Configuration.LevelSystem.Experience.Modifier.PERMISSION);
        config.addDefault("MyPet.Skill.Control.Item", (Object)"lead");
        config.addDefault("MyPet.Skill.Backpack.Creative", (Object)Configuration.Skilltree.Skill.Backpack.OPEN_IN_CREATIVE);
        config.addDefault("MyPet.Skill.Backpack.DropWhenOwnerDies", (Object)Configuration.Skilltree.Skill.Backpack.DROP_WHEN_OWNER_DIES);
        config.addDefault("MyPet.Skill.Beacon.HungerDecreaseTime", (Object)Configuration.Skilltree.Skill.Beacon.HUNGER_DECREASE_TIME);
        config.addDefault("MyPet.Skill.Beacon.Disable-Head-Textures", (Object)Configuration.Skilltree.Skill.Beacon.DISABLE_HEAD_TEXTURE);
        config.addDefault("MyPet.Skill.Beacon.Party-Support", (Object)Configuration.Skilltree.Skill.Beacon.PARTY_SUPPORT);
        config.addDefault("MyPet.Skill.Ride.Item", (Object)"lead");
        config.addDefault("MyPet.Skill.Ride.HungerPerMeter", (Object)Configuration.Skilltree.Skill.Ride.HUNGER_PER_METER);
        config.addDefault("MyPet.Skill.Ride.Prevent-Teleportation-While-Riding", (Object)Configuration.Skilltree.Skill.Ride.PREVENT_TELEPORTATION);
        config.addDefault("MyPet.Info.Wiki-URL", (Object)Configuration.Misc.WIKI_URL);
        config.options().copyDefaults(true);
        MyPetApi.getPlugin().saveConfig();
        final File expConfigFile = new File(MyPetApi.getPlugin().getDataFolder().getPath() + File.separator + "exp-config.yml");
        config = (FileConfiguration)new YamlConfiguration();
        config.options().header("#####################################################################\n              This is the exp configuration of MyPet                #\n                You can find more info on the wiki:                 #\n  https://wiki.mypet-plugin.de/setup/configurations/exp-config.yml  #\n#####################################################################\n");
        config.options().copyHeader(true);
        if (expConfigFile.exists()) {
            try {
                config.load(expConfigFile);
            }
            catch (final IOException | InvalidConfigurationException e) {
                e.printStackTrace();
            }
        }
        else {
            config.addDefault("Custom." + ChatColor.RED + "Big Boss.Max", (Object)300.0);
            config.addDefault("Custom." + ChatColor.RED + "Big Boss.Min", (Object)150.0);
        }
        for (final EntityType entityType : EntityType.values()) {
            if (MonsterExperience.mobExp.containsKey(entityType.name())) {
                config.addDefault("Default." + entityType.name() + ".Min", (Object)MonsterExperience.getMonsterExperience(entityType).getMin());
                config.addDefault("Default." + entityType.name() + ".Max", (Object)MonsterExperience.getMonsterExperience(entityType).getMax());
            }
        }
        config.options().copyDefaults(true);
        try {
            config.save(expConfigFile);
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
        final File petConfigFile = new File(MyPetApi.getPlugin().getDataFolder().getPath() + File.separator + "pet-config.yml");
        config = (FileConfiguration)new YamlConfiguration();
        if (petConfigFile.exists()) {
            try {
                config.load(petConfigFile);
            }
            catch (final IOException | InvalidConfigurationException e3) {
                e3.printStackTrace();
            }
        }
        config.options().header("#####################################################################\n              This is the pet configuration of MyPet                #\n                You can find more info on the wiki:                 #\n  https://wiki.mypet-plugin.de/setup/configurations/pet-config.yml  #\n#####################################################################\n");
        config.options().copyHeader(true);
        for (final MyPetType petType : MyPetType.values()) {
            if (petType.checkMinecraftVersion()) {
                final DefaultInfo pi = petType.getMyPetClass().getAnnotation(DefaultInfo.class);
                if (pi != null) {
                    config.addDefault("MyPet.Pets." + petType.name() + ".HP", (Object)pi.hp());
                    config.addDefault("MyPet.Pets." + petType.name() + ".Speed", (Object)pi.walkSpeed());
                    config.addDefault("MyPet.Pets." + petType.name() + ".Food", (Object)linkFood(pi.food()));
                    config.addDefault("MyPet.Pets." + petType.name() + ".LeashRequirements", (Object)pi.leashFlags());
                    config.addDefault("MyPet.Pets." + petType.name() + ".CustomRespawnTimeFactor", (Object)0);
                    config.addDefault("MyPet.Pets." + petType.name() + ".CustomRespawnTimeFixed", (Object)0);
                    config.addDefault("MyPet.Pets." + petType.name() + ".LeashItem", (Object)"lead");
                    config.addDefault("MyPet.Pets." + petType.name() + ".ReleaseOnDeath", (Object)false);
                    config.addDefault("MyPet.Pets." + petType.name() + ".RemoveAfterRelease", (Object)false);
                }
            }
        }
        if (MyPetType.Axolotl.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Axolotl.GrowUpItem", (Object)"experience_bottle");
        }
        if (MyPetType.Allay.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Allay.CanGlide", (Object)Configuration.MyPet.Allay.CAN_GLIDE);
        }
        config.addDefault("MyPet.Pets.Bat.CanGlide", (Object)Configuration.MyPet.Bat.CAN_GLIDE);
        if (MyPetType.Bee.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Bee.GrowUpItem", (Object)"experience_bottle");
            config.addDefault("MyPet.Pets.Bee.CanGlide", (Object)Configuration.MyPet.Bee.CAN_GLIDE);
        }
        if (MyPetType.Armadillo.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Armadillo.GrowUpItem", (Object)"experience_bottle");
        }
        config.addDefault("MyPet.Pets.Blaze.CanGlide", (Object)Configuration.MyPet.Blaze.CAN_GLIDE);
        if (MyPetType.Breeze.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Breeze.CanGlide", (Object)Configuration.MyPet.Breeze.CAN_GLIDE);
        }
        config.addDefault("MyPet.Pets.Ghast.CanGlide", (Object)Configuration.MyPet.Ghast.CAN_GLIDE);
        config.addDefault("MyPet.Pets.Chicken.CanGlide", (Object)Configuration.MyPet.Chicken.CAN_GLIDE);
        config.addDefault("MyPet.Pets.EnderDragon.CanGlide", (Object)Configuration.MyPet.EnderDragon.CAN_GLIDE);
        config.addDefault("MyPet.Pets.Chicken.CanLayEggs", (Object)Configuration.MyPet.Chicken.CAN_LAY_EGGS);
        if (MyPetType.Cat.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Cat.GrowUpItem", (Object)"experience_bottle");
        }
        config.addDefault("MyPet.Pets.Cow.CanGiveMilk", (Object)Configuration.MyPet.Cow.CAN_GIVE_MILK);
        if (MyPetType.Donkey.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Donkey.GrowUpItem", (Object)"experience_bottle");
        }
        if (MyPetType.Hoglin.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Hoglin.WillShake", (Object)Configuration.MyPet.Hoglin.WILL_SHAKE);
            config.addDefault("MyPet.Pets.Hoglin.GrowUpItem", (Object)"experience_bottle");
        }
        config.addDefault("MyPet.Pets.IronGolem.CanTossUp", (Object)Configuration.MyPet.IronGolem.CAN_TOSS_UP);
        config.addDefault("MyPet.Pets.Snowman.FixSnowTrack", (Object)Configuration.MyPet.Snowman.FIX_SNOW_TRACK);
        config.addDefault("MyPet.Pets.Chicken.GrowUpItem", (Object)"experience_bottle");
        config.addDefault("MyPet.Pets.Cow.GrowUpItem", (Object)"experience_bottle");
        config.addDefault("MyPet.Pets.Horse.GrowUpItem", (Object)"bread");
        if (MyPetType.Llama.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Llama.GrowUpItem", (Object)"experience_bottle");
        }
        config.addDefault("MyPet.Pets.Mooshroom.GrowUpItem", (Object)"experience_bottle");
        config.addDefault("MyPet.Pets.Mooshroom.CanGiveStew", (Object)Configuration.MyPet.Mooshroom.CAN_GIVE_SOUP);
        if (MyPetType.Mule.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Mule.GrowUpItem", (Object)"experience_bottle");
        }
        config.addDefault("MyPet.Pets.Ocelot.GrowUpItem", (Object)"experience_bottle");
        if (MyPetType.Parrot.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Parrot.CanGlide", (Object)Configuration.MyPet.Parrot.CAN_GLIDE);
        }
        if (MyPetType.Camel.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Camel.GrowUpItem", (Object)"experience_bottle");
        }
        if (MyPetType.Drowned.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Drowned.GrowUpItem", (Object)"experience_bottle");
        }
        if (MyPetType.Husk.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Husk.GrowUpItem", (Object)"experience_bottle");
        }
        if (MyPetType.Sniffer.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Sniffer.GrowUpItem", (Object)"experience_bottle");
        }
        if (MyPetType.Panda.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Panda.GrowUpItem", (Object)"experience_bottle");
        }
        if (MyPetType.Phantom.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Phantom.CanGlide", (Object)Configuration.MyPet.Phantom.CAN_GLIDE);
        }
        config.addDefault("MyPet.Pets.Pig.GrowUpItem", (Object)"experience_bottle");
        if (MyPetType.Piglin.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Piglin.WillShake", (Object)Configuration.MyPet.Piglin.WILL_SHAKE);
            config.addDefault("MyPet.Pets.Piglin.GrowUpItem", (Object)"experience_bottle");
        }
        if (MyPetType.PiglinBrute.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.PiglinBrute.WillShake", (Object)Configuration.MyPet.PiglinBrute.WILL_SHAKE);
            config.addDefault("MyPet.Pets.PiglinBrute.GrowUpItem", (Object)"experience_bottle");
        }
        config.addDefault("MyPet.Pets.PigZombie.GrowUpItem", (Object)"experience_bottle");
        if (MyPetType.PolarBear.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.PolarBear.GrowUpItem", (Object)"experience_bottle");
        }
        if (MyPetType.Rabbit.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Rabbit.GrowUpItem", (Object)"experience_bottle");
        }
        config.addDefault("MyPet.Pets.Sheep.CanBeSheared", (Object)Configuration.MyPet.Sheep.CAN_BE_SHEARED);
        config.addDefault("MyPet.Pets.Sheep.CanRegrowWool", (Object)Configuration.MyPet.Sheep.CAN_REGROW_WOOL);
        config.addDefault("MyPet.Pets.Sheep.GrowUpItem", (Object)"experience_bottle");
        if (MyPetType.SkeletonHorse.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.SkeletonHorse.GrowUpItem", (Object)"experience_bottle");
        }
        if (MyPetType.Strider.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Strider.GrowUpItem", (Object)"experience_bottle");
        }
        if (MyPetType.Turtle.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Turtle.GrowUpItem", (Object)"experience_bottle");
        }
        if (MyPetType.Vex.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Vex.CanGlide", (Object)Configuration.MyPet.Vex.CAN_GLIDE);
        }
        config.addDefault("MyPet.Pets.Villager.GrowUpItem", (Object)"experience_bottle");
        config.addDefault("MyPet.Pets.Wolf.GrowUpItem", (Object)"experience_bottle");
        config.addDefault("MyPet.Pets.Wither.CanGlide", (Object)Configuration.MyPet.Wither.CAN_GLIDE);
        if (MyPetType.Zoglin.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.Zoglin.GrowUpItem", (Object)"experience_bottle");
        }
        config.addDefault("MyPet.Pets.Zombie.GrowUpItem", (Object)"experience_bottle");
        if (MyPetType.ZombieHorse.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.ZombieHorse.GrowUpItem", (Object)"experience_bottle");
        }
        if (MyPetType.ZombieVillager.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.ZombieVillager.GrowUpItem", (Object)"experience_bottle");
        }
        if (MyPetType.ZombifiedPiglin.checkMinecraftVersion()) {
            config.addDefault("MyPet.Pets.ZombifiedPiglin.GrowUpItem", (Object)"experience_bottle");
        }
        config.options().copyDefaults(true);
        try {
            config.save(petConfigFile);
        }
        catch (final IOException e4) {
            e4.printStackTrace();
        }
    }
    
    public static void loadConfiguration() {
        MyPetApi.getPlugin().reloadConfig();
        FileConfiguration config = MyPetApi.getPlugin().getConfig();
        Configuration.Misc.CONSUME_LEASH_ITEM = config.getBoolean("MyPet.Leash.Consume", false);
        Configuration.Misc.ALLOW_RANGED_LEASHING = config.getBoolean("MyPet.Leash.AllowRanged", true);
        Configuration.Misc.MAX_STORED_PET_COUNT = config.getInt("MyPet.Max-Stored-Pet-Count", Configuration.Misc.MAX_STORED_PET_COUNT);
        Configuration.Misc.RIGHT_CLICK_COMMAND = config.getString("MyPet.Right-Click-Command", Configuration.Misc.RIGHT_CLICK_COMMAND);
        if (Configuration.Misc.RIGHT_CLICK_COMMAND.startsWith("/")) {
            Configuration.Misc.RIGHT_CLICK_COMMAND = Configuration.Misc.RIGHT_CLICK_COMMAND.substring(1);
        }
        Configuration.Misc.RECALL_PET_AFTER_DESPAWN = config.getBoolean("MyPet.Recall-Pet-After-Despawn", Configuration.Misc.RECALL_PET_AFTER_DESPAWN);
        Configuration.Update.ASYNC = config.getBoolean("MyPet.Update.In-Background", Configuration.Update.ASYNC);
        Configuration.Update.CHECK = config.getBoolean("MyPet.Update.Check", Configuration.Update.CHECK);
        Configuration.Update.DOWNLOAD = config.getBoolean("MyPet.Update.Download", Configuration.Update.DOWNLOAD);
        Configuration.Update.REPLACE_OLD = config.getBoolean("MyPet.Update.ReplaceOld", Configuration.Update.REPLACE_OLD);
        Configuration.Update.SHOW_OP = config.getBoolean("MyPet.Update.OP-Notification", Configuration.Update.SHOW_OP);
        Configuration.Skilltree.Skill.Beacon.HUNGER_DECREASE_TIME = config.getInt("MyPet.Skill.Beacon.HungerDecreaseTime", 100);
        Configuration.Skilltree.Skill.Beacon.PARTY_SUPPORT = config.getBoolean("MyPet.Skill.Beacon.Party-Support", true);
        Configuration.Skilltree.Skill.Beacon.DISABLE_HEAD_TEXTURE = config.getBoolean("MyPet.Skill.Beacon.Disable-Head-Textures", false);
        Configuration.Skilltree.Skill.Backpack.OPEN_IN_CREATIVE = config.getBoolean("MyPet.Skill.Backpack.Creative", true);
        Configuration.Skilltree.Skill.Backpack.DROP_WHEN_OWNER_DIES = config.getBoolean("MyPet.Skill.Backpack.DropWhenOwnerDies", false);
        Configuration.Skilltree.Skill.Ride.HUNGER_PER_METER = config.getDouble("MyPet.Skill.Ride.HungerPerMeter", 0.01);
        Configuration.Skilltree.Skill.Ride.PREVENT_TELEPORTATION = config.getBoolean("MyPet.Skill.Ride.Prevent-Teleportation-While-Riding", false);
        Configuration.Skilltree.SWITCH_FEE_FIXED = config.getDouble("MyPet.Skilltree.SwitchFee.Fixed", 0.0);
        Configuration.Skilltree.SWITCH_FEE_PERCENT = config.getInt("MyPet.Skilltree.SwitchFee.Percent", 5);
        Configuration.Skilltree.SWITCH_FEE_ADMIN = config.getBoolean("MyPet.Skilltree.SwitchFee.Admin", false);
        Configuration.Respawn.DISABLE_AUTO_RESPAWN = config.getBoolean("MyPet.Respawn.Time.Disabled", false);
        Configuration.Respawn.TIME_FACTOR = config.getInt("MyPet.Respawn.Time.Default.Factor", 5);
        Configuration.Respawn.TIME_PLAYER_FACTOR = config.getInt("MyPet.Respawn.Time.Player.Factor", 5);
        Configuration.Respawn.TIME_FIXED = config.getInt("MyPet.Respawn.Time.Default.Fixed", 0);
        Configuration.Respawn.TIME_PLAYER_FIXED = config.getInt("MyPet.Respawn.Time.Player.Fixed", 0);
        Configuration.Respawn.COSTS_FACTOR = config.getDouble("MyPet.Respawn.EconomyCost.Factor", 1.0);
        Configuration.Respawn.COSTS_FIXED = config.getDouble("MyPet.Respawn.EconomyCost.Fixed", 0.0);
        Configuration.Skilltree.AUTOMATIC_SKILLTREE_ASSIGNMENT = config.getBoolean("MyPet.Skilltree.AutomaticAssignment", false);
        Configuration.Skilltree.RANDOM_SKILLTREE_ASSIGNMENT = config.getBoolean("MyPet.Skilltree.RandomAssignment", false);
        Configuration.Skilltree.CHOOSE_SKILLTREE_ONLY_ONCE = config.getBoolean("MyPet.Skilltree.ChooseOnce", false);
        Configuration.Skilltree.PREVENT_LEVELLING_WITHOUT_SKILLTREE = config.getBoolean("MyPet.Skilltree.PreventLevellingWithout", true);
        Configuration.Misc.OWNER_CAN_ATTACK_PET = config.getBoolean("MyPet.OwnerCanAttackPet", false);
        Configuration.Misc.DISABLE_PET_VS_PLAYER = config.getBoolean("MyPet.DisablePetVersusPlayer", false);
        Configuration.HungerSystem.USE_HUNGER_SYSTEM = config.getBoolean("MyPet.HungerSystem.Active", true);
        Configuration.HungerSystem.HUNGER_SYSTEM_TIME = config.getInt("MyPet.HungerSystem.Time", 60);
        Configuration.HungerSystem.HUNGER_SYSTEM_SATURATION_PER_FEED = config.getDouble("MyPet.HungerSystem.SaturationPerFeed", 6.0);
        Configuration.HungerSystem.AFFECT_RIDE_SPEED = config.getBoolean("MyPet.HungerSystem.Affect-Ride-Speed", true);
        Configuration.HungerSystem.AFFECT_BEACON_RANGE = config.getBoolean("MyPet.HungerSystem.Affect-Beacon-Range", true);
        Configuration.HungerSystem.FEED_FROM_INVENTORY = config.getBoolean("MyPet.HungerSystem.Feed-From-Inventory", true);
        Configuration.HungerSystem.HUNGER_SYSTEM_FIXED = config.getDouble("MyPet.HungerSystem.Damage.Fixed", 1.0);
        Configuration.HungerSystem.HUNGER_SYSTEM_FACTOR = config.getDouble("MyPet.HungerSystem.Damage.Factor", 0.0);
        Configuration.HungerSystem.HUNGER_SYSTEM_TIME_BEFORE_DAMAGE = config.getDouble("MyPet.HungerSystem.Damage.Time-Before-Damage", 5.0);
        Configuration.HungerSystem.HUNGER_SYSTEM_CAN_KILL = config.getBoolean("MyPet.HungerSystem.Damage.can-kill", false);
        Configuration.Misc.RETAIN_EQUIPMENT_ON_TAME = config.getBoolean("MyPet.RetainEquipmentOnTame", true);
        Configuration.Misc.INVISIBLE_LIKE_OWNER = config.getBoolean("MyPet.Make-Pet-Invisible-When-Owner-Is-Invisible", true);
        Configuration.Misc.THROW_PLAYER_MOVE_EVENT_WHILE_RIDING = config.getBoolean("MyPet.Throw-PlayerMoveEvent-While-Riding", true);
        Configuration.Misc.DISABLE_ALL_ACTIONBAR_MESSAGES = config.getBoolean("MyPet.Disable-All-Actionbar-Messages", false);
        Configuration.Misc.OVERWRITE_LANGUAGE = config.getString("MyPet.OverwriteLanguages", "");
        Configuration.LevelSystem.CALCULATION_MODE = config.getString("MyPet.LevelSystem.CalculationMode", "Default");
        Configuration.Entity.MYPET_FOLLOW_START_DISTANCE = config.getDouble("MyPet.Entity.FollowStartDistance", 7.0);
        Configuration.Entity.SKIP_TARGET_AI_TICKS = config.getInt("MyPet.Entity.Skip-Target-AI-Ticks", 0);
        Configuration.Log.LEVEL = config.getString("MyPet.Log.Level", Configuration.Log.LEVEL);
        NameFilter.NAME_FILTER.clear();
        for (final Object o : config.getList("MyPet.Name.Filter", (List)Lists.newArrayList((Object[])new String[] { "whore", "fuck" }))) {
            NameFilter.NAME_FILTER.add(String.valueOf(o));
        }
        Configuration.Name.MAX_LENGTH = config.getInt("MyPet.Name.MaxLength", Configuration.Name.MAX_LENGTH);
        Configuration.Name.Tag.SHOW = config.getBoolean("MyPet.Name.Tag.Show", Configuration.Name.Tag.SHOW);
        Configuration.Name.Tag.PREFIX = Colorizer.setColors(config.getString("MyPet.Name.Tag.Prefix", Configuration.Name.Tag.PREFIX));
        Configuration.Name.Tag.SUFFIX = Colorizer.setColors(config.getString("MyPet.Name.Tag.Suffix", Configuration.Name.Tag.SUFFIX));
        Configuration.Repository.REPOSITORY_TYPE = config.getString("MyPet.Repository.Type", Configuration.Repository.REPOSITORY_TYPE);
        Configuration.Repository.CONVERT_FROM = config.getString("MyPet.Repository.ConvertFrom", Configuration.Repository.CONVERT_FROM);
        Configuration.Repository.EXTERNAL_LOAD_DELAY = config.getLong("MyPet.Repository.LoadDelay", Configuration.Repository.EXTERNAL_LOAD_DELAY);
        Configuration.Repository.MySQL.DATABASE = config.getString("MyPet.Repository.MySQL.Database", Configuration.Repository.MySQL.DATABASE);
        Configuration.Repository.MySQL.PREFIX = config.getString("MyPet.Repository.MySQL.TablePrefix", Configuration.Repository.MySQL.PREFIX);
        Configuration.Repository.MySQL.HOST = config.getString("MyPet.Repository.MySQL.Host", Configuration.Repository.MySQL.HOST);
        Configuration.Repository.MySQL.PASSWORD = config.getString("MyPet.Repository.MySQL.Password", Configuration.Repository.MySQL.PASSWORD);
        Configuration.Repository.MySQL.USER = config.getString("MyPet.Repository.MySQL.User", Configuration.Repository.MySQL.USER);
        Configuration.Repository.MySQL.PORT = config.getInt("MyPet.Repository.MySQL.Port", Configuration.Repository.MySQL.PORT);
        Configuration.Repository.MySQL.POOL_SIZE = config.getInt("MyPet.Repository.MySQL.MaxConnections", Configuration.Repository.MySQL.POOL_SIZE);
        Configuration.Repository.MySQL.CHARACTER_ENCODING = config.getString("MyPet.Repository.MySQL.CharacterEncoding", Configuration.Repository.MySQL.CHARACTER_ENCODING);
        Configuration.Repository.MongoDB.DATABASE = config.getString("MyPet.Repository.MongoDB.Database", Configuration.Repository.MongoDB.DATABASE);
        Configuration.Repository.MongoDB.PREFIX = config.getString("MyPet.Repository.MongoDB.CollectionPrefix", Configuration.Repository.MongoDB.PREFIX);
        Configuration.Repository.MongoDB.HOST = config.getString("MyPet.Repository.MongoDB.Host", Configuration.Repository.MongoDB.HOST);
        Configuration.Repository.MongoDB.PASSWORD = config.getString("MyPet.Repository.MongoDB.Password", Configuration.Repository.MongoDB.PASSWORD);
        Configuration.Repository.MongoDB.USER = config.getString("MyPet.Repository.MongoDB.User", Configuration.Repository.MongoDB.USER);
        Configuration.Repository.MongoDB.PORT = config.getInt("MyPet.Repository.MongoDB.Port", Configuration.Repository.MongoDB.PORT);
        Configuration.Misc.WIKI_URL = config.getString("MyPet.Info.Wiki-URL", Configuration.Misc.WIKI_URL);
        Configuration.Permissions.EXTENDED = config.getBoolean("MyPet.Permissions.Extended", false);
        Configuration.Permissions.ENABLED = config.getBoolean("MyPet.Permissions.Enabled", true);
        Configuration.Permissions.LEGACY = config.getBoolean("MyPet.Permissions.Legacy", Configuration.Permissions.LEGACY);
        Configuration.LevelSystem.Experience.LEVEL_CAP = config.getInt("MyPet.Exp.LevelCap", Configuration.LevelSystem.Experience.LEVEL_CAP);
        Configuration.LevelSystem.Experience.LOSS_PERCENT = config.getInt("MyPet.Exp.Loss.Percent", 0);
        Configuration.LevelSystem.Experience.LOSS_FIXED = config.getDouble("MyPet.Exp.Loss.Fixed", 0.0);
        Configuration.LevelSystem.Experience.DROP_LOST_EXP = config.getBoolean("MyPet.Exp.Loss.Drop", true);
        Configuration.LevelSystem.Experience.ALLOW_LEVEL_DOWNGRADE = config.getBoolean("MyPet.Exp.Loss.Allow-Level-Drowngrade", false);
        Configuration.LevelSystem.Experience.PASSIVE_PERCENT_PER_MONSTER = config.getInt("MyPet.Exp.Passive.PercentPerMonster", 25);
        Configuration.LevelSystem.Experience.ALWAYS_GRANT_PASSIVE_XP = config.getBoolean("MyPet.Exp.Passive.Always-Grant-Passive-XP", true);
        Configuration.LevelSystem.Experience.DAMAGE_WEIGHTED_EXPERIENCE_DISTRIBUTION = config.getBoolean("MyPet.Exp.DamageWeightedExperienceDistribution", true);
        Configuration.LevelSystem.Experience.DISABLED_WORLDS.clear();
        Configuration.LevelSystem.Experience.DISABLED_WORLDS.addAll(config.getStringList("MyPet.Exp.Disabled-Worlds"));
        Configuration.LevelSystem.Experience.Modifier.GLOBAL = config.getDouble("MyPet.Exp.Modifier.Global", 1.0);
        Configuration.LevelSystem.Experience.Modifier.PERMISSION = config.getBoolean("MyPet.Exp.Modifier.Use-Permissions", false);
        if (config.contains("MyPet.Exp.Gain.PreventFromSpawnReason")) {
            Configuration.LevelSystem.Experience.PREVENT_FROM_SPAWN_REASON.clear();
            if (config.isList("MyPet.Exp.Gain.PreventFromSpawnReason")) {
                for (String reason : config.getStringList("MyPet.Exp.Gain.PreventFromSpawnReason")) {
                    reason = reason.toUpperCase();
                    try {
                        CreatureSpawnEvent.SpawnReason.valueOf(reason);
                        Configuration.LevelSystem.Experience.PREVENT_FROM_SPAWN_REASON.add(reason);
                    }
                    catch (final Exception ex) {}
                }
            }
        }
        final File expConfigFile = new File(MyPetApi.getPlugin().getDataFolder().getPath(), "exp-config.yml");
        if (expConfigFile.exists()) {
            final YamlConfiguration ymlcnf = new YamlConfiguration();
            try {
                ymlcnf.load(expConfigFile);
                config = (FileConfiguration)ymlcnf;
            }
            catch (final IOException | InvalidConfigurationException e) {
                MyPetApi.getLogger().warning("There was an error while loading exp-config.yml");
            }
        }
        for (final EntityType entityType : EntityType.values()) {
            if (MonsterExperience.mobExp.containsKey(entityType.name())) {
                final double max = config.getDouble("Default." + entityType.name() + ".Max", 0.0);
                final double min = config.getDouble("Default." + entityType.name() + ".Min", 0.0);
                if (min == max) {
                    MonsterExperience.getMonsterExperience(entityType.name()).setExp(max);
                }
                else {
                    MonsterExperience.getMonsterExperience(entityType).setMin(min);
                    MonsterExperience.getMonsterExperience(entityType).setMax(max);
                }
            }
        }
        final ConfigurationSection customExpSection = config.getConfigurationSection("Custom");
        MonsterExperience.CUSTOM_MOB_EXP.clear();
        if (customExpSection != null) {
            for (final String name : customExpSection.getKeys(false)) {
                final MonsterExperience exp = new MonsterExperience(0.0, 0.0, name);
                final double max = config.getDouble("Custom." + name + ".Max", 0.0);
                final double min = config.getDouble("Custom." + name + ".Min", 0.0);
                if (min == max) {
                    exp.setExp(max);
                }
                else {
                    exp.setMin(min);
                    exp.setMax(max);
                }
                MonsterExperience.addCustomExperience(exp);
            }
        }
        final File petConfigFile = new File(MyPetApi.getPlugin().getDataFolder().getPath(), "pet-config.yml");
        if (petConfigFile.exists()) {
            final YamlConfiguration ymlcnf2 = new YamlConfiguration();
            try {
                ymlcnf2.load(petConfigFile);
                config = (FileConfiguration)ymlcnf2;
            }
            catch (final IOException | InvalidConfigurationException e2) {
                MyPetApi.getLogger().warning("There was an error while loading pet-config.yml");
            }
        }
        Configuration.MyPet.Chicken.CAN_LAY_EGGS = config.getBoolean("MyPet.Pets.Chicken.CanLayEggs", true);
        Configuration.MyPet.Cow.CAN_GIVE_MILK = config.getBoolean("MyPet.Pets.Cow.CanGiveMilk", true);
        Configuration.MyPet.Sheep.CAN_BE_SHEARED = config.getBoolean("MyPet.Pets.Sheep.CanBeSheared", true);
        Configuration.MyPet.Sheep.CAN_REGROW_WOOL = config.getBoolean("MyPet.Pets.Sheep.CanRegrowWool", true);
        Configuration.MyPet.IronGolem.CAN_TOSS_UP = config.getBoolean("MyPet.Pets.IronGolem.CanTossUp", true);
        Configuration.MyPet.Snowman.FIX_SNOW_TRACK = config.getBoolean("MyPet.Pets.Snowman.FixSnowTrack", true);
        Configuration.MyPet.Mooshroom.CAN_GIVE_SOUP = config.getBoolean("MyPet.Pets.Mooshroom.CanGiveStew", false);
        Configuration.MyPet.Allay.CAN_GLIDE = config.getBoolean("MyPet.Pets.Allay.CanGlide", true);
        Configuration.MyPet.Bee.CAN_GLIDE = config.getBoolean("MyPet.Pets.Bee.CanGlide", true);
        Configuration.MyPet.Bat.CAN_GLIDE = config.getBoolean("MyPet.Pets.Bat.CanGlide", true);
        Configuration.MyPet.Blaze.CAN_GLIDE = config.getBoolean("MyPet.Pets.Blaze.CanGlide", true);
        Configuration.MyPet.Blaze.CAN_GLIDE = config.getBoolean("MyPet.Pets.Breeze.CanGlide", true);
        Configuration.MyPet.Ghast.CAN_GLIDE = config.getBoolean("MyPet.Pets.Ghast.CanGlide", true);
        Configuration.MyPet.Chicken.CAN_GLIDE = config.getBoolean("MyPet.Pets.Chicken.CanGlide", true);
        Configuration.MyPet.EnderDragon.CAN_GLIDE = config.getBoolean("MyPet.Pets.EnderDragon.CanGlide", true);
        Configuration.MyPet.Wither.CAN_GLIDE = config.getBoolean("MyPet.Pets.Wither.CanGlide", true);
        Configuration.MyPet.Vex.CAN_GLIDE = config.getBoolean("MyPet.Pets.Vex.CanGlide", true);
        Configuration.MyPet.Parrot.CAN_GLIDE = config.getBoolean("MyPet.Pets.Parrot.CanGlide", true);
        Configuration.MyPet.Phantom.CAN_GLIDE = config.getBoolean("MyPet.Pets.Phantom.CanGlide", true);
    }
    
    public static void loadCompatConfiguration() {
        FileConfiguration config = MyPetApi.getPlugin().getConfig();
        Configuration.Skilltree.Skill.CONTROL_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Skill.Control.Item", "lead"));
        Configuration.Skilltree.Skill.Ride.RIDE_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Skill.Ride.Item", "lead"));
        final File petConfigFile = new File(MyPetApi.getPlugin().getDataFolder().getPath(), "pet-config.yml");
        if (petConfigFile.exists()) {
            final YamlConfiguration ymlcnf = new YamlConfiguration();
            try {
                ymlcnf.load(petConfigFile);
                config = (FileConfiguration)ymlcnf;
            }
            catch (final IOException | InvalidConfigurationException e) {
                MyPetApi.getLogger().warning("There was an error while loading pet-config.yml");
            }
        }
        Configuration.MyPet.Axolotl.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Axolotl.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Armadillo.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Armadillo.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Bee.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Bee.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Cat.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Cat.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Chicken.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Chicken.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Camel.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Camel.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Cow.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Cow.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Donkey.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Donkey.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Drowned.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Drowned.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Fox.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Fox.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Goat.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Goat.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Hoglin.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Hoglin.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Horse.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Horse.GrowUpItem", "bread"));
        Configuration.MyPet.Husk.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Husk.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Llama.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Llama.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Mooshroom.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Mooshroom.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Mule.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Mule.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Ocelot.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Ocelot.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Panda.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Panda.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Pig.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Pig.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Piglin.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Piglin.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.PiglinBrute.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.PiglinBrute.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.PigZombie.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.PigZombie.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.PolarBear.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.PolarBear.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Rabbit.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Rabbit.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Sniffer.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Sniffer.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Sheep.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Sheep.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.SkeletonHorse.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.SkeletonHorse.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Strider.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Strider.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.TraderLlama.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.TraderLlama.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Turtle.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Turtle.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Villager.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Villager.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Wolf.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Wolf.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Zoglin.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Zoglin.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Zombie.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.Zombie.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.ZombieHorse.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.ZombieHorse.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.ZombieVillager.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.ZombieVillager.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.ZombifiedPiglin.GROW_UP_ITEM = ConfigItem.createConfigItem(config.getString("MyPet.Pets.ZombifiedPiglin.GrowUpItem", "experience_bottle"));
        Configuration.MyPet.Piglin.WILL_SHAKE = config.getBoolean("MyPet.Pets.Piglin.WillShake", true);
        Configuration.MyPet.PiglinBrute.WILL_SHAKE = config.getBoolean("MyPet.Pets.PiglinBrute.WillShake", true);
        Configuration.MyPet.Hoglin.WILL_SHAKE = config.getBoolean("MyPet.Pets.Hoglin.WillShake", true);
        for (final MyPetType petType : MyPetType.values()) {
            if (petType.checkMinecraftVersion()) {
                final DefaultInfo pi = petType.getMyPetClass().getAnnotation(DefaultInfo.class);
                if (pi != null) {
                    MyPetApi.getMyPetInfo().setStartHP(petType, config.getDouble("MyPet.Pets." + petType.name() + ".HP", pi.hp()));
                    MyPetApi.getMyPetInfo().setSpeed(petType, config.getDouble("MyPet.Pets." + petType.name() + ".Speed", pi.walkSpeed()));
                    MyPetApi.getMyPetInfo().clearFood(petType);
                    if (config.get("MyPet.Pets." + petType.name() + ".Food") instanceof ArrayList) {
                        final List<String> foodList = config.getStringList("MyPet.Pets." + petType.name() + ".Food");
                        for (final String foodString : foodList) {
                            final ConfigItem ci = ConfigItem.createConfigItem(foodString);
                            if (ci.getItem() != null && ci.getItem().getType() != Material.AIR) {
                                MyPetApi.getMyPetInfo().addFood(petType, ci);
                            }
                        }
                    }
                    loadLeashFlags(petType, config.getStringList("MyPet.Pets." + petType + ".LeashRequirements"));
                    MyPetApi.getMyPetInfo().setCustomRespawnTimeFactor(petType, config.getInt("MyPet.Pets." + petType.name() + ".CustomRespawnTimeFactor", 0));
                    MyPetApi.getMyPetInfo().setCustomRespawnTimeFixed(petType, config.getInt("MyPet.Pets." + petType.name() + ".CustomRespawnTimeFixed", 0));
                    MyPetApi.getMyPetInfo().setReleaseOnDeath(petType, config.getBoolean("MyPet.Pets." + petType.name() + ".ReleaseOnDeath", false));
                    MyPetApi.getMyPetInfo().setRemoveAfterRelease(petType, config.getBoolean("MyPet.Pets." + petType.name() + ".RemoveAfterRelease", false));
                    MyPetApi.getMyPetInfo().setLeashItem(petType, ConfigItem.createConfigItem(config.getString("MyPet.Pets." + petType.name() + ".LeashItem", "lead")));
                }
            }
        }
    }
    
    public static void upgradeConfig() {
        final FileConfiguration config = MyPetApi.getPlugin().getConfig();
        if (config.contains("MyPet.Skilltree.SwitchPenalty.Fixed")) {
            Configuration.Skilltree.SWITCH_FEE_FIXED = config.getDouble("MyPet.Skilltree.SwitchPenalty.Fixed", 0.0);
            Configuration.Skilltree.SWITCH_FEE_PERCENT = config.getInt("MyPet.Skilltree.SwitchPenalty.Percent", 5);
            Configuration.Skilltree.SWITCH_FEE_ADMIN = config.getBoolean("MyPet.Skilltree.SwitchPenalty.Admin", false);
            config.getConfigurationSection("MyPet.Skilltree").set("SwitchPenalty", (Object)null);
        }
        if (config.contains("MyPet.Name.OverHead")) {
            Configuration.Name.Tag.SHOW = config.getBoolean("MyPet.Name.OverHead.Visible", Configuration.Name.Tag.SHOW);
            Configuration.Name.Tag.PREFIX = config.getString("MyPet.Name.OverHead.Prefix", Configuration.Name.Tag.PREFIX);
            Configuration.Name.Tag.SUFFIX = config.getString("MyPet.Name.OverHead.Suffix", Configuration.Name.Tag.SUFFIX);
            config.getConfigurationSection("MyPet.Name").set("OverHead", (Object)null);
        }
        if (config.contains("MyPet.Update-Check")) {
            Configuration.Update.CHECK = config.getBoolean("MyPet.Update-Check", Configuration.Update.CHECK);
            config.getConfigurationSection("MyPet").set("Update-Check", (Object)null);
        }
        if (config.contains("MyPet.Activate-Resourcepack-By-Default")) {
            config.getConfigurationSection("MyPet").set("Activate-Resourcepack-By-Default", (Object)null);
        }
        if (config.contains("MyPet.HungerSystem.HungerPointsPerFeed")) {
            Configuration.HungerSystem.HUNGER_SYSTEM_SATURATION_PER_FEED = config.getDouble("MyPet.HungerSystem.HungerPointsPerFeed", Configuration.HungerSystem.HUNGER_SYSTEM_SATURATION_PER_FEED);
            config.getConfigurationSection("MyPet.HungerSystem").set("HungerPointsPerFeed", (Object)null);
        }
        if (config.contains("MyPet.Backup")) {
            config.getConfigurationSection("MyPet").set("Backup", (Object)null);
        }
        if (config.contains("MyPet.Skill.Inventory.Creative")) {
            Configuration.Skilltree.Skill.Backpack.OPEN_IN_CREATIVE = config.getBoolean("MyPet.Skill.Inventory.Creative", true);
            Configuration.Skilltree.Skill.Backpack.DROP_WHEN_OWNER_DIES = config.getBoolean("MyPet.Skill.Inventory.DropWhenOwnerDies", false);
            config.getConfigurationSection("MyPet.Skill").set("Inventory", (Object)null);
        }
        if (config.contains("MyPet.Exp.Active")) {
            for (final EntityType entityType : EntityType.values()) {
                if (MonsterExperience.mobExp.containsKey(entityType.name())) {
                    final double max = config.getDouble("MyPet.Exp.Active." + entityType.name() + ".Max", 0.0);
                    final double min = config.getDouble("MyPet.Exp.Active." + entityType.name() + ".Min", 0.0);
                    if (min == max) {
                        MonsterExperience.getMonsterExperience(entityType).setExp(max);
                    }
                    else {
                        MonsterExperience.getMonsterExperience(entityType).setMin(min);
                        MonsterExperience.getMonsterExperience(entityType).setMax(max);
                    }
                }
            }
            config.getConfigurationSection("MyPet.Exp").set("Active", (Object)null);
        }
        if (config.contains("MyPet.Hooks.PvPManager.Enabled")) {
            config.getConfigurationSection("MyPet.Hooks").set("PvPManager", (Object)null);
        }
        if (config.contains("MyPet.Skill.Ride.FlyZones")) {
            config.getConfigurationSection("MyPet.Skill.Ride").set("FlyZones", (Object)null);
        }
        if (config.contains("MyPet.Hooks")) {
            MyPetApi.getLogger().warning("The config for all MyPet hooks moved to hooks-config.yml. All settings have been reset!");
            config.getConfigurationSection("MyPet").set("Hooks", (Object)null);
        }
        if (config.contains("MyPet.Update.Token")) {
            config.getConfigurationSection("MyPet.Update").set("Token", (Object)null);
        }
        if (config.contains("MyPet.FollowStartDistance")) {
            Configuration.Entity.MYPET_FOLLOW_START_DISTANCE = config.getDouble("MyPet.FollowStartDistance", 7.0);
            config.getConfigurationSection("MyPet").set("FollowStartDistance", (Object)null);
        }
        if (config.contains("MyPet.Entity.Skip-Movement-AI-Ticks")) {
            config.getConfigurationSection("MyPet.Entity").set("Skip-Movement-AI-Ticks", (Object)null);
        }
        MyPetApi.getPlugin().saveConfig();
        final File petConfigFile = new File(MyPetApi.getPlugin().getDataFolder().getPath() + File.separator + "pet-config.yml");
        final FileConfiguration petConfig = (FileConfiguration)new YamlConfiguration();
        if (petConfigFile.exists()) {
            try {
                petConfig.load(petConfigFile);
            }
            catch (final IOException | InvalidConfigurationException e) {
                e.printStackTrace();
            }
        }
        if (petConfig != null && config.contains("MyPet.RemovePetsAfterRelease")) {
            final boolean removePetsAfterRelease = config.getBoolean("MyPet.RemovePetsAfterRelease", false);
            final boolean releasePetsOnDeath = config.getBoolean("MyPet.ReleasePetsOnDeath", false);
            config.getConfigurationSection("MyPet").set("RemovePetsAfterRelease", (Object)null);
            config.getConfigurationSection("MyPet").set("ReleasePetsOnDeath", (Object)null);
            MyPetApi.getPlugin().saveConfig();
            for (final MyPetType petType : MyPetType.values()) {
                if (petType.checkMinecraftVersion()) {
                    final DefaultInfo pi = petType.getMyPetClass().getAnnotation(DefaultInfo.class);
                    if (pi != null) {
                        petConfig.set("MyPet.Pets." + petType.name() + ".ReleaseOnDeath", (Object)releasePetsOnDeath);
                        petConfig.set("MyPet.Pets." + petType.name() + ".RemoveAfterRelease", (Object)removePetsAfterRelease);
                    }
                }
            }
        }
        for (final MyPetType petType2 : MyPetType.values()) {
            if (petConfig.contains("MyPet.Pets." + petType2.name() + ".LeashFlags")) {
                final String[] flagString = petConfig.getString("MyPet.Pets." + petType2.name() + ".LeashFlags").split(",");
                final Set<String> flags = new HashSet<String>(Arrays.asList(flagString));
                flags.remove("None");
                petConfig.set("MyPet.Pets." + petType2.name() + ".LeashRequirements", (Object)flags.toArray(new String[0]));
                petConfig.getConfigurationSection("MyPet.Pets." + petType2).set("LeashFlags", (Object)null);
            }
        }
        if (petConfig.contains("MyPet.Pets.IronGolem.CanThrowUp")) {
            Configuration.MyPet.IronGolem.CAN_TOSS_UP = petConfig.getBoolean("MyPet.Pets.IronGolem.CanThrowUp");
            petConfig.getConfigurationSection("MyPet.Pets.IronGolem").set("CanThrowUp", (Object)null);
        }
        try {
            petConfig.save(petConfigFile);
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
    }
    
    public static List<String> linkFood(final String[] foodTypes) {
        return new ArrayList<String>(Arrays.asList(foodTypes));
    }
    
    public static void loadLeashFlags(final MyPetType type, final List<String> leashFlagStrings) {
        MyPetApi.getMyPetInfo().clearLeashFlagSettings(type);
        for (final String leashFlagString : leashFlagStrings) {
            final boolean hasParameter = leashFlagString.contains(":");
            final String[] data = leashFlagString.split(":", 2);
            final Settings settings = new Settings(data[0]);
            if (hasParameter) {
                settings.load(data[1]);
            }
            MyPetApi.getMyPetInfo().addLeashFlagSetting(type, settings);
        }
    }
}
