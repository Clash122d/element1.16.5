// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.metrics;

import org.bukkit.map.MapCursor;
import java.util.stream.Stream;
import java.util.Iterator;
import java.util.function.BiFunction;
import java.util.HashMap;
import java.util.Map;
import com.loohp.imageframe.objectholders.ImageMap;
import com.loohp.imageframe.ImageFrame;
import java.util.concurrent.Callable;

public class Charts
{
    public static void setup(final Metrics metrics) {
        metrics.addCustomChart(new Metrics.SingleLineChart("total_images_created", new Callable<Integer>() {
            @Override
            public Integer call() throws Exception {
                return ImageFrame.imageMapManager.getMaps().size();
            }
        }));
        metrics.addCustomChart(new Metrics.SingleLineChart("total_maps_created", new Callable<Integer>() {
            @Override
            public Integer call() throws Exception {
                return ImageFrame.imageMapManager.getMaps().stream().mapToInt(each -> each.getMapViews().size()).sum();
            }
        }));
        metrics.addCustomChart(new Metrics.AdvancedPie("images_created_by_type", new Callable<Map<String, Integer>>() {
            @Override
            public Map<String, Integer> call() throws Exception {
                final Map<String, Integer> valueMap = new HashMap<String, Integer>();
                for (final ImageMap imageMap : ImageFrame.imageMapManager.getMaps()) {
                    final String type = imageMap.getClass().getName();
                    valueMap.merge(type, 1, Integer::sum);
                }
                return valueMap;
            }
        }));
        metrics.addCustomChart(new Metrics.SingleLineChart("total_markers_created", new Callable<Integer>() {
            @Override
            public Integer call() throws Exception {
                return ImageFrame.imageMapManager.getMaps().stream().flatMap(each -> each.getMapMarkers().stream()).mapToInt(each -> each.size()).sum();
            }
        }));
        metrics.addCustomChart(new Metrics.AdvancedPie("markers_created_by_type", new Callable<Map<String, Integer>>() {
            @Override
            public Map<String, Integer> call() throws Exception {
                final Map<String, Integer> valueMap = new HashMap<String, Integer>();
                for (final ImageMap imageMap : ImageFrame.imageMapManager.getMaps()) {
                    for (final Map<String, MapCursor> map : imageMap.getMapMarkers()) {
                        for (final MapCursor mapCursor : map.values()) {
                            final String type = mapCursor.getType().name().toLowerCase();
                            valueMap.merge(type, 1, Integer::sum);
                        }
                    }
                }
                return valueMap;
            }
        }));
    }
}
