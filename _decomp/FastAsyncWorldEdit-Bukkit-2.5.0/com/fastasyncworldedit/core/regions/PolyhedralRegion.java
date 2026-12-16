// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.regions;

import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.regions.RegionOperationException;
import com.sk89q.worldedit.math.Vector3;
import java.util.Iterator;
import com.sk89q.worldedit.regions.polyhedron.Edge;
import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.World;
import java.util.List;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Set;
import com.sk89q.worldedit.regions.AbstractRegion;

public class PolyhedralRegion extends AbstractRegion
{
    private final Set<BlockVector3> vertices;
    private final List<Triangle> triangles;
    private final Set<BlockVector3> vertexBacklog;
    private BlockVector3 minimumPoint;
    private BlockVector3 maximumPoint;
    private BlockVector3 centerAccum;
    private Triangle lastTriangle;
    
    public PolyhedralRegion(@Nullable final World world) {
        super(world);
        this.vertices = new LinkedHashSet<BlockVector3>();
        this.triangles = new ArrayList<Triangle>();
        this.vertexBacklog = new LinkedHashSet<BlockVector3>();
        this.centerAccum = BlockVector3.ZERO;
    }
    
    public PolyhedralRegion(final PolyhedralRegion region) {
        this(region.world);
        this.vertices.addAll(region.vertices);
        this.triangles.addAll(region.triangles);
        this.vertexBacklog.addAll(region.vertexBacklog);
        this.minimumPoint = region.minimumPoint;
        this.maximumPoint = region.maximumPoint;
        this.centerAccum = region.centerAccum;
        this.lastTriangle = region.lastTriangle;
    }
    
    @Override
    public void clear() {
        this.vertices.clear();
        this.triangles.clear();
        this.vertexBacklog.clear();
        this.minimumPoint = null;
        this.maximumPoint = null;
        this.centerAccum = BlockVector3.ZERO;
        this.lastTriangle = null;
    }
    
    public boolean addVertex(final BlockVector3 vertex) {
        Preconditions.checkNotNull((Object)vertex);
        this.lastTriangle = null;
        if (this.vertices.contains(vertex)) {
            return false;
        }
        if (this.vertices.size() == 3) {
            if (this.vertexBacklog.contains(vertex)) {
                return false;
            }
            if (this.containsRaw(vertex)) {
                return this.vertexBacklog.add(vertex);
            }
        }
        this.vertices.add(vertex);
        this.centerAccum = this.centerAccum.add(vertex);
        if (this.minimumPoint == null) {
            this.maximumPoint = vertex;
            this.minimumPoint = vertex;
        }
        else {
            this.minimumPoint = this.minimumPoint.getMinimum(vertex);
            this.maximumPoint = this.maximumPoint.getMaximum(vertex);
        }
        final int size = this.vertices.size();
        switch (size) {
            case 0:
            case 1:
            case 2: {
                return true;
            }
            case 3: {
                final BlockVector3[] v = this.vertices.toArray(new BlockVector3[0]);
                this.triangles.add(new Triangle(v[0], v[size - 2], v[size - 1]));
                this.triangles.add(new Triangle(v[0], v[size - 1], v[size - 2]));
                return true;
            }
            default: {
                final Set<Edge> borderEdges = new LinkedHashSet<Edge>();
                final Iterator<Triangle> it = this.triangles.iterator();
                while (it.hasNext()) {
                    final Triangle triangle = it.next();
                    if (!triangle.above(vertex)) {
                        continue;
                    }
                    it.remove();
                    for (int i = 0; i < 3; ++i) {
                        final Edge edge = triangle.getEdge(i);
                        if (!borderEdges.remove(edge)) {
                            borderEdges.add(edge);
                        }
                    }
                }
                for (final Edge edge2 : borderEdges) {
                    final com.sk89q.worldedit.regions.polyhedron.Triangle triangle2 = edge2.createTriangle(vertex.toVector3());
                    final Triangle fTria = new Triangle(triangle2.getVertex(0).toBlockPoint(), triangle2.getVertex(1).toBlockPoint(), triangle2.getVertex(2).toBlockPoint());
                    this.triangles.add(fTria);
                }
                if (!this.vertexBacklog.isEmpty()) {
                    this.vertices.remove(vertex);
                    final List<BlockVector3> vertexBacklog2 = new ArrayList<BlockVector3>(this.vertexBacklog);
                    this.vertexBacklog.clear();
                    for (final BlockVector3 vertex2 : vertexBacklog2) {
                        this.addVertex(vertex2);
                    }
                    this.vertices.add(vertex);
                }
                return true;
            }
        }
    }
    
    public boolean isDefined() {
        return !this.triangles.isEmpty();
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return this.minimumPoint;
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return this.maximumPoint;
    }
    
    @Override
    public Vector3 getCenter() {
        return this.centerAccum.divide(this.vertices.size()).toVector3();
    }
    
    @Override
    public void expand(final BlockVector3... changes) throws RegionOperationException {
    }
    
    @Override
    public void contract(final BlockVector3... changes) throws RegionOperationException {
    }
    
    @Override
    public void shift(final BlockVector3 change) throws RegionOperationException {
        shiftCollection(this.vertices, change);
        shiftCollection(this.vertexBacklog, change);
        for (int i = 0; i < this.triangles.size(); ++i) {
            final Triangle triangle = this.triangles.get(i);
            final BlockVector3 v0 = change.add(triangle.getVertex(0));
            final BlockVector3 v2 = change.add(triangle.getVertex(1));
            final BlockVector3 v3 = change.add(triangle.getVertex(2));
            this.triangles.set(i, new Triangle(v0, v2, v3));
        }
        this.minimumPoint = change.add(this.minimumPoint);
        this.maximumPoint = change.add(this.maximumPoint);
        this.centerAccum = change.multiply(this.vertices.size()).add(this.centerAccum);
        this.lastTriangle = null;
    }
    
    private static void shiftCollection(final Collection<BlockVector3> collection, final BlockVector3 change) {
        final List<BlockVector3> tmp = new ArrayList<BlockVector3>(collection);
        collection.clear();
        for (final BlockVector3 vertex : tmp) {
            collection.add(change.add(vertex));
        }
    }
    
    @Override
    public boolean contains(final BlockVector3 position) {
        if (!this.isDefined()) {
            return false;
        }
        final int x = position.getBlockX();
        final int y = position.getBlockY();
        final int z = position.getBlockZ();
        final BlockVector3 min = this.getMinimumPoint();
        final BlockVector3 max = this.getMaximumPoint();
        return x >= min.getBlockX() && x <= max.getBlockX() && z >= min.getBlockZ() && z <= max.getBlockZ() && y >= min.getBlockY() && y <= max.getBlockY() && this.containsRaw(position);
    }
    
    private boolean containsRaw(final BlockVector3 pt) {
        if (this.lastTriangle != null && this.lastTriangle.contains(pt)) {
            return true;
        }
        for (final Triangle triangle : this.triangles) {
            if (this.lastTriangle == triangle) {
                continue;
            }
            if (triangle.contains(pt)) {
                this.lastTriangle = triangle;
                return true;
            }
        }
        return false;
    }
    
    public Collection<BlockVector3> getVertices() {
        if (this.vertexBacklog.isEmpty()) {
            return this.vertices;
        }
        final List<BlockVector3> ret = new ArrayList<BlockVector3>(this.vertices);
        ret.addAll(this.vertexBacklog);
        return ret;
    }
    
    public Collection<Triangle> getTriangles() {
        return this.triangles;
    }
    
    @Override
    public AbstractRegion clone() {
        return new PolyhedralRegion(this);
    }
}
