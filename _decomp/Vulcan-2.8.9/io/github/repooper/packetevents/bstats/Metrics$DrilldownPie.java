// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.bstats;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

public class Metrics$DrilldownPie extends Metrics$CustomChart
{
    private final Callable callable;
    
    public Metrics$DrilldownPie(final String s, final Callable callable) {
        super(s);
        this.callable = callable;
    }
    
    public Metrics$JsonObjectBuilder$JsonObject Vulcan_s(final Object[] array) {
        final long longValue;
        final long n = longValue = (long)array[0];
        final long l = longValue ^ 0x7CF0C4B21364L;
        final long i = longValue ^ 0x16C6D860A83AL;
        final long n2 = longValue ^ 0x71965D54D826L;
        final int[] vulcan_N = Metrics$CustomChart.Vulcan_N();
        final Metrics$JsonObjectBuilder metrics$JsonObjectBuilder = new Metrics$JsonObjectBuilder();
        final int[] array2 = vulcan_N;
        final Map map = this.callable.call();
        boolean empty = false;
        Label_0109: {
            Label_0102: {
                boolean b = false;
                Label_0082: {
                    Map map2;
                    try {
                        map2 = map;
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
                    try {
                        b = (empty = map2.isEmpty());
                        if (array2 != null) {
                            break Label_0109;
                        }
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
                    if (b) {
                        return null;
                    }
                }
                catch (final Exception ex3) {
                    throw a(ex3);
                }
            }
            empty = true;
        }
        int n3 = empty ? 1 : 0;
    Label_0125:
        while (true) {
        Label_0397_Outer:
            for (final Map.Entry<Object, V> entry : map.entrySet()) {
                final Metrics$JsonObjectBuilder metrics$JsonObjectBuilder2 = new Metrics$JsonObjectBuilder();
                if (n >= 0L) {
                    final Metrics$JsonObjectBuilder metrics$JsonObjectBuilder3 = metrics$JsonObjectBuilder2;
                    int n4 = 1;
                    if (array2 == null) {
                    Label_0397:
                        while (true) {
                            for (final Map.Entry<String, V> entry2 : ((Map)map.get(entry.getKey())).entrySet()) {
                                metrics$JsonObjectBuilder3.Vulcan_N(new Object[] { entry2.getKey(), (int)entry2.getValue(), i });
                                n4 = 0;
                                int[] array3 = null;
                                Label_0399: {
                                    try {
                                        do {
                                            array3 = array2;
                                            if (n <= 0L) {
                                                break Label_0399;
                                            }
                                            if (array3 != null) {
                                                break Label_0397;
                                            }
                                            if (array2 != null) {
                                                continue Label_0397_Outer;
                                            }
                                            continue Label_0397;
                                        } while (n < 0L);
                                    }
                                    catch (final Exception ex4) {
                                        throw a(ex4);
                                    }
                                    break;
                                }
                                if (array3 != null) {
                                    break Label_0397_Outer;
                                }
                                continue Label_0125;
                            }
                            Label_0336: {
                                int n5 = 0;
                                Label_0334: {
                                    try {
                                        if (n < 0L) {
                                            break Label_0336;
                                        }
                                        n5 = n4;
                                        if (array2 != null) {
                                            break Label_0334;
                                        }
                                        if (n5 != 0) {
                                            continue Label_0397;
                                        }
                                    }
                                    catch (final Exception ex5) {
                                        throw a(ex5);
                                    }
                                }
                                n3 = n5;
                            }
                            metrics$JsonObjectBuilder.Vulcan_w(new Object[] { entry.getKey(), metrics$JsonObjectBuilder3.Vulcan_j(new Object[] { l }), n2 });
                            continue Label_0397;
                        }
                    }
                    new Metrics$JsonObjectBuilder().Vulcan_w(new Object[] { "values", metrics$JsonObjectBuilder.Vulcan_j(new Object[] { l }), n2 });
                }
                return metrics$JsonObjectBuilder2.Vulcan_j(new Object[] { l });
            }
            try {
                if (n > 0L && n3 != 0) {
                    return null;
                }
            }
            catch (final Exception ex6) {
                throw a(ex6);
            }
            continue;
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
