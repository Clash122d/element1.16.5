// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener.extra;

import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import it.emmerrei.mycommand.Main;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class ExtraListener
{
    static Logger log;
    public static boolean USE_ON_JOIN;
    public static boolean USE_ON_KICK;
    public static boolean USE_ON_QUIT;
    public static boolean USE_ON_RESPAWN;
    public static boolean USE_ON_WORLD_CHANGE;
    public static boolean USE_ON_INTERACT_EVENT;
    public static boolean CANCEL_EVENT_AFTER_EXECUTED_INTERACT_EVENT;
    public static boolean USE_ON_ITEMDROP;
    public static boolean USE_ON_PICKUP;
    public static boolean EXECUTE_FOR_PLAYER_KILLED;
    public static boolean EXECUTE_FOR_KILLER;
    public static boolean PREVENT_SUICIDE;
    public static boolean IGNORE_ENVIRONMENT_OR_MOBS_DEATHCAUSE;
    public static List<String> ListOfInteractiveMaterials;
    public static List<String> ListOfDropMaterials;
    public static List<String> ListOfPickupMaterials;
    public static String JOIN_MESSAGE;
    public static String QUIT_MESSAGE;
    
    static {
        ExtraListener.log = Logger.getLogger("Minecraft");
        ExtraListener.USE_ON_JOIN = false;
        ExtraListener.USE_ON_KICK = false;
        ExtraListener.USE_ON_QUIT = false;
        ExtraListener.USE_ON_RESPAWN = false;
        ExtraListener.USE_ON_WORLD_CHANGE = false;
        ExtraListener.USE_ON_INTERACT_EVENT = false;
        ExtraListener.CANCEL_EVENT_AFTER_EXECUTED_INTERACT_EVENT = false;
        ExtraListener.USE_ON_ITEMDROP = false;
        ExtraListener.USE_ON_PICKUP = false;
        ExtraListener.EXECUTE_FOR_PLAYER_KILLED = false;
        ExtraListener.EXECUTE_FOR_KILLER = false;
        ExtraListener.PREVENT_SUICIDE = true;
        ExtraListener.IGNORE_ENVIRONMENT_OR_MOBS_DEATHCAUSE = false;
        ExtraListener.ListOfInteractiveMaterials = new ArrayList<String>();
        ExtraListener.ListOfDropMaterials = new ArrayList<String>();
        ExtraListener.ListOfPickupMaterials = new ArrayList<String>();
        ExtraListener.JOIN_MESSAGE = "";
        ExtraListener.QUIT_MESSAGE = "";
    }
    
    public static void Setup() {
        try {
            ExtraListener.USE_ON_JOIN = Main.instance.playereventconfig.getBoolean("PlayerJoin.active");
            ExtraListener.USE_ON_KICK = Main.instance.playereventconfig.getBoolean("PlayerKick.active");
            ExtraListener.USE_ON_QUIT = Main.instance.playereventconfig.getBoolean("PlayerQuit.active");
            if (Main.instance.playereventconfig.isSet("PlayerInteractEvent.active")) {
                ExtraListener.USE_ON_INTERACT_EVENT = Main.instance.playereventconfig.getBoolean("PlayerInteractEvent.active");
            }
            if (Main.instance.playereventconfig.isSet("PlayerInteractEvent.cancel_event")) {
                ExtraListener.CANCEL_EVENT_AFTER_EXECUTED_INTERACT_EVENT = Main.instance.playereventconfig.getBoolean("PlayerInteractEvent.cancel_event");
            }
            if (Main.instance.playereventconfig.isSet("PlayerInteractEvent.materials")) {
                final String[] Materials = Main.instance.playereventconfig.getConfigurationSection("PlayerInteractEvent.materials").getKeys(false).toArray(new String[0]);
                String[] array;
                for (int length = (array = Materials).length, i = 0; i < length; ++i) {
                    final String mat_name = array[i];
                    ExtraListener.ListOfInteractiveMaterials.add(mat_name);
                }
            }
            if (Main.instance.playereventconfig.isSet("PlayerRespawn.active")) {
                ExtraListener.USE_ON_RESPAWN = Main.instance.playereventconfig.getBoolean("PlayerRespawn.active");
            }
            if (Main.instance.playereventconfig.isSet("PlayerChangedWorld.active")) {
                ExtraListener.USE_ON_WORLD_CHANGE = Main.instance.playereventconfig.getBoolean("PlayerChangedWorld.active");
            }
            if (Main.instance.playereventconfig.isSet("PlayerDeath.prevent_suicide")) {
                ExtraListener.PREVENT_SUICIDE = Main.instance.playereventconfig.getBoolean("PlayerDeath.prevent_suicide");
            }
            if (Main.instance.playereventconfig.isSet("PlayerDeath.ignore_env_or_mobs_deathcause")) {
                ExtraListener.IGNORE_ENVIRONMENT_OR_MOBS_DEATHCAUSE = Main.instance.playereventconfig.getBoolean("PlayerDeath.ignore_env_or_mobs_deathcause");
            }
            ExtraListener.EXECUTE_FOR_KILLER = Main.instance.playereventconfig.getBoolean("PlayerDeath.active_on_kill");
            ExtraListener.EXECUTE_FOR_PLAYER_KILLED = Main.instance.playereventconfig.getBoolean("PlayerDeath.active_on_death");
            if (Main.instance.playereventconfig.isSet("PlayerJoin.setJoinMessage")) {
                ExtraListener.JOIN_MESSAGE = Main.instance.playereventconfig.getString("PlayerJoin.setJoinMessage");
            }
            if (Main.instance.playereventconfig.isSet("PlayerQuit.setQuitMessage")) {
                ExtraListener.QUIT_MESSAGE = Main.instance.playereventconfig.getString("PlayerQuit.setQuitMessage");
            }
            if (Main.instance.playereventconfig.isSet("PlayerDropItem.active")) {
                ExtraListener.USE_ON_ITEMDROP = Main.instance.playereventconfig.getBoolean("PlayerDropItem.active");
            }
            if (Main.instance.playereventconfig.isSet("PlayerDropItem.materials")) {
                final String[] Materials = Main.instance.playereventconfig.getConfigurationSection("PlayerDropItem.materials").getKeys(false).toArray(new String[0]);
                String[] array2;
                for (int length2 = (array2 = Materials).length, j = 0; j < length2; ++j) {
                    final String mat_name = array2[j];
                    ExtraListener.ListOfDropMaterials.add(mat_name);
                }
            }
            if (Main.instance.playereventconfig.isSet("PlayerPickupItem.active")) {
                ExtraListener.USE_ON_PICKUP = Main.instance.playereventconfig.getBoolean("PlayerPickupItem.active");
            }
            if (Main.instance.playereventconfig.isSet("PlayerPickupItem.materials")) {
                final String[] Materials = Main.instance.playereventconfig.getConfigurationSection("PlayerPickupItem.materials").getKeys(false).toArray(new String[0]);
                String[] array3;
                for (int length3 = (array3 = Materials).length, k = 0; k < length3; ++k) {
                    final String mat_name = array3[k];
                    ExtraListener.ListOfPickupMaterials.add(mat_name);
                }
            }
        }
        catch (final Exception e) {
            ExtraListener.log.info("| An error occurred. Please check your MyCommand/playerevent.yml file");
        }
    }
    
    public static void RegisterEvents() {
        int count = 0;
        if (ExtraListener.USE_ON_JOIN) {
            final PlayerJoin PJListener = new PlayerJoin();
            Main.instance.getServer().getPluginManager().registerEvents((Listener)PJListener, (Plugin)Main.instance);
            ++count;
        }
        if (ExtraListener.USE_ON_KICK) {
            final PlayerKick PKListener = new PlayerKick();
            Main.instance.getServer().getPluginManager().registerEvents((Listener)PKListener, (Plugin)Main.instance);
            ++count;
        }
        if (ExtraListener.USE_ON_QUIT) {
            final PlayerQuit PQListener = new PlayerQuit();
            Main.instance.getServer().getPluginManager().registerEvents((Listener)PQListener, (Plugin)Main.instance);
            ++count;
        }
        if (ExtraListener.USE_ON_RESPAWN) {
            final PlayerRespawn PRListener = new PlayerRespawn();
            Main.instance.getServer().getPluginManager().registerEvents((Listener)PRListener, (Plugin)Main.instance);
            ++count;
        }
        if (ExtraListener.USE_ON_WORLD_CHANGE) {
            final PlayerChangeWorld PCWListener = new PlayerChangeWorld();
            Main.instance.getServer().getPluginManager().registerEvents((Listener)PCWListener, (Plugin)Main.instance);
            ++count;
        }
        if (ExtraListener.USE_ON_INTERACT_EVENT) {
            final PlayerInteract PIListener = new PlayerInteract();
            Main.instance.getServer().getPluginManager().registerEvents((Listener)PIListener, (Plugin)Main.instance);
            ++count;
        }
        if (ExtraListener.EXECUTE_FOR_KILLER || ExtraListener.EXECUTE_FOR_PLAYER_KILLED) {
            final PlayerDeath PDListener = new PlayerDeath();
            Main.instance.getServer().getPluginManager().registerEvents((Listener)PDListener, (Plugin)Main.instance);
            ++count;
        }
        if (ExtraListener.USE_ON_ITEMDROP) {
            final PlayerDrop PDRListener = new PlayerDrop();
            Main.instance.getServer().getPluginManager().registerEvents((Listener)PDRListener, (Plugin)Main.instance);
            ++count;
        }
        if (ExtraListener.USE_ON_PICKUP) {
            final PlayerPickUp PUListener = new PlayerPickUp();
            Main.instance.getServer().getPluginManager().registerEvents((Listener)PUListener, (Plugin)Main.instance);
            ++count;
        }
        ExtraListener.log.info("| " + count + " extra listeners activated");
    }
}
