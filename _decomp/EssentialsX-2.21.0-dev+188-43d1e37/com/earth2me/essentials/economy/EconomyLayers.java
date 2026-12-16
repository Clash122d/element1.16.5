// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.economy;

import java.util.ArrayList;
import java.util.HashMap;
import org.bukkit.plugin.Plugin;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import com.earth2me.essentials.Essentials;
import com.earth2me.essentials.economy.layers.VaultLayer;
import java.util.List;
import java.util.Map;

public final class EconomyLayers
{
    private static final Map<String, EconomyLayer> registeredLayers;
    private static final List<String> availableLayers;
    private static EconomyLayer selectedLayer;
    private static boolean serverStarted;
    
    private EconomyLayers() {
    }
    
    public static void init() {
        if (!EconomyLayers.registeredLayers.isEmpty()) {
            throw new IllegalStateException("Economy layers have already been registered!");
        }
        registerLayer(new VaultLayer());
    }
    
    public static void onEnable(final Essentials ess) {
        ess.scheduleSyncDelayedTask(() -> {
            EconomyLayers.serverStarted = true;
            Bukkit.getPluginManager().getPlugins();
            final Plugin[] array;
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final Plugin plugin = array[i];
                if (!(!plugin.isEnabled())) {
                    final EconomyLayer layer = onPluginEnable(plugin);
                    if (layer != null) {
                        ess.getLogger().log(Level.INFO, "Essentials found a compatible payment resolution method: " + layer.getName() + " (v" + layer.getPluginVersion() + ")!");
                    }
                }
            }
            onServerLoad();
        });
    }
    
    public static boolean isServerStarted() {
        return EconomyLayers.serverStarted;
    }
    
    public static EconomyLayer getSelectedLayer() {
        return EconomyLayers.selectedLayer;
    }
    
    public static boolean isLayerSelected() {
        return getSelectedLayer() != null;
    }
    
    public static EconomyLayer onPluginEnable(final Plugin plugin) {
        if (!EconomyLayers.registeredLayers.containsKey(plugin.getName())) {
            return null;
        }
        final EconomyLayer layer = EconomyLayers.registeredLayers.get(plugin.getName());
        layer.enable(plugin);
        EconomyLayers.availableLayers.add(plugin.getName());
        if (EconomyLayers.selectedLayer != null) {
            return null;
        }
        (EconomyLayers.selectedLayer = layer).enable(plugin);
        return EconomyLayers.selectedLayer;
    }
    
    public static boolean onPluginDisable(final Plugin plugin) {
        if (!EconomyLayers.availableLayers.contains(plugin.getName())) {
            return false;
        }
        EconomyLayers.registeredLayers.get(plugin.getName()).disable();
        EconomyLayers.availableLayers.remove(plugin.getName());
        if (EconomyLayers.selectedLayer.getPluginName().equals(plugin.getName())) {
            EconomyLayers.selectedLayer = (EconomyLayers.availableLayers.isEmpty() ? null : EconomyLayers.registeredLayers.get(EconomyLayers.availableLayers.get(0)));
            if (EconomyLayers.selectedLayer != null && EconomyLayers.serverStarted) {
                EconomyLayers.selectedLayer.onServerLoad();
            }
            return true;
        }
        return false;
    }
    
    public static void onServerLoad() {
        if (!isLayerSelected() || getSelectedLayer().onServerLoad()) {
            return;
        }
        EconomyLayers.availableLayers.remove(getSelectedLayer().getPluginName());
        EconomyLayers.selectedLayer = null;
        if (!EconomyLayers.availableLayers.isEmpty()) {
            EconomyLayers.selectedLayer = EconomyLayers.registeredLayers.get(EconomyLayers.availableLayers.get(0));
            onServerLoad();
        }
    }
    
    public static void registerLayer(final EconomyLayer economyLayer) {
        EconomyLayers.registeredLayers.put(economyLayer.getPluginName(), economyLayer);
    }
    
    static {
        registeredLayers = new HashMap<String, EconomyLayer>();
        availableLayers = new ArrayList<String>();
        EconomyLayers.selectedLayer = null;
        EconomyLayers.serverStarted = false;
    }
}
