// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.bstats;

import java.util.concurrent.Callable;

public class Metrics$SimplePie extends Metrics$CustomChart
{
    private final Callable callable;
    
    public Metrics$SimplePie(final String s, final Callable callable) {
        super(s);
        this.callable = callable;
    }
    
    @Override
    protected Metrics$JsonObjectBuilder$JsonObject Vulcan_s(final Object[] array) {
        final long longValue = (long)array[0];
        final long l = longValue ^ 0x385C62B8CB7AL;
        final long i = longValue ^ 0x7CF0C4B21364L;
        final int[] vulcan_N = Metrics$CustomChart.Vulcan_N();
        final String s = this.callable.call();
        final int[] array2 = vulcan_N;
        Label_0072: {
            String s2;
            try {
                s2 = s;
                if (array2 != null) {
                    break Label_0072;
                }
                if (s2 == null) {
                    break Label_0072;
                }
            }
            catch (final Exception ex) {
                throw a(ex);
            }
            try {
                if (s2.isEmpty()) {
                    return null;
                }
            }
            catch (final Exception ex2) {
                throw a(ex2);
            }
        }
        return new Metrics$JsonObjectBuilder().Vulcan_K(new Object[] { "value", s, l }).Vulcan_j(new Object[] { i });
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
