// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.bukkit.plugin.Plugin;
import org.bukkit.NamespacedKey;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.World;
import java.text.DecimalFormat;
import org.bukkit.entity.Entity;
import java.util.Iterator;
import org.bukkit.inventory.meta.FireworkMeta;
import java.util.Random;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.Main;
import java.util.logging.Logger;

public class Misc
{
    static Logger log;
    
    static {
        Misc.log = Main.instance.getLogger();
    }
    
    public static void spawnCustomFirework(final Player player, final String Parameters) {
        final Firework fw = (Firework)player.getWorld().spawnEntity(player.getLocation(), EntityType.FIREWORK);
        final FireworkMeta fwm = fw.getFireworkMeta();
        FireworkEffect.Type type = FireworkEffect.Type.BALL;
        Color c1 = Color.RED;
        Color c2 = Color.BLUE;
        if (Parameters.split(" ").length > 0) {
            try {
                type = FireworkEffect.Type.valueOf(Parameters.split(" ")[0]);
            }
            catch (final Exception e) {
                Misc.log.info("[MyCmd] Can't retrieve the type for the firework");
            }
        }
        if (Parameters.split(" ").length > 1) {
            try {
                final String sc1 = Parameters.split(" ")[1];
                c1 = Color.fromRGB((int)Integer.valueOf(sc1.split(",")[0]), (int)Integer.valueOf(sc1.split(",")[1]), (int)Integer.valueOf(sc1.split(",")[2]));
            }
            catch (final NumberFormatException e2) {
                Misc.log.info("[MyCmd] Can't retrieve the color 1 for the firework");
            }
            catch (final IllegalArgumentException e3) {
                Misc.log.info("[MyCmd] Can't retrieve the color 1 for the firework");
            }
        }
        if (Parameters.split(" ").length > 2) {
            try {
                final String sc2 = Parameters.split(" ")[2];
                c2 = Color.fromRGB((int)Integer.valueOf(sc2.split(",")[0]), (int)Integer.valueOf(sc2.split(",")[1]), (int)Integer.valueOf(sc2.split(",")[2]));
            }
            catch (final NumberFormatException e2) {
                Misc.log.info("[MyCmd] Can't retrieve the color 2 for the firework");
            }
            catch (final IllegalArgumentException e3) {
                Misc.log.info("[MyCmd] Can't retrieve the color 2 for the firework");
            }
        }
        final Random r = new Random();
        final FireworkEffect effect = FireworkEffect.builder().flicker(r.nextBoolean()).withColor(c1).withFade(c2).with(type).trail(r.nextBoolean()).build();
        fwm.addEffect(effect);
        int rpower = 3;
        if (Parameters.split(" ").length > 3) {
            try {
                rpower = Integer.valueOf(Parameters.split(" ")[3]);
            }
            catch (final NumberFormatException e4) {
                Misc.log.info("[MyCmd] Firework power must be a number");
            }
        }
        fwm.setPower(rpower);
        fw.setFireworkMeta(fwm);
    }
    
    public static void spawnRandomFirework(final Player player) {
        final Firework fw = (Firework)player.getWorld().spawnEntity(player.getLocation(), EntityType.FIREWORK);
        final FireworkMeta fwm = fw.getFireworkMeta();
        final Random r = new Random();
        final int rt = r.nextInt(4) + 1;
        FireworkEffect.Type type = FireworkEffect.Type.BALL;
        if (rt == 1) {
            type = FireworkEffect.Type.BALL;
        }
        if (rt == 2) {
            type = FireworkEffect.Type.BALL_LARGE;
        }
        if (rt == 3) {
            type = FireworkEffect.Type.BURST;
        }
        if (rt == 4) {
            type = FireworkEffect.Type.CREEPER;
        }
        if (rt == 5) {
            type = FireworkEffect.Type.STAR;
        }
        final int r2 = (int)(17.0 * Math.random() + 1.0);
        final int r3 = (int)(17.0 * Math.random() + 1.0);
        Color c1 = Color.RED;
        Color c2 = Color.BLUE;
        if (r2 == 1) {
            c1 = Color.RED;
        }
        if (r2 == 2) {
            c1 = Color.AQUA;
        }
        if (r2 == 3) {
            c1 = Color.FUCHSIA;
        }
        if (r2 == 4) {
            c1 = Color.YELLOW;
        }
        if (r2 == 5) {
            c1 = Color.LIME;
        }
        if (r2 == 6) {
            c1 = Color.ORANGE;
        }
        if (r2 == 7) {
            c1 = Color.PURPLE;
        }
        if (r2 == 8) {
            c1 = Color.GREEN;
        }
        if (r2 == 9) {
            c1 = Color.MAROON;
        }
        if (r2 == 10) {
            c1 = Color.OLIVE;
        }
        if (r2 == 11) {
            c1 = Color.SILVER;
        }
        if (r2 == 12) {
            c1 = Color.NAVY;
        }
        if (r2 == 13) {
            c1 = Color.BLUE;
        }
        if (r2 == 14) {
            c1 = Color.TEAL;
        }
        if (r2 == 15) {
            c1 = Color.BLACK;
        }
        if (r2 == 16) {
            c1 = Color.GRAY;
        }
        if (r2 == 17) {
            c1 = Color.WHITE;
        }
        if (r3 == 1) {
            c2 = Color.RED;
        }
        if (r3 == 2) {
            c2 = Color.AQUA;
        }
        if (r3 == 3) {
            c2 = Color.FUCHSIA;
        }
        if (r3 == 4) {
            c2 = Color.YELLOW;
        }
        if (r3 == 5) {
            c2 = Color.LIME;
        }
        if (r3 == 6) {
            c2 = Color.ORANGE;
        }
        if (r3 == 8) {
            c2 = Color.GREEN;
        }
        if (r3 == 10) {
            c1 = Color.OLIVE;
        }
        if (r3 == 11) {
            c1 = Color.SILVER;
        }
        if (r3 == 12) {
            c1 = Color.NAVY;
        }
        if (r3 == 13) {
            c1 = Color.BLUE;
        }
        if (r3 == 14) {
            c1 = Color.TEAL;
        }
        if (r3 == 15) {
            c1 = Color.BLACK;
        }
        if (r3 == 16) {
            c1 = Color.GRAY;
        }
        if (r3 == 17) {
            c1 = Color.WHITE;
        }
        final FireworkEffect effect = FireworkEffect.builder().flicker(r.nextBoolean()).withColor(c1).withFade(c2).with(type).trail(r.nextBoolean()).build();
        fwm.addEffect(effect);
        final int rp = r.nextInt(2) + 1;
        fwm.setPower(rp);
        fw.setFireworkMeta(fwm);
    }
    
