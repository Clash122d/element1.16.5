// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.util;

import java.io.InputStream;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.by1337.blib.BLib;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerJoinEvent;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.by1337.bauction.lang.Lang;
import org.by1337.bauction.Main;
import org.bukkit.event.Listener;

public class VersionChecker implements Listener
{
    public final String currentVersion;
    private String actualVersion;
    private String downloadLink;
    private String message;
    private final Listener listener;
    
    public VersionChecker() {
        this.listener = (Listener)this;
        this.currentVersion = Main.getInstance().getDescription().getVersion();
        new Thread(() -> {
            final String result = this.parsePage();
            if (result != null) {
                final String[] args = result.split("=");
                this.actualVersion = args[0];
                this.downloadLink = args[1];
                if (!this.actualVersion.equals(this.currentVersion)) {
                    this.message = String.format(Lang.getMessage("update-msg-raw"), this.currentVersion, this.actualVersion, this.downloadLink, this.downloadLink, this.downloadLink);
                    Bukkit.getPluginManager().registerEvents(this.listener, Main.getInstance());
                    Bukkit.getOnlinePlayers().forEach(this::trySendUpdateMessage);
                }
            }
        }).start();
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onJoin(final PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        this.trySendUpdateMessage(player);
    }
    
    private void trySendUpdateMessage(final Player player) {
        if (player.hasPermission("bauc.update")) {
            BLib.getApi().getCommandUtil().tellRaw(this.message, player);
        }
    }
    
    private String parsePage() {
        HttpURLConnection connection = null;
        try {
            final URL url = new URL("https://raw.githubusercontent.com/By1337/BAuction/master/version");
            connection = (HttpURLConnection)url.openConnection();
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(15000);
            connection.setRequestMethod("GET");
            final int code = connection.getResponseCode();
            if (code == 200) {
                try (final InputStream inputStream = connection.getInputStream();
                     final BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
                    return String.join("\n", reader.lines().toList());
                }
            }
        }
        catch (final IOException ex) {}
        finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
        return null;
    }
}
