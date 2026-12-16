// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.factory;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.visitor.RegionVisitor;
import com.sk89q.worldedit.util.GuavaUtil;
import com.sk89q.worldedit.function.EditContext;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.regions.NullRegion;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.Contextual;

public class ApplyRegion implements Contextual<Operation>
{
    private final Region region;
    private final Contextual<? extends RegionFunction> function;
    
    public ApplyRegion(final Contextual<? extends RegionFunction> function) {
        this(new NullRegion(), function);
    }
    
    public ApplyRegion(final Region region, final Contextual<? extends RegionFunction> function) {
        Preconditions.checkNotNull((Object)region, (Object)"region");
        Preconditions.checkNotNull((Object)function, (Object)"function");
        this.region = region;
        this.function = function;
    }
    
    @Override
    public Operation createFromContext(final EditContext context) {
        return new RegionVisitor(GuavaUtil.firstNonNull(context.getRegion(), this.region), (RegionFunction)this.function.createFromContext(context), context.getDestination());
    }
    
    @Override
    public String toString() {
        return "set " + this.function;
    }
}
