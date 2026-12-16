// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder;

import java.util.HashMap;
import java.util.Set;
import java.util.Iterator;
import java.util.List;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.dynmap.markers.AreaMarker;
import org.dynmap.markers.CircleMarker;
import java.util.Map;
import org.dynmap.markers.MarkerSet;
import org.dynmap.markers.MarkerAPI;
import org.dynmap.DynmapAPI;

public class DynMapFeatures
{
    private static DynmapAPI api;
    private static MarkerAPI markApi;
    private static MarkerSet markSet;
    private static final int lineWeight = 3;
    private static final double lineOpacity = 1.0;
    private static final int lineColor = 16711680;
    private static final Map<String, CircleMarker> roundBorders;
    private static final Map<String, AreaMarker> squareBorders;
    
    public static boolean renderEnabled() {
        return DynMapFeatures.api != null;
    }
    
    public static boolean borderEnabled() {
        return DynMapFeatures.markApi != null;
    }
    
    public static void setup() {
        final Plugin test = Bukkit.getServer().getPluginManager().getPlugin("dynmap");
        if (test == null || !test.isEnabled()) {
            return;
        }
        DynMapFeatures.api = (DynmapAPI)test;
        try {
            Class.forName("org.dynmap.markers.CircleMarker");
            if (DynMapFeatures.api.getDynmapVersion().startsWith("0.35-")) {
                throw new ClassNotFoundException();
            }
        }
        catch (final ClassNotFoundException ex) {
            Config.logConfig("DynMap is available, but border display is currently disabled: you need DynMap v0.36 or newer.");
            return;
        }
        catch (final NullPointerException ex2) {
            Config.logConfig("DynMap is present, but an NPE (type 1) was encountered while trying to integrate. Border display disabled.");
            return;
        }
        try {
            DynMapFeatures.markApi = DynMapFeatures.api.getMarkerAPI();
            if (DynMapFeatures.markApi == null) {
                return;
            }
        }
        catch (final NullPointerException ex2) {
            Config.logConfig("DynMap is present, but an NPE (type 2) was encountered while trying to integrate. Border display disabled.");
            return;
        }
        showAllBorders();
        Config.logConfig("Successfully hooked into DynMap for the ability to display borders.");
    }
    
    public static void renderRegion(final String worldName, final CoordXZ coord) {
        if (!renderEnabled()) {
            return;
        }
        final World world = Bukkit.getWorld(worldName);
        final int y = (world != null) ? world.getMaxHeight() : 255;
        final int x = CoordXZ.regionToBlock(coord.x);
        final int z = CoordXZ.regionToBlock(coord.z);
        DynMapFeatures.api.triggerRenderOfVolume(worldName, x, 0, z, x + 511, y, z + 511);
    }
    
    public static void renderChunks(final String worldName, final List<CoordXZ> coords) {
        if (!renderEnabled()) {
            return;
        }
        final World world = Bukkit.getWorld(worldName);
        final int y = (world != null) ? world.getMaxHeight() : 255;
        for (final CoordXZ coord : coords) {
            renderChunk(worldName, coord, y);
        }
    }
    
    public static void renderChunk(final String worldName, final CoordXZ coord, final int maxY) {
        if (!renderEnabled()) {
            return;
        }
        final int x = CoordXZ.chunkToBlock(coord.x);
        final int z = CoordXZ.chunkToBlock(coord.z);
        DynMapFeatures.api.triggerRenderOfVolume(worldName, x, 0, z, x + 15, maxY, z + 15);
    }
    
