// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.config;

import java.util.Iterator;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.Config;
import org.jetbrains.annotations.NotNull;
import java.util.Arrays;
import java.util.List;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.Path;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.MappedConfig;

public class SettingsModel implements MappedConfig
{
    @Path("space-between-lines")
    double spaceBetweenLines;
    @Path("holograms-view-range")
    int viewRange;
    @Path("quick-edit-commands")
    boolean quickEditCommands;
    @Path("placeholders.PlaceholderAPI.enabled")
    boolean placeholderAPIEnabled;
    @Path("placeholders.PlaceholderAPI.expand-short-format")
    boolean placeholderAPIShortFormat;
    @Path("placeholders.PlaceholderAPI.default-refresh-interval-ticks")
    int placeholderAPIDefaultRefreshIntervalTicks;
    @Path("image-rendering.solid-pixel")
    String imageRenderingSolidPixel;
    @Path("image-rendering.transparent-pixel")
    String imageRenderingTransparentPixel;
    @Path("bungee.refresh-seconds")
    int bungeeRefreshSeconds;
    @Path("bungee.use-RedisBungee")
    boolean useRedisBungee;
    @Path("bungee.pinger.enable")
    boolean pingerEnable;
    @Path("bungee.pinger.timeout")
    int pingerTimeout;
    @Path("bungee.pinger.offline-motd")
    String pingerOfflineMotd;
    @Path("bungee.pinger.status.online")
    String pingerStatusOnline;
    @Path("bungee.pinger.status.offline")
    String pingerStatusOffline;
    @Path("bungee.pinger.motd-remove-leading-trailing-spaces")
    boolean pingerTrimMotd;
    @Path("bungee.pinger.servers")
    List<String> pingerServers;
    @Path("time.format")
    String timeFormat;
    @Path("time.zone")
    String timeZone;
    @Path("update-notification")
    boolean updateNotification;
    @Path("debug")
    boolean debug;
    
    public SettingsModel() {
        this.spaceBetweenLines = 0.02;
        this.viewRange = 48;
        this.quickEditCommands = true;
        this.placeholderAPIEnabled = true;
        this.placeholderAPIShortFormat = true;
        this.placeholderAPIDefaultRefreshIntervalTicks = 200;
        this.imageRenderingSolidPixel = "\u2588";
        this.imageRenderingTransparentPixel = "&7 \u23b9 ";
        this.bungeeRefreshSeconds = 3;
        this.useRedisBungee = false;
        this.pingerEnable = false;
        this.pingerTimeout = 500;
        this.pingerOfflineMotd = "&cOffline, couldn't get the MOTD";
        this.pingerStatusOnline = "&aOnline";
        this.pingerStatusOffline = "&cOffline";
        this.pingerTrimMotd = true;
        this.pingerServers = Arrays.asList("hub: 127.0.0.1:25565", "games: 127.0.0.1:25566");
        this.timeFormat = "H:mm";
        this.timeZone = "GMT+1";
        this.updateNotification = true;
        this.debug = false;
    }
    
    @NotNull
    @Override
    public List<String> getHeader() {
        return Arrays.asList("", "Plugin page: https://dev.bukkit.org/projects/holographic-displays", "", "Created by filoghost.", "");
    }
    
    @Override
    public boolean beforeLoad(final Config rawConfig) {
        boolean modified = false;
        if (rawConfig.contains("images") && !rawConfig.contains("image-rendering")) {
            final String oldTransparencyColor = rawConfig.getString("images.transparency.color");
            final String oldTransparencySpace = rawConfig.getString("images.transparency.space");
            final String oldSolidSymbol = rawConfig.getString("images.symbol");
            if (oldTransparencyColor != null && oldTransparencySpace != null) {
                rawConfig.setString("image-rendering.transparent-pixel", oldTransparencyColor + oldTransparencySpace);
                modified = true;
            }
            if (oldSolidSymbol != null) {
                rawConfig.setString("image-rendering.solid-pixel", oldSolidSymbol);
                modified = true;
            }
        }
        final List<String> pathsToRemove = Arrays.asList("vertical-spacing", "time-format", "bungee-refresh-seconds", "using-RedisBungee", "bungee-online-format", "bungee-offline-format", "precise-hologram-movement", "images");
        for (final String path : pathsToRemove) {
            if (rawConfig.contains(path)) {
                rawConfig.remove(path);
                modified = true;
            }
        }
        return modified;
    }
}
