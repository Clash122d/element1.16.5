// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import com.sk89q.worldedit.extent.Extent;
import java.util.function.Supplier;

public class SupplyingExtent extends PassthroughExtent
{
    private final Supplier<Extent> extentSupplier;
    
    public SupplyingExtent(final Supplier<Extent> extentSupplier) {
        super(extentSupplier.get());
        this.extentSupplier = extentSupplier;
    }
    
    @Override
    public Extent getExtent() {
        return this.extentSupplier.get();
    }
}
