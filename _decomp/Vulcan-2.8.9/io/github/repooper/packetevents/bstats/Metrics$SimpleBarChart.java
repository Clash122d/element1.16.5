// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.bstats;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

public class Metrics$SimpleBarChart extends Metrics$CustomChart
{
    private final Callable callable;
    
    public Metrics$SimpleBarChart(final String s, final Callable callable) {
        super(s);
        this.callable = callable;
    }
    
    @Override
    protected Metrics$JsonObjectBuilder$JsonObject Vulcan_s(final Object[] array) {
        final long longValue;
        final long n = longValue = (long)array[0];
        final long l = longValue ^ 0x15CB440E2CF5L;
        final long n2 = longValue ^ 0x7CF0C4B21364L;
        final long i = longValue ^ 0x71965D54D826L;
        final int[] vulcan_N = Metrics$CustomChart.Vulcan_N();
        final Metrics$JsonObjectBuilder metrics$JsonObjectBuilder = new Metrics$JsonObjectBuilder();
        final int[] array2 = vulcan_N;
        final Map map = this.callable.call();
        Map map4 = null;
        Label_0110: {
            Label_0102: {
                Map map3 = null;
                Label_0082: {
                    try {
                        final Map map2 = map3 = (map4 = map);
                        if (array2 != null) {
                            break Label_0082;
                        }
                        if (map2 == null) {
                            break Label_0102;
                        }
                    }
                    catch (final Exception ex) {
                        throw a(ex);
                    }
                    map4 = (map3 = map);
                    try {
                        if (array2 != null) {
                            break Label_0110;
                        }
                        final boolean b = map3.isEmpty();
                        if (b) {
                            break Label_0102;
                        }
                        break Label_0102;
                    }
                    catch (final Exception ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    final boolean b = map3.isEmpty();
                    if (b) {
                        return null;
                    }
                }
                catch (final Exception ex3) {
                    throw a(ex3);
                }
            }
            map4 = map;
        }
    Label_0290:
        while (true) {
            for (final Map.Entry<String, V> entry : map4.entrySet()) {
                try {
                    do {
                        final Metrics$JsonObjectBuilder metrics$JsonObjectBuilder2 = metrics$JsonObjectBuilder;
                        final String s = entry.getKey();
                        final int[] array3 = { (int)entry.getValue() };
                        final Object[] array5;
                        final Object[] array4 = array5 = new Object[] { null, null, l };
                        array4[1] = array3;
                        array4[0] = s;
                        if (n < 0L) {
                            return metrics$JsonObjectBuilder2.Vulcan_j(array5);
                        }
                        metrics$JsonObjectBuilder2.Vulcan_A(array4);
                        if (array2 != null) {
                            break Label_0290;
                        }
                        if (array2 != null) {
                            continue;
                        }
                        continue Label_0290;
                    } while (n <= 0L);
                }
                catch (final Exception ex4) {
                    throw a(ex4);
                }
                break;
                Object[] array5 = { n2 };
                Metrics$JsonObjectBuilder metrics$JsonObjectBuilder2 = null;
                return metrics$JsonObjectBuilder2.Vulcan_j(array5);
            }
            new Metrics$JsonObjectBuilder().Vulcan_w(new Object[] { "values", metrics$JsonObjectBuilder.Vulcan_j(new Object[] { n2 }), i });
            continue Label_0290;
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
