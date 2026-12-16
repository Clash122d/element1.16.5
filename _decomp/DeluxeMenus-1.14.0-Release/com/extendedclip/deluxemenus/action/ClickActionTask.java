// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.action;

import com.extendedclip.deluxemenus.libs.adventure.adventure.text.Component;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.ComponentSerializer;
import java.util.Iterator;
import com.extendedclip.deluxemenus.menu.MenuHolder;
import org.bukkit.entity.Player;
import org.bukkit.Sound;
import com.extendedclip.deluxemenus.utils.ExpUtils;
import com.extendedclip.deluxemenus.utils.AdventureUtils;
import com.extendedclip.deluxemenus.utils.StringUtils;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import java.util.logging.Level;
import com.extendedclip.deluxemenus.utils.DebugLevel;
import com.extendedclip.deluxemenus.utils.VersionHelper;
import com.extendedclip.deluxemenus.menu.Menu;
import org.bukkit.OfflinePlayer;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.DeluxeMenus;
import org.bukkit.scheduler.BukkitRunnable;

public class ClickActionTask extends BukkitRunnable
{
    private final DeluxeMenus plugin;
    private final String name;
    private final ActionType actionType;
    private final String exec;
    
    public ClickActionTask(@NotNull final DeluxeMenus plugin, @NotNull final String name, @NotNull final ActionType actionType, @NotNull final String exec) {
        this.plugin = plugin;
        this.name = name;
        this.actionType = actionType;
        this.exec = exec;
    }
    
