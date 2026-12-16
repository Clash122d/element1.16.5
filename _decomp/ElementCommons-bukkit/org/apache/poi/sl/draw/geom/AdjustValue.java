// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.sl.draw.geom;

public class AdjustValue extends Guide
{
    @Override
    public double evaluate(final Context ctx) {
        final String name = this.getName();
        final Guide adj = ctx.getAdjustValue(name);
        return (adj != null) ? adj.evaluate(ctx) : super.evaluate(ctx);
    }
}
