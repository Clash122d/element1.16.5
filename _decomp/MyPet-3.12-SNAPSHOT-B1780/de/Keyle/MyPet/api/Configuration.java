// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api;

import de.Keyle.MyPet.api.util.ConfigItem;
import java.util.HashSet;
import java.util.Set;

public class Configuration
{
    public static class Misc
    {
        public static boolean CONSUME_LEASH_ITEM;
        public static boolean ALLOW_RANGED_LEASHING;
        public static boolean OWNER_CAN_ATTACK_PET;
        public static boolean DISABLE_PET_VS_PLAYER;
        public static boolean RETAIN_EQUIPMENT_ON_TAME;
        public static boolean INVISIBLE_LIKE_OWNER;
        public static boolean THROW_PLAYER_MOVE_EVENT_WHILE_RIDING;
        public static boolean DISABLE_ALL_ACTIONBAR_MESSAGES;
        public static boolean RECALL_PET_AFTER_DESPAWN;
        public static String OVERWRITE_LANGUAGE;
        public static String WIKI_URL;
        public static String RIGHT_CLICK_COMMAND;
        public static int MAX_STORED_PET_COUNT;
        
        static {
            Misc.CONSUME_LEASH_ITEM = false;
            Misc.ALLOW_RANGED_LEASHING = true;
            Misc.OWNER_CAN_ATTACK_PET = false;
            Misc.DISABLE_PET_VS_PLAYER = false;
            Misc.RETAIN_EQUIPMENT_ON_TAME = true;
            Misc.INVISIBLE_LIKE_OWNER = true;
            Misc.THROW_PLAYER_MOVE_EVENT_WHILE_RIDING = true;
            Misc.DISABLE_ALL_ACTIONBAR_MESSAGES = false;
            Misc.RECALL_PET_AFTER_DESPAWN = true;
            Misc.OVERWRITE_LANGUAGE = "";
            Misc.WIKI_URL = "https://wiki.mypet-plugin.de";
            Misc.RIGHT_CLICK_COMMAND = "";
            Misc.MAX_STORED_PET_COUNT = 45;
        }
    }
    
    public static class Entity
    {
        public static int SKIP_TARGET_AI_TICKS;
        public static double MYPET_FOLLOW_START_DISTANCE;
        
        static {
            Entity.SKIP_TARGET_AI_TICKS = 0;
            Entity.MYPET_FOLLOW_START_DISTANCE = 7.0;
        }
    }
    
    public static class Log
    {
        public static String LEVEL;
        
        static {
            Log.LEVEL = "INFO";
        }
    }
    
    public static class Update
    {
        public static boolean ASYNC;
        public static boolean CHECK;
        public static boolean DOWNLOAD;
        public static boolean REPLACE_OLD;
        public static boolean SHOW_OP;
        
        static {
            Update.ASYNC = false;
            Update.CHECK = true;
            Update.DOWNLOAD = false;
            Update.REPLACE_OLD = false;
            Update.SHOW_OP = true;
        }
    }
    
    public static class Repository
    {
        public static long EXTERNAL_LOAD_DELAY;
        public static String REPOSITORY_TYPE;
        public static String CONVERT_FROM;
        
        static {
            Repository.EXTERNAL_LOAD_DELAY = 20L;
            Repository.REPOSITORY_TYPE = "SQLite";
            Repository.CONVERT_FROM = "";
        }
        
        public static class MySQL
        {
            public static String DATABASE;
            public static String PREFIX;
            public static String HOST;
            public static String PASSWORD;
            public static String USER;
            public static String CHARACTER_ENCODING;
            public static int PORT;
            public static int POOL_SIZE;
            
            static {
                MySQL.DATABASE = "mypet";
                MySQL.PREFIX = "";
                MySQL.HOST = "localhost";
                MySQL.PASSWORD = "";
                MySQL.USER = "root";
                MySQL.CHARACTER_ENCODING = "utf8";
                MySQL.PORT = 3306;
                MySQL.POOL_SIZE = Runtime.getRuntime().availableProcessors() * 2;
            }
        }
        
