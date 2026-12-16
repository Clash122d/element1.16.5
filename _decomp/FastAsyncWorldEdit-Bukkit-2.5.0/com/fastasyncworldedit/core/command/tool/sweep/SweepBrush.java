// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.sweep;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.session.ClipboardHolder;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.math.Vector2;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.math.transform.AffineTransform;
import com.sk89q.worldedit.EmptyClipboardException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.sk89q.worldedit.math.interpolation.Node;
import com.sk89q.worldedit.math.interpolation.Interpolation;
import com.sk89q.worldedit.math.interpolation.ReparametrisingInterpolation;
import com.sk89q.worldedit.math.interpolation.KochanekBartelsInterpolation;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.fastasyncworldedit.core.FaweCache;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.EditSession;
import java.util.ArrayList;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.List;
import com.fastasyncworldedit.core.command.tool.ResettableTool;
import com.sk89q.worldedit.command.tool.brush.Brush;

public class SweepBrush implements Brush, ResettableTool
{
    private final List<BlockVector3> positions;
    private BlockVector3 position;
    private final int copies;
    private static final double tension = 0.0;
    private static final double bias = 0.0;
    private static final double continuity = 0.0;
    
    public SweepBrush(final int copies) {
        this.positions = new ArrayList<BlockVector3>();
        this.copies = ((copies > 0) ? copies : -1);
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        final boolean newPos = !position.equals(this.position);
        this.position = position;
        final Actor actor = editSession.getActor();
        if (!(actor instanceof Player)) {
            throw FaweCache.ACTOR_REQUIRED;
        }
        if (newPos) {
            actor.print(Caption.of("fawe.worldedit.brush.spline.primary.2", new Object[0]));
            this.positions.add(position);
            return;
        }
        if (this.positions.size() < 2) {
            actor.print(Caption.of("fawe.worldedit.brush.brush.spline.secondary.error", new Object[0]));
            return;
        }
        final Interpolation interpol = new ReparametrisingInterpolation(new KochanekBartelsInterpolation());
        final List<Node> nodes = this.positions.stream().map(v -> {
            final Node n = new Node(v.toVector3());
            n.setTension(0.0);
            n.setBias(0.0);
            n.setContinuity(0.0);
            return n;
        }).collect((Collector<? super Object, ?, List<Node>>)Collectors.toList());
        interpol.setNodes(nodes);
        final LocalSession session = actor.getSession();
        final ClipboardHolder holder = session.getExistingClipboard();
        if (holder == null) {
            throw new RuntimeException(new EmptyClipboardException());
        }
        final Clipboard clipboard = holder.getClipboard();
        final BlockVector3 dimensions = clipboard.getDimensions();
        final double quality = Math.max(dimensions.getBlockX(), dimensions.getBlockZ());
        final AffineTransform transform = new AffineTransform();
        final ClipboardSpline spline = new ClipboardSpline(editSession, holder, interpol, transform, nodes.size());
        if (dimensions.getBlockX() > dimensions.getBlockZ()) {
            spline.setDirection(Vector2.at(0.0, 1.0));
        }
        switch (this.copies) {
            case 1: {
                spline.pastePosition(0.0);
                break;
            }
            case -1: {
                final double length = interpol.arcLength(0.0, 1.0);
                for (double step = 1.0 / (length * quality), pos = 0.0; pos <= 1.0; pos += step) {
                    spline.pastePosition(pos);
                }
                break;
            }
            default: {
                for (double pos2 = 0.0; pos2 <= 1.0; pos2 += 1.0 / (this.copies - 1)) {
                    spline.pastePosition(pos2);
                }
                break;
            }
        }
        actor.print(Caption.of("fawe.worldedit.brush.spline.secondary", new Object[0]));
        this.reset();
    }
    
    @Override
    public boolean reset() {
        this.positions.clear();
        this.position = null;
        return true;
    }
}
