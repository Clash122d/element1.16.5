// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.metrics;

import java.util.Iterator;
import com.earth2me.essentials.libs.bstats.charts.AdvancedBarChart;
import com.earth2me.essentials.updatecheck.UpdateChecker;
import com.earth2me.essentials.libs.bstats.charts.SimplePie;
import java.util.Objects;
import com.earth2me.essentials.libs.bstats.charts.MultiLineChart;
import com.earth2me.essentials.economy.EconomyLayer;
import com.earth2me.essentials.economy.EconomyLayers;
import com.earth2me.essentials.libs.bstats.charts.DrilldownPie;
import com.earth2me.essentials.libs.bstats.charts.CustomChart;
import org.bukkit.Bukkit;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.plugin.java.JavaPlugin;
import com.earth2me.essentials.libs.bstats.bukkit.Metrics;
import com.earth2me.essentials.Essentials;

public class MetricsWrapper
{
    private final Essentials ess;
    private final Metrics metrics;
    private final JavaPlugin plugin;
    private final Map<String, Boolean> commands;
    
    public MetricsWrapper(final JavaPlugin plugin, final int pluginId, final boolean includeCommands) {
        this.commands = new HashMap<String, Boolean>();
        this.plugin = plugin;
        this.ess = (Essentials)Bukkit.getPluginManager().getPlugin("Essentials");
        this.metrics = new Metrics(plugin, pluginId);
        plugin.getLogger().info("Starting Metrics. Opt-out using the global bStats config.");
        this.addPermsChart();
        this.addEconomyChart();
        this.addReleaseBranchChart();
        this.addVersionHistoryChart();
        if (includeCommands) {
            this.addCommandsChart();
        }
    }
    
    public void markCommand(final String command, final boolean state) {
        this.commands.put(command, state);
    }
    
    public void addCustomChart(final CustomChart chart) {
        this.metrics.addCustomChart(chart);
    }
    
    private void addPermsChart() {
        this.metrics.addCustomChart(new DrilldownPie("permsPlugin", () -> {
            final HashMap<String, Map<String, Integer>> result = (HashMap<String, Map<String, Integer>>)new HashMap<String, HashMap<String, Integer>>();
            final String handler = this.ess.getPermissionsHandler().getName();
            final HashMap<String, Integer> backend = new HashMap<String, Integer>();
            backend.put(this.ess.getPermissionsHandler().getBackendName(), 1);
            result.put(handler, backend);
            return result;
        }));
    }
    
    private void addEconomyChart() {
        this.metrics.addCustomChart(new DrilldownPie("econPlugin", () -> {
            final HashMap<String, Map<String, Integer>> result = (HashMap<String, Map<String, Integer>>)new HashMap<String, HashMap<String, Integer>>();
            final HashMap<String, Integer> backend = new HashMap<String, Integer>();
            final EconomyLayer layer = EconomyLayers.getSelectedLayer();
            if (layer != null) {
                backend.put(layer.getBackendName(), 1);
                result.put(layer.getPluginName(), backend);
            }
            else {
                backend.put("Essentials", 1);
                result.put("Essentials", backend);
            }
            return result;
        }));
    }
    
    private void addVersionHistoryChart() {
        this.metrics.addCustomChart(new MultiLineChart("versionHistory", () -> {
            final HashMap<String, Integer> result = new HashMap<String, Integer>();
            result.put(this.plugin.getDescription().getVersion(), 1);
            return result;
        }));
    }
    
    private void addReleaseBranchChart() {
        final Metrics metrics = this.metrics;
        final String chartId = "releaseBranch";
        final UpdateChecker updateChecker = this.ess.getUpdateChecker();
        Objects.requireNonNull(updateChecker);
        metrics.addCustomChart(new SimplePie(chartId, updateChecker::getVersionBranch));
    }
    
    private void addCommandsChart() {
        for (final String command : this.plugin.getDescription().getCommands().keySet()) {
            this.markCommand(command, false);
        }
        this.metrics.addCustomChart(new AdvancedBarChart("commands", () -> {
            final HashMap<String, int[]> result = new HashMap<String, int[]>();
            this.commands.entrySet().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final Map.Entry<String, Boolean> entry = iterator2.next();
                if (entry.getValue()) {
                    result.put(entry.getKey(), new int[] { 1, 0 });
                }
                else {
                    result.put(entry.getKey(), new int[] { 0, 1 });
                }
            }
            return result;
        }));
    }
}