        public static class MongoDB
        {
            public static String DATABASE;
            public static String PREFIX;
            public static String HOST;
            public static String PASSWORD;
            public static String USER;
            public static int PORT;
            
            static {
                MongoDB.DATABASE = "mypet";
                MongoDB.PREFIX = "";
                MongoDB.HOST = "localhost";
                MongoDB.PASSWORD = "";
                MongoDB.USER = "";
                MongoDB.PORT = 27017;
            }
        }
    }
    
    public static class Respawn
    {
        public static boolean DISABLE_AUTO_RESPAWN;
        public static int TIME_FACTOR;
        public static int TIME_PLAYER_FACTOR;
        public static int TIME_FIXED;
        public static int TIME_PLAYER_FIXED;
        public static double COSTS_FACTOR;
        public static double COSTS_FIXED;
        
        static {
            Respawn.DISABLE_AUTO_RESPAWN = false;
            Respawn.TIME_FACTOR = 5;
            Respawn.TIME_PLAYER_FACTOR = 5;
            Respawn.TIME_FIXED = 0;
            Respawn.TIME_PLAYER_FIXED = 0;
            Respawn.COSTS_FACTOR = 1.0;
            Respawn.COSTS_FIXED = 0.0;
        }
    }
    
    public static class Name
    {
        public static int MAX_LENGTH;
        
        static {
            Name.MAX_LENGTH = 32;
        }
        
        public static class Tag
        {
            public static boolean SHOW;
            public static String PREFIX;
            public static String SUFFIX;
            
            static {
                Tag.SHOW = true;
                Tag.PREFIX = "<aqua>";
                Tag.SUFFIX = "";
            }
        }
    }
    
    public static class Permissions
    {
        public static boolean ENABLED;
        public static boolean EXTENDED;
        public static boolean LEGACY;
        
        static {
            Permissions.ENABLED = true;
            Permissions.EXTENDED = false;
            Permissions.LEGACY = false;
        }
    }
    
    public static class LevelSystem
    {
        public static String CALCULATION_MODE;
        
        static {
            LevelSystem.CALCULATION_MODE = "Default";
        }
        
        public static class Experience
        {
            public static int LOSS_PERCENT;
            public static double LOSS_FIXED;
            public static boolean ALLOW_LEVEL_DOWNGRADE;
            public static boolean DROP_LOST_EXP;
            public static boolean DAMAGE_WEIGHTED_EXPERIENCE_DISTRIBUTION;
            public static boolean ALWAYS_GRANT_PASSIVE_XP;
            public static int PASSIVE_PERCENT_PER_MONSTER;
            public static int LEVEL_CAP;
            public static Set<String> PREVENT_FROM_SPAWN_REASON;
            public static Set<String> DISABLED_WORLDS;
            
            static {
                Experience.LOSS_PERCENT = 0;
                Experience.LOSS_FIXED = 0.0;
                Experience.ALLOW_LEVEL_DOWNGRADE = false;
                Experience.DROP_LOST_EXP = true;
                Experience.DAMAGE_WEIGHTED_EXPERIENCE_DISTRIBUTION = true;
                Experience.ALWAYS_GRANT_PASSIVE_XP = true;
                Experience.PASSIVE_PERCENT_PER_MONSTER = 25;
                Experience.LEVEL_CAP = 100;
                Experience.PREVENT_FROM_SPAWN_REASON = new HashSet<String>();
                Experience.DISABLED_WORLDS = new HashSet<String>();
            }
            
            public static class Modifier
            {
                public static double GLOBAL;
                public static boolean PERMISSION;
                
                static {
                    Modifier.GLOBAL = 1.0;
                    Modifier.PERMISSION = false;
                }
            }
        }
    }
    
