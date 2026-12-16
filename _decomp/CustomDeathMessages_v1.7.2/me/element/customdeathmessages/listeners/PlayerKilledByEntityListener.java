// 
// Decompiled by Procyon v0.6.0
// 

package me.element.customdeathmessages.listeners;

import org.bukkit.event.EventHandler;
import java.util.List;
import org.bukkit.Bukkit;
import java.util.Random;
import me.element.customdeathmessages.enums.VersionEnums;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import me.element.customdeathmessages.CustomDeathMessages;
import org.bukkit.event.Listener;

public class PlayerKilledByEntityListener implements Listener
{
    public CustomDeathMessages plugin;
    
    public PlayerKilledByEntityListener(final CustomDeathMessages plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onPlayerDeathByMob(final EntityDamageByEntityEvent event) {
        if (this.plugin.getConfig().getBoolean("enable-global-messages") && event.getEntity() instanceof Player && !(event.getDamager() instanceof Player)) {
            final Player victim = (Player)event.getEntity();
            if (victim.getHealth() <= event.getFinalDamage()) {
                final int versionInt = this.plugin.getServerVersion().getVersionInt();
                final EntityType entity = event.getDamager().getType();
                String path = "unknown-messages";
                final boolean hasCustomName = event.getDamager().getCustomName() != null;
                if (entity == EntityType.SLIME) {
                    path = "slime-messages";
                }
                else if (entity == EntityType.SKELETON) {
                    path = "skeleton-messages";
                }
                else if (entity == EntityType.MAGMA_CUBE) {
                    path = "magmacube-messages";
                }
                else if (entity == EntityType.SPIDER) {
                    path = "spider-messages";
                }
                else if (entity == EntityType.CAVE_SPIDER) {
                    path = "cavespider-messages";
                }
                else if (entity == EntityType.WITHER) {
                    path = "witherboss-messages";
                }
                else if (entity == EntityType.ENDER_DRAGON) {
                    path = "dragon-messages";
                }
                else if (entity == EntityType.PRIMED_TNT) {
                    path = "tnt-messages";
                }
                else if (entity == EntityType.CREEPER) {
                    path = "creeper-messages";
                }
                else if (entity == EntityType.GHAST) {
                    path = "ghast-messages";
                }
                else if (entity == EntityType.ENDERMAN) {
                    path = "enderman-messages";
                }
                else if (entity == EntityType.SILVERFISH) {
                    path = "silverfish-messages";
                }
                else if (entity == EntityType.WITCH) {
                    path = "witch-messages";
                }
                else if (entity == EntityType.GUARDIAN) {
                    path = "guardian-messages";
                }
                else if (entity == EntityType.IRON_GOLEM) {
                    path = "golem-messages";
                }
                else if (entity == EntityType.ENDERMITE) {
                    path = "endermite-messages";
                }
                else if (entity == EntityType.ZOMBIE) {
                    path = "zombie-messages";
                }
                else if (entity == EntityType.WOLF) {
                    path = "wolf-messages";
                }
                else if (entity == EntityType.BLAZE) {
                    path = "blaze-messages";
                }
                else if (entity == EntityType.FIREBALL) {
                    path = "fireball-messages";
                }
                else if (entity == EntityType.ARROW) {
                    path = "arrow-messages";
                }
                else if (entity == EntityType.LIGHTNING) {
                    path = "lightning-messages";
                }
                else if (versionInt <= VersionEnums.VERSION_115.getVersionInt() && entity.toString().equals("PIG_ZOMBIE")) {
                    path = "pigman-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_19.getVersionInt() && entity == EntityType.SHULKER) {
                    path = "shulker-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_110.getVersionInt() && entity == EntityType.STRAY) {
                    path = "stray-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_111.getVersionInt() && entity == EntityType.LLAMA) {
                    path = "llama-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_111.getVersionInt() && entity == EntityType.DRAGON_FIREBALL) {
                    path = "dragon-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_111.getVersionInt() && entity == EntityType.LLAMA_SPIT) {
                    path = "llama-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_111.getVersionInt() && entity == EntityType.WITHER_SKELETON) {
                    path = "witherskeleton-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_111.getVersionInt() && entity == EntityType.ELDER_GUARDIAN) {
                    path = "elderguardian-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_111.getVersionInt() && entity == EntityType.ZOMBIE_VILLAGER) {
                    path = "zombievillager-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_111.getVersionInt() && entity == EntityType.EVOKER) {
                    path = "evoker-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_111.getVersionInt() && entity == EntityType.VEX) {
                    path = "vex-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_111.getVersionInt() && entity == EntityType.VINDICATOR) {
                    path = "vindicator-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_111.getVersionInt() && entity == EntityType.HUSK) {
                    path = "husk-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_112.getVersionInt() && entity == EntityType.ILLUSIONER) {
                    path = "illusioner-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_113.getVersionInt() && entity == EntityType.PHANTOM) {
                    path = "phantom-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_113.getVersionInt() && entity == EntityType.DROWNED) {
                    path = "drowned-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_113.getVersionInt() && entity == EntityType.PUFFERFISH) {
                    path = "pufferfish-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_113.getVersionInt() && entity == EntityType.POLAR_BEAR) {
                    path = "polar-bear-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_113.getVersionInt() && entity == EntityType.DOLPHIN) {
                    path = "dolphin-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_114.getVersionInt() && entity == EntityType.PILLAGER) {
                    path = "pillager-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_114.getVersionInt() && entity == EntityType.RAVAGER) {
                    path = "ravager-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_114.getVersionInt() && entity == EntityType.TRADER_LLAMA) {
                    path = "llama-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_114.getVersionInt() && entity == EntityType.PANDA) {
                    path = "panda-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_115.getVersionInt() && entity == EntityType.BEE) {
                    path = "bee-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_116.getVersionInt() && entity == EntityType.PIGLIN) {
                    path = "piglin-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_116.getVersionInt() && entity == EntityType.ZOGLIN) {
                    path = "zoglin-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_116.getVersionInt() && entity == EntityType.HOGLIN) {
                    path = "hoglin-messages";
                }
                else if (versionInt >= VersionEnums.VERSION_116.getVersionInt() && entity == EntityType.ZOMBIFIED_PIGLIN) {
                    path = "zombified-piglin-messages";
                }
                if (hasCustomName && this.plugin.getConfig().getBoolean("enable-custom-name-entity-messages")) {
                    path = "custom-name-entity-messages";
                }
                final Random rand = new Random();
                final List<String> msgs = this.plugin.getConfig().getStringList(path);
                String message = msgs.get(rand.nextInt(msgs.size())).replace("%victim%", victim.getName()).replace("%victim-nick%", victim.getDisplayName()).replace("%victim-x%", victim.getName()).replace("%victim-y%", victim.getName()).replace("%victim-z%", victim.getName());
                if (path.equals("custom-name-entity-messages")) {
                    message = message.replace("%entity-name%", event.getDamager().getName());
                }
                this.plugin.deathMessage.clear();
                this.plugin.deathMessage.put(victim.getName(), message);
                if (this.plugin.getConfig().getBoolean("developer-mode")) {
                    Bukkit.broadcastMessage((String)this.plugin.deathMessage.get(victim.getName()));
                    Bukkit.broadcastMessage(entity.toString());
                }
            }
        }
    }
}
