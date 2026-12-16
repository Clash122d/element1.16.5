// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.bstats;

import java.util.concurrent.Callable;

public class Metrics$SingleLineChart extends Metrics$CustomChart
{
    private final Callable callable;
    
    public Metrics$SingleLineChart(final String s, final Callable callable) {
        super(s);
        this.callable = callable;
    }
    
    @Override
    protected Metrics$JsonObjectBuilder$JsonObject Vulcan_s(final Object[] array) {
        final long longValue = (long)array[0];
        final long l = longValue ^ 0x7CF0C4B21364L;
        final long i = longValue ^ 0x16C6D860A83AL;
        final int intValue = this.callable.call();
        try {
            if (intValue == 0) {
                return null;
            }
        }
        catch (final Exception ex) {
            throw a(ex);
        }
        return new Metrics$JsonObjectBuilder().Vulcan_N(new Object[] { "value", intValue, i }).Vulcan_j(new Object[] { l });
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
