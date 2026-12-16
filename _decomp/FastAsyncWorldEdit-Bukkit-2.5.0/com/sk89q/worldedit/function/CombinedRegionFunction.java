// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.ArrayList;
import java.util.Arrays;
import com.google.common.base.Preconditions;
import java.util.Collection;

public class CombinedRegionFunction implements RegionFunction
{
    private RegionFunction[] functions;
    
    public CombinedRegionFunction() {
    }
    
    public CombinedRegionFunction(final Collection<RegionFunction> functions) {
        Preconditions.checkNotNull((Object)functions);
        this.functions = functions.toArray(new RegionFunction[0]);
    }
    
    public CombinedRegionFunction(final RegionFunction... function) {
        this.functions = function;
    }
    
    public static CombinedRegionFunction combine(final RegionFunction function, final RegionFunction add) {
        CombinedRegionFunction combined;
        if (function instanceof final CombinedRegionFunction combinedRegionFunction) {
            combined = combinedRegionFunction;
            combined.add(add);
        }
        else if (add instanceof CombinedRegionFunction) {
            combined = new CombinedRegionFunction(new RegionFunction[] { function });
            combined.add(((CombinedRegionFunction)add).functions);
        }
        else {
            combined = new CombinedRegionFunction(new RegionFunction[] { function, add });
        }
        return combined;
    }
    
    public void add(final Collection<RegionFunction> functions) {
        Preconditions.checkNotNull((Object)functions);
        final ArrayList<RegionFunction> functionsList = new ArrayList<RegionFunction>(Arrays.asList(this.functions));
        functionsList.addAll(functions);
        this.functions = functionsList.toArray(new RegionFunction[0]);
    }
    
    public void add(final RegionFunction... function) {
        this.add(Arrays.asList((RegionFunction[])Preconditions.checkNotNull((Object)function)));
    }
    
    @Override
    public boolean apply(final BlockVector3 position) throws WorldEditException {
        boolean ret = false;
        for (final RegionFunction function : this.functions) {
            ret |= function.apply(position);
        }
        return ret;
    }
}
