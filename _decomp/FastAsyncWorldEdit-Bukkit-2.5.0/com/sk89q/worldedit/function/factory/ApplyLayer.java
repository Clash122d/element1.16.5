// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.factory;

import com.sk89q.worldedit.function.visitor.LayerVisitor;
import com.sk89q.worldedit.util.GuavaUtil;
import com.sk89q.worldedit.function.EditContext;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.regions.Regions;
import com.sk89q.worldedit.regions.NullRegion;
import com.sk89q.worldedit.function.LayerFunction;
import com.sk89q.worldedit.regions.FlatRegion;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.Contextual;

public class ApplyLayer implements Contextual<Operation>
{
    private final FlatRegion region;
    private final Contextual<? extends LayerFunction> function;
    
    public ApplyLayer(final Contextual<? extends LayerFunction> function) {
        this(Regions.asFlatRegion(new NullRegion()), function);
    }
    
    public ApplyLayer(final FlatRegion region, final Contextual<? extends LayerFunction> function) {
        Preconditions.checkNotNull((Object)region, (Object)"region");
        Preconditions.checkNotNull((Object)function, (Object)"function");
        this.region = region;
        this.function = function;
    }
    
    @Override
    public Operation createFromContext(final EditContext context) {
        final FlatRegion localRegion = Regions.asFlatRegion(GuavaUtil.firstNonNull(context.getRegion(), this.region));
        return new LayerVisitor(localRegion, localRegion.getMinimumPoint().getY(), localRegion.getMaximumPoint().getY(), (LayerFunction)this.function.createFromContext(context), context.getDestination());
    }
    
    @Override
    public String toString() {
        return "set " + this.function;
    }
}
