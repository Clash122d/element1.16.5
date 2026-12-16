// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.bstats.charts;

import java.util.Iterator;
import fr.k0bus.creativemanager_libs.bstats.json.JsonObjectBuilder;
import java.util.Map;
import java.util.concurrent.Callable;

public class SimpleBarChart extends CustomChart
{
    private final Callable<Map<String, Integer>> callable;
    
    public SimpleBarChart(final String chartId, final Callable<Map<String, Integer>> callable) {
        super(chartId);
        this.callable = callable;
    }
    
    @Override
    protected JsonObjectBuilder.JsonObject getChartData() throws Exception {
        final JsonObjectBuilder valuesBuilder = new JsonObjectBuilder();
        final Map<String, Integer> map = this.callable.call();
        if (map == null || map.isEmpty()) {
            return null;
        }
        for (final Map.Entry<String, Integer> entry : map.entrySet()) {
            valuesBuilder.appendField(entry.getKey(), new int[] { entry.getValue() });
        }
        return new JsonObjectBuilder().appendField("values", valuesBuilder.build()).build();
    }
}
