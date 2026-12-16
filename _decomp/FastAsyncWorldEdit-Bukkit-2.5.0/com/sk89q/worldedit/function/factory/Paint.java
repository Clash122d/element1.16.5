// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.factory;

import com.sk89q.worldedit.function.mask.Mask2D;
import com.sk89q.worldedit.function.LayerFunction;
import com.sk89q.worldedit.function.visitor.LayerVisitor;
import com.sk89q.worldedit.regions.Regions;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.function.GroundFunction;
import com.sk89q.worldedit.function.mask.ExistingBlockMask;
import com.sk89q.worldedit.util.GuavaUtil;
import com.sk89q.worldedit.function.EditContext;
import com.sk89q.worldedit.math.noise.NoiseGenerator;
import com.sk89q.worldedit.math.noise.RandomNoise;
import com.sk89q.worldedit.function.mask.NoiseFilter2D;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.regions.NullRegion;
import com.sk89q.worldedit.extent.NullExtent;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.Contextual;

public class Paint implements Contextual<Operation>
{
    private final Extent destination;
    private final Region region;
    private final Contextual<? extends RegionFunction> function;
    private final double density;
    
    public Paint(final Contextual<? extends RegionFunction> function, final double density) {
        this(new NullExtent(), new NullRegion(), function, density);
    }
    
    public Paint(final Extent destination, final Region region, final Contextual<? extends RegionFunction> function, final double density) {
        Preconditions.checkNotNull((Object)destination, (Object)"destination");
        Preconditions.checkNotNull((Object)region, (Object)"region");
        Preconditions.checkNotNull((Object)function, (Object)"function");
        Preconditions.checkNotNull((Object)density, (Object)"density");
        this.destination = destination;
        this.region = region;
        this.function = function;
        this.density = density;
        new NoiseFilter2D(new RandomNoise(), density);
    }
    
    @Override
    public Operation createFromContext(final EditContext context) {
        final Extent destination = GuavaUtil.firstNonNull(context.getDestination(), this.destination);
        final Region region = GuavaUtil.firstNonNull(context.getRegion(), this.region);
        final GroundFunction ground = new GroundFunction(new ExistingBlockMask(destination), (RegionFunction)this.function.createFromContext(context));
        final LayerVisitor visitor = new LayerVisitor(Regions.asFlatRegion(region), Regions.minimumBlockY(region), Regions.maximumBlockY(region), ground, destination);
        visitor.setMask(new NoiseFilter2D(new RandomNoise(), this.density));
        return visitor;
    }
    
    @Override
    public String toString() {
        return "scatter " + this.function;
    }
}
