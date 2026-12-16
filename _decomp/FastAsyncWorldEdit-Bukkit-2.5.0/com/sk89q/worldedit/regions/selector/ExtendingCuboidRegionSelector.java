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
import com.sk89q.worldedit.regions.RegionSelector;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.World;

public class ExtendingCuboidRegionSelector extends CuboidRegionSelector
{
    public ExtendingCuboidRegionSelector() {
        super((World)null);
    }
    
    public ExtendingCuboidRegionSelector(@Nullable final World world) {
        super(world);
    }
    
    public ExtendingCuboidRegionSelector(final RegionSelector oldSelector) {
        super(oldSelector);
        if (this.position1 == null || this.position2 == null) {
            return;
        }
        this.position1 = this.region.getMinimumPoint();
        this.position2 = this.region.getMaximumPoint();
        this.region.setPos1(this.position1);
        this.region.setPos2(this.position2);
    }
    
    public ExtendingCuboidRegionSelector(@Nullable final World world, BlockVector3 position1, BlockVector3 position2) {
        this(world);
        position1 = position1.getMinimum(position2);
        position2 = position1.getMaximum(position2);
        this.region.setPos1(position1);
        this.region.setPos2(position2);
    }
    
    @Override
    public boolean selectPrimary(final BlockVector3 position, final SelectorLimits limits) {
        if (position.equals(this.position1) && position.equals(this.position2)) {
            return false;
        }
        this.position2 = position;
        this.position1 = position;
        this.region.setPos1(this.position1);
        this.region.setPos2(this.position2);
        return true;
    }
    
    @Override
    public boolean selectSecondary(final BlockVector3 position, final SelectorLimits limits) {
        if (this.position1 == null || this.position2 == null) {
            return this.selectPrimary(position, limits);
        }
        if (this.region.contains(position)) {
            return false;
        }
        final double x1 = Math.min(position.getX(), this.position1.getX());
        final double y1 = Math.min(position.getY(), this.position1.getY());
        final double z1 = Math.min(position.getZ(), this.position1.getZ());
        final double x2 = Math.max(position.getX(), this.position2.getX());
        final double y2 = Math.max(position.getY(), this.position2.getY());
        final double z2 = Math.max(position.getZ(), this.position2.getZ());
        final BlockVector3 o1 = this.position1;
        final BlockVector3 o2 = this.position2;
        this.position1 = BlockVector3.at(x1, y1, z1);
        this.position2 = BlockVector3.at(x2, y2, z2);
        this.region.setPos1(this.position1);
        this.region.setPos2(this.position2);
        assert this.region.contains(o1);
        assert this.region.contains(o2);
        assert this.region.contains(position);
        return true;
    }
    
    @Override
    public void explainPrimarySelection(final Actor player, final LocalSession session, final BlockVector3 pos) {
        player.print(Caption.of("worldedit.selection.extend.explain.primary", TextComponent.of(pos.toString()), TextComponent.of(this.region.getVolume())));
        this.explainRegionAdjust(player, session);
    }
    
    @Override
    public void explainSecondarySelection(final Actor player, final LocalSession session, final BlockVector3 pos) {
        player.print(Caption.of("worldedit.selection.extend.explain.secondary", TextComponent.of(pos.toString()), TextComponent.of(this.region.getVolume())));
        this.explainRegionAdjust(player, session);
    }
}