    public static class HungerSystem
    {
        public static boolean USE_HUNGER_SYSTEM;
        public static int HUNGER_SYSTEM_TIME;
        public static double HUNGER_SYSTEM_SATURATION_PER_FEED;
        public static boolean AFFECT_RIDE_SPEED;
        public static boolean AFFECT_BEACON_RANGE;
        public static double HUNGER_SYSTEM_FIXED;
        public static double HUNGER_SYSTEM_FACTOR;
        public static double HUNGER_SYSTEM_TIME_BEFORE_DAMAGE;
        public static boolean HUNGER_SYSTEM_CAN_KILL;
        public static boolean FEED_FROM_INVENTORY;
        
        static {
            HungerSystem.USE_HUNGER_SYSTEM = true;
            HungerSystem.HUNGER_SYSTEM_TIME = 60;
            HungerSystem.HUNGER_SYSTEM_SATURATION_PER_FEED = 6.0;
            HungerSystem.AFFECT_RIDE_SPEED = true;
            HungerSystem.AFFECT_BEACON_RANGE = true;
            HungerSystem.HUNGER_SYSTEM_FIXED = 1.0;
            HungerSystem.HUNGER_SYSTEM_FACTOR = 0.0;
            HungerSystem.HUNGER_SYSTEM_TIME_BEFORE_DAMAGE = 5.0;
            HungerSystem.HUNGER_SYSTEM_CAN_KILL = false;
            HungerSystem.FEED_FROM_INVENTORY = true;
        }
    }
    
    public static class Skilltree
    {
        public static int SWITCH_FEE_PERCENT;
        public static double SWITCH_FEE_FIXED;
        public static boolean SWITCH_FEE_ADMIN;
        public static boolean AUTOMATIC_SKILLTREE_ASSIGNMENT;
        public static boolean RANDOM_SKILLTREE_ASSIGNMENT;
        public static boolean CHOOSE_SKILLTREE_ONLY_ONCE;
        public static boolean PREVENT_LEVELLING_WITHOUT_SKILLTREE;
        
        static {
            Skilltree.SWITCH_FEE_PERCENT = 5;
            Skilltree.SWITCH_FEE_FIXED = 0.0;
            Skilltree.SWITCH_FEE_ADMIN = false;
            Skilltree.AUTOMATIC_SKILLTREE_ASSIGNMENT = false;
            Skilltree.RANDOM_SKILLTREE_ASSIGNMENT = false;
            Skilltree.CHOOSE_SKILLTREE_ONLY_ONCE = false;
            Skilltree.PREVENT_LEVELLING_WITHOUT_SKILLTREE = true;
        }
        
        public static class Skill
        {
            public static ConfigItem CONTROL_ITEM;
            
            public static class Ride
            {
                public static ConfigItem RIDE_ITEM;
                public static double HUNGER_PER_METER;
                public static boolean PREVENT_TELEPORTATION;
                
                static {
                    Ride.HUNGER_PER_METER = 0.01;
                    Ride.PREVENT_TELEPORTATION = false;
                }
            }
            
            public static class Beacon
            {
                public static int HUNGER_DECREASE_TIME;
                public static boolean PARTY_SUPPORT;
                public static boolean DISABLE_HEAD_TEXTURE;
                
                static {
                    Beacon.HUNGER_DECREASE_TIME = 100;
                    Beacon.PARTY_SUPPORT = true;
                    Beacon.DISABLE_HEAD_TEXTURE = false;
                }
            }
            
            public static class Backpack
            {
                public static boolean OPEN_IN_CREATIVE;
                public static boolean DROP_WHEN_OWNER_DIES;
                
                static {
                    Backpack.OPEN_IN_CREATIVE = false;
                    Backpack.DROP_WHEN_OWNER_DIES = false;
                }
            }
        }
    }
    
    public static class MyPet
    {
        public static class Allay
        {
            public static boolean CAN_GLIDE;
            
            static {
                Allay.CAN_GLIDE = true;
            }
        }
        
        public static class Axolotl
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Armadillo
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Bat
        {
            public static boolean CAN_GLIDE;
            
            static {
                Bat.CAN_GLIDE = true;
            }
        }
        
