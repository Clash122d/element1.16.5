// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.command.tool.brush.Brush;

record BlobBrush(Vector3 radius, double frequency, double amplitude, double sphericity) implements Brush {
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        editSession.makeBlob(position, pattern, size, this.frequency, this.amplitude, this.radius, this.sphericity);
    }
}
