// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.objects;

import lombok.Generated;
import java.util.UUID;
import java.util.Objects;
import org.bukkit.potion.PotionEffectType;
import me.onlyfire.firefreeze.methods.FreezeTitle;
import me.onlyfire.firefreeze.methods.FreezeGUI;
import me.onlyfire.firefreeze.tags.FreezeTags;
import me.onlyfire.firefreeze.scoreboard.FreezeBoard;
import me.onlyfire.firefreeze.tasks.AnydeskTask;
import org.bukkit.Location;
import me.onlyfire.firefreeze.enums.LocationType;
import java.util.Iterator;
import me.onlyfire.firefreeze.events.PlayerFreezeRemoveEvent;
import org.bukkit.event.Event;
import me.onlyfire.firefreeze.events.PlayerFreezeAddEvent;
import me.onlyfire.firefreeze.utils.ColorUtil;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import me.onlyfire.firefreeze.enums.EntryType;
import lombok.NonNull;
import me.onlyfire.firefreeze.Firefreeze;
import org.bukkit.entity.Player;

public class FreezeProfile
{
    private final Player player;
    private final Firefreeze plugin;
    
    public void freeze(final Player staff) {
        this.setFrozen(staff, true, false);
    }
    
    public void unfreeze(final Player staff) {
        this.setFrozen(staff, false, false);
    }
    
    public void forceUnfreeze(final Player staff) {
        this.setFrozen(staff, false, true);
    }
    
