// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.bstats;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.function.BiConsumer;

public abstract class Metrics$CustomChart
{
    private final String chartId;
    private static int[] Vulcan_P;
    private static final long a;
    
    protected Metrics$CustomChart(final String chartId) {
        final long n = Metrics$CustomChart.a ^ 0x79584E3B9C49L;
        final int[] vulcan_N = Vulcan_N();
        final int[] array = vulcan_N;
        Label_0033: {
            try {
                if (array != null) {
                    return;
                }
                final String s = chartId;
                if (s == null) {
                    break Label_0033;
                }
                break Label_0033;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final String s = chartId;
                if (s == null) {
                    throw new IllegalArgumentException("chartId must not be null");
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        this.chartId = chartId;
    }
    
    public Metrics$JsonObjectBuilder$JsonObject Vulcan_j(final Object[] array) {
        final BiConsumer biConsumer = (BiConsumer)array[0];
        final boolean booleanValue = (boolean)array[1];
        final long n2;
        final long n = n2 = (Metrics$CustomChart.a ^ (long)array[2]);
        final long l = n2 ^ 0x2B1C57C6D6E0L;
        final long i = n2 ^ 0x1340357E1D9AL;
        final long n3 = n2 ^ 0x57EC9374C584L;
        final long j = n2 ^ 0x5A8A0A920EC6L;
        final int[] vulcan_N = Vulcan_N();
        final Metrics$JsonObjectBuilder metrics$JsonObjectBuilder = new Metrics$JsonObjectBuilder();
        final int[] array2 = vulcan_N;
        metrics$JsonObjectBuilder.Vulcan_K(new Object[] { "chartId", this.chartId, i });
        try {
            final Metrics$JsonObjectBuilder$JsonObject vulcan_s = this.Vulcan_s(new Object[] { l });
            Label_0157: {
                try {
                    if (array2 != null) {
                        return metrics$JsonObjectBuilder.Vulcan_j(new Object[] { n3 });
                    }
                    if (vulcan_s != null) {
                        break Label_0157;
                    }
                }
                catch (final Throwable t) {
                    throw a(t);
                }
                return null;
            }
            metrics$JsonObjectBuilder.Vulcan_w(new Object[] { "data", vulcan_s, j });
        }
        catch (final Throwable t2) {
            try {
                if (n > 0L) {
                    if (booleanValue) {
                        biConsumer.accept("Failed to get data for custom chart with id " + this.chartId, t2);
                    }
                }
            }
            catch (final Throwable t3) {
                throw a(t3);
            }
            return null;
        }
        return metrics$JsonObjectBuilder.Vulcan_j(new Object[] { n3 });
    }
    
    protected abstract Metrics$JsonObjectBuilder$JsonObject Vulcan_s(final Object[] p0);
    
    public static void Vulcan_n(final int[] vulcan_P) {
        Metrics$CustomChart.Vulcan_P = vulcan_P;
    }
    
    public static int[] Vulcan_N() {
        return Metrics$CustomChart.Vulcan_P;
    }
    
    static {
        a = Vulcan_a.a(-2494587103936021408L, -6872798263601779627L, MethodHandles.lookup().lookupClass()).a(129420054112572L);
        if (Vulcan_N() != null) {
            Vulcan_n(new int[1]);
        }
    }
    
    private static Throwable a(final Throwable t) {
        return t;
    }
}
