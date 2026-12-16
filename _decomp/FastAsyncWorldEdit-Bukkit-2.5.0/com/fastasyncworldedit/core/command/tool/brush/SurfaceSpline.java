// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.math.Vector3;
import java.util.Iterator;
import java.util.List;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import java.util.Set;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.util.MathMan;
import com.fastasyncworldedit.core.math.LocalBlockVectorSet;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.math.interpolation.KochanekBartelsInterpolation;
import com.sk89q.worldedit.math.interpolation.Node;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.ArrayList;
import com.sk89q.worldedit.command.tool.brush.Brush;

public class SurfaceSpline implements Brush
{
    private final double tension;
    private final double bias;
    private final double continuity;
    private final double quality;
    private final ArrayList<BlockVector3> path;
    
    public SurfaceSpline(final double tension, final double bias, final double continuity, final double quality) {
        this.path = new ArrayList<BlockVector3>();
        this.tension = tension;
        this.bias = bias;
        this.continuity = continuity;
        this.quality = quality;
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 pos, final Pattern pattern, final double radius) throws MaxChangedBlocksException {
        final int maxY = editSession.getMaxY();
        final int minY = editSession.getMinY();
        if (!this.path.isEmpty() && pos.equals(this.path.get(this.path.size() - 1))) {
            final List<Node> nodes = new ArrayList<Node>(this.path.size());
            final KochanekBartelsInterpolation interpol = new KochanekBartelsInterpolation();
            for (final BlockVector3 nodevector : this.path) {
                final Node n = new Node(nodevector.toVector3());
                n.setTension(this.tension);
                n.setBias(this.bias);
                n.setContinuity(this.continuity);
                nodes.add(n);
            }
            final MutableBlockVector3 mutable = MutableBlockVector3.at(0, 0, 0);
            interpol.setNodes(nodes);
            final double splinelength = interpol.arcLength(0.0, 1.0);
            final LocalBlockVectorSet vset = new LocalBlockVectorSet();
            for (double loop = 0.0; loop <= 1.0; loop += 1.0 / splinelength / this.quality) {
                final Vector3 tipv = interpol.getPosition(loop);
                final int tipx = MathMan.roundInt(tipv.getX());
                final int tipz = (int)tipv.getZ();
                int tipy = MathMan.roundInt(tipv.getY());
                tipy = editSession.getNearestSurfaceTerrainBlock(tipx, tipz, tipy, minY, maxY, Integer.MIN_VALUE, Integer.MAX_VALUE);
                if (tipy != Integer.MIN_VALUE) {
                    if (tipy != Integer.MAX_VALUE) {
                        if (radius == 0.0) {
                            final BlockVector3 set = mutable.setComponents(tipx, tipy, tipz);
                            pattern.apply(editSession, set, set);
                        }
                        else {
                            vset.add(tipx, tipy, tipz);
                        }
                    }
                }
            }
            if (radius != 0.0) {
                final double radius2 = radius * radius;
                final LocalBlockVectorSet newSet = new LocalBlockVectorSet();
                final int ceilrad = (int)Math.ceil(radius);
                for (final BlockVector3 v : vset) {
                    final int tipx2 = v.getBlockX();
                    final int tipz2 = v.getBlockZ();
                    for (int loopx = tipx2 - ceilrad; loopx <= tipx2 + ceilrad; ++loopx) {
                        for (int loopz = tipz2 - ceilrad; loopz <= tipz2 + ceilrad; ++loopz) {
                            if (MathMan.hypot2(loopx - tipx2, 0.0, loopz - tipz2) <= radius2) {
                                final int y = editSession.getNearestSurfaceTerrainBlock(loopx, loopz, v.getBlockY(), minY, maxY, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                if (y != Integer.MIN_VALUE) {
                                    if (y != Integer.MAX_VALUE) {
                                        newSet.add(loopx, y, loopz);
                                    }
                                }
                            }
                        }
                    }
                }
                editSession.setBlocks(newSet, pattern);
            }
            this.path.clear();
            if (editSession.getActor() != null) {
                editSession.getActor().print(Caption.of("fawe.worldedit.brush.spline.secondary", new Object[0]));
            }
            return;
        }
        final int max = editSession.getNearestSurfaceTerrainBlock(pos.getBlockX(), pos.getBlockZ(), pos.getBlockY(), minY, maxY);
        if (max == -1) {
            return;
        }
        this.path.add(BlockVector3.at(pos.getBlockX(), max, pos.getBlockZ()));
        if (editSession.getActor() != null) {
            editSession.getActor().print(Caption.of("fawe.worldedit.brush.spline.primary.2", new Object[0]));
        }
    }
}
