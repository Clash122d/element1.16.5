// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.metrics;

import com.google.common.collect.UnmodifiableIterator;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketListener;
import java.util.HashMap;
import java.util.Map;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.utility.Util;
import org.bukkit.Bukkit;
import java.io.IOException;
import com.comphenix.protocol.ProtocolLib;

public class Statistics
{
    private Metrics metrics;
    
    public Statistics(final ProtocolLib plugin) throws IOException {
        (this.metrics = new Metrics(plugin)).logFailedRequests(plugin.getProtocolConfig().isDebug());
        this.addCustomGraphs(this.metrics);
    }
    
    private void addCustomGraphs(final Metrics metrics) {
        metrics.addCustomChart(new Metrics.AdvancedPie("pluginUsers", this::getPluginUsers));
        metrics.addCustomChart(new Metrics.SimplePie("buildVersion", this::getBuildNumber));
        metrics.addCustomChart(new Metrics.SimplePie("serverBrand", this::getServerBrand));
    }
    
    private String getServerBrand() {
        if (!Bukkit.getServer().getName().equals("CraftBukkit")) {
            return Bukkit.getServer().getName();
        }
        if (Util.isUsingSpigot()) {
            return "Spigot";
        }
        return "CraftBukkit";
    }
    
    private String getBuildNumber() {
        final String version = ProtocolLibrary.getPlugin().getDescription().getVersion();
        if (version.contains("-b")) {
            final String[] split = version.split("-b");
            return split[1];
        }
        if (!version.contains("SNAPSHOT")) {
            return "Release";
        }
        return "Unknown";
    }
    
    public static String getVersion() {
        final String version = ProtocolLibrary.getPlugin().getDescription().getVersion();
        if (version.contains("-b")) {
            final String[] split = version.split("-b");
            return split[0];
        }
        return version;
    }
    
    private Map<String, Integer> getPluginUsers() {
        final Map<String, Integer> users = new HashMap<String, Integer>();
        for (final PacketListener listener : ProtocolLibrary.getProtocolManager().getPacketListeners()) {
            final String name = PacketAdapter.getPluginName(listener);
            users.put(name, 1);
        }
        return users;
    }
}