    public static void showAllBorders() {
        if (!borderEnabled()) {
            return;
        }
        removeAllBorders();
        if (!Config.DynmapBorderEnabled()) {
            if (DynMapFeatures.markSet != null) {
                DynMapFeatures.markSet.deleteMarkerSet();
            }
            DynMapFeatures.markSet = null;
            return;
        }
        DynMapFeatures.markSet = DynMapFeatures.markApi.getMarkerSet("worldborder.markerset");
        if (DynMapFeatures.markSet == null) {
            DynMapFeatures.markSet = DynMapFeatures.markApi.createMarkerSet("worldborder.markerset", "WorldBorder", (Set)null, false);
        }
        else {
            DynMapFeatures.markSet.setMarkerSetLabel("WorldBorder");
        }
        DynMapFeatures.markSet.setLayerPriority(Config.DynmapPriority());
        DynMapFeatures.markSet.setHideByDefault(Config.DynmapHideByDefault());
        final Map<String, BorderData> borders = Config.getBorders();
        for (final Map.Entry<String, BorderData> stringBorderDataEntry : borders.entrySet()) {
            final String worldName = stringBorderDataEntry.getKey();
            final BorderData border = stringBorderDataEntry.getValue();
            showBorder(worldName, border);
        }
    }
    
    public static void showBorder(final String worldName, final BorderData border) {
        if (!borderEnabled()) {
            return;
        }
        if (!Config.DynmapBorderEnabled()) {
            return;
        }
        Label_0048: {
            if (border.getShape() == null) {
                if (!Config.ShapeRound()) {
                    break Label_0048;
                }
            }
            else if (!border.getShape()) {
                break Label_0048;
            }
            showRoundBorder(worldName, border);
            return;
        }
        showSquareBorder(worldName, border);
    }
    
    private static void showRoundBorder(final String worldName, final BorderData border) {
        if (DynMapFeatures.squareBorders.containsKey(worldName)) {
            removeBorder(worldName);
        }
        CircleMarker marker = DynMapFeatures.roundBorders.get(worldName);
        if (marker == null) {
            marker = DynMapFeatures.markSet.createCircleMarker("worldborder_" + worldName, Config.DynmapMessage(), false, worldName, border.getX(), 64.0, border.getZ(), (double)border.getRadiusX(), (double)border.getRadiusZ(), true);
            marker.setLineStyle(3, 1.0, 16711680);
            marker.setFillStyle(0.0, 0);
            DynMapFeatures.roundBorders.put(worldName, marker);
        }
        else {
            marker.setCenter(worldName, border.getX(), 64.0, border.getZ());
            marker.setRadius((double)border.getRadiusX(), (double)border.getRadiusZ());
        }
    }
    
    private static void showSquareBorder(final String worldName, final BorderData border) {
        if (DynMapFeatures.roundBorders.containsKey(worldName)) {
            removeBorder(worldName);
        }
        final double[] xVals = { border.getX() - border.getRadiusX(), border.getX() + border.getRadiusX() };
        final double[] zVals = { border.getZ() - border.getRadiusZ(), border.getZ() + border.getRadiusZ() };
        AreaMarker marker = DynMapFeatures.squareBorders.get(worldName);
        if (marker == null) {
            marker = DynMapFeatures.markSet.createAreaMarker("worldborder_" + worldName, Config.DynmapMessage(), false, worldName, xVals, zVals, true);
            marker.setLineStyle(3, 1.0, 16711680);
            marker.setFillStyle(0.0, 0);
            DynMapFeatures.squareBorders.put(worldName, marker);
        }
        else {
            marker.setCornerLocations(xVals, zVals);
        }
    }
    
    public static void removeAllBorders() {
        if (!borderEnabled()) {
            return;
        }
        for (final CircleMarker marker : DynMapFeatures.roundBorders.values()) {
            marker.deleteMarker();
        }
        DynMapFeatures.roundBorders.clear();
        for (final AreaMarker marker2 : DynMapFeatures.squareBorders.values()) {
            marker2.deleteMarker();
        }
        DynMapFeatures.squareBorders.clear();
    }
    
    public static void removeBorder(final String worldName) {
        if (!borderEnabled()) {
            return;
        }
        final CircleMarker marker = DynMapFeatures.roundBorders.remove(worldName);
        if (marker != null) {
            marker.deleteMarker();
        }
        final AreaMarker marker2 = DynMapFeatures.squareBorders.remove(worldName);
        if (marker2 != null) {
            marker2.deleteMarker();
        }
    }
    
    static {
        roundBorders = new HashMap<String, CircleMarker>();
        squareBorders = new HashMap<String, AreaMarker>();
    }
}
