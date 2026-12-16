// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions.selector;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.regions.selector.limit.SelectorLimits;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.regions.RegionSelector;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.World;

public class SphereRegionSelector extends EllipsoidRegionSelector
{
    public SphereRegionSelector() {
    }
    
    public SphereRegionSelector(@Nullable final World world) {
        super(world);
    }
    
    public SphereRegionSelector(final RegionSelector oldSelector) {
        super(oldSelector);
        if (this.selectedRadius) {
            final Vector3 radius = this.region.getRadius();
            final double radiusScalar = Math.max(Math.max(radius.getX(), radius.getY()), radius.getZ());
            this.region.setRadius(Vector3.at(radiusScalar, radiusScalar, radiusScalar));
        }
    }
    
    public SphereRegionSelector(@Nullable final World world, final BlockVector3 center, final int radius) {
        super(world, center, Vector3.at(radius, radius, radius));
    }
    
    @Override
    public boolean selectSecondary(final BlockVector3 position, final SelectorLimits limits) {
        if (!this.started) {
            return false;
        }
        final double radiusScalar = Math.ceil(position.toVector3().distance(this.region.getCenter()));
        this.region.setRadius(Vector3.at(radiusScalar, radiusScalar, radiusScalar));
        return this.selectedRadius = true;
    }
    
    @Override
    public void explainSecondarySelection(final Actor player, final LocalSession session, final BlockVector3 pos) {
        if (this.isDefined()) {
            player.print(Caption.of("worldedit.selection.sphere.explain.secondary-defined", TextComponent.of(this.region.getRadius().getX()), TextComponent.of(this.region.getVolume())));
        }
        else {
            player.print(Caption.of("worldedit.selection.sphere.explain.secondary", TextComponent.of(this.region.getRadius().getX())));
        }
        session.describeCUI(player);
    }
    
    @Override
    public String getTypeName() {
        return "sphere";
    }
}
