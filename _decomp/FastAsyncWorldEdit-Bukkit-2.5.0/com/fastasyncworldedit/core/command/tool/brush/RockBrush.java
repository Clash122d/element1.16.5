// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.fastasyncworldedit.core.math.random.SimplexNoise;
import java.util.concurrent.ThreadLocalRandom;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.command.tool.brush.Brush;

record RockBrush(double amplitude, double frequency, Vector3 radius) implements Brush {
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        final double seedX = ThreadLocalRandom.current().nextDouble();
        final double seedY = ThreadLocalRandom.current().nextDouble();
        final double seedZ = ThreadLocalRandom.current().nextDouble();
        final int px = position.getBlockX();
        final int py = position.getBlockY();
        final int pz = position.getBlockZ();
        final double distort = this.frequency / size;
        final double modX = 1.0 / this.radius.getX();
        final double modY = 1.0 / this.radius.getY();
        final double modZ = 1.0 / this.radius.getZ();
        final int radiusSqr = (int)(size * size);
        for (int sizeInt = (int)size * 2, x = -sizeInt; x <= sizeInt; ++x) {
            final double nx = seedX + x * distort;
            final double d1 = x * x * modX;
            for (int y = -sizeInt; y <= sizeInt; ++y) {
                final double d2 = d1 + y * y * modY;
                final double ny = seedY + y * distort;
                for (int z = -sizeInt; z <= sizeInt; ++z) {
                    final double nz = seedZ + z * distort;
                    final double distance = d2 + z * z * modZ;
                    final double noise = this.amplitude * SimplexNoise.noise(nx, ny, nz);
                    if (distance + distance * noise < radiusSqr) {
                        editSession.setBlock(px + x, py + y, pz + z, pattern);
                    }
                }
            }
        }
    }
}
