// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.ndev.handlers;

import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import dev.norska.niridiumcolorapi.IridiumColorAPI;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.plugin.java.JavaPlugin;
import dev.norska.uar.update.UpdateChecker;
import dev.norska.uar.UltimateAutoRestart;

public class UpdateHandler
{
    private Boolean updateAvailable;
    private Boolean notifyForUpdates;
    private String latestUpdate;
    private final int resourceID = 35;
    private final String downloadLinkSpigot = "https://norska.dev/r/spigot/uar/";
    private final String downloadLinkPolymart = "https://norska.dev/r/polymart/uar/";
    private final String downloadLinkSpigotPrem = "https://norska.dev/r/spigot/uar-plus/";
    private final String downloadLinkPolymartPrem = "https://norska.dev/r/polymart/uar-plus/";
    private final String downloadLinkBungeeAddon = "https://norska.dev/r/spigot/uar-bungee/";
    private final String downloadLinkVelocityAddon = "https://norska.dev/r/spigot/uar-velocity/";
    private String version;
    
    public UpdateHandler() {
        this.updateAvailable = false;
        this.notifyForUpdates = false;
    }
    
    public void checkForUpdates(final UltimateAutoRestart main) {
        this.version = main.getDescription().getVersion();
        final UpdateChecker updater = new UpdateChecker(main, 35);
        try {
            if (updater.checkForUpdates()) {
                this.updateAvailable = true;
                this.latestUpdate = updater.getLatestVersion();
                new BukkitRunnable() {
                    public void run() {
                        if (main.getNHandler().getConfigurationHandler().getConfigFile().contains("updates.notifications")) {
                            UpdateHandler.access$0(UpdateHandler.this, main.getNHandler().getConfigurationHandler().getConfigFile().getBoolean("updates.notifications"));
                        }
                        else {
                            UpdateHandler.access$0(UpdateHandler.this, true);
                        }
                        if (UpdateHandler.this.notifyForUpdates) {
                            UpdateHandler.this.sendUpdateMessage(main, (CommandSender)Bukkit.getConsoleSender(), false);
                        }
                    }
                }.runTaskLater((Plugin)main, 100L);
            }
            else {
                this.updateAvailable = false;
            }
        }
        catch (final Exception e) {
            this.updateAvailable = false;
        }
    }
    
    public void sendUpdateMessage(final UltimateAutoRestart main, final CommandSender cms, final Boolean join) {
        if (cms instanceof Player) {
            final Player p = (Player)cms;
            if (this.updateAvailable) {
                p.sendMessage("");
                p.sendMessage(IridiumColorAPI.process(" " + main.prefix + " &7New update available! &e(\u25b2)"));
                p.sendMessage(IridiumColorAPI.process(" &7Current version: &c" + this.version + " &7with latest being &a" + this.latestUpdate + "&7!"));
                p.sendMessage("");
                final TextComponent message1 = new TextComponent(" §a§l\u2022§r §7Resource Page");
                final TextComponent message1a = new TextComponent(IridiumColorAPI.process(" §e[SpigotMC]"));
                message1a.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, "https://norska.dev/r/spigot/uar/"));
                message1a.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(IridiumColorAPI.process("&a&l\u2022 &7Go to &eSpigotMC &7Resource Page...")).create()));
                message1.addExtra((BaseComponent)message1a);
                final TextComponent message1b = new TextComponent(IridiumColorAPI.process(" §9[Polymart]"));
                message1b.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, "https://norska.dev/r/polymart/uar/"));
                message1b.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(IridiumColorAPI.process("&a&l\u2022 &7Go to &9Polymart &7Resource Page...")).create()));
                message1.addExtra((BaseComponent)message1b);
                p.spigot().sendMessage((BaseComponent)message1);
                p.sendMessage("");
            }
            else {
                if (join) {
                    return;
                }
                p.sendMessage("");
                p.sendMessage(IridiumColorAPI.process(" " + main.prefix + " &7Running on latest &a" + this.version + "&7! &a(\u2714)"));
                p.sendMessage("");
            }
        }
        else if (this.updateAvailable) {
            if (UltimateAutoRestart.premium) {
                main.getNHandler().getMessageFeedbackHandler().sendConsoleMessage("UPDATE_AVAILABLE", main.prefix, this.version, this.latestUpdate, "https://norska.dev/r/spigot/uar-plus/", "https://norska.dev/r/polymart/uar-plus/");
            }
            else {
                main.getNHandler().getMessageFeedbackHandler().sendConsoleMessage("UPDATE_AVAILABLE", main.prefix, this.version, this.latestUpdate, "https://norska.dev/r/spigot/uar/", "https://norska.dev/r/polymart/uar/");
            }
        }
        else {
            if (join) {
                return;
            }
            main.getNHandler().getMessageFeedbackHandler().sendConsoleMessage("UPDATE_UNAVAILABLE", main.prefix, this.version);
        }
    }
    
    public Boolean getUpdateAvailable() {
        return this.updateAvailable;
    }
    
    public Boolean getNotifyForUpdates() {
        return this.notifyForUpdates;
    }
    
    public String getLatestUpdate() {
        return this.latestUpdate;
    }
    
    public int getResourceID() {
        return 35;
    }
    
    public String getDownloadLinkSpigot() {
        return "https://norska.dev/r/spigot/uar/";
    }
    
    public String getDownloadLinkPolymart() {
        return "https://norska.dev/r/polymart/uar/";
    }
    
    public String getDownloadLinkSpigotPrem() {
        return "https://norska.dev/r/spigot/uar-plus/";
    }
    
    public String getDownloadLinkPolymartPrem() {
        return "https://norska.dev/r/polymart/uar-plus/";
    }
    
    public String getDownloadLinkBungeeAddon() {
        return "https://norska.dev/r/spigot/uar-bungee/";
    }
    
    public String getDownloadLinkVelocityAddon() {
        return "https://norska.dev/r/spigot/uar-velocity/";
    }
    
    public String getVersion() {
        return this.version;
    }
    
    static /* synthetic */ void access$0(final UpdateHandler updateHandler, final Boolean notifyForUpdates) {
        updateHandler.notifyForUpdates = notifyForUpdates;
    }
}
