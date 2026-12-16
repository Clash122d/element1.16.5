// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.fastasyncworldedit.core.math.MutableVector3;
import com.sk89q.worldedit.WorldEditException;
import java.util.Iterator;
import com.sk89q.worldedit.math.interpolation.Node;
import java.util.Collection;
import java.util.List;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.fastasyncworldedit.core.function.visitor.DFSRecursiveVisitor;
import com.fastasyncworldedit.core.FaweCache;
import com.sk89q.worldedit.function.mask.MaskIntersection;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.function.mask.IdMask;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.ArrayList;
import com.fastasyncworldedit.core.command.tool.ResettableTool;
import com.sk89q.worldedit.command.tool.brush.Brush;

public class SplineBrush implements Brush, ResettableTool
{
    public static int MAX_POINTS;
    private final ArrayList<ArrayList<BlockVector3>> positionSets;
    private int numSplines;
    private final Player player;
    private BlockVector3 position;
    
    public SplineBrush(final Player player) {
        this.player = player;
        this.positionSets = new ArrayList<ArrayList<BlockVector3>>();
    }
    
    @Override
    public boolean reset() {
        this.numSplines = 0;
        this.positionSets.clear();
        this.position = null;
        return true;
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double size) throws WorldEditException {
        Mask mask = editSession.getMask();
        if (mask == null) {
            mask = new IdMask(editSession);
        }
        else {
            mask = new MaskIntersection(new Mask[] { mask, new IdMask(editSession) });
        }
        final boolean newPos = !position.equals(this.position);
        this.position = position;
        if (newPos) {
            if (this.positionSets.size() >= SplineBrush.MAX_POINTS) {
                throw FaweCache.MAX_CHECKS;
            }
            final ArrayList<BlockVector3> points = new ArrayList<BlockVector3>();
            if (size > 0.0) {
                final DFSRecursiveVisitor visitor = new DFSRecursiveVisitor(mask, p -> {
                    points.add(p.toImmutable());
                    return true;
                }, (int)size, 1);
                final List<BlockVector3> directions = visitor.getDirections();
                for (int x = -1; x <= 1; ++x) {
                    for (int y = -1; y <= 1; ++y) {
                        for (int z = -1; z <= 1; ++z) {
                            if (x != 0 || y != 0 || z != 0) {
                                final BlockVector3 pos = BlockVector3.at(x, y, z);
                                if (!directions.contains(pos)) {
                                    directions.add(pos);
                                }
                            }
                        }
                    }
                }
                directions.sort((o1, o2) -> (int)Math.signum((float)(o1.lengthSq() - o2.lengthSq())));
                visitor.visit(position);
                Operations.completeBlindly(visitor);
                if (points.size() > this.numSplines) {
                    this.numSplines = points.size();
                }
            }
            else {
                points.add(position);
            }
            this.positionSets.add(points);
            this.player.print(Caption.of("fawe.worldedit.brush.spline.primary.2", new Object[0]));
        }
        else {
            if (this.positionSets.size() < 2) {
                this.player.print(Caption.of("fawe.worldedit.brush.brush.spline.secondary.error", new Object[0]));
                return;
            }
            final List<Vector3> centroids = new ArrayList<Vector3>();
            for (final List<BlockVector3> points2 : this.positionSets) {
                centroids.add(this.getCentroid(points2));
            }
            final double tension = 0.0;
            final double bias = 0.0;
            final double continuity = 0.0;
            final List<Node> nodes = new ArrayList<Node>(centroids.size());
            for (final Vector3 nodevector : centroids) {
                final Node n = new Node(nodevector);
                n.setTension(tension);
                n.setBias(bias);
                n.setContinuity(continuity);
                nodes.add(n);
            }
            for (int i = 0; i < this.numSplines; ++i) {
                final List<BlockVector3> currentSpline = new ArrayList<BlockVector3>();
                for (final ArrayList<BlockVector3> points3 : this.positionSets) {
                    final int listSize = points3.size();
                    final int index = (int)(i * listSize / (double)this.numSplines);
                    currentSpline.add(points3.get(index));
                }
                editSession.drawSpline(pattern, currentSpline, 0.0, 0.0, 0.0, 10.0, 0.0, true);
            }
            this.player.print(Caption.of("fawe.worldedit.brush.spline.secondary", new Object[0]));
            this.positionSets.clear();
            this.numSplines = 0;
        }
    }
    
    private Vector3 getCentroid(final Collection<BlockVector3> points) {
        final MutableVector3 sum = new MutableVector3();
        for (final BlockVector3 p : points) {
            sum.mutX(sum.getX() + p.getX());
            sum.mutY(sum.getY() + p.getY());
            sum.mutZ(sum.getZ() + p.getZ());
        }
        return sum.multiply(1.0 / points.size());
    }
    
    static {
        SplineBrush.MAX_POINTS = 15;
    }
}