    public void run() {
        final Player player = Bukkit.getServer().getPlayerExact(this.name);
        if (player == null) {
            return;
        }
        final String executable = PlaceholderAPI.setPlaceholders((OfflinePlayer)player, this.exec);
        final MenuHolder holder = Menu.getMenuHolder(player);
        switch (this.actionType) {
            case META: {
                if (!VersionHelper.IS_PDC_VERSION || DeluxeMenus.getInstance().getPersistentMetaHandler() == null) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.INFO, "Meta action not supported on this server version.");
                    break;
                }
                try {
                    final boolean result = DeluxeMenus.getInstance().getPersistentMetaHandler().setMeta(player, executable);
                    if (!result) {
                        DeluxeMenus.debug(DebugLevel.HIGHEST, Level.INFO, "Invalid meta action! Make sure you have the right syntax.");
                    }
                }
                catch (final NumberFormatException exception) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.INFO, "Invalid integer value for meta action!");
                }
                break;
            }
            case PLAYER: {
                player.chat("/" + executable);
                break;
            }
            case PLAYER_COMMAND_EVENT: {
                Bukkit.getPluginManager().callEvent((Event)new PlayerCommandPreprocessEvent(player, "/" + executable));
                break;
            }
            case PLACEHOLDER: {
                PlaceholderAPI.setPlaceholders(player, executable);
                break;
            }
            case CHAT: {
                player.chat(executable);
                break;
            }
            case CONSOLE: {
                Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), executable);
                break;
            }
            case MINI_MESSAGE: {
                this.plugin.adventure().player(player).sendMessage(((ComponentSerializer<I, Component, String>)MiniMessage.miniMessage()).deserialize(executable));
                break;
            }
            case MINI_BROADCAST: {
                this.plugin.adventure().all().sendMessage(((ComponentSerializer<I, Component, String>)MiniMessage.miniMessage()).deserialize(executable));
                break;
            }
            case MESSAGE: {
                player.sendMessage(StringUtils.color(executable));
                break;
            }
            case BROADCAST: {
                Bukkit.broadcastMessage(StringUtils.color(executable));
                break;
            }
            case CLOSE: {
                Menu.closeMenu(player, true, true);
                break;
            }
            case OPEN_GUI_MENU:
            case OPEN_MENU: {
                final Menu menuToOpen = Menu.getMenu(executable);
                if (menuToOpen == null) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Could not find and open menu " + executable);
                    break;
                }
                if (holder == null) {
                    menuToOpen.openMenu(player);
                    break;
                }
                menuToOpen.openMenu(player, holder.getTypedArgs(), holder.getPlaceholderPlayer());
                break;
            }
            case CONNECT: {
                DeluxeMenus.getInstance().connect(player, executable);
                break;
            }
            case JSON_MESSAGE: {
                AdventureUtils.sendJson((CommandSender)player, executable);
                break;
            }
            case JSON_BROADCAST:
            case BROADCAST_JSON: {
                this.plugin.adventure().all().sendMessage(AdventureUtils.fromJson(executable));
                break;
            }
            case REFRESH: {
                if (holder == null) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, player.getName() + " does not have menu open! Nothing to refresh!");
                    break;
                }
                holder.refreshMenu();
                break;
            }
            case TAKE_MONEY: {
                if (DeluxeMenus.getInstance().getVault() == null || !DeluxeMenus.getInstance().getVault().hooked()) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Vault not hooked! Cannot take money!");
                    break;
                }
                try {
                    DeluxeMenus.getInstance().getVault().takeMoney(player, Double.parseDouble(executable));
                }
                catch (final NumberFormatException exception2) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Amount for take money action: " + executable + ", is not a valid number!");
                }
                break;
            }
            case GIVE_MONEY: {
                if (DeluxeMenus.getInstance().getVault() == null || !DeluxeMenus.getInstance().getVault().hooked()) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Vault not hooked! Cannot give money!");
                    break;
                }
                try {
                    DeluxeMenus.getInstance().getVault().giveMoney(player, Double.parseDouble(executable));
                }
                catch (final NumberFormatException exception2) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Amount for give money action: " + executable + ", is not a valid number!");
                }
                break;
            }
            case TAKE_EXP:
            case GIVE_EXP: {
                final String lowerCaseExecutable = executable.toLowerCase();
                try {
                    if (Integer.parseInt(lowerCaseExecutable.replaceAll("l", "")) > 0) {
                        if (this.actionType == ActionType.TAKE_EXP) {
                            ExpUtils.setExp(player, "-" + lowerCaseExecutable);
                        }
                        else {
                            ExpUtils.setExp(player, lowerCaseExecutable);
                        }
                    }
                }
                catch (final NumberFormatException exception3) {
                    if (this.actionType == ActionType.TAKE_EXP) {
                        DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Amount for take exp action: " + executable + ", is not a valid number!");
                    }
                    else {
                        DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Amount for give exp action: " + executable + ", is not a valid number!");
                    }
                }
                break;
            }
            case GIVE_PERM: {
                if (DeluxeMenus.getInstance().getVault() == null || !DeluxeMenus.getInstance().getVault().hooked()) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Vault not hooked! Cannot give permission: " + executable);
                    break;
                }
                DeluxeMenus.getInstance().getVault().givePermission(player, executable);
                break;
            }
            case TAKE_PERM: {
                if (DeluxeMenus.getInstance().getVault() == null || !DeluxeMenus.getInstance().getVault().hooked()) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Vault not hooked! Cannot take permission: " + executable);
                    break;
                }
                DeluxeMenus.getInstance().getVault().takePermission(player, executable);
                break;
            }
            case BROADCAST_SOUND:
            case BROADCAST_WORLD_SOUND:
            case PLAY_SOUND: {
                float volume = 1.0f;
                float pitch = 1.0f;
                Sound sound = null;
                Label_1193: {
                    if (!executable.contains(" ")) {
                        try {
                            sound = Sound.valueOf(executable.toUpperCase());
                            break Label_1193;
                        }
                        catch (final IllegalArgumentException exception4) {
                            DeluxeMenus.printStacktrace("Sound name given for sound action: " + executable + ", is not a valid sound!", (Throwable)exception4);
                            break;
                        }
                    }
                    final String[] parts = executable.split(" ", 3);
                    try {
                        sound = Sound.valueOf(parts[0].toUpperCase());
                    }
                    catch (final IllegalArgumentException exception5) {
                        DeluxeMenus.printStacktrace("Sound name given for sound action: " + parts[0] + ", is not a valid sound!", (Throwable)exception5);
                        break;
                    }
                    if (parts.length == 3) {
                        try {
                            pitch = Float.parseFloat(parts[2]);
                        }
                        catch (final NumberFormatException exception6) {
                            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Pitch given for sound action: " + parts[2] + ", is not a valid number!");
                            DeluxeMenus.printStacktrace("Pitch given for sound action: " + parts[2] + ", is not a valid number!", (Throwable)exception6);
                        }
                    }
                    try {
                        volume = Float.parseFloat(parts[1]);
                    }
                    catch (final NumberFormatException exception6) {
                        DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Volume given for sound action: " + parts[1] + ", is not a valid number!");
                        DeluxeMenus.printStacktrace("Volume given for sound action: " + parts[1] + ", is not a valid number!", (Throwable)exception6);
                    }
                }
                switch (this.actionType) {
                    case BROADCAST_SOUND: {
                        for (final Player target : Bukkit.getOnlinePlayers()) {
                            target.playSound(target.getLocation(), sound, volume, pitch);
                        }
                        break;
                    }
                    case BROADCAST_WORLD_SOUND: {
                        for (final Player target : player.getWorld().getPlayers()) {
                            target.playSound(target.getLocation(), sound, volume, pitch);
                        }
                        break;
                    }
                    case PLAY_SOUND: {
                        player.playSound(player.getLocation(), sound, volume, pitch);
                        break;
                    }
                }
                break;
            }
        }
    }
}
