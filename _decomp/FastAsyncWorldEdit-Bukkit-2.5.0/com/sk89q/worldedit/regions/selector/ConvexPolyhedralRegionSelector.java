// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions.selector;

import java.util.Map;
import com.sk89q.worldedit.internal.cui.SelectionPolygonEvent;
import com.sk89q.worldedit.regions.polyhedron.Triangle;
import com.sk89q.worldedit.internal.cui.CUIEvent;
import com.sk89q.worldedit.internal.cui.SelectionPointEvent;
import java.util.HashMap;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.extension.platform.Actor;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import java.util.List;
import java.util.Optional;
import com.sk89q.worldedit.regions.selector.limit.SelectorLimits;
import java.util.Iterator;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.Collection;
import java.util.ArrayList;
import com.sk89q.worldedit.IncompleteRegionException;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.regions.ConvexPolyhedralRegion;
import com.sk89q.worldedit.internal.cui.CUIRegion;
import com.sk89q.worldedit.regions.RegionSelector;

public class ConvexPolyhedralRegionSelector implements RegionSelector, CUIRegion
{
    private final transient ConvexPolyhedralRegion region;
    private transient BlockVector3 pos1;
    
    public ConvexPolyhedralRegionSelector() {
        this((World)null);
    }
    
    public ConvexPolyhedralRegionSelector(@Nullable final World world) {
        this.region = new ConvexPolyhedralRegion(world);
    }
    
    public ConvexPolyhedralRegionSelector(final ConvexPolyhedralRegion region) {
        Preconditions.checkNotNull((Object)region);
        this.region = region;
    }
    
    public ConvexPolyhedralRegionSelector(final RegionSelector oldSelector) {
        Preconditions.checkNotNull((Object)oldSelector);
        if (oldSelector instanceof final ConvexPolyhedralRegionSelector convexPolyhedralRegionSelector) {
            this.pos1 = convexPolyhedralRegionSelector.pos1;
            this.region = new ConvexPolyhedralRegion(convexPolyhedralRegionSelector.region);
        }
        else {
            Region oldRegion;
            try {
                oldRegion = oldSelector.getRegion();
            }
            catch (final IncompleteRegionException e) {
                this.region = new ConvexPolyhedralRegion(oldSelector.getIncompleteRegion().getWorld());
                return;
            }
            final int minY = oldRegion.getMinimumPoint().getBlockY();
            final int maxY = oldRegion.getMaximumPoint().getBlockY();
            this.region = new ConvexPolyhedralRegion(oldRegion.getWorld());
            for (final BlockVector2 pt : new ArrayList(oldRegion.polygonize(Integer.MAX_VALUE))) {
                this.region.addVertex(pt.toBlockVector3(minY));
                this.region.addVertex(pt.toBlockVector3(maxY));
            }
            this.learnChanges();
        }
    }
    
    @Nullable
    @Override
    public World getWorld() {
        return this.region.getWorld();
    }
    
    @Override
    public void setWorld(@Nullable final World world) {
        this.region.setWorld(world);
    }
    
    @Override
    public boolean selectPrimary(final BlockVector3 position, final SelectorLimits limits) {
        Preconditions.checkNotNull((Object)position);
        this.clear();
        this.pos1 = position;
        return this.region.addVertex(position);
    }
    
    @Override
    public boolean selectSecondary(final BlockVector3 position, final SelectorLimits limits) {
        Preconditions.checkNotNull((Object)position);
        final Optional<Integer> vertexLimit = limits.getPolyhedronVertexLimit();
        return (!vertexLimit.isPresent() || this.region.getVertices().size() <= vertexLimit.get()) && this.region.addVertex(position);
    }
    
    @Override
    public BlockVector3 getPrimaryPosition() throws IncompleteRegionException {
        return this.pos1;
    }
    
    @Override
    public Region getRegion() throws IncompleteRegionException {
        if (!this.region.isDefined()) {
            throw new IncompleteRegionException();
        }
        return this.region;
    }
    
