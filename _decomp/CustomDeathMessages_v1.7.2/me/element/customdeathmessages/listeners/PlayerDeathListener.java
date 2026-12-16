// 
// Decompiled by Procyon v0.6.0
// 

package me.element.customdeathmessages.listeners;

import org.bukkit.event.EventHandler;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import org.bukkit.World;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.Location;
import me.element.customdeathmessages.other.MsgToJson;
import me.element.customdeathmessages.enums.VersionEnums;
import org.bukkit.event.entity.EntityDamageEvent;
import net.md_5.bungee.api.chat.BaseComponent;
import me.element.customdeathmessages.other.JsonChat;
import org.apache.commons.lang.WordUtils;
import org.bukkit.Material;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import me.element.customdeathmessages.other.SkullCreator;
import java.util.Random;
import me.element.customdeathmessages.other.HexChat;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.util.Map;
import org.bukkit.event.entity.PlayerDeathEvent;
import me.element.customdeathmessages.CustomDeathMessages;
import org.bukkit.event.Listener;

public class PlayerDeathListener implements Listener
{
    public CustomDeathMessages plugin;
    
    public PlayerDeathListener(final CustomDeathMessages plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onPlayerDeath(final PlayerDeathEvent event) {
        final Player victim = event.getEntity();
        final Player killer = event.getEntity().getKiller();
        final Location playerLocation = victim.getLocation();
        final ConfigurationSection section = this.plugin.getConfig().getConfigurationSection("worlds");
        final Map<String, Object> blockedWorldsMap = section.getValues(true);
        final World world = playerLocation.getWorld();
        World key = null;
        boolean value = false;
        for (final Map.Entry<String, Object> entry : blockedWorldsMap.entrySet()) {
            key = Bukkit.getWorld((String)entry.getKey());
            value = entry.getValue();
            if (world.equals(key) && value) {
                event.setDeathMessage("");
                return;
            }
        }
        if (victim instanceof Player && killer instanceof Player && this.plugin.getConfig().getBoolean("enable-pvp-messages")) {
            if (world.equals(key) && value) {
                return;
            }
            victim.sendMessage(HexChat.translateHexCodes(this.plugin.getConfig().getString("victim-message").replace("%killer%", victim.getName()).replace("%killer-nick%", victim.getDisplayName()).replace("%victim-x%", String.valueOf(victim.getLocation().getBlockX())).replace("%victim-y%", String.valueOf(victim.getLocation().getBlockY())).replace("%victim-z%", String.valueOf(victim.getLocation().getBlockZ())).replace("%killer-x%", String.valueOf(killer.getLocation().getBlockX())).replace("%killer-y%", String.valueOf(killer.getLocation().getBlockY())).replace("%killer-z%", String.valueOf(killer.getLocation().getBlockZ())), this.plugin));
            killer.sendMessage(HexChat.translateHexCodes(this.plugin.getConfig().getString("killer-message").replace("%victim%", victim.getName()).replace("%victim-nick%", victim.getDisplayName()).replace("%victim-x%", String.valueOf(victim.getLocation().getBlockX())).replace("%victim-y%", String.valueOf(victim.getLocation().getBlockY())).replace("%victim-z%", String.valueOf(victim.getLocation().getBlockZ())).replace("%killer-x%", String.valueOf(killer.getLocation().getBlockX())).replace("%killer-y%", String.valueOf(killer.getLocation().getBlockY())).replace("%killer-z%", String.valueOf(killer.getLocation().getBlockZ())), this.plugin));
        }
        final double percent = this.plugin.getConfig().getDouble("drop-head-percentage");
        final Random rand = new Random();
        final double randomDouble = rand.nextDouble();
        if (randomDouble <= percent) {
            final String headName = HexChat.translateHexCodes(this.plugin.getConfig().getString("head-name").replace("%victim%", victim.getName()), this.plugin);
            if (this.plugin.getConfig().getBoolean("developer-mode")) {
                Bukkit.broadcastMessage("HEAD DROPPED");
            }
            final ItemStack skull = SkullCreator.itemFromUuid(victim.getUniqueId(), this.plugin);
            final SkullMeta skullMeta = (SkullMeta)skull.getItemMeta();
            skullMeta.setDisplayName(headName);
            skull.setItemMeta((ItemMeta)skullMeta);
            playerLocation.getWorld().dropItemNaturally(victim.getLocation(), skull);
        }
        if (this.plugin.getConfig().getBoolean("do-lightning")) {
            playerLocation.getWorld().strikeLightningEffect(playerLocation);
        }
        if (this.plugin.getConfig().getBoolean("enable-global-messages")) {
            if (killer instanceof Player) {
                final ItemStack killWeapon = this.getKillWeapon(killer);
                if (killWeapon.getType() != Material.AIR) {
                    final String weaponName = killWeapon.getItemMeta().hasDisplayName() ? killWeapon.getItemMeta().getDisplayName() : WordUtils.capitalize(killWeapon.getType().name().replaceAll("_", " ").toLowerCase());
                    final Random rand2 = new Random();
                    final List<String> msgs = this.plugin.getConfig().getStringList("global-pvp-death-messages");
                    String msg = msgs.get(rand2.nextInt(msgs.size())).replace("%victim%", victim.getName()).replace("%victim-nick%", victim.getDisplayName()).replace("%killer%", killer.getName()).replace("%killer-nick%", killer.getDisplayName()).replace("%victim-x%", String.valueOf(victim.getLocation().getBlockX())).replace("%victim-y%", String.valueOf(victim.getLocation().getBlockY())).replace("%victim-z%", String.valueOf(victim.getLocation().getBlockZ())).replace("%killer-x%", String.valueOf(killer.getLocation().getBlockX())).replace("%killer-y%", String.valueOf(killer.getLocation().getBlockY())).replace("%killer-z%", String.valueOf(killer.getLocation().getBlockZ()));
                    msg = HexChat.translateHexCodes(msg, this.plugin);
                    if (this.plugin.getConfig().getBoolean("developer-mode")) {
                        Bukkit.broadcastMessage("msg test: " + msg);
                    }
                    if (this.plugin.getConfig().getBoolean("enable-item-hover")) {
                        event.setDeathMessage("");
                        Bukkit.spigot().broadcast((BaseComponent)new JsonChat().getTextComponent(msg, killWeapon, "kill-weapon"));
                        return;
                    }
                    msg = msg.replace("%kill-weapon%", weaponName);
                    event.setDeathMessage(msg);
                }
                else {
                    final Random rand3 = new Random();
                    final List<String> msgs2 = this.plugin.getConfig().getStringList("melee-death-messages");
                    String msg2 = msgs2.get(rand3.nextInt(msgs2.size())).replace("%victim%", victim.getName()).replace("%victim-nick%", victim.getDisplayName()).replace("%killer%", killer.getName()).replace("%killer-nick%", killer.getDisplayName()).replace("%victim-x%", String.valueOf(victim.getLocation().getBlockX())).replace("%victim-y%", String.valueOf(victim.getLocation().getBlockY())).replace("%victim-z%", String.valueOf(victim.getLocation().getBlockZ())).replace("%killer-x%", String.valueOf(killer.getLocation().getBlockX())).replace("%killer-y%", String.valueOf(killer.getLocation().getBlockY())).replace("%killer-z%", String.valueOf(killer.getLocation().getBlockZ()));
                    msg2 = HexChat.translateHexCodes(msg2, this.plugin);
                    event.setDeathMessage(msg2);
                }
            }
            else {
                final int versionInt = this.plugin.getServerVersion().getVersionInt();
                EntityDamageEvent.DamageCause cause = EntityDamageEvent.DamageCause.CUSTOM;
                if (victim.getLastDamageCause() != null) {
                    cause = victim.getLastDamageCause().getCause();
                }
                String path = null;
                if (cause == EntityDamageEvent.DamageCause.CUSTOM) {
                    path = "unknown-messages";
                }
                else if (cause == EntityDamageEvent.DamageCause.FALL) {
                    path = "fall-damage-messages";
                }
                else if (cause == EntityDamageEvent.DamageCause.DROWNING) {
                    path = "drowning-messages";
                }
                else if (cause == EntityDamageEvent.DamageCause.LAVA) {
                    path = "lava-messages";
                }
                else if (cause == EntityDamageEvent.DamageCause.SUFFOCATION) {
                    path = "suffocation-messages";
                }
                else if (cause == EntityDamageEvent.DamageCause.WITHER) {
                    path = "wither-messages";
                }
                else if (cause == EntityDamageEvent.DamageCause.FIRE_TICK) {
                    path = "fire-tick-messages";
                }
                else if (cause == EntityDamageEvent.DamageCause.FIRE) {
                    path = "fire-messages";
                }
                else if (cause == EntityDamageEvent.DamageCause.STARVATION) {
                    path = "starvation-messages";
                }
                else if (cause == EntityDamageEvent.DamageCause.CONTACT) {
                    path = "cactus-messages";
                }
                else if (cause == EntityDamageEvent.DamageCause.MAGIC) {
                    path = "potion-messages";
                }
                else if (cause == EntityDamageEvent.DamageCause.VOID) {
                    path = "void-messages";
                }
                else if (cause == EntityDamageEvent.DamageCause.LIGHTNING) {
                    path = "lightning-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_19.getVersionInt() && cause == EntityDamageEvent.DamageCause.FLY_INTO_WALL) {
                    path = "elytra-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_110.getVersionInt() && cause == EntityDamageEvent.DamageCause.HOT_FLOOR) {
                    path = "magma-block-messages";
                }
                else if (cause == EntityDamageEvent.DamageCause.SUICIDE) {
                    path = "suicide-messages";
                }
                String msg2 = "";
                if (path == null) {
                    if (this.plugin.deathMessage.get(victim.getName()) != null) {
                        msg2 = HexChat.translateHexCodes(this.plugin.deathMessage.get(victim.getName()), this.plugin);
                        this.plugin.deathMessage.clear();
                    }
                    else {
                        final Random rand4 = new Random();
                        final List<String> msgs3 = this.plugin.getConfig().getStringList("unknown-messages");
                        msg2 = msgs3.get(rand4.nextInt(msgs3.size())).replace("%victim%", victim.getName()).replace("%victim-nick%", victim.getDisplayName()).replace("%victim-x%", String.valueOf(victim.getLocation().getBlockX())).replace("%victim-y%", String.valueOf(victim.getLocation().getBlockY())).replace("%victim-z%", String.valueOf(victim.getLocation().getBlockZ()));
                        msg2 = HexChat.translateHexCodes(msg2, this.plugin);
                    }
                }
                else {
                    final Random rand4 = new Random();
                    final List<String> msgs3 = this.plugin.getConfig().getStringList(path);
                    msg2 = msgs3.get(rand4.nextInt(msgs3.size())).replace("%victim%", victim.getName()).replace("%victim-nick%", victim.getDisplayName()).replace("%victim-x%", String.valueOf(victim.getLocation().getBlockX())).replace("%victim-y%", String.valueOf(victim.getLocation().getBlockY())).replace("%victim-z%", String.valueOf(victim.getLocation().getBlockZ()));
                    msg2 = HexChat.translateHexCodes(msg2, this.plugin);
                }
                if (this.plugin.getConfig().getBoolean("original-hover-message")) {
                    final String previous = event.getDeathMessage();
                    Bukkit.spigot().broadcast((BaseComponent)MsgToJson.translate(msg2, previous));
                    event.setDeathMessage("");
                }
                else {
                    event.setDeathMessage(msg2);
                }
            }
        }
    }
    
    public ItemStack getKillWeapon(final Player killer) {
        if (this.plugin.getServerVersion().getVersionInt() >= VersionEnums.VERSION_19.getVersionInt()) {
            return killer.getInventory().getItemInMainHand();
        }
        return killer.getInventory().getItemInHand();
    }
}
