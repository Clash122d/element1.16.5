// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.service;

import java.io.InputStream;
import java.io.IOException;
import java.util.logging.Level;
import java.util.Scanner;
import java.net.URL;
import java.util.function.Consumer;
import java.util.Iterator;
import org.bukkit.command.CommandSender;
import org.bukkit.permissions.Permissible;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.time.LocalDate;
import dev.geco.gsit.GSitMain;

public class UpdateService
{
    private final String REMOTE_URL = "https://api.spigotmc.org/legacy/update.php?resource=";
    private final GSitMain gSitMain;
    private LocalDate lastCheckDate;
    private String latestVersion;
    private boolean isLatestVersion;
    
    public UpdateService(final GSitMain gSitMain) {
        this.lastCheckDate = null;
        this.latestVersion = null;
        this.isLatestVersion = true;
        this.gSitMain = gSitMain;
    }
    
    public void checkForUpdates() {
        if (!this.gSitMain.getConfigService().CHECK_FOR_UPDATE) {
            return;
        }
        this.checkVersion();
        if (this.isLatestVersion) {
            return;
        }
        for (final Player player : Bukkit.getOnlinePlayers()) {
            if (!this.gSitMain.getPermissionService().hasPermission((Permissible)player, "Update")) {
                continue;
            }
            this.gSitMain.getMessageService().sendMessage((CommandSender)player, "Plugin.plugin-update", "%Name%", "GSit", "%NewVersion%", this.latestVersion, "%Version%", this.gSitMain.getDescription().getVersion(), "%Path%", this.gSitMain.getDescription().getWebsite());
        }
        this.gSitMain.getMessageService().sendMessage((CommandSender)Bukkit.getConsoleSender(), "Plugin.plugin-update", "%Name%", "GSit", "%NewVersion%", this.latestVersion, "%Version%", this.gSitMain.getDescription().getVersion(), "%Path%", this.gSitMain.getDescription().getWebsite());
    }
    
    public void checkForUpdates(final Player player) {
        if (!this.gSitMain.getConfigService().CHECK_FOR_UPDATE) {
            return;
        }
        if (!this.gSitMain.getPermissionService().hasPermission((Permissible)player, "Update")) {
            return;
        }
        this.checkVersion();
        if (this.isLatestVersion) {
            return;
        }
        this.gSitMain.getMessageService().sendMessage((CommandSender)player, "Plugin.plugin-update", "%Name%", "GSit", "%NewVersion%", this.latestVersion, "%Version%", this.gSitMain.getDescription().getVersion(), "%Path%", this.gSitMain.getDescription().getWebsite());
    }
    
    private void getSpigotVersion(final Consumer<String> versionConsumer) {
        this.gSitMain.getTaskService().run(() -> {
            try (final InputStream inputStream = new URL("https://api.spigotmc.org/legacy/update.php?resource=62325").openStream();
                 final Scanner scanner = new Scanner(inputStream)) {
                if (scanner.hasNext() && versionConsumer != null) {
                    versionConsumer.accept(scanner.next());
                }
            }
            catch (final IOException e) {
                if (!e.getMessage().contains("50")) {
                    this.gSitMain.getLogger().log(Level.SEVERE, "Could not get remote version!", e);
                }
            }
        }, false);
    }
    
    private void checkVersion() {
        final LocalDate today = LocalDate.now();
        if (this.lastCheckDate != null && this.lastCheckDate.equals(today)) {
            return;
        }
        this.lastCheckDate = today;
        try {
            this.getSpigotVersion(spigotVersion -> {
                this.latestVersion = spigotVersion;
                if (this.latestVersion == null) {
                    this.isLatestVersion = true;
                }
                else {
                    final String pluginVersion = this.gSitMain.getDescription().getVersion();
                    final String[] pluginVersionParts = this.getShortVersion(pluginVersion).split("\\.");
                    final String[] spigotVersionParts = this.getShortVersion(this.latestVersion).split("\\.");
                    final int minLength = Math.min(pluginVersionParts.length, spigotVersionParts.length);
                    int i = 0;
                    while (i < minLength) {
                        final int pluginPart = Integer.parseInt(pluginVersionParts[i]);
                        final int spigotPart = Integer.parseInt(spigotVersionParts[i]);
                        if (pluginPart < spigotPart) {
                            this.isLatestVersion = false;
                            return;
                        }
                        else if (pluginPart > spigotPart) {
                            this.isLatestVersion = true;
                            return;
                        }
                        else {
                            ++i;
                        }
                    }
                    this.isLatestVersion = (pluginVersionParts.length >= spigotVersionParts.length);
                }
            });
        }
        catch (final Throwable e) {
            this.isLatestVersion = true;
        }
    }
    
    private String getShortVersion(final String version) {
        return version.replaceAll("[\\[\\] ]", "");
    }
}
