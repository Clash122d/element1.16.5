// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import java.util.List;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.extension.platform.Actor;
import java.util.Arrays;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.fastasyncworldedit.core.FaweCache;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.command.tool.ResettableTool;
import com.sk89q.worldedit.command.tool.brush.Brush;

public class CatenaryBrush implements Brush, ResettableTool
{
    private final boolean shell;
    private final boolean select;
    private final boolean direction;
    private final double slack;
    private BlockVector3 pos1;
    private BlockVector3 pos2;
    private BlockVector3 vertex;
    
    public CatenaryBrush(final boolean shell, final boolean select, final boolean direction, final double lengthFactor) {
        this.shell = shell;
        this.select = select;
        this.direction = direction;
        this.slack = lengthFactor;
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 pos2, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        final Actor actor = editSession.getActor();
        if (!(actor instanceof Player)) {
            throw FaweCache.PLAYER_ONLY;
        }
        final Player player = (Player)actor;
        if (this.pos1 == null || pos2.equals(this.pos1)) {
            this.pos1 = pos2;
            actor.print(Caption.of("fawe.worldedit.brush.brush.line.primary", pos2));
            return;
        }
        if (this.vertex == null) {
            this.vertex = getVertex(this.pos1.toVector3(), pos2.toVector3(), this.slack);
            if (this.direction) {
                actor.print(Caption.of("fawe.worldedit.brush.brush.catenary.direction", 2));
                return;
            }
        }
        else if (this.direction) {
            final Location loc = player.getLocation();
            final Vector3 facing = loc.getDirection().normalize();
            final BlockVector3 midpoint = this.pos1.add(pos2).divide(2);
            final BlockVector3 offset = midpoint.subtract(this.vertex);
            this.vertex = midpoint.add(facing.multiply(offset.length()).toBlockPoint());
        }
        final List<BlockVector3> nodes = Arrays.asList(this.pos1, this.vertex, pos2);
        this.vertex = null;
        editSession.drawSpline(pattern, nodes, 0.0, 0.0, 0.0, 10.0, size, !this.shell);
        player.print(Caption.of("fawe.worldedit.brush.brush.line.secondary", new Object[0]));
        if (!this.select) {
            this.pos1 = null;
            return;
        }
        this.pos1 = pos2;
    }
    
    @Override
    public boolean reset() {
        this.pos1 = null;
        return true;
    }
    
    public static BlockVector3 getVertex(final Vector3 pos1, final Vector3 pos2, final double lenPercent) {
        if (lenPercent <= 1.0) {
            return pos1.add(pos2).divide(2.0).toBlockPoint();
        }
        final double curveLen = pos1.distance(pos2) * lenPercent;
        final double dy = pos2.getY() - pos1.getY();
        final double dx = pos2.getX() - pos1.getX();
        final double dz = pos2.getZ() - pos1.getZ();
        double dh;
        double g;
        double a;
        for (dh = Math.sqrt(dx * dx + dz * dz), g = Math.sqrt(curveLen * curveLen - dy * dy) / 2.0, a = 1.0E-5; g < a * Math.sinh(dh / (2.0 * a)); a *= 1.00001) {}
        final double vertX = (dh - a * Math.log((curveLen + dy) / (curveLen - dy))) / 2.0;
        final double z = dh / 2.0 / a;
        final double oY = (dy - curveLen * (Math.cosh(z) / Math.sinh(z))) / 2.0;
        final double vertY = a * 1.0 + oY;
        return pos1.add(pos2.subtract(pos1).multiply(vertX / dh).add(0.0, vertY, 0.0)).round().toBlockPoint();
    }
}