    public static String getNearbyPlayer(final Player player) {
        final int sq = 1000000;
        for (final Player found_player : player.getWorld().getPlayers()) {
            if (found_player.getLocation().distanceSquared(player.getLocation()) <= sq && !found_player.getName().equalsIgnoreCase(player.getName())) {
                return found_player.getName();
            }
        }
        return "NoPlayer";
    }
    
    public static void TrackingCompass(final Player player, final int radius) {
        Boolean found = false;
        for (int i = 0; i < radius; ++i) {
            final List<?> entities = player.getNearbyEntities((double)i, 64.0, (double)i);
            final Object localObject = entities.iterator();
            while (((Iterator)localObject).hasNext()) {
                final Entity e = ((Iterator)localObject).next();
                if (e.getType().equals((Object)EntityType.PLAYER)) {
                    player.setCompassTarget(e.getLocation());
                    final Double distance = player.getLocation().distance(e.getLocation());
                    final DecimalFormat df = new DecimalFormat("##.#");
                    player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + String.format("§bLoc.Player : §a %s §6 Distance: §a %s  §bBlocks", ((Player)e).getName(), df.format(distance)));
                    found = true;
                    break;
                }
            }
            if (found) {
                break;
            }
        }
        if (!found) {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§7No player found. The compass will point to the spawn");
            player.setCompassTarget(Bukkit.getWorlds().get(0).getSpawnLocation());
        }
    }
    
    public static void AddAdvancement(final NamespacedKey key, final String Title) {
        if (Bukkit.getAdvancement(key) == null) {
            final int rnd = (int)(3.0 * Math.random());
            String FrameType = "goal";
            if (rnd == 1) {
                FrameType = "task";
            }
            else if (rnd == 2) {
                FrameType = "challenge";
            }
            Bukkit.getUnsafe().loadAdvancement(key, getJSON("minecraft:end_crystal", Title, "Description", FrameType, false, true, true));
            Main.instance.getLogger().info("Registered " + key);
        }
        else {
            Main.instance.getLogger().info("Already Registered " + key);
        }
    }
    
    public static void RevokeAdvancementFromPlayer(final NamespacedKey key, final Player player) {
        Bukkit.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                if (player.getAdvancementProgress(Bukkit.getAdvancement(key)).isDone()) {
                    player.getAdvancementProgress(Bukkit.getAdvancement(key)).revokeCriteria("IMPOSSIBLE");
                }
            }
        }, 2L);
    }
    
    public static void RemoveAdvancementFromServer(final NamespacedKey key) {
        Bukkit.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    Main.instance.getLogger().info(new StringBuilder().append(Bukkit.getUnsafe().removeAdvancement(key)).toString());
                    Bukkit.getServer().reloadData();
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
        }, 4L);
    }
    
    public static String getJSON(final String material_name, final String Title, final String description, final String FrameType, final boolean show_to_chat, final boolean show_toast, final boolean hidden) {
        final JsonObject json = new JsonObject();
        final JsonObject icon = new JsonObject();
        icon.addProperty("item", "minecraft:end_crystal");
        final JsonObject display = new JsonObject();
        display.add("icon", (JsonElement)icon);
        display.addProperty("title", Title);
        display.addProperty("description", "This Advancement is made by MyCommand");
        display.addProperty("background", "minecraft:textures/gui/advancements/backgrounds/adventure.png");
        display.addProperty("frame", FrameType);
        display.addProperty("announce_to_chat", Boolean.valueOf(show_to_chat));
        display.addProperty("show_toast", Boolean.valueOf(show_toast));
        display.addProperty("hidden", Boolean.valueOf(hidden));
        final JsonObject criteria = new JsonObject();
        final JsonObject trigger = new JsonObject();
        trigger.addProperty("trigger", "minecraft:impossible");
        criteria.add("IMPOSSIBLE", (JsonElement)trigger);
        json.add("criteria", (JsonElement)criteria);
        json.add("display", (JsonElement)display);
        final Gson gson = new GsonBuilder().setPrettyPrinting().create();
        return gson.toJson((JsonElement)json);
    }
}