    @Override
    public Region getIncompleteRegion() {
        return this.region;
    }
    
    @Override
    public boolean isDefined() {
        return this.region.isDefined();
    }
    
    @Override
    public long getVolume() {
        return this.region.getVolume();
    }
    
    @Override
    public void learnChanges() {
        this.pos1 = this.region.getVertices().iterator().next();
    }
    
    @Override
    public void clear() {
        this.region.clear();
    }
    
    @Override
    public String getTypeName() {
        return "Convex Polyhedron";
    }
    
    @Override
    public List<Component> getSelectionInfoLines() {
        final List<Component> ret = new ArrayList<Component>();
        ret.add(Caption.of("worldedit.selection.convex.info.vertices", TextComponent.of(this.region.getVertices().size())));
        ret.add(Caption.of("worldedit.selection.convex.info.triangles", TextComponent.of(this.region.getTriangles().size())));
        return ret;
    }
    
    @Override
    public void explainPrimarySelection(final Actor player, final LocalSession session, final BlockVector3 pos) {
        Preconditions.checkNotNull((Object)player);
        Preconditions.checkNotNull((Object)session);
        Preconditions.checkNotNull((Object)pos);
        session.describeCUI(player);
        player.print(Caption.of("worldedit.selection.convex.explain.primary", TextComponent.of(pos.toString())));
    }
    
    @Override
    public void explainSecondarySelection(final Actor player, final LocalSession session, final BlockVector3 pos) {
        Preconditions.checkNotNull((Object)player);
        Preconditions.checkNotNull((Object)session);
        Preconditions.checkNotNull((Object)pos);
        session.describeCUI(player);
        player.print(Caption.of("worldedit.selection.convex.explain.secondary", TextComponent.of(pos.toString())));
    }
    
    @Override
    public void explainRegionAdjust(final Actor player, final LocalSession session) {
        Preconditions.checkNotNull((Object)player);
        Preconditions.checkNotNull((Object)session);
        session.describeCUI(player);
    }
    
    @Override
    public int getProtocolVersion() {
        return 3;
    }
    
    @Override
    public String getTypeID() {
        return "polyhedron";
    }
    
    @Override
    public void describeCUI(final LocalSession session, final Actor player) {
        Preconditions.checkNotNull((Object)player);
        Preconditions.checkNotNull((Object)session);
        final Collection<BlockVector3> vertices = this.region.getVertices();
        final Collection<Triangle> triangles = this.region.getTriangles();
        final Map<BlockVector3, Integer> vertexIds = new HashMap<BlockVector3, Integer>(vertices.size());
        int lastVertexId = -1;
        for (final BlockVector3 vertex : vertices) {
            vertexIds.put(vertex, ++lastVertexId);
            session.dispatchCUIEvent(player, new SelectionPointEvent(lastVertexId, vertex, this.getVolume()));
        }
        for (final Triangle triangle : triangles) {
            final int[] v = new int[3];
            for (int i = 0; i < 3; ++i) {
                v[i] = vertexIds.get(triangle.getVertex(i).toBlockPoint());
            }
            session.dispatchCUIEvent(player, new SelectionPolygonEvent(v));
        }
    }
    
    @Override
    public String getLegacyTypeID() {
        return "cuboid";
    }
    
    @Override
    public void describeLegacyCUI(final LocalSession session, final Actor player) {
        Preconditions.checkNotNull((Object)player);
        Preconditions.checkNotNull((Object)session);
        if (this.isDefined()) {
            session.dispatchCUIEvent(player, new SelectionPointEvent(0, this.region.getMinimumPoint(), this.getVolume()));
            session.dispatchCUIEvent(player, new SelectionPointEvent(1, this.region.getMaximumPoint(), this.getVolume()));
        }
    }
    
    @Override
    public List<BlockVector3> getVertices() {
        return new ArrayList<BlockVector3>(this.region.getVertices());
    }
}