    private void setFrozen(@NonNull final Player staff, final boolean frozen, final boolean forced) {
        if (staff == null) {
            throw new NullPointerException("staff is marked non-null but is null");
        }
        if (frozen) {
            this.plugin.getFrozenPlayers().put(this.player.getUniqueId(), staff.getUniqueId());
            this.plugin.getConnection().addFreeze(this.player, staff);
            this.useFreeze(staff, true);
            this.plugin.getConnection().addEntry(this.player, staff.getName(), forced ? EntryType.FORCED : EntryType.FREEZE);
            for (final String commands : this.plugin.getConfigFile().getStringList("freeze_settings.console_freeze_command")) {
                Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), commands.replace("{PLAYER}", this.player.getName()).replace("{STAFF}", staff.getName()));
            }
            for (final Player pl : this.plugin.getServer().getOnlinePlayers()) {
                if (pl.hasPermission("firefreeze.staff") && !pl.equals(staff)) {
                    pl.sendMessage(ColorUtil.colorizePAPI(this.player, this.plugin.getMessagesFile().getString("staff_broadcast.froze").replace("{STAFF}", staff.getName()).replace("{PLAYER}", this.player.getName())));
                }
            }
            staff.sendMessage(ColorUtil.colorize(Firefreeze.getInstance().getPrefix() + this.plugin.getMessagesFile().getString("freeze.player_frozen").replace("{PLAYER}", this.player.getName())));
            final PlayerFreezeAddEvent addEvent = new PlayerFreezeAddEvent(staff, this.player);
            this.plugin.getServer().getPluginManager().callEvent((Event)addEvent);
        }
        else {
            this.plugin.getFrozenPlayers().remove(this.player.getUniqueId());
            this.useFreeze(staff, false);
            if (!forced) {
                this.plugin.getConnection().removeFreeze(this.player);
            }
            else {
                this.plugin.getConnection().removeFreezeForced(this.player);
            }
            this.plugin.getConnection().addEntry(this.player, staff.getName(), forced ? EntryType.FORCED : EntryType.UNFREEZE);
            for (final String commands : this.plugin.getConfigFile().getStringList("freeze_settings.console_unfreeze_command")) {
                Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), commands.replace("{PLAYER}", this.player.getName()).replace("{STAFF}", staff.getName()));
            }
            for (final Player pl : this.plugin.getServer().getOnlinePlayers()) {
                if (pl.hasPermission("firefreeze.staff") && !pl.equals(staff)) {
                    pl.sendMessage(ColorUtil.colorize(this.plugin.getMessagesFile().getString("staff_broadcast.unfroze").replace("{STAFF}", staff.getName()).replace("{PLAYER}", this.player.getName())));
                }
            }
            staff.sendMessage(ColorUtil.colorize(Firefreeze.getInstance().getPrefix() + this.plugin.getMessagesFile().getString("unfreeze.player_unfrozen").replace("{PLAYER}", this.player.getName())));
            final PlayerFreezeRemoveEvent removeEvent = new PlayerFreezeRemoveEvent(staff, this.player);
            this.plugin.getServer().getPluginManager().callEvent((Event)removeEvent);
        }
    }
    
    private void freezeTeleport(final Player player, final LocationType type) {
        final Location loc = new Location(type.getWorld(), type.getX(), type.getY(), type.getZ(), type.getYaw(), type.getPitch());
        if (!type.isEnabled()) {
            if (player.hasPermission("firefreeze.admin")) {
                player.sendMessage("§cCan't teleport to the \"" + type.getName() + "\" location because the spawn is not set!");
            }
            return;
        }
        player.teleport(loc);
    }
    
    private void useFreeze(final Player staff, final boolean freeze) {
        if (freeze) {
            if (this.plugin.getConfigFile().getBoolean("freeze_methods.anydesk_task.enable")) {
                this.plugin.getAnydeskTask().put(this.player.getUniqueId(), new AnydeskTask(this.player));
            }
            if (this.plugin.getScoreboardFile().getBoolean("enable_freeze_scoreboard")) {
                FreezeBoard.getInstance().createScoreboard(this.player, staff);
            }
            if (this.plugin.getConfigFile().getBoolean("freeze_methods.tab_prefix_suffix.enable")) {
                new FreezeTags(this.plugin.getConfigFile().getString("freeze_methods.tab_prefix_suffix.provider")).setPrefix(this.player);
            }
            if (this.plugin.getConfigFile().getBoolean("freeze_methods.enable_freeze_teleport")) {
                this.freezeTeleport(staff, LocationType.STAFF);
                this.freezeTeleport(this.player, LocationType.FROZEN);
            }
            if (this.plugin.getConfigFile().getBoolean("freeze_methods.gui.enable")) {
                new FreezeGUI().add(this.player);
            }
            if (this.plugin.getConfigFile().getBoolean("freeze_methods.titles.enable")) {
                new FreezeTitle().send(this.player, ColorUtil.colorize(this.plugin.getConfigFile().getString("freeze_methods.titles.freeze_title")), ColorUtil.colorize(this.plugin.getConfigFile().getString("freeze_methods.titles.freeze_subtitle")), 5, 20, 5);
            }
            if (this.plugin.getConfigFile().getBoolean("freeze_methods.normal_chat.enable")) {
                for (final String s : this.plugin.getConfigFile().getStringList("freeze_methods.normal_chat.froze_message")) {
                    this.player.sendMessage(ColorUtil.colorizePAPI(this.player, s).replace("{staff}", staff.getName()));
                }
            }
            if (this.plugin.getConfigFile().getBoolean("freeze_methods.freeze_effect.enable")) {
                this.player.addPotionEffect(PotionEffectType.getByName(this.plugin.getConfigFile().getString("freeze_methods.freeze_effect.name")).createEffect(Integer.MAX_VALUE, this.plugin.getConfigFile().getInt("freeze_methods.freeze_effect.power")));
            }
            if (this.plugin.newVersionCheck() && this.plugin.getConfigFile().getBoolean("freeze_methods.enable_freeze_glowing")) {
                this.player.setGlowing(true);
            }
        }
        else {
            if (this.plugin.getConfigFile().getBoolean("freeze_methods.anydesk_task.enable")) {
                this.plugin.getAnydeskTask().remove(this.player.getUniqueId());
            }
            if (this.plugin.getScoreboardFile().getBoolean("enable_freeze_scoreboard")) {
                FreezeBoard.getInstance().deleteScoreboard(this.player);
            }
            if (this.plugin.getConfigFile().getBoolean("freeze_methods.tab_prefix_suffix.enable")) {
                new FreezeTags(this.plugin.getConfigFile().getString("freeze_methods.tab_prefix_suffix.provider")).removePrefix(this.player);
            }
            if (this.plugin.getConfigFile().getBoolean("freeze_methods.enable_freeze_teleport")) {
                this.freezeTeleport(staff, LocationType.FINAL);
                this.freezeTeleport(this.player, LocationType.FINAL);
            }
            if (this.plugin.getConfigFile().getBoolean("freeze_methods.freeze_effect.enable")) {
                this.player.removePotionEffect((PotionEffectType)Objects.requireNonNull(PotionEffectType.getByName(this.plugin.getConfigFile().getString("freeze_methods.freeze_effect.name"))));
            }
            if (this.plugin.getConfigFile().getBoolean("freeze_methods.gui.enable")) {
                this.player.closeInventory();
            }
            if (this.plugin.getConfigFile().getBoolean("freeze_methods.titles.enable")) {
                new FreezeTitle().send(this.player, ColorUtil.colorize(this.plugin.getConfigFile().getString("freeze_methods.titles.unfreeze_title")), ColorUtil.colorize(this.plugin.getConfigFile().getString("freeze_methods.titles.unfreeze_subtitle")), 5, 20, 5);
            }
            if (this.plugin.getConfigFile().getBoolean("freeze_methods.normal_chat.enable")) {
                for (final String s : this.plugin.getConfigFile().getStringList("freeze_methods.normal_chat.unfroze_message")) {
                    this.player.sendMessage(ColorUtil.colorizePAPI(this.player, s).replace("{staff}", staff.getName()));
                }
            }
            if (this.plugin.newVersionCheck() && this.plugin.getConfigFile().getBoolean("freeze_methods.enable_freeze_glowing")) {
                this.player.setGlowing(false);
            }
        }
    }
    
    public Player getWhoFroze() {
        return Bukkit.getPlayer((UUID)this.plugin.getFrozenPlayers().get(this.player.getUniqueId()));
    }
    
    public boolean isFrozen() {
        return this.plugin.getFrozenPlayers().containsKey(this.player.getUniqueId()) && this.plugin.getFrozenPlayers().get(this.player.getUniqueId()) != null;
    }
    
    @Generated
    public FreezeProfile(final Player player) {
        this.plugin = Firefreeze.getInstance();
        this.player = player;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
}