        public static class Bee
        {
            public static boolean CAN_GLIDE;
            public static ConfigItem GROW_UP_ITEM;
            
            static {
                Bee.CAN_GLIDE = true;
            }
        }
        
        public static class Blaze
        {
            public static boolean CAN_GLIDE;
            
            static {
                Blaze.CAN_GLIDE = true;
            }
        }
        
        public static class Breeze
        {
            public static boolean CAN_GLIDE;
            
            static {
                Breeze.CAN_GLIDE = true;
            }
        }
        
        public static class Camel
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Cat
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Chicken
        {
            public static ConfigItem GROW_UP_ITEM;
            public static boolean CAN_LAY_EGGS;
            public static boolean CAN_GLIDE;
            
            static {
                Chicken.CAN_LAY_EGGS = true;
                Chicken.CAN_GLIDE = true;
            }
        }
        
        public static class Cow
        {
            public static boolean CAN_GIVE_MILK;
            public static ConfigItem GROW_UP_ITEM;
            
            static {
                Cow.CAN_GIVE_MILK = true;
            }
        }
        
        public static class Donkey
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Drowned
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Fox
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class EnderDragon
        {
            public static boolean CAN_GLIDE;
            
            static {
                EnderDragon.CAN_GLIDE = true;
            }
        }
        
        public static class Ghast
        {
            public static boolean CAN_GLIDE;
            
            static {
                Ghast.CAN_GLIDE = true;
            }
        }
        
        public static class Goat
        {
            public static boolean CAN_GIVE_MILK;
            public static ConfigItem GROW_UP_ITEM;
            
            static {
                Goat.CAN_GIVE_MILK = true;
            }
        }
        
        public static class Hoglin
        {
            public static boolean WILL_SHAKE;
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Horse
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Husk
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class IronGolem
        {
            public static boolean CAN_TOSS_UP;
            
            static {
                IronGolem.CAN_TOSS_UP = true;
            }
        }
        
        public static class Llama
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Mooshroom
        {
            public static ConfigItem GROW_UP_ITEM;
            public static boolean CAN_GIVE_SOUP;
        }
        
        public static class Mule
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Ocelot
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Panda
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Parrot
        {
            public static boolean CAN_GLIDE;
            
            static {
                Parrot.CAN_GLIDE = true;
            }
        }
        
        public static class Phantom
        {
            public static boolean CAN_GLIDE;
            
            static {
                Phantom.CAN_GLIDE = true;
            }
        }
        
        public static class Pig
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Piglin
        {
            public static boolean WILL_SHAKE;
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class PiglinBrute
        {
            public static boolean WILL_SHAKE;
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class PigZombie
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class PolarBear
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Rabbit
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Sheep
        {
            public static boolean CAN_BE_SHEARED;
            public static boolean CAN_REGROW_WOOL;
            public static ConfigItem GROW_UP_ITEM;
            
            static {
                Sheep.CAN_BE_SHEARED = true;
                Sheep.CAN_REGROW_WOOL = true;
            }
        }
        
        public static class SkeletonHorse
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Sniffer
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Snowman
        {
            public static boolean FIX_SNOW_TRACK;
            
            static {
                Snowman.FIX_SNOW_TRACK = true;
            }
        }
        
        public static class Strider
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class TraderLlama
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Turtle
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Vex
        {
            public static boolean CAN_GLIDE;
            
            static {
                Vex.CAN_GLIDE = true;
            }
        }
        
        public static class Villager
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Wither
        {
            public static boolean CAN_GLIDE;
            
            static {
                Wither.CAN_GLIDE = true;
            }
        }
        
        public static class Wolf
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Zoglin
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class Zombie
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class ZombieHorse
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class ZombieVillager
        {
            public static ConfigItem GROW_UP_ITEM;
        }
        
        public static class ZombifiedPiglin
        {
            public static ConfigItem GROW_UP_ITEM;
        }
    }
}
